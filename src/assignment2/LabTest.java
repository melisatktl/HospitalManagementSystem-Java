package assignment2;

public class LabTest {
  private String testName;
  private String testCode;
  
  public LabTest(String testName, String testCode){
 	 this.testName = testName;
 	 this.testCode = testCode;
 	 
  }
  
  public String getTestName() {
	  return testName; 
  }
  public String getTestCode() {
	  return testCode; 
  }

  @Override
  public String toString() {
      return testName + " (Code: " + testCode + ")";
  }
}
