package learnConstructorTHIS6;

public class JavaDeveloper extends Developer {
	int salary=65000;
	public JavaDeveloper() {
		super();
	}
	public JavaDeveloper(int salary) {
		this();
		this.salary=salary;
	}
}
