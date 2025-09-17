package rahulshettyacademy.TestComponent;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer {
//After failure, test case  will come here and check whether to rerun or not
	
	int count = 0;
	int maxTry = 1;
	@Override
	public boolean retry(ITestResult result) {
		if(count<maxTry) //until this condition is satisfies it will  return true  and until it  return true it will rerun 
		{
			count++;
			return true;
		}
		return false;
	}

}
