package objectOrientedProgramming;

public class HTMLReportGenerator implements ReportGenerator {

	@Override
	public void generateReport(String testSuiteName) {
		System.out.println("Generating " + REPORT_TYPE_HTML + " report for: " + testSuiteName);
		System.out.println("The report is saved to: reports/" + testSuiteName + ".html");
	}

}
