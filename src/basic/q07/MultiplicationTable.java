package basic.q07;

public class MultiplicationTable {

	public static void main(String[] args) {
		//行ループ
		for (int i = 1; i <= 9; i++) {
			//列ループ
			for (int j = 1; j <= 9; j++) {
				System.out.printf(" %2d", i * j);
			}
			System.out.println();
		}
	}

}
