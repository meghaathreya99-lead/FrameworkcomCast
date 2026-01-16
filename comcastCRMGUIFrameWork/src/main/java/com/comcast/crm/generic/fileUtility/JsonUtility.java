package com.comcast.crm.generic.fileUtility;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class JsonUtility {
public String getDataFromJsonFile(String key) throws IOException, ParseException {
	FileReader fileR =new FileReader("./configAppData/scripdata/appcommonData.json");
	JSONParser parser =new JSONParser();
	Object obj = parser.parse(fileR);
    
	//step2: Convert JavaObject into JsonObject using downcasting
	JSONObject map=(JSONObject)obj;
	String data = (String) map.get(key);
	return data;
	
}
}
