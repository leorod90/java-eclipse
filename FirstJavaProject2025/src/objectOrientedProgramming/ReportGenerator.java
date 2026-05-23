package objectOrientedProgramming;

public interface ReportGenerator {
/*All the fields of an interface are by default public static and final.
 *All the methods of an interface are public and abstract methods by default. */

	//Put the variables in capital letters and will italicize-
	//Declare your variables:
	String REPORT_TYPE_HTML = "HTML";
	String REPORT_TYPE_PDF = "PDF";
	
	void generateReport(String testSuiteName); //You do not need to write 'abstract' b/c by default all are abstract
	
	//Java 9 and onwards, it accepts a default method:
	default void printMessage(String message) { //Void is the return type
		System.out.println("Report generator message: " + message);
	}
	
	//Create a concrete class after: HTMLReportGenerator and PDFReportGenerator
}
