package records;

record Point(int age) {
	Point {
		if (age < 18)
			throw new IllegalArgumentException("Invalid age " + age);
	}

	int test() {
		return age + 10;
	}
}

public class RecordTest {
	public static void main(String[] args) {
		Point p = new Point(20);
		System.out.println(p.age());
		System.out.println(p.test());

	}
}
