import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Kelas penangan file konfigurasi eksternal (destinations.json).
 * Ditulis secara mandiri (Pure Java) tanpa pustaka pihak ketiga eksternal.
 *
 * Fitur Utama:
 * 1. Mendukung pembacaan & penyimpanan Multiple Origin berbasis root JSON Array ([...]).
 * 2. Parsing kedalaman objek JSON secara akurat (depth bracket tracking).
 * 3. Smart Path Resolver untuk memastikan file destinations.json selalu ditemukan.
 */
public class ConfigHandler {

    /**
     * Kelas pembantu internal untuk mengelompokkan paket destinasi per titik asal keberangkatan (Origin).
     */
    public static class OriginPackage {
        private String originName;
        private List<Destination> destinations;

        public OriginPackage(String originName, List<Destination> destinations) {
            this.originName = originName;
            this.destinations = (destinations != null) ? destinations : new ArrayList<>();
        }

        public String getOriginName() {
            return originName;
        }

        public List<Destination> getDestinations() {
            return destinations;
        }

        public void setDestinations(List<Destination> destinations) {
            this.destinations = destinations;
        }
    }

    private File configFile;
    private List<OriginPackage> originPackages = new ArrayList<>();
    private String selectedOrigin = "Jakarta";

    /**
     * Konstruktor ConfigHandler.
     *
     * @param fileName Nama file konfigurasi JSON (misal: destinations.json)
     */
    public ConfigHandler(String fileName) {
        this.configFile = resolveFile(fileName);
    }

    public File getConfigFile() {
        return configFile;
    }

    public File getBaseDir() {
        return configFile.getParentFile() != null ? configFile.getParentFile() : new File(".");
    }

    public String getOrigin() {
        return selectedOrigin;
    }

    public void setOrigin(String origin) {
        if (origin != null && !origin.trim().isEmpty()) {
            this.selectedOrigin = origin;
        }
    }

    public List<OriginPackage> getOriginPackages() {
        return originPackages;
    }

    /**
     * Mengembalikan daftar seluruh nama titik keberangkatan (Origin) yang tersedia di JSON.
     */
    public List<String> getOrigins() {
        List<String> origins = new ArrayList<>();
        for (OriginPackage pkg : originPackages) {
            origins.add(pkg.getOriginName());
        }
        return origins;
    }

    /**
     * Mengembalikan daftar kota destinasi wisata untuk origin tertentu.
     *
     * @param originName Nama origin (misal: "Jakarta", "Surabaya")
     * @return List objek Destination
     */
    public List<Destination> getDestinationsForOrigin(String originName) {
        for (OriginPackage pkg : originPackages) {
            if (pkg.getOriginName().equalsIgnoreCase(originName)) {
                return pkg.getDestinations();
            }
        }
        if (!originPackages.isEmpty()) {
            return originPackages.get(0).getDestinations();
        }
        return new ArrayList<>();
    }

    /**
     * Membaca dan mem-parsing isi file JSON (root Array atau root Object) ke dalam struktur OriginPackage.
     *
     * @return List objek Destination untuk origin pertama/default yang ditemukan
     */
    public List<Destination> loadDestinations() {
        originPackages.clear();

        if (!configFile.exists()) {
            System.err.println("File konfigurasi tidak ditemukan: " + configFile.getAbsolutePath());
            return new ArrayList<>();
        }

        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(configFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException e) {
            System.err.println("Gagal membaca file konfigurasi: " + e.getMessage());
            return new ArrayList<>();
        }

        String json = content.toString().trim();

        // Cek struktur root JSON (Array [...] atau Single Object {...})
        if (json.startsWith("[")) {
            List<String> topLevelObjects = parseTopLevelJsonObjects(json);
            for (String objStr : topLevelObjects) {
                String orig = extractStringValue(objStr, "origin");
                if (orig.isEmpty()) {
                    orig = extractStringValue(objStr, "defaultOrigin");
                }
                if (orig.isEmpty()) {
                    orig = "Jakarta";
                }

                List<Destination> destList = parseDestinationsFromObject(objStr);
                originPackages.add(new OriginPackage(orig, destList));
            }
        } else {
            String orig = extractStringValue(json, "origin");
            if (orig.isEmpty()) {
                orig = extractStringValue(json, "defaultOrigin");
            }
            if (orig.isEmpty()) {
                orig = "Jakarta";
            }
            List<Destination> destList = parseDestinationsFromObject(json);
            originPackages.add(new OriginPackage(orig, destList));
        }

        if (!originPackages.isEmpty()) {
            this.selectedOrigin = originPackages.get(0).getOriginName();
            return originPackages.get(0).getDestinations();
        }

        return new ArrayList<>();
    }

