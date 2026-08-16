class Manager extends Employee implements Payable{
	String nameManager;
	String idManager;
	String salaryManager;
	
	void displayInfo(){
		System.out.println("My name is: " + nameManager);
		System.out.println("My ID number is: " + idManager);
	}
	
	public void calculateSalary(){
		System.out.println("My salary is: " + salaryManager);
	}
}