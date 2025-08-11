package utilities;

import com.codoid.products.exception.FilloException;
import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;
import com.codoid.products.fillo.Recordset;

import java.nio.channels.FileLock;
import java.util.*;

public class ExcelUtility {
    public static List<Map<String, String>> readExcel() throws FilloException {
        String sheetName = "Sheet2";
        String excelFilePath = "src/test/resources/Objects.xlsx";
        String readQuery = String.format("SELECT * FROM %s WHERE RUN='Yes'", sheetName);

        List<Map<String, String>> allData = new ArrayList<>();
        Fillo fillo = new Fillo();
        Connection connection = null;
        Recordset recordset = null;

        try {
            connection = fillo.getConnection(excelFilePath);
            recordset = connection.executeQuery(readQuery);

            while (recordset.next()) {
                Map<String, String> rowData = new HashMap<>();
                for (String field : recordset.getFieldNames()) {
                    rowData.put(field, recordset.getField(field));
                }
                allData.add(rowData);
            }

        } catch (FilloException e) {
            e.printStackTrace();
            throw new FilloException("Test data cannot be found in Excel file.");
        } finally {
            if (recordset != null) {
                recordset.close();
            }
            if (connection != null) {
                connection.close();
            }
        }

        return allData;
    }
    public static void updateValueUsingHeaderInExcel(  String columnHeader, String testCaseId, String value) throws FilloException {
        String sheetName = "Sheet2";
        String excelFilePath = "src/test/resources/Objects.xlsx";
        Fillo fillo = new Fillo();
        Connection connection = fillo.getConnection(excelFilePath);
        String updateQuery = String.format("UPDATE %s SET %s='%s' WHERE TestCaseID='%s'",
                sheetName, columnHeader, value, testCaseId);
        connection.executeUpdate(updateQuery);
        connection.close();
    }
}
