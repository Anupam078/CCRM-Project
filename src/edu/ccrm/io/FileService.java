package edu.ccrm.io;

import edu.ccrm.domain.Student;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FileService {

    public void exportStudentsToCSV(List<Student> students, String fileName) {

        Path directoryPath = Paths.get("data");
        Path filePath = directoryPath.resolve(fileName);

        List<String> lines = new ArrayList<>();
        lines.add("ID,RegistrationNumber,FullName,Email,Status");
        
        for (Student student : students) {
            String line = student.getId() + "," +
                          student.getRegNo() + "," +
                          student.getFullName() + "," +
                          student.getEmail() + "," +
                          student.getStatus();
            lines.add(line);
        }

        try {
            Files.createDirectories(directoryPath);
            Files.write(filePath, lines);
            System.out.println("Successfully exported data to " + filePath.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("Error exporting data to file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public List<Student> importStudentsFromCSV(String fileName) {
        List<Student> students = new ArrayList<>();
        Path filePath = Paths.get("data", fileName);

        if (!Files.exists(filePath)) {
            System.out.println("Data file not found. Starting with an empty student list.");
            return students;
        }

        try {
            List<String> lines = Files.readAllLines(filePath);
            
            for (int i = 1; i < lines.size(); i++) {
                String line = lines.get(i);
                String[] parts = line.split(","); 

                if (parts.length == 5) { 
                    Student student = new Student();
                    student.setId(Long.parseLong(parts[0]));
                    student.setRegNo(parts[1]);
                    student.setFullName(parts[2]);
                    student.setEmail(parts[3]);
                    student.setStatus(parts[4]);
                    students.add(student);
                }
            }
            System.out.println("Successfully imported " + students.size() + " students.");
        } catch (IOException e) {
            System.err.println("Error importing data from file: " + e.getMessage());
        }
        
        return students;
    }

    public void backupDataFiles() {
        String timestamp = java.time.format.DateTimeFormatter
                                .ofPattern("yyyy-MM-dd_HH-mm-ss")
                                .format(java.time.LocalDateTime.now());

        Path sourceDir = Paths.get("data");
        Path backupDir = Paths.get("backups", "backup_" + timestamp);

        try {
            Files.createDirectories(backupDir);

            java.util.stream.Stream<Path> sourceFiles = Files.walk(sourceDir);
            
            sourceFiles.forEach(sourcePath -> {
                try {
                    Path destinationPath = backupDir.resolve(sourceDir.relativize(sourcePath));
                    if (Files.isDirectory(sourcePath)) {
                        Files.createDirectories(destinationPath);
                    } else {
                        Files.copy(sourcePath, destinationPath);
                    }
                } catch (IOException e) {
                    System.err.println("Failed to copy " + sourcePath + ": " + e.getMessage());
                }
            });
            
            System.out.println("Backup completed successfully to: " + backupDir.toAbsolutePath());
            sourceFiles.close();

        } catch (IOException e) {
            System.err.println("Error creating backup: " + e.getMessage());
        }
    }


    public long calculateDirectorySize(Path path) {
        long size = 0;
        try (java.util.stream.Stream<Path> walk = Files.walk(path)) {
            size = walk
                .filter(Files::isRegularFile)
                .mapToLong(p -> {
                    try {
                        return Files.size(p);
                    } catch (IOException e) {
                        return 0L;
                    }
                })
                .sum();
        } catch (IOException e) {
            System.err.println("Cannot calculate size for path " + path + ": " + e.getMessage());
        }
        return size;
    }
}
