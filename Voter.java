package eVotingSystem.com;
public class Voter extends User {
 private String password;
 private boolean hasVoted;
public Voter(String id, String name, String password) {
super(id, name);
this.password = password;
this.hasVoted = false;
 }
public String getPassword() {
return password;
 }
 public boolean hasVoted() {
 return hasVoted;
}
 public void setHasVoted(boolean hasVoted) {
 this.hasVoted = hasVoted;
}
}
