package keyboard.data.models;

public class WordData{
	String OriginalWord; // aceagd
	int signature;       // 1011101

	public void sign(){
		int currentCharacterIndex;
		int length = OriginalWord.length();
		for (currentCharacterIndex = 0; currentCharacterIndex < length; currentCharacterIndex++){
			char currentCharacter = OriginalWord.charAt(currentCharacterIndex);
			int asciiValue = (int) currentCharacter;// We need to find a way to transform letters into powers of 2
 		}
	}
}