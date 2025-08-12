package codeOptimization;

public class TestRunner extends BaseClass {
	public static void main(String[] args) {
		String url = getBaseUrl();
		setUp(20, url);
		verifyUrl();
		login("Admin", "admin123");
		verifyHomePage();
		tearDown();
	}
}
