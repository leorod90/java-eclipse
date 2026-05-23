package objectOrientedProgramming;

public class TestInterface {

	public static void main(String[] args) {

		System.out.println("-------- Testing Interfaces --------");
		
		//Polymorphic Reference: parent class (interface) and variable name to create an object
		ReportGenerator htmlReport = new HTMLReportGenerator();
		
		htmlReport.generateReport("LoginTestSuite");
		htmlReport.printMessage("HTML report creation initiated.");
		
		System.out.println(); //blank space
		System.out.println("========== ======= ==========");
		System.out.println(); //blank space
		
		ReportGenerator pdfReport = new PDFReportGenerator();
		pdfReport.generateReport("RegistrationTestSuite");
		pdfReport.printMessage("PDF report creation initiated.");
		
		//We can access interace's constants directly:
		System.out.println("Reports type available: " + ReportGenerator.REPORT_TYPE_HTML + ", " + ReportGenerator.REPORT_TYPE_PDF);
		
	}

}
