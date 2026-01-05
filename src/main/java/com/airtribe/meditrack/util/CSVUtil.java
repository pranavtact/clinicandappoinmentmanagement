package com.airtribe.meditrack.util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * CSVUtil - Utility class for CSV operations
 * Demonstrates File I/O with try-with-resources
 */
public class CSVUtil {
    
    // Private constructor
    private CSVUtil() {
        throw new UnsupportedOperationException("CSVUtil is a utility class");
    }
    
    /**
     * Write data to CSV file
     * @param filePath Path to CSV file
     * @param lines Lines to write
     * @param append Whether to append or overwrite
     * @throws IOException if write fails
     */
    public static void writeCSV(String filePath, List<String> lines, boolean append) throws IOException {
        // Create parent directories if they don't exist
        File file = new File(filePath);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }
        
        // Try-with-resources ensures automatic closing
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, append))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        }
    }
    
    /**
     * Write single line to CSV
     * @param filePath Path to CSV file
     * @param line Line to write
     * @param append Whether to append
     * @throws IOException if write fails
     */
    public static void writeLine(String filePath, String line, boolean append) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add(line);
        writeCSV(filePath, lines, append);
    }
    
    /**
     * Read data from CSV file
     * @param filePath Path to CSV file
     * @return List of lines
     * @throws IOException if read fails
     */
    public static List<String> readCSV(String filePath) throws IOException {
        List<String> lines = new ArrayList<>();
        File file = new File(filePath);
        
        if (!file.exists()) {
            return lines; // Return empty list if file doesn't exist
        }
        
        // Try-with-resources
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }
        }
        
        return lines;
    }
    
    /**
     * Parse CSV line using String.split()
     * @param line CSV line
     * @return Array of values
     */
    public static String[] parseLine(String line) {
        return line.split(",");
    }
    
    /**
     * Create CSV line from array
     * @param values Array of values
     * @return CSV line
     */
    public static String createLine(String[] values) {
        return String.join(",", values);
    }
    
    /**
     * Check if file exists
     * @param filePath Path to check
     * @return true if exists
     */
    public static boolean fileExists(String filePath) {
        return new File(filePath).exists();
    }
    
    /**
     * Delete file
     * @param filePath Path to delete
     * @return true if deleted successfully
     */
    public static boolean deleteFile(String filePath) {
        File file = new File(filePath);
        return file.exists() && file.delete();
    }
    
    /**
     * Clear file contents
     * @param filePath Path to clear
     * @throws IOException if operation fails
     */
    public static void clearFile(String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false))) {
            // Just opening in write mode (not append) clears the file
        }
    }
}
