package lab.com;

class CarWala{
	String companyName;
	int yearOfMake;
	
	public CarWala(String companyName, int yearOfMake) {
		super();
		this.companyName = companyName;
		this.yearOfMake = yearOfMake;
	}
	public void display() {
		System.out.println("Car Details: ");
		System.out.println("Company of car is: "+companyName);
		System.out.println("Car made in: "+yearOfMake+" year");
	}
}


public class ShowCaseOfCar {
	
	public static void main(String[] args) {
		CarWala car=new CarWala("Tata",2021);
		car.display();
		
		CarWala car2=new CarWala("Maruthi",2000);
		car2.display();
	}

}
