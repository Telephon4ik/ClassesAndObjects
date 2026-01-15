public class User {
    private String name;
    private Integer age;

    public User(String name, Integer age){
        this.name = name;
        this.age = age;
    }
    public String getUserName(){
        return name;
    }
    public void setUserName(String name){
        this.name = name;
    }
    public Integer getUserAge(){
        return age;
    }
    public void setUserAge(Integer age){
        this.age = age;
    }
    public String toString(){
        return name + ", возраст " + age + " лет";
    }
}
