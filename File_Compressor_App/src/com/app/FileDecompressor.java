package com.app;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import javafx.concurrent.Task;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;

public class FileDecompressor {
	
	
	
	 public static void decompressFile(Stage stage) {
	        DirectoryChooser directoryChooser = new DirectoryChooser();
	        directoryChooser.setTitle("Select Decompression Output Directory");
	        FileCompressorMainApp.outputDir = directoryChooser.showDialog(stage);
	        if (FileCompressorMainApp.outputDir == null) {
	        	FileCompressorMainApp.log("No output directory selected. Decompression cancelled.");
	            return;
	        }
	        FileCompressorMainApp.log("Decompression started...");
	        if (FileCompressorMainApp.zipToExtract == null) {
	        	FileCompressorMainApp.log("No zip file selected to decompress.");
	            return;
	        }
	        DirectoryChooser dirChooser = new DirectoryChooser();
	        dirChooser.setTitle("Select Folder to Extract Files To");
	        File targetDir = dirChooser.showDialog(stage);
	        if (targetDir == null) {
	        	FileCompressorMainApp.log("No output directory chosen. Decompression cancelled.");
	            return;
	        }

	        Task<Void> decompressionTask = new Task<>() {
	            @Override
	            protected Void call() throws Exception {
	                long totalBytes = FileCompressorMainApp.zipToExtract.length();
	                long bytesProcessed = 0;
	                byte[] buffer = new byte[4096];

	                try (ZipInputStream zis = new ZipInputStream(new FileInputStream(FileCompressorMainApp.zipToExtract))) {
	                    ZipEntry entry;
	                    while ((entry = zis.getNextEntry()) != null) {
	                        if (isCancelled()) break;

	                        updateMessage("Extracting: " + entry.getName());
	                        File outFile = new File(targetDir, entry.getName());
	                        try (FileOutputStream fos = new FileOutputStream(outFile)) {
	                            int len;
	                            while ((len = zis.read(buffer)) > 0) {
	                                fos.write(buffer, 0, len);
	                                bytesProcessed += len;
	                                updateProgress(bytesProcessed, totalBytes);
	                            }
	                        }
	                        zis.closeEntry();
	                    }
	                } catch (IOException e) {
	                    updateMessage("Decompression error: " + e.getMessage());
	                    throw e;
	                }
	                updateMessage("Decompression complete to folder: " + targetDir.getAbsolutePath());
	                return null;
	            }
	        };

	        FileCompressorMainApp.bindTaskToUI(decompressionTask);
	        new Thread(decompressionTask).start();
	    }
	
	
}