public class MAIN2 {
    static Shape largest(Shape[] shapes) {
        Shape max = shapes[0];
        for (Shape s : shapes) if (s.area() > max.area()) max = s;
        return max;
    }

    class BankAccount2 {

    String accountNumber; 
    String ownerName;
    double balance;

    BankAccount2(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }
    
    void deposit(double amount){ 
        balance += amount; 
    }

    void withdraw(double amount) {
        if (balance >= amount) balance -= amount;
        else System.out.println("Insufficient funds");
    }

    void printDetails() {
        System.out.println("Account: " + accountNumber + " | Owner: " + ownerName + " | Balance: " + balance);
    }
}

class Rectangle {
    double width, height;

    Rectangle() {
    this(1, 1);
        }

    Rectangle(double side) {
         this(side, side); 
        }

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    double area() { 
        return width * height; 
    }

    double perimeter() { 
        return 2 * (width + height); 
    }

    void scale(double factor) {
         width *= factor; height *= factor; 
        }

    void scale(double fx, double fy) {
         width *= fx; height *= fy; 
        }
}

class Student2 {
    private String name;
    private int age;
    private double grade;

    Student2(String name, int age, double grade) {
        setName(name);
        setAge(age);
        setGrade(grade);
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public double getGrade() { return grade; }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Invalid name");
        this.name = name;
    }

    public void setAge(int age) {
        if (age < 5 || age > 100)
            throw new IllegalArgumentException("Age must be 5-100");
        this.age = age;
    }
    
    public void setGrade(double grade) {
        if (grade < 0 || grade > 20)
            throw new IllegalArgumentException("Grade must be 0-20");
        this.grade = grade;
    }
    public boolean isPassing() { return grade >= 10; }
}

class Employee {
    protected String name;
    protected double baseSalary;

    Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }
    double monthlyPay() { return baseSalary; }
    void describe() { System.out.println(name + ": " + monthlyPay()); }
}

class Manager extends Employee {
    private double bonus;

    Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }
    @Override
    double monthlyPay() { return super.monthlyPay() + bonus; }
}

class Intern extends Employee {
    Intern(String name, double baseSalary) { super(name, baseSalary); }
    @Override
    double monthlyPay() { return baseSalary / 2; }
}

class Shape {
    double area() { return 0; }
    String name() { return "Shape"; }
}
class Circle extends Shape {
    double radius;
    Circle(double radius) { this.radius = radius; }
    @Override double area() { return Math.PI * radius * radius; }
    @Override String name() { return "Circle"; }
}
class Square extends Shape {
    double side;
    Square(double side) { this.side = side; }
    @Override double area() { return side * side; }
    @Override String name() { return "Square"; }
}
class Triangle extends Shape {
    double base, height;
    Triangle(double base, double height) { this.base = base; this.height = height; }
    @Override double area() { return 0.5 * base * height; }
    @Override String name() { return "Triangle"; }
}

    public static void main(String[] args) {
        // Q1
        // a) A class is the blueprint (BankAccount: defines fields and behavior).
        //  An object is a concrete instance of that blueprint with its own values, e.g. Ahmed's account number 001 with a balance of 500.

        BankAccount2 acc = new BankAccount2("4", "Ahmed", 500);
        acc.deposit(200);
        acc.withdraw(100);
        acc.printDetails();

        // Q2 

         //(a) A constructor is a special method that runs when an object is created, to initialize it.
        //  Differences from an ordinary method:
       //1. It has the same name as the class and no return type (not even void); an ordinary method has any name and a return type.
      // 2. It is called automatically by new, once per object; an ordinary method is called explicitly whenever needed.

        Rectangle r = new Rectangle(2, 3);
        r.scale(2);
        System.out.println(r.area() + " " + r.perimeter());

        // Q3

        //(a) Encapsulation means hiding a class's data (private) and allowing access only through public methods. Two benefits:
       //1. Data protection: invalid values can be rejected in setters.
      // 2. Flexibility: the internal implementation can change without affecting the rest of the program.

        Student2 st = new Student2("Aline", 20, 14);
        System.out.println(st.isPassing());

        // Q4
        //(a) A static field is shared by all objects and belongs to the class itself (e.g. an object counter). 
        // An instance field belongs to each object separately, with its own copy.

        //b) super refers to the parent class:
        //In a constructor: super(name, salary); calls the parent's constructor.
        //In a method: super.monthlyPay(); calls the parent's version of an overridden method.
        Employee[] staff = { new Employee("Eric", 1000), new Manager("Grace", 1000, 300), new Intern("shatat", 1000) };
        for (Employee e : staff) e.describe();

        // Q5
       // (a) Overloading: same method name with different parameters in the same class; resolved at compile time.
      // Overriding: redefining a parent's method in a subclass with the same signature; resolved at runtime based on the actual object type.
        Shape[] shapes = { new Circle(4), new Square(3), new Triangle(4, 5) };
        Shape big = largest(shapes);
        System.out.println(big.name() + " " + big.area());
    }
}