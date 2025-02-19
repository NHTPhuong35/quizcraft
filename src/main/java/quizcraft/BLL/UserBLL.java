/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import java.util.ArrayList;
import quizcraft.DAL.User;
import quizcraft.DAL.UserDAL;

/**
 *
 * @author hp
 */
public class UserBLL {
    private ArrayList<User> listUser;
    public UserBLL() {
        listUser = new ArrayList<>();
        init();
    }
    private void init() {
        UserDAL n = new UserDAL();
        listUser = n.readUsers();
    }

    public ArrayList<User> getList() {
        UserDAL n = new UserDAL();
        listUser = n.readUsers();
        return listUser;
    }
    
    public User search(String email){
        for(User u : listUser){
            if (u.getEmail().equals(email)) return u;
        }
        return null;
    }
    
    public void add(User u){
        UserDAL n = new UserDAL();
        n.add(u);
    }
    
    public void update(User u){
        UserDAL n = new UserDAL();
        n.update(u);
    }
}
