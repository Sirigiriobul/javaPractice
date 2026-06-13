package practice;

public class SmallestLongest {
	public static void main(String[] args) {

		String abc = "I am the Automation Test Engineer";
		String[] words = abc.split(" ");

		String largest = "";
		String secondLargest = "";

		for (String word : words) {

			if (word.length() > largest.length()) {

				secondLargest = largest;
				largest = word;

			} else if (word.length() > secondLargest.length() && word.length() != largest.length()) {

				secondLargest = word;
			}
		}

		System.out.println("Largest Word        : " + largest);
		System.out.println("Second Largest Word : " + secondLargest);
	}
}