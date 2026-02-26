package md2html;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class Md2Html {

    private static StringBuilder readFile(File file) {
        StringBuilder main = new StringBuilder();
        try (BufferedReader in = new BufferedReader(new InputStreamReader(
                new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line = in.readLine();
            StringBuilder block = new StringBuilder();
            while (line != null) {
                if (!line.isEmpty()) {
                    block.append(line).append(System.lineSeparator());
                } else {
                    if (!block.isEmpty()) {
                        new MainParser(block).toHtml(main);
                        block.setLength(0);
                        main.append(System.lineSeparator());
                    }
                }
                line = in.readLine();
            }
            if (!block.isEmpty()) {
                new MainParser(block).toHtml(main);
            }

        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Input error: " + e.getMessage());
        }
        return main;
    }

    private static void writeFile(File file, StringBuilder main) {
        try (BufferedWriter out = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(file), StandardCharsets.UTF_8))) {
            out.write(main.toString());
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        File inputFile = new File(args[0]);
        File outputFile = new File(args[1]);
        StringBuilder main = readFile(inputFile);
        writeFile(outputFile, main);
    }
}
