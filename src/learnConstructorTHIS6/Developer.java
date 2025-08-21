package learnConstructorTHIS6;

public class Developer {
	String projectName;
	String tech;
	public Developer() {
		this("Instagram");   // Both are not possible like- super/this only one present
	}
	public Developer(String projectName){
		this("Facebook","JavaTech");  // Both are not possible like- super/this only one present
		this.projectName=projectName;  // local to instance variable NOT METHOD
	}
	public Developer(String projectName,String tech) {
		super();   		// Both are not possible like- super/this 
						// By default super() method will be present
		this.projectName=projectName;  // local to instance variable NOT METHOD
		this.tech=tech;		// local to instance variable NOT METHOD
	}
}
