/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import java.util.Date;

public class Result {
    private int rs_num, userID, rs_mark;
    private String exCode, rs_anwsers;
    private Date rs_date;

    public Result(int rs_num, int userID, String exCode, String rs_anwsers, int rs_mark, Date rs_date) {
        this.rs_num = rs_num;
        this.userID = userID;
        this.exCode = exCode;
        this.rs_anwsers = rs_anwsers;
        this.rs_mark = rs_mark;
        this.rs_date = rs_date;
    }
    
    public Result(int userID, String exCode, String rs_anwsers, int rs_mark, Date rs_date) {
        this.userID = userID;
        this.exCode = exCode;
        this.rs_anwsers = rs_anwsers;
        this.rs_mark = rs_mark;
        this.rs_date = rs_date;
    }
    
    public String getTestCode(){
        return exCode.substring(0, exCode.length()-1);
    }
    
    public String getExOrder(){
        return exCode.substring(exCode.length()-1);
    }


    public int getRs_num() {
        return rs_num;
    }

    public int getUserID() {
        return userID;
    }

    public int getRs_mark() {
        return rs_mark;
    }

    public String getExCode() {
        return exCode;
    }

    public String getRs_anwsers() {
        return rs_anwsers;
    }

    public Date getRs_date() {
        return rs_date;
    }

    public void setRs_num(int rs_num) {
        this.rs_num = rs_num;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public void setRs_mark(int rs_mark) {
        this.rs_mark = rs_mark;
    }

    public void setExCode(String exCode) {
        this.exCode = exCode;
    }

    public void setRs_anwsers(String rs_anwsers) {
        this.rs_anwsers = rs_anwsers;
    }

    public void setRs_date(Date rs_date) {
        this.rs_date = rs_date;
    }
    
    
}
