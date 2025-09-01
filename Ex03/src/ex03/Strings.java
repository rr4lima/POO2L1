package ex03;

public class Strings {

    String string1;
    String string2;

    public Strings(String string1, String string2) {
        this.string1 = string1;
        this.string2 = string2;
    }

    public String montar() {
        return string1 + string2;
    }
}
