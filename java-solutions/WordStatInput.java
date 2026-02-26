import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

public class WordStatInput {
    static final int BUFFER_SIZE = 1024;

    private static void writeMap(LinkedHashMap<String, Integer> wordCountMap, String args) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedWriter out = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(args), StandardCharsets.UTF_8))) {
            for (Map.Entry<String, Integer> entry : wordCountMap.entrySet()) {
                out.write(sb.append(entry.getKey()).append(" ").append(entry.getValue()).toString());
                sb.setLength(0);
                out.newLine();
            }
        }
    }

    private static boolean checkChar(char c){
        return !Character.isLetter(c) && Character.getType(c) != Character.DASH_PUNCTUATION && c != '\'';
    }

    public static void main(String[] args) {
        StringBuilder currentWord = new StringBuilder();
        LinkedHashMap<String, Integer> wordCountMap = new LinkedHashMap<>();
        try {
            try (BufferedReader in = new BufferedReader(
                    new InputStreamReader(new FileInputStream(args[0]), StandardCharsets.UTF_8))) {
                char[] buffer = new char[BUFFER_SIZE];
                StringBuilder subCurrentWord = new StringBuilder();
                int read = in.read(buffer);
                for (; read >= 0; read = in.read(buffer)) {
                    for (int i = 0; i < read; i++) {
                        char c = buffer[i];
                        if (checkChar(c)) {
                            if (!subCurrentWord.isEmpty()) currentWord.insert(0, subCurrentWord).setLength(0);
                            if (!currentWord.isEmpty()) {
                                String word = currentWord.toString().toLowerCase();
                                wordCountMap.put(word, wordCountMap.getOrDefault(word, 0) + 1);
                                currentWord.setLength(0);
                            }
                        } else currentWord.append(c);
                    }
                    if (!currentWord.isEmpty()) subCurrentWord.append(currentWord).setLength(0);
                }
            }
            writeMap(wordCountMap, args[1]);
        }
        catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        }
        catch (IOException e) {
            System.err.println("Input/Output error " + e.getMessage());
        }
    }
}