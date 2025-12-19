package p1;

import java.util.Arrays;
import java.util.Random;

public class P1_main {

	public static void main(String[] args) {
		System.out.println(Arrays.toString(randomArray(2)));
		System.out.println(Arrays.toString(randomArray(2)));

		System.out.println(Arrays.toString(randomArray2(4)));
		System.out.println(Arrays.toString(randomArray2(12)));

		System.out.println(Arrays.toString(randomArray3()));
		System.out.println(Arrays.toString(randomArray3()));

		System.out.println(Arrays.toString(randomArray4(2)));
		System.out.println(Arrays.toString(randomArray4(4)));
	}

	public static int[] randomArray(int x) {
		int[] newArray = new int[x];
		Random randomNumberGenerator = new Random();

		for (int i = 0; i < newArray.length; i++) {
			newArray[i] = randomNumberGenerator.nextInt();
		}

		return newArray;
	}

	public static int[] randomArray2(int x) {
		int[] newArray = new int[x];
		Random randomNumberGenerator = new Random();

		for (int i = 0; i < newArray.length; i++) {
			newArray[i] = randomNumberGenerator.nextInt(x);
		}

		return newArray;
	}

	public static int[] randomArray3() {
		int[] newArray = new int[6];
		Random randomNumberGenerator = new Random();

		for (int i = 0; i < newArray.length; i++) {
			newArray[i] = randomNumberGenerator.nextInt(55, 75 + 1);
		}

		return newArray;
	}

	public static int[] randomArray4(int n) {
		int[] newArray = new int[n + 1];
		Random randomNumberGenerator = new Random();
		int sum = 0;

		for (int i = 0; i < newArray.length - 1; i++) {
			newArray[i] = randomNumberGenerator.nextInt(1, 50 + 1);
			sum += newArray[i];
		}
		newArray[newArray.length - 1] = sum / n;

		return newArray;
	}
}
