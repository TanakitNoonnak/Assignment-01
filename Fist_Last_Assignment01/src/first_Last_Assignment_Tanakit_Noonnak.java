import javax.swing.JOptionPane;

public class first_Last_Assignment_Tanakit_Noonnak {

	public static void main(String[] args) {

	        String firstName = "Tanakit";
	        char middleInitial = ' ';
	        String lastName = "Noonnak";
	        int age = 19;
	        int favoriteInt = 67;
	        double favoriteDouble = 20;

	        System.out.printf(
	            "My name is %s%c.%s, my favorite integer is %d, and my favorite double is %.1f.%n",
	            firstName, middleInitial, lastName, favoriteInt, favoriteDouble
	        );

	        JOptionPane.showMessageDialog(null, "Good bye and see you later");
	    }
	}
