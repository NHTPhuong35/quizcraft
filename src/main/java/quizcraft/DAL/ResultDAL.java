/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

public class ResultDAL extends ConnectDatabase{
    
     public ResultDAL() {
        try{
            connect();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    public void createResult(Result result) {
        try{
            connect();
            String sql = "INSERT INTO result(rs_num, userID, exCode, rs_anwsers, rs_mark, rs_date) VALUES ('"
             + result.getRs_num() + "', '"  
             + result.getUserID() + "', '"  
             + result.getExCode() + "', '"    
             + result.getRs_anwsers() + "')"
             + result.getRs_mark() + "')"
             + result.getRs_date() + "')";
            executeUpdate(sql);
            disconnect();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
     public static void main(String []args) {
       
    }
}
