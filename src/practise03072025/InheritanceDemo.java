package practise03072025;


	class Animal {
	    void makeSound() {
	        System.out.println("Animal sound");
	    }
	}

	class Dog extends Animal {
	    void makeSound() {
	        System.out.println("Bark");
	        //super.makeSound();
	    }
	}

	public class InheritanceDemo {
	    public static void main(String[] args) {
	    	//Animal c=new Dog();
	    	//c.makeSound();
	        Dog a = new Dog(); // Animal reference, Dog object
	        a.makeSound(); // Runtime polymorphism: Output is "Bark"
	        a.makeSound();
	       // Animal b=new Animal();//parent class object
	       // b.makeSound();//parent class method
	    }
	}