    /**
     * Menyimpan kembali seluruh data Multiple Origin dan daftar destinasi ke file JSON dalam format root Array.
     *
     * @param destinations List destinasi yang diperbarui untuk origin yang sedang dipilih
     * @return boolean true jika sukses menyimpan
     */
    public boolean saveDestinations(List<Destination> destinations) {
        for (OriginPackage pkg : originPackages) {
            if (pkg.getOriginName().equalsIgnoreCase(selectedOrigin)) {
                pkg.setDestinations(destinations);
                break;
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("[\n");

        for (int i = 0; i < originPackages.size(); i++) {
            OriginPackage pkg = originPackages.get(i);
            sb.append("  {\n");
            sb.append("    \"origin\": \"").append(escapeJson(pkg.getOriginName())).append("\",\n");
            sb.append("    \"destinations\": [\n");

            List<Destination> dests = pkg.getDestinations();
            for (int j = 0; j < dests.size(); j++) {
                Destination d = dests.get(j);
                sb.append("      {\n");
                sb.append("        \"cityName\": \"").append(escapeJson(d.getCityName())).append("\",\n");
                sb.append("        \"priceAdult\": ").append(d.getPriceAdult()).append(",\n");
                sb.append("        \"priceChild\": ").append(d.getPriceChild()).append(",\n");
                sb.append("        \"description\": \"").append(escapeJson(d.getDescription())).append("\",\n");
                sb.append("        \"images\": [\n");

                List<String> imgs = d.getImages();
                for (int k = 0; k < imgs.size(); k++) {
                    sb.append("          \"").append(escapeJson(imgs.get(k))).append("\"");
                    if (k < imgs.size() - 1) {
                        sb.append(",");
                    }
                    sb.append("\n");
                }

                sb.append("        ]\n");
                sb.append("      }");
                if (j < dests.size() - 1) {
                    sb.append(",");
                }
                sb.append("\n");
            }

            sb.append("    ]\n");
            sb.append("  }");
            if (i < originPackages.size() - 1) {
                sb.append(",");
            }
            sb.append("\n");
        }

        sb.append("]\n");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(configFile))) {
            writer.write(sb.toString());
            return true;
        } catch (IOException e) {
            System.err.println("Gagal menyimpan file konfigurasi: " + e.getMessage());
            return false;
        }
    }

    // --- Private Helper Parser (Pure Java String & Regex Parsing) ---

    private List<String> parseTopLevelJsonObjects(String json) {
        List<String> result = new ArrayList<>();
        int depth = 0;
        int start = -1;
        for (int i = 0; i < json.length(); i++) {
            char c = json.charAt(i);
            if (c == '{') {
                if (depth == 0) {
                    start = i;
                }
                depth++;
            } else if (c == '}') {
                depth--;
                if (depth == 0 && start != -1) {
                    result.add(json.substring(start, i + 1));
                    start = -1;
                }
            }
        }
        return result;
    }

    private List<Destination> parseDestinationsFromObject(String objectStr) {
        List<Destination> destinations = new ArrayList<>();
        int destIndex = objectStr.indexOf("\"destinations\"");
        String destPart = (destIndex != -1) ? objectStr.substring(destIndex) : objectStr;

        int depth = 0;
        int start = -1;
        for (int i = 0; i < destPart.length(); i++) {
            char c = destPart.charAt(i);
            if (c == '{') {
                if (depth == 0) {
                    start = i;
                }
                depth++;
            } else if (c == '}') {
                depth--;
                if (depth == 0 && start != -1) {
                    String destObjStr = destPart.substring(start, i + 1);
                    String cityName = extractStringValue(destObjStr, "cityName");
                    int priceAdult = extractIntValue(destObjStr, "priceAdult");
                    int priceChild = extractIntValue(destObjStr, "priceChild");
                    String description = extractStringValue(destObjStr, "description");
                    List<String> images = extractArrayValues(destObjStr, "images");

                    if (cityName != null && !cityName.isEmpty()) {
                        destinations.add(new Destination(cityName, priceAdult, priceChild, description, images));
                    }
                    start = -1;
                }
            }
        }
        return destinations;
    }

    private String extractStringValue(String jsonObject, String key) {
        Pattern p = Pattern.compile("\"" + key + "\"\\s*:\\s*\"([^\"]+)\"");
        Matcher m = p.matcher(jsonObject);
        return m.find() ? m.group(1) : "";
    }

    private int extractIntValue(String jsonObject, String key) {
        Pattern p = Pattern.compile("\"" + key + "\"\\s*:\\s*(\\d+)");
        Matcher m = p.matcher(jsonObject);
        return m.find() ? Integer.parseInt(m.group(1)) : 0;
    }

    private List<String> extractArrayValues(String jsonObject, String key) {
        List<String> list = new ArrayList<>();
        Pattern arrayPattern = Pattern.compile("\"" + key + "\"\\s*:\\s*\\[([^\\]]*)\\]", Pattern.DOTALL);
        Matcher arrayMatcher = arrayPattern.matcher(jsonObject);

        if (arrayMatcher.find()) {
            String arrayContent = arrayMatcher.group(1);
            Pattern stringPattern = Pattern.compile("\"([^\"]+)\"");
            Matcher stringMatcher = stringPattern.matcher(arrayContent);
            while (stringMatcher.find()) {
                list.add(stringMatcher.group(1));
            }
        }
        return list;
    }

    private String escapeJson(String input) {
        if (input == null) return "";
        return input.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    /**
     * Resolving lokasi file secara dinamis agar kompatibel saat dijalankan dari IDE,
     * sub-folder workspace, maupun terminal command line.
     */
    public static File resolveFile(String relativePath) {
        File file1 = new File(System.getProperty("user.dir"), relativePath);
        if (file1.exists()) return file1;

        File file2 = new File(System.getProperty("user.dir"), "uas-pbo-unsia/" + relativePath);
        if (file2.exists()) return file2;

        try {
            File codeDir = new File(ConfigHandler.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            File parentDir = codeDir.isDirectory() ? codeDir : codeDir.getParentFile();

            File file3 = new File(parentDir, relativePath);
            if (file3.exists()) return file3;

            File file4 = new File(parentDir.getParentFile(), relativePath);
            if (file4.exists()) return file4;
        } catch (Exception ignored) {}

        return file1;
    }
}
