import java.util.Map;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;

import keyboard.data.FileJsonDataSource;
import keyboard.utils.Utils;

class Keyboard {

	//public static final Set<String> wordsSet = wordsJson.keySet();
	//public static final Set<WordData> signaturesSet = createSignatureSet();
	//public static final HashMap<String, Set<String>> wordsMap = generateMap();
	public static final int quantityOfWordsToDisplay = 5;

	public static boolean isTraining = true;

	/*
	public static JsonObject loadWords() {
		try (Reader reader = new BufferedReader(new FileReader(path))) {
			JsonObject data = gson.fromJson(reader, JsonObject.class);
			return data;
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}
	}

	// I can use this for a single key practice mod
	// We will probabbly need a hashset to make this to not store duplicates

	
	public static HashMap<String, Set<String>> generateMap() { 
		if (wordsJson == null) {
			Utils.print("Error in generateMap, wordsJson was null");
			return null;
		}
		HashMap<String, Set<String>> words = new HashMap<>();
		//int temporalCounter = 0 , temporalLimit = 20;
		for (String word : wordsSet) {
			int currentCharIndex, wordLength = word.length();
			for (currentCharIndex = 0; currentCharIndex < wordLength; currentCharIndex++) {
				String currentChar = String.valueOf(word.charAt(currentCharIndex));
				//print("word = " + word + " and character = " + currentChar);
				words.computeIfAbsent(currentChar, key -> new HashSet<>()).add(word);
			}
			//print(temporalCounter);
			//if (temporalCounter > temporalLimit) break;
			//temporalCounter++;
		}
		Utils.print(words.get("z"));
		return words;
	}
	*/

	/*
		TODO:
		- CHANGE THE HASH MAP APROACH FOR A HASHSET 
		- CREATE THE LOGIC FOR USING THE SIGNATURE APROACH FOR FINDING MULIPLE WORDS WITH MULTIPLE LETTERS
	*/
	// public static void 

	//public static HashSet<char, >

	public static void mainLoop(){
		boolean stop = false;
		while (!stop) {
			if (isTraining) {
				stop = true;
			}
		}
	}

	public static void main(String[] args) {
		System.out.println("Welcome to Juan Camilo's Keyboard trainer\nThis is the training session\n");
		FileJsonDataSource dataSource = new FileJsonDataSource("data/words_dictionary.json");
		dataSource.init();
	}
}