/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import quizcraft.DAL.StatisticDAL;
import java.util.*;

public class StatisticBLL {
    private final StatisticDAL statisticDAL;

    public StatisticBLL() {
        statisticDAL = new StatisticDAL();
    }

    public Map<String, Integer> getExamAttempts(String testCode) {
        return statisticDAL.getExamAttempts(testCode);
    }

    public Map<String, int[]> getPassFailCounts(String testCode) {
        return statisticDAL.getPassFailCounts(testCode);
    }

    public Map<String, Double> getRetakeRates(String testCode) {
        return statisticDAL.getRetakeRates(testCode);
    }
}




