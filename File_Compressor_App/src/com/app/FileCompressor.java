package com.app;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javafx.concurrent.Task;
import javafx.stage.FileChooser;

public class FileCompressor {
	
	 public static void compressFiles(List<File> filesToCompress) {
	      
		 FileCompressorMainApp.log("Compression started...");
	        if (filesToCompress == null || filesToCompress.isEmpty()) {
	        	FileCompressorMainApp.log("No files to compress. Please select files first.");
	            return;
	        }
	        FileChooser fileChooser = new FileChooser();
	        fileChooser.setTitle("Save Compressed ZIP File");
	        fileChooser.setInitialFileName("archive.zip");
	        fileChooser.setSelectedExtensionFilter(null);
	        File zipFile = fileChooser.showSaveDialog(null);
	        if (zipFile == null) {
	        	FileCompressorMainApp.log("No zip file location chosen. Compression cancelled.");
	            return;
	        }

	        Task<Void> compressionTask = new Task<>() {
	            @Override
	            protected Void call() throws Exception {
	                long totalBytes = filesToCompress.stream().mapToLong(File::length).sum();
	                long bytesProcessed = 0;
	                byte[] buffer = new byte[4096];

	                try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFile))) {
	                    for (File file : filesToCompress) {
	                        if (isCancelled()) break;

	                        updateMessage("Compressing: " + file.getName());
	                        try (FileInputStream fis = new FileInputStream(file)) {
	                            zos.putNextEntry(new ZipEntry(file.getName()));
	                            int len;
	                            while ((len = fis.read(buffer)) > 0) {
	                                zos.write(buffer, 0, len);
	                                bytesProcessed += len;
	                                updateProgress(bytesProcessed, totalBytes);
	                            }
	                            zos.closeEntry();
	                        }
	                    }
	                } catch (IOException e) {
	                    updateMessage("Compression error: " + e.getMessage());
	                    throw e;
	                }

	                updateMessage("Compression complete: " + zipFile.getAbsolutePath());
	                return null;
	            }
	        };

	        FileCompressorMainApp.bindTaskToUI(compressionTask);
	        new Thread(compressionTask).start();
	        
	         
	   
	    }
}
