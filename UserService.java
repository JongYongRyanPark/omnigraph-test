  package com.example;

  import java.sql.*;

  public class UserService {
      private Connection conn;

      public User findUser(String username, String password) {
          // SQL Injection vulnerability - OmniGraph should detect this!
          String query = "SELECT * FROM users WHERE username='" + username + "' AND password='" + password + "'";

          try {
              Statement stmt = conn.createStatement();
              ResultSet rs = stmt.executeQuery(query);

              if (rs.next()) {
                  return new User(rs.getString("username"));
              }
          } catch (SQLException e) {
              e.printStackTrace();
          }

          return null;
      }

      public void displayProfile(String userInput) {
          // XSS vulnerability - OmniGraph should also detect this!
          String html = "<div class='user-profile'>" + userInput + "</div>";
          System.out.println(html);
      }
  }
