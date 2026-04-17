
 class Animal {
	 public void speak() {
		 System.out.println("(動物が鳴く)");
	 }
}
 
class Dog extends Animal{
	@Override
	public void speak() {
		System.out.println("ワンワン!");
	}
}

class Cat extends Animal{
	@Override
	public void speak() {
		System.out.println("ニャーニャー!");
	}
}

public class Main{
	public static void main(String[] args) {
		Animal a1 = new Dog();
		Animal a2 = new Cat();
		
		a1.speak();
		a2.speak();
		
	}
}
