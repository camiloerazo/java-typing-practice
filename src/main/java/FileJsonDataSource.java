package keyboard.data;

import keyboard.utils.Utils;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.Reader;
import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;

import java.util.Set;
import java.util.TreeSet;
import java.util.Map;
import java.util.HashMap;


// The first generic type is for: 
public class FileJsonDataSource extends AbstractDataSource<JsonObject, String> {
	
	private String sourcePath;
	private Gson gson;
	private Set<String> wordsSet;

	@Override
	public JsonObject fetchData() {
		if (sourcePath == null) {
			Utils.print("Cant fetch data, the sourcePath is null");
			return null;
		}
		Utils.print("Fetching Json of words in " + "sourcePath");
		try (Reader reader = new BufferedReader(new FileReader(sourcePath))) {
			JsonObject data = gson.fromJson(reader, JsonObject.class);
			Utils.print("Fetching succeded, returning JsonObject with data");
			return data;
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public String processData() {
		if (fetchedData == null){
			Utils.print("Error processing the data, fetchedData = null");
			return null;
		}
		wordsSet = fetchedData.keySet();
		Map<String, Set<String>> processedMap = new HashMap<String, Set<String>>();
		for (String word : wordsSet) {
			Set<Character> charSet = removeDuplicatesInWord(word);
			addPermutationsToMap(processedMap, charSet);
		}
		return null;
	}

	@Override
	public void saveDataToDisk(){

	}

	// Constructor for calling with a path
	public FileJsonDataSource(String path) {
		this.sourcePath = path;
		gson = new Gson();
	}

	private Set<Character> removeDuplicatesInWord(String word) {
		Set<Character> charSet = new TreeSet<Character>();
		int wordLength = word.length();
		for (int charIndex = 0; charIndex < wordLength; charIndex++) {
			char charAtIndex = word.charAt(charIndex);
			charSet.add(charAtIndex);
		}
		return charSet;
	}

	private void addPermutationsToMap(Map<String, Set<String>> processedMap, Set<Character> charSet) {
		Utils.print("Inside permutations func");
		for (char character : charSet) {
			
		}
	}
}