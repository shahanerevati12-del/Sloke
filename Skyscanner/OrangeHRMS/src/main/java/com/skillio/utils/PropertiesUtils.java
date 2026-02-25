package com.skillio.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

/*
 * Utility class for handling properties files
 */
public class PropertiesUtils {
public  static String	readProperty(String filepath,String key) {
	FileInputStream fis=null;
	String value=null;
	try {
	fis	=new FileInputStream(filepath);
	Properties prop=new Properties();
	prop.load(fis);
	value=prop.getProperty(key);
	
	} catch (FileNotFoundException e) {
		e.printStackTrace();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return value;
        
    }

}
