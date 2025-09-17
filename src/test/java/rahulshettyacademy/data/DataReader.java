package rahulshettyacademy.data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {
	
	
	
	public List<HashMap<String, String>> getJsonDataToMap() throws IOException {
		
		//read json to string
		String jsonContent = FileUtils.readFileToString(new File(System.getProperty("user.dir")+"\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json"),
				StandardCharsets.UTF_8);
		//we used "StandardCharsets.UTF_8" bcz "readFileToString" is depreciated, so to  tackle that we used it
		
		//String to HashMap- This can be achieved by external dependency i.e , 'Jackson Databind'
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){}); //this will store the created HasMaps into List
		return data;
	

}
}
