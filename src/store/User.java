package store;

public class User {
    private Integer id;
    private String name;
    private String username;
    private String type;

    public User(Integer id, String name, String username, String type) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.type = type;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getType() {
        return type;
    }

}
