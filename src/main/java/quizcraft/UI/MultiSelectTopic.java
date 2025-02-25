/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import quizcraft.BLL.Topic;
import quizcraft.BLL.TopicBLL;


public class MultiSelectTopic extends JFrame {

    private JTextField textField;
    private JPopupMenu popupMenu;
    private JPanel panelList;
    private Map<Integer, JCheckBox> checkBoxMap;
    private Map<Integer, List<Topic>> topicHierarchy;

    public MultiSelectTopic() {
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        textField = new JTextField(30);
        textField.setEditable(false);
        textField.setBackground(Color.WHITE);
        textField.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        textField.setPreferredSize(new Dimension(200, 30));
        textField.setMinimumSize(new Dimension(200, 30));
        textField.setMaximumSize(new Dimension(200, 30));

        popupMenu = new JPopupMenu();
        panelList = new JPanel();
        panelList.setLayout(new BoxLayout(panelList, BoxLayout.Y_AXIS));

        checkBoxMap = new HashMap<>();
        topicHierarchy = new TopicBLL().getTopicHierarchy();

        List<Topic> rootTopics = topicHierarchy.getOrDefault(0, new ArrayList<>());
        rootTopics.sort(Comparator.comparing(Topic::getTpTitle));

        for (Topic topic : rootTopics) {
            addTopicToPanel(topic, 0);
        }

        popupMenu.add(new JScrollPane(panelList));

        textField.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                popupMenu.show(textField, 0, textField.getHeight());
            }
        });

        add(new JLabel("Chọn một hoặc nhiều mục:"));
        add(textField);
    }

    private void addTopicToPanel(Topic topic, int level) {
        JCheckBox checkBox = new JCheckBox(topic.getTpTitle());
        checkBox.setBorder(new EmptyBorder(0, level * 20, 0, 0)); // Lùi vào theo cấp
        checkBoxMap.put(topic.getTpID(), checkBox);
        panelList.add(checkBox);

        checkBox.addActionListener((ActionEvent e) -> {
            boolean isSelected = checkBox.isSelected();
            selectChildren(topic.getTpID(), isSelected);
            updateSelectedText();
        });

        List<Topic> children = topicHierarchy.getOrDefault(topic.getTpID(), new ArrayList<>());
        children.sort(Comparator.comparing(Topic::getTpTitle));
        for (Topic child : children) {
            addTopicToPanel(child, level + 1);
        }
    }

    private void selectChildren(int parentId, boolean isSelected) {
        List<Topic> children = topicHierarchy.getOrDefault(parentId, new ArrayList<>());
        for (Topic child : children) {
            JCheckBox childCheckBox = checkBoxMap.get(child.getTpID());
            if (childCheckBox != null) {
                childCheckBox.setSelected(isSelected);
                selectChildren(child.getTpID(), isSelected);
            }
        }
    }

    public String getSelectedTpIDs() {
        StringBuilder selectedTpIDs = new StringBuilder();
        for (Map.Entry<Integer, JCheckBox> entry : checkBoxMap.entrySet()) {
            if (entry.getValue().isSelected()) {
                if (selectedTpIDs.length() > 0) {
                    selectedTpIDs.append(","); 
                }
                selectedTpIDs.append(entry.getKey()); 
            }
        }
        return selectedTpIDs.toString(); 
    }

    private void updateSelectedText() {
        List<String> selectedItems = new ArrayList<>();
        for (Map.Entry<Integer, JCheckBox> entry : checkBoxMap.entrySet()) {
            if (entry.getValue().isSelected()) {
                selectedItems.add(entry.getValue().getText().strip());
            }
        }
        textField.setText(String.join(", ", selectedItems));
    }

    public JTextField getTextField() {
        return textField;
    }

    public static void main(String[] args) {
        new MultiSelectTopic();
    }
}
