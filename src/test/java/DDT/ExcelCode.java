package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ExcelCode {

	@Test
	public void readExcel() throws EncryptedDocumentException ,IOException {
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\ReadExcel.xlsx");
		Workbook wob = WorkbookFactory.create(fis);
		org.apache.poi.ss.usermodel.Sheet sh = wob.getSheet("Login");
		
//		
		int row = sh.getPhysicalNumberOfRows();
		int colmn = sh.getRow(0).getPhysicalNumberOfCells();
		
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < colmn; j++) {
				String data = sh.getRow(i).getCell(j).toString();
				System.out.println(data);
			}
		}
		
//		String email = sh.getRow(0).getCell(0).toString();
//		String paswd = sh.getRow(0).getCell(1).toString();
//		String email2 = sh.getRow(1).getCell(0).toString();
//		String paswd2 = sh.getRow(1).getCell(1).toString(); 
//		System.out.println("Email 1 : "+email+" Password : "+paswd);
//		System.out.println("Email 2 : "+email2+" Password2 : "+paswd2);
	}
}
