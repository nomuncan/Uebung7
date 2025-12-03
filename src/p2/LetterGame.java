package p2;

public class LetterGame {
	int[] a;
	String keyString = new String("FRANZ JAGT IM KOMPLETT VERWAHRLOSTEN TAXI QUER DURCH BAYERN!");
	String word = new String("");

	public void setWord(int[] a) {
		for (int i = 0; i < a.length; i++) {
			word += keyString.charAt(a[i]);

		}
	}

	public void findCode(String s) {
		a = new int[s.length()];
		for (int i = 0; i < s.length(); i++) {
			for (int j = 0; j < keyString.length(); j++) {
				if (s.charAt(i) == keyString.charAt(j)) {
					a[i] = j;
				}
			}
		}
		
	}
}
