package ejagruti.gfl;

import java.io.File;
import java.io.FileInputStream;
import java.util.Hashtable;
import java.util.Properties;

import ejagruti.pfl.Global;

public class PropertiesReader {
	public static void storeAllPropertiesData() {
		Global.dictProperties  = new Hashtable<String,Object>();
		
//		You're creating an empty dictionary where keys are String, and values are Object. This will hold all your .properties file data.
//		Stored in a global variable (Global.dictProperties) so it can be accessed from anywhere in the project.
        
        try {
        	File file = new File("src/test/resources/My.Properties");
        	
        	//Load using properties class
        	Properties properties = new Properties();
        	FileInputStream fis = new FileInputStream(file);
        	properties.load(fis);
        	
        	//store all properties into hashtable
        	for(String key : properties.stringPropertyNames()) {
        		Global.dictProperties.put(key, properties.getProperty(key));
        	}	
   
        	//This will print Environment name
        	System.out.println("Loaded properties for environment: " + Global.dictProperties.toString());
             
        } catch (Exception e) {
        	System.out.println("Failed to load properties file:");
        }       	
	 }

	 public static void main(String[] args) {	  
		 storeAllPropertiesData();
	 }
}