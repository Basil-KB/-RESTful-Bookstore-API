package com.app;

import java.io.File;
import java.util.List;

import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;


public class FileCompressorMainApp extends Application {
	

	private List<File> filesToCompress; // Selected files to compress
	    protected static File zipToExtract;           // Zip file selected to decompress
	    protected static File outputDir;              // Output directory for decompression
	    private static TextArea logArea = new TextArea();
	    private static ProgressBar progressBar = new ProgressBar(0);
	
	
	
	 @Override
	    public void start(Stage primaryStage) {
	        primaryStage.setTitle("File Compressor and Decompressor");
	        
	        Button selectFilesBtn = new Button("Select Files to Compress");
	        Button compressBtn = new Button("Compress the Selected Files/Folder ");
	        Button selectZipBtn = new Button("Select Zip to Decompress");
	        Button decompressBtn = new Button("Decompress Selected Zip");
	     	        
	        selectFilesBtn.setOnAction(e -> selectFiles(primaryStage));
	        compressBtn.setOnAction(e -> FileCompressor.compressFiles(filesToCompress));
	        selectZipBtn.setOnAction(e -> selectZipFile(primaryStage));
	        decompressBtn.setOnAction(e -> FileDecompressor.decompressFile(primaryStage));
	   
	        compressBtn.setDisable(true);
	        decompressBtn.setDisable(true);
	        VBox root = new VBox(10, selectFilesBtn, compressBtn, selectZipBtn, decompressBtn, progressBar, logArea);
	        root.setPadding(new Insets(10));
	        root.setPrefSize(500, 400);
	    

	        logArea.setEditable(false);

	        // Enable buttons when files selected
	        selectFilesBtn.setOnAction(e -> {
	            selectFiles(primaryStage);
	            compressBtn.setDisable(filesToCompress == null || filesToCompress.isEmpty());
	        });
	       
	        
	        selectZipBtn.setOnAction(e -> {
	            selectZipFile(primaryStage);
	            decompressBtn.setDisable(zipToExtract == null);
	        });

	        Scene scene = new Scene(root);
	        primaryStage.setScene(scene);
	        primaryStage.show();
	    }
	        
	    
		private void selectFiles(Stage stage) {
			FileChooser fileChooser = new FileChooser();
	        fileChooser.setTitle("Select Files to Compress");
	        List<File> selected = fileChooser.showOpenMultipleDialog(stage);
	        if (selected != null && !selected.isEmpty()) {
	            filesToCompress = selected;
	            log("Selected " + filesToCompress.size() + " files for compression");
	        } else {
	            log("No files selected for compression");
	        }
		
	}
		
		private void selectZipFile(Stage stage) {
	        FileChooser fileChooser = new FileChooser();
	        fileChooser.setTitle("Select ZIP File to Decompress");
	        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("ZIP Files", "*.zip"));
	        File file = fileChooser.showOpenDialog(stage);
	        if (file != null) {
	            zipToExtract = file;
	            log("Selected zip file: " + file.getAbsolutePath());
	        } else {
	            log("No zip file selected");
	        }
	    }

	    protected static void log(String message) {
	        logArea.appendText(message + "\n");
	    }

	   

	    
	    protected static void bindTaskToUI(Task<?> task) {
	        progressBar.progressProperty().unbind();
	        progressBar.progressProperty().bind(task.progressProperty());

	        task.messageProperty().addListener((obs, oldMessage, newMessage) -> {
	            log(newMessage);
	        });

	        task.setOnSucceeded(e -> {
	            progressBar.progressProperty().unbind();
	            progressBar.setProgress(0);
	            log("Operation finished.");
	        });
	        task.setOnFailed(e -> {
	            progressBar.progressProperty().unbind();
	            progressBar.setProgress(0);
	            log("Operation failed.");
	        });
	    }
	    
	    
	    
		public static void main(String[] args) {
	        launch(args);
	    }
		
		
		
		
	}
