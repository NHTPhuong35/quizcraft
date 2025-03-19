/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import quizcraft.DAL.TopicDAL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



public class TopicBLL {
    private ArrayList<Topic> listTopic;
    private HashMap<Integer, ArrayList<Topic>> topicByParent;

    public TopicBLL() {
        listTopic = new ArrayList<>();
        topicByParent = new HashMap<>();
        init();
    }

    private void init() {
        TopicDAL n = new TopicDAL();
        listTopic = n.readListTopic();
        buildTopicByParent();
    }

    private void buildTopicByParent() {
        topicByParent.clear();
        for (Topic topic : listTopic) {
            Integer parentId = topic.getTpParent();
            topicByParent.computeIfAbsent(parentId==null?0:parentId, k -> new ArrayList<>()).add(topic);
        }
    }

    public ArrayList<Topic> getList() {
        TopicDAL n = new TopicDAL();
        listTopic = n.readListTopic();
        buildTopicByParent();
        return listTopic;
    }

    public HashMap<Integer, ArrayList<Topic>> getTopicByParent() {
        return topicByParent;
    }

    public ArrayList<Topic> getTopicsByParent(int parentId) {
        return topicByParent.getOrDefault(parentId, new ArrayList<>());
    }
    
    public int createTpID(){
        int max = 0;
        for(Topic t: listTopic){
            if (max < t.getTpID()) max = t.getTpID();
        }
        return max + 1;
    }
    
    public Map<Integer, List<Topic>> getTopicHierarchy() {
        TopicDAL dal = new TopicDAL();
        List<Topic> topics = dal.getTopics();
        Map<Integer, List<Topic>> hierarchy = new HashMap<>();

        for (Topic topic : topics) {
            hierarchy.computeIfAbsent(topic.getTpParent(), k -> new ArrayList<>()).add(topic);
        }

        return hierarchy;
    }

    private static void printHierarchy(Topic topic, Map<Integer, List<Topic>> topicHierarchy, int level) {
        List<Topic> children = topicHierarchy.getOrDefault(topic.getTpID(), new ArrayList<>());
        children.sort(Comparator.comparing(Topic::getTpTitle)); 

        for (Topic child : children) {
            printHierarchy(child, topicHierarchy, level + 1);
        }
    }
    
    public void add(Topic u){
        TopicDAL n = new TopicDAL();
        n.add(u);
    }
    
    public Topic searchByID(int tpID){
        for(Topic t : listTopic){
            if(t.getTpID() == tpID) return t;
        }
        return null;
    }
    
    public String getTopicPath(int tpID) {
        ArrayList<String> pathList = new ArrayList<>();
        TopicBLL tBLL = new TopicBLL();
        while (tpID > 0) {
            Topic topic = tBLL.searchByID(tpID);
            if (topic == null) {
                break;
            }
            pathList.add(topic.getTpTitle());
            tpID = topic.getTpParent();
        }

        Collections.reverse(pathList); // Đảo ngược danh sách để có thứ tự từ lớn đến nhỏ
        return String.join("/", pathList);
    }
    
    public Topic searchTopicsByTitle(String title){
        for(Topic t: listTopic){
            if(t.getTpTitle().equals(title)){
                return t;
            }
        }
        return null;       
    }
}
