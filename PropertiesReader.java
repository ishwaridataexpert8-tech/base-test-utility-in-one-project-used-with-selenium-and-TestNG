package com.utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesReader {

	public static Properties prop;
	public static Properties readProperties() throws IOException
	{
		FileInputStream fis = new FileInputStream("src/test/resources/data.properties");
		prop = new Properties();
		prop.load(fis);
		return prop;
	}
}
