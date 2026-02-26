import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

public class Wspp {

    private static boolean checkChar(char c) {
        return !Character.isLetter(c) && Character.getType(c) != Character.DASH_PUNCTUATION && c != '\'';
    }

    private static void readMap(File file, LinkedHashMap<String, List<Integer>> wordCountMap) throws IOException {
        int position = 1;
        try (MyScanner sc = new MyScanner(file)) {
            StringBuilder currentWord = new StringBuilder();
            while (sc.hasNext()) {
                String word = sc.next().toLowerCase();
                String words;
                for (int i = 0; i < word.length(); i++) {
                    if (checkChar(word.charAt(i))) {
                        if (!currentWord.isEmpty()) {
                            words = currentWord.toString().toLowerCase();
                            currentWord.setLength(0);
                            wordCountMap.putIfAbsent(words, new ArrayList<>());
                            wordCountMap.get(words).add(position);
                            position++;
                        }
                    } else {
                        currentWord.append(word.charAt(i));
                    }
                }
                if (!currentWord.isEmpty()) {
                    words = currentWord.toString().toLowerCase();
                    currentWord.setLength(0);
                    wordCountMap.putIfAbsent(words, new ArrayList<>());
                    wordCountMap.get(words).add(position);
                    position++;
                }
            }
        }
    }

    private static void writeFile(File file, Map<String, List<Integer>> wordCountMap) {
        try (PrintWriter writer = new PrintWriter(file, StandardCharsets.UTF_8)) {
            for (Map.Entry<String, List<Integer>> entry : wordCountMap.entrySet()) {
                writer.print(entry.getKey() + " " + entry.getValue().size());
                for (int i : entry.getValue()) {
                    writer.print(" " + i);
                }
                writer.println();
            }
        } catch (IOException e) {
            System.err.println("Output error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        File inputFile = new File(args[0]);
        File outputFile = new File(args[1]);
        LinkedHashMap<String, List<Integer>> wordCountMap = new LinkedHashMap<>();
        try {
            readMap(inputFile, wordCountMap);
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Input error: " + e.getMessage());
        }
        writeFile(outputFile, wordCountMap);
    }
}
