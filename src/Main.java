interface Reportable {
    void generateReport();
}

interface Trainable {
    void attendTraining();
}

abstract class Employee {
    protected String name;
    protected double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public abstract void work();
    public abstract void introduce();
}

class Developer extends Employee implements Trainable {
    private String lang;

    public Developer(String name, double salary, String lang) {
        super(name, salary);
        this.lang = lang;
    }

    @Override
    public void work() {
        System.out.println(name + " пишет код на " + lang);
    }

    @Override
    public void introduce() {
        System.out.println("Разработчик: " + name + ", зарплата " + salary + ", язык " + lang);
    }

    @Override
    public void attendTraining() {
        System.out.println(name + " проходит обучение по новому фреймворку");
    }
}

class Manager extends Employee implements Reportable {
    private int teamSize;

    public Manager(String name, double salary, int teamSize) {
        super(name, salary);
        this.teamSize = teamSize;
    }

    @Override
    public void work() {
        System.out.println(name + " руководит командой из " + teamSize + " человек");
    }

    @Override
    public void introduce() {
        System.out.println("Менеджер: " + name + ", зарплата " + salary + ", команда " + teamSize);
    }

    @Override
    public void generateReport() {
        System.out.println(name + " генерирует отчет по работе команды");
    }
}

public class Main {
    public static void main(String[] args) {
        Developer dev = new Developer("Еркежан", 400000, "Java");
        Manager man = new Manager("Нұрасыл", 600000, 3);

        dev.introduce();
        dev.work();
        dev.attendTraining();

        System.out.println();

        man.introduce();
        man.work();
        man.generateReport();
    }
}