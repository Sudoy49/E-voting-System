package eVotingSystem.com;
import java.util.Scanner;
public class Main {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
Election election = new Election();
Admin admin = new Admin("A001", "Admin", "admin123");
admin.addCandidate(election, new Candidate("C001", "Donald Trump"));
admin.addCandidate(election, new Candidate("C002", "Putin"));
while (true) {
System.out.println("\n E-VOTING SYSTEM ");
System.out.println("1. Admin Login");
System.out.println("2. Voter Registration");
System.out.println("3. Voter Login");
System.out.println("4. Exit");
System.out.print("Enter choice: ");
 int choice = sc.nextInt();
 switch (choice) {
  case 1:
 System.out.print("Enter Admin ID: ");
String aId = sc.next();
System.out.print("Enter Password: ");
String aPass = sc.next();
if (aId.equals(admin.getId()) && aPass.equals(admin.getPassword())) {
 System.out.println("Admin logged in successfully!");
admin.performAction();
int adminChoice;
do {
 System.out.println("\n Admin Menu");
 System.out.println("1. Add Candidate");
System.out.println("2. Show Results");
 System.out.println("3. Logout");
System.out.print("Enter choice: ");
 adminChoice = sc.nextInt();
 switch (adminChoice) {
case 1:
 System.out.print("Enter Candidate ID: ");
String cid = sc.next();
System.out.print("Enter Candidate Name: ");
 String cname = sc.next();
 admin.addCandidate(election, new Candidate(cid, cname));
break;
 case 2:
election.showResults();
break;
 case 3:
 System.out.println("Admin logged out.");
break;
 default:
System.out.println("Invalid choice!");
 }
 } while (adminChoice != 3);
 } else {
 System.out.println("Invalid Admin credentials!");
 }
break;
case 2:
System.out.print("Enter Voter ID: ");
String vId = sc.next();
System.out.print("Enter Voter Name: ");
String vName = sc.next();
System.out.print("Enter Password: ");
String vPass = sc.next();
election.registerVoter(new Voter(vId, vName, vPass));
break;
case 3:
 System.out.print("Enter Voter ID: ");
String loginId = sc.next();
System.out.print("Enter Password: ");
String loginPass = sc.next();
Voter loggedInVoter = election.loginVoter(loginId, loginPass);
if (loggedInVoter != null) {
 int voterChoice;
do {
System.out.println("\n Voter Menu");
System.out.println("1. View Candidates");
System.out.println("2. Cast Vote");
System.out.println("3. Logout");
System.out.print("Enter choice: ");
voterChoice = sc.nextInt();
switch (voterChoice) {
case 1:
election.displayCandidates();
break;
 case 2:
election.displayCandidates();
System.out.print("Enter Candidate ID to vote: ");
String cID = sc.next();
 election.castVote(loggedInVoter, cID);
break;
 case 3:
System.out.println("Voter logged out.");
break;
 default:
 System.out.println("Invalid choice!");
 }
 } while (voterChoice != 3);
 }
 break;
 case 4:
 System.out.println("Exiting system. Thank you!");
System.exit(0);
default:
System.out.println("Invalid choice!");
}
}
}
}
