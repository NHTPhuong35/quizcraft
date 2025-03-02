/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import java.util.Date;

public class Log {

    private int logID;
    private String logContent;
    private int logUserID;
    private String logExCode;
    private Date logDate;

    public Log(int logID, String logContent, int logUserID, String logExCode, Date logDate) {
        this.logID = logID;
        this.logContent = logContent;
        this.logUserID = logUserID;
        this.logExCode = logExCode;
        this.logDate = logDate;
    }

    public int getLogID() {
        return logID;
    }

    public String getLogContent() {
        return logContent;
    }

    public int getLogUserID() {
        return logUserID;
    }

    public String getLogExCode() {
        return logExCode;
    }

    public Date getLogDate() {
        return logDate;
    }

    public void setLogID(int logID) {
        this.logID = logID;
    }

    public void setLogContent(String logContent) {
        this.logContent = logContent;
    }

    public void setLogUserID(int logUserID) {
        this.logUserID = logUserID;
    }

    public void setLogExCode(String logExCode) {
        this.logExCode = logExCode;
    }

    public void setLogDate(Date logDate) {
        this.logDate = logDate;
    }
}
