package CollectionFramwork;

public class Student
{
    int Id ;
    String Name;
    String address;

    public Student(int id, String name, String address){
        this.Id = id;
        this.Name = name;
        this.address = address;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Student{" +
                "Id=" + Id +
                ", Name='" + Name + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
