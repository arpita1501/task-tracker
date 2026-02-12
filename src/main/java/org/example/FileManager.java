package org.example;
import java.io.*;
import java.util.*;


import org.example.exceptions.FileNotFoundCustomException;
public class FileManager {
    public static void save(String filename, String json) throws IOException {
        if (!filename.toLowerCase().endsWith(".json")) {
            filename += ".json";
        }
        File file = new File(filename);
        if (file.exists()) {
            throw new RuntimeException("File with this name already exists.");
        }
        FileWriter writer = new FileWriter(file);
        writer.write(json);
        writer.close();
    }

    public static String load(String filename) throws FileNotFoundCustomException,Exception {
        File file=new File(filename);
        if(!file.exists())
        {
            throw new FileNotFoundCustomException("File does not exists");
        }
        BufferedReader br=new BufferedReader(new FileReader(file));
        StringBuilder sb= new StringBuilder();
        String line;
        while((line = br.readLine()) != null)
        {
            sb.append(line);
        }
        br.close();
        return sb.toString();
    }
}
