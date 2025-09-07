package ejagruti.pfl;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import ejagruti.gfl.ConfigReader;
import ejagruti.gfl.DBOperations;
import ejagruti.gfl.JSONOperations;
import ejagruti.gfl.SeleniumOperations;
import ejagruti.gfl.xPathReader;
import ejagruti.gfl.EmailOperations;
import ejagruti.gfl.ExcelOperations;
import ejagruti.gfl.FileOperations;
import ejagruti.gfl.GenericFunctions;
import ejagruti.gfl.HTMLReportGenerator;
import ejagruti.gfl.ImportOperations;
import ejagruti.gfl.Logger;
import ejagruti.gfl.PDFReader;
import ejagruti.gfl.PropertiesReader;
import ejagruti.gfl.RESTOperations;
import ejagruti.gfl.WebRequestOperations;
import ejagruti.gfl.WebScrawler;
import ejagruti.gfl.XMLOperations;

public class Global {
	public static ConfigReader conReader = null;
	public static DBOperations dbOoperations = null;
	public static EmailOperations EmailOperations = null;
	public static ExcelOperations excelOperations = null;
	public static FileOperations fileOperations = null;
	public static GenericFunctions genericFunctions = null;
	public static HTMLReportGenerator htmlReportGenerator = null;
	public static ImportOperations importOperations = null;
	public static Logger logger = null; 
	public static PDFReader pdfReader = null;
	public static PropertiesReader propertiesReader = null;
	public static RESTOperations restOperations  = null;
	public static WebRequestOperations webRequestOperations = null;
	public static WebScrawler webScrawler = null;
	public static XMLOperations xmlOperations = null;
	public static Hashtable<String, Object> dictConfig = null;
	public static Hashtable<String, Object> dictProperties = null;
	public static WebDriver driver = null;
	public static SeleniumOperations selOperations = null;
	public static xPathReader xpathreader = new xPathReader();
	public static Map<String, String> storedValues = new HashMap<>();
	public static JSONOperations jsonoperation = new JSONOperations(); // if we want to call single time
}