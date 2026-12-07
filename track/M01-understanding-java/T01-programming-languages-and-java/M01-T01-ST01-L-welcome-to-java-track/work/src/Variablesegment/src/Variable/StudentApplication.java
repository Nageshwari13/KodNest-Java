package Variable;

public class StudentApplication {

	public static void main(String[] args) {
		Student s1 = new Student();
		
		s1.age = 21;
		s1.name = "Krishna";
		s1.height = 14.2;
		System.out.println(s1.name);
		System.out.println(s1.age);
		System.out.println(s1.height);
		
		s1.sleep();
		s1.study();

	}

}
