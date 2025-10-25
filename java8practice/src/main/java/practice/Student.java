package practice;

import java.util.Objects;

public class Student {
    private Integer stu_id;
    private String Name;
    private Integer age;
    private String address;
    private Boolean isEligible;

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return Objects.equals(stu_id, student.stu_id) && Objects.equals(Name, student.Name) && Objects.equals(age, student.age) && Objects.equals(address, student.address) && Objects.equals(isEligible, student.isEligible);
    }

    @Override
    public int hashCode() {
        return Objects.hash(stu_id, Name, age, address, isEligible);
    }

    public Integer getStu_id() {
        return stu_id;
    }

    public void setStu_id(Integer stu_id) {
        this.stu_id = stu_id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Boolean getIsEligible() {
        return isEligible;
    }

    public void setIsEligible(Boolean isEligible) {
        this.isEligible = isEligible;
    }

    @Override
    public String toString() {
        return "Student{" +
                "stu_id=" + stu_id +
                ", Name='" + Name + '\'' +
                ", age=" + age +
                ", address='" + address + '\'' +
                ", isEligible='" + isEligible + '\'' +
                '}';
    }
}
