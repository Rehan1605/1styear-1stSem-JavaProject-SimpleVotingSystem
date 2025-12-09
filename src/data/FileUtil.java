package data;

import java.io.*;
import java.util.*;

public class FileUtil {

    
    public static List<String> readAllLines(String path) throws Exception {
        List<String> out = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                out.add(line);
            }
        }
        return out;
    }

 
    public static void writeAllLines(String path, List<String> lines) throws Exception {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path, false))) {
            for (String l : lines) {
                bw.write(l == null ? "" : l);
                bw.newLine();
            }
        }
    }


    public static String safeGet(String[] arr, int idx) {
        if (arr == null) return "";
        if (idx < 0 || idx >= arr.length) return "";
        return arr[idx];
    }


    public static void clearFile(String path) throws Exception {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path, false))) {
           
        }
    }
}
