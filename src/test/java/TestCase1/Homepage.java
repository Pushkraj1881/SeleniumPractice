package TestCase1;

import org.testng.annotations.Test;

import com.crm.BaseClass.OrangeHrmUtility;

public class Homepage extends OrangeHrmUtility{

	@Test (priority =1)  
	public void tc_01() {
		System.out.println("Iam TC_01");
	}
	
	@Test (priority =0)  
	public void tc_02() {
		System.out.println("Iam TC 02");
	}
}

