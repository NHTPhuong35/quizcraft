/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import java.util.ArrayList;
import quizcraft.DAL.UserDAL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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

    public User search(String email) {
        for (User u : listUser) {
            if (u.getEmail().equals(email)) {
                return u;
            }
        }
        return null;
    }

    public void add(User u) {
        UserDAL n = new UserDAL();
        n.add(u);
    }

    public void update(User u) {
        UserDAL n = new UserDAL();
        n.update(u);
    }

    public String hashSHA256(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] messageDigest = md.digest(input.getBytes());
            StringBuilder hexString = new StringBuilder();

            for (byte b : messageDigest) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0'); // Đảm bảo luôn có 2 ký tự
                }
                hexString.append(hex);
            }

            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Lỗi thuật toán SHA-256", e);
        }
    }

    public boolean checkEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        Pattern pattern = Pattern.compile(emailRegex);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    //5 đến 10 ký tự, chứa ít nhất 1 chữ số và 1 ký tự đặc biệt:
    public boolean checkPassword(String pass) { 
        String passRegex = "^(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{5,10}$";
        Pattern pattern = Pattern.compile(passRegex);
        Matcher matcher = pattern.matcher(pass);
        return matcher.matches();
    }
    
    public boolean checkFullName(String fullname){//Gồm họ và tên
        String fullnameRegex = "^[A-ZÀ-Ỹ][a-zà-ỹ]+(\\s[A-ZÀ-Ỹ][a-zà-ỹ]+)+$";
        Pattern pattern = Pattern.compile(fullnameRegex);
        Matcher matcher = pattern.matcher(fullname);
        return matcher.matches();
    }
}
