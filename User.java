
package hospital_project;

public abstract class User {
    protected String id;
    protected String name;
    protected String username;
    protected String password;
    protected String role;

    public User(String id, String name, String username, String password) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.password = password;
    }

    public User() {
    }
    
    public String getId() { 
        return id; }
    public String getName() { 
        return name; }
    public String getUsername() { 
        return username; }
    public String getPassword() {
        return password; }

    public void setId(String id) { 
        this.id = id; }
    public void setName(String name) { 
        this.name = name; }
    public void setUsername(String username) {
        this.username = username; }
    public void setPassword(String password) { 
        this.password = password; }
        
    public void setRole(int i){
        if(i == 1){
            role = "admin";
        }
        else if(i==2){
            role = "doctor";
        }
        else if(i==3){
            role = "patient";
        }

    }
    public String getRole() {
        return role;
    }
}
