package objectOrientedProgramming;

public class PDFReportGenerator implements ReportGenerator {

	@Override
	public void generateReport(String testSuiteName) {
		System.out.println("Generating " + REPORT_TYPE_PDF + " report for: " + testSuiteName);
		System.out.println("The report is saved to: reports/" + testSuiteName + ".pdf");
	}

}
