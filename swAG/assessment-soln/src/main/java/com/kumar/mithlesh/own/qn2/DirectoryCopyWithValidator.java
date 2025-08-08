package com.kumar.mithlesh.own.qn2;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Directory Copy With Validator dir
 *
 * @author Nishchay Naresh
 */
public class DirectoryCopyWithValidator {

    /**
     * copying all files from source directory to target directory, provided which all files are preset at validator directory
     *
     * @param source    source directory path
     * @param target    target directory path
     * @param validator validator directory path
     */
    void dirCopy(String source, String target, String validator) {

        // Collecting validator dir filename in a List<String>
        List<String> fileNames = new ArrayList<>();
        listFileNames(validator, fileNames);

        List<String> modelDirFiles = fileNames.stream()
                .map(s -> s.substring(validator.length()))
                .collect(Collectors.toList());

        System.out.printf("File count in validator dir = %d%n", modelDirFiles.size());

        // Listing Files from source dir in a List<File>
        List<File> files = new ArrayList<>();
        listFiles(source, files);

        String name, trimName, targetFileName;
        int conut = 0;
        // File copy & past from source to target
        for (File currFile : files) {
            name = currFile.getAbsolutePath();
            trimName = name.substring(source.length());
            targetFileName = target + trimName;
            File dFile = new File(targetFileName);

            if (currFile.isDirectory()) {
                if (!dFile.exists())
                    dFile.mkdirs();
            } else {
                if (modelDirFiles.contains(trimName)) {
                    System.out.printf("Copying %s to %s%n", currFile.toPath(), dFile.toPath());
                    fileCopy(currFile.toPath(), dFile.toPath());
                    conut++;
                }
            }
        }
        System.out.printf("File copied count = %d%n", conut);
    }

    // Recursively collect all file names (with full path) in the directory
    private void listFileNames(String dir, List<String> fileNames) {
        File directory = new File(dir);
        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    listFileNames(file.getAbsolutePath(), fileNames);
                } else {
                    fileNames.add(file.getAbsolutePath());
                }
            }
        }
    }

    // Recursively collect all files in the directory
    void listFiles(String dir, List<File> files) {
        File directory = new File(dir);
        File[] fileList = directory.listFiles();
        if (fileList != null) {
            for (File file : fileList) {
                if (file.isDirectory()) {
                    listFiles(file.getAbsolutePath(), files);
                } else {
                    files.add(file);
                }
            }
        }
    }

    // Copy a file from source to target
    private void fileCopy(Path source, Path target) {
        try {
            Files.createDirectories(target.getParent());
            Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            throw new RuntimeException("Failed to copy file: " + source + " to " + target, e);
        }
    }
}
