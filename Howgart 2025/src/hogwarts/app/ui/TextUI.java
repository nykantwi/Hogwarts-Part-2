package hogwarts.app.ui;
import java.util.Scanner;
public class TextUI {

        public Integer intChoice() {
            Scanner scan = new Scanner(System.in);
            int choice = Integer.parseInt(scan.nextLine());
            return choice;
        }
        public String stringChoice() {
            Scanner scan = new Scanner(System.in);
            String choice = scan.nextLine();
            return choice;
        }

}
