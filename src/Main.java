import java.awt.*;

public class Main {
        public static void main(String[] args) {
                //FIXED FROM HTML TO JAVA
                System.out.println("67");
                Turtle Taobin = new Turtle();

                String[] colors = {"purple", "blue", "green", "yellow", "orange", "red"};

                for (int i = 0; i < 4; i++) {
                        for (String color : colors) {

                                Taobin.penColor(color);
                                Taobin.down();
                                Taobin.forward(100);
                                Taobin.left(90);
                                Taobin.forward(10);
                                Taobin.left(90);
                                Taobin.forward(100);
                                Taobin.left(90);
                                Taobin.forward(10);
                                Taobin.left(90);
                                Taobin.up();

                                // move up fpr next color
                                Taobin.left(90);
                                Taobin.forward(10);
                                Taobin.right(90);
                        }

                        //turn 90 degree to start a new branch
                        Taobin.left(90);
                }
        }
}


