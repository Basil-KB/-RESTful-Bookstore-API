/**
 * 
 */
/**
 * 
 */
module File_Compressor_App {
	 	requires transitive javafx.controls;
	    requires javafx.fxml;
	   	requires java.base;

	    opens com.app to javafx.fxml;
	    exports com.app;
}