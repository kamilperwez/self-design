package code.model;

public class Operator extends BaseModel {
    private String name;
    private String phone;

    public Operator(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
    public Operator(){}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
