package eVotingSystem.com;
public class Admin extends User {
private String password;
 public Admin(String id, String name, String password) {
super(id, name);
this.password = password;
 }
public String getPassword() {
 return password;
}
public void performAction() {
System.out.println("Admin is managing the election...");
}
public void addCandidate(Election election, Candidate candidate) {
election.addCandidate(candidate);
 System.out.println("Candidate added: " + candidate.getName());
 }
}
