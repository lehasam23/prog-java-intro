import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class WsppCountPosition {

    private static boolean checkChar(char c) {
        return !Character.isLetter(c) && Character.getType(c) != Character.DASH_PUNCTUATION && c != '\'';
    }

    private static void readMap(File file, Map<String, List<String>> wordCountMap) throws IOException {
        int lineNumber = 1;
        int pos = 0;
        try (MyScanner sc = new MyScanner(file)) {
            while (sc.hasNext()) {
                String line = sc.next();
                boolean flaq = sc.hasSep();
                StringBuilder currentWord = new StringBuilder();
                String position;
                for (char c : line.toCharArray()) {
                    if (checkChar(c)) {
                        if (!currentWord.isEmpty()) {
                            pos++;
                            String word = currentWord.toString().toLowerCase();
                            position = lineNumber + ":" + pos;
                            wordCountMap.putIfAbsent(word, new ArrayList<>());
                            wordCountMap.get(word).add(position);
                            currentWord.setLength(0);
                        }
                    } else {
                        currentWord.append(c);
                    }
                }
                if (!currentWord.isEmpty()) {
                    pos++;
                    String word = currentWord.toString().toLowerCase();
                    position = lineNumber + ":" + (pos);
                    wordCountMap.putIfAbsent(word, new ArrayList<>());
                    wordCountMap.get(word).add(position);
                }
                if (flaq) {
                    lineNumber++;
                    pos = 0;
                }
            }
        }
    }

    private static void writeFile(File file, Map<String, List<String>> wordCountMap) {
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (Map.Entry<String, List<String>> entry : wordCountMap.entrySet()) {
            counts.put(entry.getKey(), entry.getValue().size());
        }
        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(counts.entrySet());
        entryList.sort(Comparator.comparingInt(Map.Entry::getValue));
        try (PrintWriter writer = new PrintWriter(file, StandardCharsets.UTF_8)) {
            for (Map.Entry<String, Integer> entry : entryList) {
                String key = entry.getKey();
                List<String> positions = wordCountMap.get(key);
                writer.print(key + " " + entry.getValue());
                for (String position : positions) {
                    writer.print(" " + position);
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
        Map<String, List<String>> wordCountMap = new LinkedHashMap<>();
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
