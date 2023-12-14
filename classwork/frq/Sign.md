public class Sign {
    String message;
    int width;

    public Sign(String message, int width) {
        this.message = message;
        this.width = width;
    }

    public int numberOfLines() {
        return Math.ceil(message.length() / (double) width);
    }

    public String getLines() {
        for (int i = 0; i < message.length(); i += width) {
            if (i != 0) {
                message = message.substring(0, i) + ";" + message.substring(i);
            }
        }
        return message;
    }
}