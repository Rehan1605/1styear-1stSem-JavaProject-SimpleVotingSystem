package data;

import java.io.*;

public class FileInitializer {

    public static void initialize() throws Exception {
    
        File dir = new File(FilePaths.DATA_DIR);
        if (!dir.exists()) dir.mkdirs();

        createIfMissing(FilePaths.ADMIN_FILE);
        createIfMissing(FilePaths.VOTER_FILE);
        createIfMissing(FilePaths.VOTER_REQUESTS_FILE);
        createIfMissing(FilePaths.CANDIDATES_FILE);
        createIfMissing(FilePaths.VOTES_FILE);

        initializeAdminCodesFile();
    }

    private static void createIfMissing(String path) throws Exception {
        File f = new File(path);
        if (!f.exists()) f.createNewFile();
    }

    private static void initializeAdminCodesFile() throws Exception {
        File file = new File(FilePaths.ADMIN_CODES_FILE);
        if (file.exists()) return;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write("ADM001");
            bw.newLine();
            bw.write("SUPERADMIN");
            bw.newLine();
            bw.write("VERIFY2025");
            bw.newLine();
        }
    }
}
