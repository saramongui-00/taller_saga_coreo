package uptc.edu.swii.login.model;


import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;

@Document(collection = "login")
public class Login {
    @Id
    private String id;
    private String customerid;
    private String password;

    public Login(){}

    public Login(String id, String customerid, String password) {
        this.id = id;
        this.customerid = customerid;
        this.password = password;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCustomerid() { return customerid; }
    public void setCustomerid(String customerid) { this.customerid = customerid; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}