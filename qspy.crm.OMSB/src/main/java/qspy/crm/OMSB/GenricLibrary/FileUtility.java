package qspy.crm.OMSB.GenricLibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * This class is created to read the data from property and Excel files
 * @author venkatesh
 */
public class FileUtility {
	
	/**
	 * this method is created to read the data from property file
	 * @param keys
	 * @return
	 * @throws IOException
	 */
	public String getPropertyFile (String keys) throws IOException {
		FileInputStream file = new FileInputStream(ipathConstants.propertyFileLoc);
		Properties p = new Properties();
		p.load(file);
		String propertyData = p.getProperty(keys);
		return propertyData;
	}
	
	/**
	 * this method is created to read the String type of data from Excel file
	 * @param sheetName
	 * @param row
	 * @param cell
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public String readExcelFileStringData(String sheetName, int row, int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(ipathConstants.excelFileLoc);
		Workbook workbook = WorkbookFactory.create(fis);
		String stringCellValue = workbook.getSheet(sheetName).getRow(row).getCell(cell).getStringCellValue();
		return stringCellValue;
	}
	
	/**
	 * this method is created to read the Numeric type of data from Excel file
	 * @param sheetName
	 * @param row
	 * @param cell
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public double readExcelFileNumericData(String sheetName, int row, int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(ipathConstants.excelFileLoc);
		Workbook workbook = WorkbookFactory.create(fis);
		double stringCellValue = workbook.getSheet(sheetName).getRow(row).getCell(cell).getNumericCellValue();
		return stringCellValue;
	}
}
