package retry;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Retry implements IRetryAnalyzer{

	private static final Logger LOG = (Logger) LogManager.getLogger("Retry.class"); // logger and log manager is a predefined class to help to implement retry
	private static final int maxTry = 2; // how many retry apply (2 retry applied)
	private int count = 0; // to track how many retry is used 
	
	@Override
	//the up arrow denote override
	public boolean retry(final ITestResult iTestResult) { //retry is a predefined method(iretryanalayzer interface)
		if(!iTestResult.isSuccess()) {
			if(this.count<maxTry) {
				LOG.info("Retry test" + iTestResult.getName() + "with status" + getResultStatusName(iTestResult.getStatus()) + "for the " + (this.count + 1) + "time(s).");
				this.count++;
				return true;
			}
		}
		return false;
	}
	
	public String getResultStatusName(final int status) {
		String resultName = null;
		if(status == 1) {
			resultName = "SUCCESS";
		}
		if(status == 2) {
			resultName = "FAILURE";
		}
		if(status == 3) {
			resultName = "SKIP";
		}
		return resultName;
	}
}
