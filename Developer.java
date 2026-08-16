class Developer extends Employee implements Payable{
	String nameDeveloper;
	String idDeveloper;
	String salaryDeveloper;
	
	void displayInfo(){
		System.out.println("My name is: " + nameDeveloper);
		System.out.println("My ID number is: " + idDeveloper);
	}
	
	public void calculateSalary(){
		System.out.println("My salary is: " + salaryDeveloper);
	}
}