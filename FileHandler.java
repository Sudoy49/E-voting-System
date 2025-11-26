package eVotingSystem.com;

import java.io.*;
import java.util.*;
public class FileHandler {
public static void saveVoters(Map<String, Voter> voters) {
 try (BufferedWriter writer = new BufferedWriter(new FileWriter("voters.txt"))) {
for (Voter v : voters.values()) {
writer.write(v.getId() + "," + v.getName() + "," + v.getPassword() + "," + v.hasVoted());
writer.newLine();
}
 System.out.println(" Voters saved successfully.");
} 
catch (IOException e) {
 System.out.println(" Error saving voters: " + e.getMessage());
 }
}
public static Map<String, Voter> loadVoters() {
 Map<String, Voter> voters = new HashMap<>();
 try (BufferedReader reader = new BufferedReader(new FileReader("voters.txt"))) {
  String line;
 while ((line = reader.readLine()) != null) {
String[] data = line.split(",");
 if (data.length >= 4) {
 Voter v = new Voter(data[0], data[1], data[2]);
 v.setHasVoted(Boolean.parseBoolean(data[3]));
 voters.put(v.getId(), v);
 }
}
 System.out.println(" Voters loaded successfully.");
 } 
 catch (FileNotFoundException e) {
System.out.println("ℹ No existing voter data found. Starting fresh.");
 } 
 catch (IOException e) {
 System.out.println(" Error loading voters: " + e.getMessage());
  }
 return voters;
}
public static void saveCandidates(Map<String, Candidate> candidates) {
 try (BufferedWriter writer = new BufferedWriter(new FileWriter("candidates.txt"))) {
 for (Candidate c : candidates.values()) {
 writer.write(c.getId() + "," + c.getName() + "," + c.getVotes());
  writer.newLine();
 }
System.out.println(" Candidates saved successfully.");
 }
  catch (IOException e) {
 System.out.println(" Error saving candidates: " + e.getMessage());
  }
    }
public static Map<String, Candidate> loadCandidates() {
 Map<String, Candidate> candidates = new HashMap<>();
try (BufferedReader reader = new BufferedReader(new FileReader("candidates.txt"))) {
 String line;
 while ((line = reader.readLine()) != null) {
 String[] data = line.split(",");
 if (data.length >= 3) {
 Candidate c = new Candidate(data[0], data[1]);
int votes = Integer.parseInt(data[2]);
for (int i = 0; i < votes; i++) {
 c.addVote(); 
  }
 candidates.put(c.getId(), c);
 }
 }
 System.out.println(" Candidates loaded successfully.");
 } 
 catch (FileNotFoundException e) {
 System.out.println("ℹ No existing candidate data found. Starting fresh.");
 }
  catch (IOException e) {
  System.out.println(" Error loading candidates: " + e.getMessage());
 }
 return candidates;
}
}
