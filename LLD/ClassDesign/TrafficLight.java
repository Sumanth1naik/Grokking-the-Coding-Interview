class TrafficLight {
    public enum Color {
RED(30),
YELLOW(5),
GREEN(25);

private final int duration;
private Color next;

static {
    RED.next = GREEN;
    GREEN.next = YELLOW;
    YELLOW.next = RED;
}

Color(int duration){
    this.duration = duration;
}
public Color next(){
    return next;
    }

public int getDuration(){
    return duration;
}
    
}
    private Color current;

    public TrafficLight(String startColor) {
        Color parsed = Color.RED;
        for (Color color : Color.values()) {
            if (color.name().equalsIgnoreCase(startColor)) {
                parsed = color;
                break;
            }
        }
        this.current = parsed;
    }

    public String getColor() {
        return current.name();
    }

    public int getDuration() {
        return current.getDuration();
    }

    public String next() {
        current = current.next();
        return current.name();
    }

    public String describe() {
        return current.name() + " (" + current.getDuration() + "s)";
    }

    public static void main(String[] args) {
        TrafficLight obj = new TrafficLight("RED");
System.out.println(obj.getColor());
System.out.println(obj.getDuration());
System.out.println(obj.next());
System.out.println(obj.getColor());
System.out.println(obj.getDuration());
    }
}