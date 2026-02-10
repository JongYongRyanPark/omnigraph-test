  Paste this code:
  package com.example;

  import java.sql.*;

  public class LoginService {
      private Connection conn;

      public boolean authenticate(String username, String password) {
          // SQL Injection vulnerability
          String query = "SELECT * FROM users WHERE username='" + username + "' AND password='" + password + "'";

          try {
              Statement stmt = conn.createStatement();
              ResultSet rs = stmt.executeQuery(query);
              return rs.next();
          } catch (SQLException e) {
              e.printStackTrace();
              return false;
          }
      }

      public void displayWelcome(String userName) {
          // XSS vulnerability
          String html = "<h1>Welcome " + userName + "!</h1>";
          System.out.println(html);
      }

      public void executeCommand(String input) {
          // Command Injection vulnerability
          try {
              Runtime.getRuntime().exec("ping " + input);
          } catch (Exception e) {
              e.printStackTrace();
          }
      }
  }
