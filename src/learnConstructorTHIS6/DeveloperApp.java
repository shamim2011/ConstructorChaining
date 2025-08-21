package learnConstructorTHIS6;

//import learnConstructor5.JavaTeacher;

public class DeveloperApp {
	public static void main(String[] args) {
		JavaDeveloper jd=new JavaDeveloper(75000);
		System.out.println(jd.projectName);
		System.out.println(jd.tech);
		System.out.println(jd.salary);
	}

}
