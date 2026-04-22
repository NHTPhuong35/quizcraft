/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import quizcraft.DAL.LogDAL;

public class LogBLL {

    public void createLog(Log l) {
        LogDAL dal = new LogDAL();
        dal.createLog(l);
    }

    public int getID() {
        LogDAL dal = new LogDAL();
        return dal.getID();
    }
}
