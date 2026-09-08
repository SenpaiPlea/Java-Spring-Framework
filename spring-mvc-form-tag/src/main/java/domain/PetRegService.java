package domain;

import java.util.LinkedHashMap;
import java.util.Map;

public class PetRegService {
	
	public Map<String, String> populateSpecies() {
		Map<String, String> speciesList = new LinkedHashMap<String, String>();
		
		speciesList.put("None", "---SELECT---");
		speciesList.put("dog", "Dog");
		speciesList.put("cat", "Cat");
		speciesList.put("bird", "Bird");
		speciesList.put("rabbit", "Rabbit");
		
		
		return speciesList;
	}
	
	
}
