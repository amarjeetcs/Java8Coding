class RamSomething{
int age = 24;
String name = "Ram";
String city = "Banglore";
String Country = "India";
 
void run() {
	System.out.println("i am running");
}
void eat() {
	System.out.println("i am eating");
}
void doingjob() {
	System.out.println("i am working from 4pm to 1am");
}
void sleep() {
	System.out.println("i am sleeping");
}
}

class B extends RamSomething {
	void something() {
		System.out.println("i am doing something");
	}
}
class Test {
	public static void main(String[] args) {
		B a = new B();
		System.out.println(a.age);
		System.out.println(a.name);
		System.out.println(a.city);
		System.out.println(a.Country);
		
		a.run();
		a.eat();
		a.doingjob();
		a.sleep();
		a.something();
}
}
