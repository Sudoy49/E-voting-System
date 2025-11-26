package eVotingSystem.com;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class EVotingGUI {
    private Election election;
    private Admin admin;

    public EVotingGUI() {
        election = new Election();
        admin = new Admin("A001", "Admin", "admin123");
        createLoginFrame();
    }

    private void createLoginFrame() {
        JFrame frame = new JFrame("E-Voting System - Login");
        frame.setSize(400, 250);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblTitle = new JLabel("E-Voting System", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setBounds(80, 10, 250, 30);

        JLabel lblId = new JLabel("User ID:");
        lblId.setBounds(50, 60, 80, 25);
        JTextField txtId = new JTextField();
        txtId.setBounds(150, 60, 150, 25);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(50, 100, 80, 25);
        JPasswordField txtPass = new JPasswordField();
        txtPass.setBounds(150, 100, 150, 25);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(150, 140, 100, 30);

        JButton btnRegister = new JButton("Register");
        btnRegister.setBounds(150, 180, 100, 30);

        btnLogin.addActionListener(e -> {
            String id = txtId.getText();
            String pass = new String(txtPass.getPassword());

            if (id.equals(admin.getId()) && pass.equals(admin.getPassword())) {
                frame.dispose();
                showAdminPanel();
            } else {
                Voter voter = election.loginVoter(id, pass);
                if (voter != null) {
                    frame.dispose();
                    showVoterPanel(voter);
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid credentials!");
                }
            }
        });

        btnRegister.addActionListener(e -> {
            frame.dispose();
            showRegistrationForm();
        });

        frame.add(lblTitle);
        frame.add(lblId);
        frame.add(txtId);
        frame.add(lblPass);
        frame.add(txtPass);
        frame.add(btnLogin);
        frame.add(btnRegister);
        frame.setVisible(true);
    }

    private void showRegistrationForm() {
        JFrame frame = new JFrame("Voter Registration");
        frame.setSize(400, 300);
        frame.setLayout(null);

        JLabel lblId = new JLabel("Voter ID:");
        lblId.setBounds(50, 50, 100, 25);
        JTextField txtId = new JTextField();
        txtId.setBounds(150, 50, 150, 25);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(50, 90, 100, 25);
        JTextField txtName = new JTextField();
        txtName.setBounds(150, 90, 150, 25);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(50, 130, 100, 25);
        JTextField txtPass = new JTextField();
        txtPass.setBounds(150, 130, 150, 25);

        JButton btnRegister = new JButton("Register");
        btnRegister.setBounds(150, 180, 100, 30);

        btnRegister.addActionListener(e -> {
            String id = txtId.getText();
            String name = txtName.getText();
            String pass = txtPass.getText();

            election.registerVoter(new Voter(id, name, pass));
            JOptionPane.showMessageDialog(frame, "Voter Registered Successfully!");
            frame.dispose();
            createLoginFrame();
        });

        frame.add(lblId);
        frame.add(txtId);
        frame.add(lblName);
        frame.add(txtName);
        frame.add(lblPass);
        frame.add(txtPass);
        frame.add(btnRegister);
        frame.setVisible(true);
    }

    private void showAdminPanel() {
        JFrame frame = new JFrame("Admin Panel");
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        JButton btnAdd = new JButton("Add Candidate");
        JButton btnShow = new JButton("Show Results");

        btnAdd.addActionListener(e -> {
            String id = JOptionPane.showInputDialog("Enter Candidate ID:");
            String name = JOptionPane.showInputDialog("Enter Candidate Name:");
            if (id != null && name != null) {
                admin.addCandidate(election, new Candidate(id, name));
                JOptionPane.showMessageDialog(frame, "Candidate Added!");
            }
        });

        btnShow.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("Election Results:\n\n");
            for (Candidate c : election.getCandidates()) {
                sb.append(c.getName()).append(" -> ").append(c.getVotes()).append(" votes\n");
            }
            JOptionPane.showMessageDialog(frame, sb.toString());
        });

        frame.add(btnAdd);
        frame.add(btnShow);
        frame.setVisible(true);
    }

    private void showVoterPanel(Voter voter) {
        JFrame frame = new JFrame("Voter Panel - " + voter.getName());
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(0, 1));

        JLabel lbl = new JLabel("Select a candidate to vote:", SwingConstants.CENTER);
        frame.add(lbl);

        for (Candidate c : election.getCandidates()) {
            JButton btn = new JButton(c.getId() + " - " + c.getName());
            btn.addActionListener(e -> {
                election.castVote(voter, c.getId());
                JOptionPane.showMessageDialog(frame, "Vote cast for " + c.getName() + "!");
                frame.dispose();
            });
            frame.add(btn);
        }

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(EVotingGUI::new);
    }
}
