package Project.TestComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer {
	
	int count=0;
	int maxTry=1;

	@Override
	public boolean retry(ITestResult arg0) {
		if(count<maxTry) {
			count++;
			System.out.println("Tried "+count+" times");
			return true;              //return true = retry again
		}								// return false= stop retrying
		return false;
	}

	
}
