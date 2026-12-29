package demo1;

class Animal {
	void eat() {
		System.out.println("eating");
	}
}
class Cat extends Animal{
	void name() {
		System.out.println("cat");
		super.eat();
	}
}
	class Dog extends Cat {
		void name() {
			System.out.println("dog");
		}
	} 
	public class hierarchical {
		public static void main(String [] args) {
			Cat c=new Cat();
			Dog d=new Dog();
			c.name();
			d.name();
		}
	}