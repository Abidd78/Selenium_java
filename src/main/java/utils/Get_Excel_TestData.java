package utils;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileNotFoundException;
import java.io.IOException;
public class Get_Excel_TestData {
    public static String[][] excel_get_data(String loc, String sheet_name) throws IOException {
        //read file
        FileInputStream fis = new FileInputStream(loc);//read mode is open
//        XSSFWorkbook wb = new XSSFWorkbook(fis);
        XSSFWorkbook wb = new XSSFWorkbook(fis);// excel sheet we call it as a workbook
        XSSFSheet sheet = wb.getSheet(sheet_name);
        //now want to get the rows and column;
        //first I have to know the total number of rows and colums so for that I have a method
        int num_of_rows = sheet.getPhysicalNumberOfRows();//to get the total number of rows
        int num_of_colm = sheet.getRow(0).getPhysicalNumberOfCells();// it is not possible to get the columns direct
        // so choose the first row then use the get the cell the total number of columns./-
        String[][] data = new String[num_of_rows - 1][num_of_colm]; //no use of printing the data we have to read the data
        // only so we store the data in 2 d array/- I have used the minus 1 for the rows as I dont want the headings
//        and in for loop I will give the row value r is 1 not zero
        DataFormatter format = new DataFormatter();// creating the object just to convert the format of the value
        for (int r = 1; r < num_of_rows; r++) {//I dont want the headings and in for loop
            // I will give the row value r is 1 not zero
            for (int c = 0; c < num_of_colm; c++) {
                XSSFCell cell = sheet.getRow(r).getCell(c);//creating an excel cell
                String Data = format.formatCellValue(cell);//changing the format into string
//                System.out.println(sheet.getRow(r).getCell(c).getStringCellValue());//getting the value of the string by using the
                //get String cell value
//                System.out.println(Data);
                data[r - 1][c] = Data;
                wb.close();// just to close the workbook
                fis.close(); //closing the inputstream
            }
        }
        return data;
    }
}


//    static void main(String[] args) throws IOException {
//        Get_Excel_TestData.excel_get_data("./TestData_excel/testdata.xlsx","login");
//    }
