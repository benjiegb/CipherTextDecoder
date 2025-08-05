package decoder;

import java.util.Base64;

public class Main {

	public static void main(String[] args) {
		
		String cipherText = "SXMgdGhlcmUgYW55dGhpbmcgd3Jvbmcgd2l0aCB0aGUgaW5zdHJ1Y3Rpb24/IElmIHllcywgd2hhdCBpcy9hcmUgdGhleT8=";
		
		// Decode Base64
		byte[] decodedBytes = Base64.getDecoder().decode(cipherText);
		
		// Convert bytes to String
		String decodedString = new String(decodedBytes);
		
		System.out.println(decodedString); //Is there anything wrong with the instruction? If yes, what is/are they?

	}

}