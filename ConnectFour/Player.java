package ConnectFour;

public class Player {
    DiscColor color;

    Player(DiscColor color){
        this.color = color;
    }

    public DiscColor getColor() {
        return color;
    }

    public void setColor(DiscColor color) {
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    String name;
}
