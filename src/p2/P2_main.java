package p2;

public class P2_main {

	public static void main(String[] args) {
	
		LetterGame LG = new LetterGame();
		LG.findCode("UNI");
		for(int i = 0; i< LG.a.length;i++) {
			System.out.println(LG.a[i]);
		}
		
	
	}

}
