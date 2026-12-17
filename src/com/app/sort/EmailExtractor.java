package com.app.sort;


import java.io.*;
import java.util.regex.*;
import java.util.ArrayList;
import java.util.List;

public class EmailExtractor {

    public static void main(String[] args) {
        String filePath = "C:\\NAUKRI_DATA\\1-5-testingdata.txt"; // Replace with your file path
        List<String> emails = extractEmails(filePath);

        // Print extracted emails
        System.out.println("Extracted Emails:");
        for (String email : emails) {
            System.out.println(email+";");
        }
    }

    public static List<String> extractEmails(String filePath) {
        List<String> emailList = new ArrayList<>();
        String emailRegex = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}";

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            Pattern pattern = Pattern.compile(emailRegex);

            while ((line = br.readLine()) != null) {
                Matcher matcher = pattern.matcher(line);
                while (matcher.find()) {
                    emailList.add(matcher.group());
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
        }

        return emailList;
    }
}
