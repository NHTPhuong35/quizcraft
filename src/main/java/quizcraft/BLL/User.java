/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

/**
 *
 * @author hp
 */
public class User {
    int userID;
    String userName, userFullName, userEmail, userPassword;
    int isAdmin;
    
    public User(int id, String n, String fn, String e, String p, int isAdmin){
        userID = id;
        userName = n;
        userFullName = fn;
        userEmail = e;
        userPassword = p;
        this.isAdmin = isAdmin;
    }
    
    public User(User u){
        userID = u.getId();
        userName = u.getName();
        userFullName = u.getFullName();
        userEmail = u.getEmail();
        userPassword = u.getPassword();
        this.isAdmin = u.getIsAdmin();
    }
    
    public int getId(){
        return userID;
    }
    
    public String getName(){
        return userName;
    }
    
    public String getFullName(){
        return userFullName;
    }
    
    public String getEmail(){
        return userEmail;
    }
    
    public String getPassword(){
        return userPassword;
    }
    
    public int getIsAdmin(){
        return isAdmin;
    }
    
    public void setEmail(String e){
        userEmail = e;
    }
    
    public void setFullName(String n){
        userFullName = n;
        String[] name = n.split(" ");
        userName = name[name.length - 1];
    }
    
    public void setPassword(String p){
        userPassword = p;
    }
}
