package com.kyunc;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CsvPatch {
    static final int TARGET_COLUMN_NO = 3;
    static final String ORIGINAL_VALUE = "target";
    static final String REPLACE_VALUE = "replaced";
    static final String OUTPUT_FILE_SUFFIX = "_replaced";

    public static void main(String[] args) {
        try {
            replace(args[0]);
        } catch (IOException e) {
            e.printStackTrace();
            if (e instanceof FileNotFoundException) {
                System.err.println("File not found: " + args[0]);
            }
        }
    }

    private static void replace(String inputFilePath) throws IOException {
        String outputFilePath = getOutputFilePath(inputFilePath);

        try(BufferedReader reader = new BufferedReader(new FileReader(inputFilePath));
            BufferedWriter writer = new BufferedWriter(new FileWriter(outputFilePath))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String[] columns = line.split(",", -1);
                if (columns.length > TARGET_COLUMN_NO && ORIGINAL_VALUE.equals(columns[TARGET_COLUMN_NO].trim())) {
                    columns[TARGET_COLUMN_NO] = REPLACE_VALUE;
                }
                writer.write(String.join(",", columns));
                writer.newLine();
            }
        }
    }

    private static String getOutputFilePath(String inputFilePath) {
        int lastDotIndex = inputFilePath.lastIndexOf(".");
        String extension = lastDotIndex >= 0 ? inputFilePath.substring(lastDotIndex) : "";
        return  inputFilePath.substring(0, lastDotIndex) + OUTPUT_FILE_SUFFIX + extension;
    }
}
