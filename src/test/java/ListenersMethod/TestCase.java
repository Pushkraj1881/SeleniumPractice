package ListenersMethod;

import static org.testng.Assert.fail;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners(com.crm.Listeners.Simple.class)
public class TestCase {

	@Test
	public void tc_001() {
		Reporter.log("tc_001",true);
		fail();
	}
	
	public void tc_002() {
		Reporter.log("tc_002",true);
	}
}
