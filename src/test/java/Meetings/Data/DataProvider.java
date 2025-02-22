package Meetings.Data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


public class DataProvider {
	
	public List<HashMap<String, String>> getJsonData() throws IOException
	{
	 //String str =FileUtils.readFileToString(new File("C:\\Users\\nischitha.dn\\eclipse-workspace\\SeleniumJava\\src\\test\\java\\Meetings\\Data\\LoginData.json"));
	 
	 String tt = FileUtils.readFileToString(new File("C:\\\\Users\\\\nischitha.dn\\\\eclipse-workspace\\\\SeleniumJava\\\\src\\\\test\\\\java\\\\Meetings\\\\Data\\\\LoginData.json"), StandardCharsets.UTF_8);
	 
	 ObjectMapper mapper = new ObjectMapper();
	 
	 List<HashMap<String , String>> data= mapper.readValue(tt, new TypeReference<List<HashMap<String , String >>>(){
		

	});
	 return data; 
}
}
