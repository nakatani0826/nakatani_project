package basic.q08;

import java.util.Scanner;

public class InputProduct {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("商品名を入力してください:");
		String input = scanner.nextLine();
		System.out.println(input);
		System.out.println("価格を入力してください:");
		int number = scanner.nextInt();
		System.out.println(number);
		System.out.println("商品名は" + input + "です。価格は" + number + "円です。");
		scanner.close();
	}

}
