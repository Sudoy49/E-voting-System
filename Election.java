package eVotingSystem.com;
import java.util.*;
public class Election {
  private Map<String, Candidate> candidates = new HashMap<>();
 private Map<String, Voter> voters = new HashMap<>();
public Election() {
  candidates = FileHandler.loadCandidates();
  voters = FileHandler.loadVoters();
}
 public void addCandidate(Candidate candidate) {
candidates.put(candidate.getId(), candidate);
 FileHandler.saveCandidates(candidates);
 }
public void registerVoter(Voter voter) {
 voters.put(voter.getId(), voter);
 FileHandler.saveVoters(voters);
 System.out.println(" Registration successful!");
 }
public void displayCandidates() {
 System.out.println(" Candidates ");
 for (Candidate c : candidates.values()) {
 System.out.println(c.getId() + " - " + c.getName());
 }
 }
public Voter loginVoter(String id, String password) {
Voter v = voters.get(id);
 if (v != null && v.getPassword().equals(password)) {
 System.out.println(" Login successful. Welcome, " + v.getName() + "!");
 return v;       
 }
System.out.println(" Invalid voter credentials!");
 return null;
 }
public void castVote(Voter voter, String candidateId) {
 if (voter.hasVoted()) {
 System.out.println(" You have already voted!");
 return;
 }
Candidate c = candidates.get(candidateId);
 if (c != null) {
 c.addVote();
voter.setHasVoted(true);
 FileHandler.saveCandidates(candidates);
 FileHandler.saveVoters(voters);
  System.out.println(" Vote cast successfully for " + c.getName() + "!");
 } else {
  System.out.println(" Invalid candidate ID!");
 }
 }
 public void showResults() {
 System.out.println(" ELECTION RESULTS ");
  for (Candidate c : candidates.values()) {
 System.out.println(c.getId() + " - " + c.getName() + " | Votes: " + c.getVotes());
  }
 }
 public List<Candidate> getCandidates() {
    return new ArrayList<>(candidates.values());
}
}
