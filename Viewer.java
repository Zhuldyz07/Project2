public class Viewer extends Person{

    public Viewer(String name, int age){
        super(name, age);
    }
    @Override
    public String getRole(){
        return "Viewer";
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString(){
        return name+" (" + age + " years)" ;
    }
}

