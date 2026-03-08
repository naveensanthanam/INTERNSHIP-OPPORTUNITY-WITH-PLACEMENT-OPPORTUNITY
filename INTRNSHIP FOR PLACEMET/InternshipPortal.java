import java.util.*;

public class InternshipPortal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Student Name:");
        String name = sc.nextLine();

        System.out.println("Enter Your Skill:");
        String skill = sc.nextLine();

        System.out.println("\nRecommended Internship:");

        if(skill.equalsIgnoreCase("Java")){
            System.out.println("Company: TCS");
            System.out.println("Role: Java Developer Intern");
        }
        else if(skill.equalsIgnoreCase("Python")){
            System.out.println("Company: Infosys");
            System.out.println("Role: Python Developer Intern");
        }
        else if(skill.equalsIgnoreCase("HTML")){
            System.out.println("Company: Zoho");
            System.out.println("Role: Web Developer Intern");
        }
        else{
            System.out.println("No internship available for this skill.");
        }

        sc.close();
    }
}