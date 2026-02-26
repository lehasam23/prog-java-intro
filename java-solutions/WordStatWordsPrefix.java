import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
import java.util.Map;
import java.util.Comparator;

public class WordStatWordsPrefix {
    static final int BUFFER_SIZE = 1024;
    private static void wordPush(StringBuilder currentWord, Map<String, Integer> wordCountMap) {
        String word;
        if (currentWord.length() > 3) {
            word = currentWord.toString().toLowerCase().substring(0, 3);
        } else {
            word = currentWord.toString().toLowerCase();
        }
        wordCountMap.put(word, wordCountMap.getOrDefault(word, 0) + 1);
        currentWord.setLength(0);
    }
    private static void writeMap(Map<String, Integer> wordCountMap, String args){
        StringBuilder sb = new StringBuilder();
        try (BufferedWriter out = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(args), StandardCharsets.UTF_8))) {
            for (Map.Entry<String, Integer> entry : wordCountMap.entrySet()) {
                out.write(sb.append(entry.getKey()).append(" ").append(entry.getValue()).toString());
                sb.setLength(0);
                out.newLine();
            }
        } catch (IOException e) {
            System.err.println("Output error " + e.getMessage());
        }
    }
    private static boolean checkChar(char c){
        return !Character.isLetter(c) && Character.getType(c) != Character.DASH_PUNCTUATION && c != '\'';
    }
    public static void main(String[] args) {
        StringBuilder currentWord = new StringBuilder();
        TreeMap<String, Integer> wordCountMap = new TreeMap<>(Comparator.reverseOrder());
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
                                wordPush(currentWord, wordCountMap);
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
            System.err.println("Input error " + e.getMessage());
        }
    }
}