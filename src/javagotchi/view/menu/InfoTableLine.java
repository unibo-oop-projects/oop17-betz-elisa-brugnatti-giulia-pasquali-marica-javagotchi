package javagotchi.view.menu;

public class InfoTableLine {
    private String name;
    private String avatar;
    private String gender;
    private Integer age;

    public InfoTableLine(String name, String avatar, String gender, Integer age) {
        super();
        this.name = name;
        this.avatar = avatar;
        this.gender = gender;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getAvatar() {
        return avatar;
    }

    public String getGender() {
        return gender;
    }

    public Integer getAge() {
        return age;
    }
}
