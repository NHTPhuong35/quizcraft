package quizcraft.UI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.JTree;
import quizcraft.BLL.Question;
import quizcraft.BLL.QuestionBLL;
import quizcraft.BLL.Topic;
import quizcraft.BLL.TopicBLL;


public class TopicGUI extends JPanel {

    private int width, height;
    private JTree tree;
    private TopicBLL tBLL;
    private JPopupMenu popupMenu;
    private DefaultMutableTreeNode selectedNode;
    private JPanel rightPanel; // Bảng bên phải
    private DefaultMutableTreeNode invisibleRoot;
    private InputTypeText inputSearch;
    private CircleButton btn_Search;
    private JButton btn_Import;
    private JScrollPane treeScrollPane;

    private QuestionBLL qBLL;

    public TopicGUI(int w, int h) {
        this.width = w;
        this.height = h;
        init();
    }

    private void init() {
        setPreferredSize(new Dimension(width, height));
        setBackground(values.color_light_snow);
        setOpaque(true);
        
        
        //JPanel north
        JPanel wrapper = new JPanel(new BorderLayout(0, 0));
        JPanel center = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        JPanel east = new JPanel(new GridBagLayout());
        //Input + btn search
        inputSearch = new InputTypeText("Tên câu hỏi, Mã câu hỏi, Chủ đề", width / 3 + 30, 35, values.color_snow, values.color_thistle, Color.BLACK);
        btn_Search = new CircleButton(37, "/images/search.png","", values.color_chinese_violet);
        center.add(inputSearch);
        center.add(new JLabel("  "));
        center.add(btn_Search);
        center.setBackground(values.color_light_snow);
        center.setOpaque(true);

        //btn import
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; // Cột 0
        gbc.gridy = 0; // Hàng 0
        gbc.weightx = 1.0; // Trọng số ngang
        gbc.weighty = 1.0; // Trọng số dọc
        gbc.anchor = GridBagConstraints.CENTER; // Căn giữa
        gbc.fill = GridBagConstraints.NONE; // Không kéo giãn button

        
        btn_Import = new JButton("Import");
        btn_Import.setIcon(values.resizeImage(getClass().getResource("/images/import.png"), 20, 20));
        btn_Import.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        east.add(btn_Import, gbc);
        east.setBackground(values.color_light_snow);
        east.setOpaque(true);

        wrapper.setBackground(values.color_light_snow);
        wrapper.setOpaque(true);
        wrapper.add(BorderLayout.CENTER, center);
        wrapper.add(BorderLayout.EAST, east);

        // Khởi tạo JTree
        tree = new JTree();
        tree.setRootVisible(false);
        tBLL = new TopicBLL();
        qBLL = new QuestionBLL();
        createTreeTopic(0, null);
        tree.setCellRenderer(new CustomTreeCellRenderer());
        tree.putClientProperty("JTree.lineStyle", "None");
        tree.setToggleClickCount(1);

        initPopupMenu();

        tree.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent evt) {
                if (SwingUtilities.isLeftMouseButton(evt)) {
                    handleLeftClick(evt);
                } else if (evt.isPopupTrigger()) {
                    handleRightClick(evt);
                }
            }

            @Override
            public void mouseReleased(MouseEvent evt) {
                if (evt.isPopupTrigger()) {
                    handleRightClick(evt);
                }
            }

            private void handleLeftClick(MouseEvent evt) {
                int row = tree.getRowForLocation(evt.getX(), evt.getY());
                if (row != -1) {
                    tree.setSelectionRow(row);
                    DefaultMutableTreeNode selectedNode = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
                    if (selectedNode != null) {
                        Object userObject = selectedNode.getUserObject();
                        if (userObject instanceof TreeNodeData) {
                            TreeNodeData nodeData = (TreeNodeData) userObject;
                            if (!nodeData.isFolder) {
                                updateRightPanel(nodeData); // Cập nhật nội dung bên phải
                            }
                        }
                    }
                }
            }

            private void handleRightClick(MouseEvent evt) {
                int row = tree.getRowForLocation(evt.getX(), evt.getY());
                if (row != -1) {
                    tree.setSelectionRow(row);
                    selectedNode = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
                    TreeNodeData data = (TreeNodeData) selectedNode.getUserObject();
                    if (data.isFolder) { // Nếu là thư mục, hiển thị menu chuột phải
                        showPopup(evt);
                    }
                } else {
                    showPopup(evt);
                }
            }
        });

        // Bọc JTree trong JScrollPane
        treeScrollPane = new JScrollPane(tree);
        treeScrollPane.setBorder(null);
        treeScrollPane.setPreferredSize(new Dimension(width / 3, height));

        // Tạo JPanel bên phải (hiển thị nội dung)
        rightPanel = new JPanel();
        rightPanel.setLayout(new BorderLayout());
        JLabel defaultLabel = new JLabel("Chọn một tập tin để xem nội dung", SwingConstants.CENTER);
        rightPanel.add(defaultLabel, BorderLayout.CENTER);

        // Bọc JPanel trong JScrollPane
        JScrollPane rightScrollPane = new JScrollPane(rightPanel);
        rightScrollPane.setBorder(null);

        // Tạo JSplitPane để chia layout
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, treeScrollPane, rightScrollPane);
        splitPane.setBackground(values.color_light_snow);
        splitPane.setPreferredSize(new Dimension(width, height));
        splitPane.setDividerLocation(250); // Đặt vị trí chia (JTree chiếm 250px)
        splitPane.setResizeWeight(0.3); // JTree chiếm 30% giao diện
        
        setLayout(new BorderLayout(10,10));
        add(BorderLayout.NORTH,wrapper);
        add(BorderLayout.CENTER,splitPane);
    }

    //Gắn hiển thị chi tiết câu hỏi ở hàm này
    private void updateRightPanel(TreeNodeData nodeData) {
        int w = rightPanel.getWidth();
        int h = rightPanel.getHeight();
        //Mã câu hỏi: nodeData.name
        rightPanel.removeAll(); // Xóa nội dung cũ
//        JLabel fileLabel = new JLabel("Mã câu hỏi: " + nodeData.toString(), SwingConstants.CENTER);

        QuestionPanel questionDetails = new QuestionPanel();
        questionDetails.setQuestionID(nodeData.id);
        
        Question q = qBLL.searchQuestionByQuestionID(nodeData.id);
        if(q != null){
            questionDetails.setDataQuestion(q);
        }
            
        rightPanel.add(questionDetails, BorderLayout.CENTER);
        rightPanel.revalidate();
        rightPanel.repaint();
    }

    private void createTreeQuestion(int topicID, DefaultMutableTreeNode parent) {
        QuestionBLL qBLL = new QuestionBLL();
        ArrayList<Question> list = qBLL.searchByTopicID(topicID);
        if (list.isEmpty()) {
            return;
        }
        for (Question q : list) {
            DefaultMutableTreeNode questionNode = new DefaultMutableTreeNode(new TreeNodeData(q.getqID(), q.getqTopicID(), false));
            parent.add(questionNode);
        }
    }
    
    private void createTreeTopic(int topicID, DefaultMutableTreeNode parent) {
        ArrayList<Topic> listTopic_ParentNull = tBLL.getTopicsByParent(topicID);
        if (listTopic_ParentNull.isEmpty()) {
            createTreeQuestion(topicID, parent);
            
//            if (topicID != 0) { // Kiểm tra topicID hợp lệ trước khi truy vấn câu hỏi
//                ArrayList<Question> questionsList = qBLL.searchQuestionsByTopicID(topicID);
//                if (questionsList != null && !questionsList.isEmpty()) {
//                    selectedNode = parent;  // Cập nhật node đang chọn
//                    for(Question q: questionsList){
//                        createNode(q.getqID(),"id: "+q.getqID(), "File");
//                    }
//                }
//            }
//            return;
        }

        if (parent == null) {
            invisibleRoot = new DefaultMutableTreeNode();
            DefaultTreeModel model = new DefaultTreeModel(invisibleRoot);
            for (Topic t : listTopic_ParentNull) {
                DefaultMutableTreeNode folderNode = new DefaultMutableTreeNode(new TreeNodeData(t.getTpTitle(), t.getTpID(), t.getTpParent(), true));
                createTreeTopic(t.getTpID(), folderNode);
                invisibleRoot.add(folderNode);
            }
            tree.setModel(model);
        } else {
            for (Topic t : listTopic_ParentNull) {
                DefaultMutableTreeNode folderNode = new DefaultMutableTreeNode(new TreeNodeData(t.getTpTitle(), t.getTpID(), t.getTpParent(), true));
                createTreeTopic(t.getTpID(), folderNode);
                parent.add(folderNode);
            }
        }
    }

    private void initPopupMenu() {
        popupMenu = new JPopupMenu();

        JMenuItem createFolderItem = new JMenuItem("Tạo chủ đề mới");
        createFolderItem.addActionListener(e -> createTopic());

        JMenuItem createFileItem = new JMenuItem("Tạo câu hỏi mới");
        createFileItem.addActionListener(e -> new QuestionGUI(this));

        popupMenu.add(createFolderItem);
        popupMenu.add(createFileItem);
    }

    private void showPopup(MouseEvent evt) {
        int row = tree.getRowForLocation(evt.getX(), evt.getY());
        if (row != -1) {
            tree.setSelectionRow(row);
            selectedNode = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();

            if (selectedNode != null) {
                boolean hasFolderChild = false;
                boolean hasFileChild = false;

                for (int i = 0; i < selectedNode.getChildCount(); i++) {
                    DefaultMutableTreeNode child = (DefaultMutableTreeNode) selectedNode.getChildAt(i);
                    TreeNodeData data = (TreeNodeData) child.getUserObject();
                    if (data.isFolder) {
                        hasFolderChild = true;
                    } else {
                        hasFileChild = true;
                    }
                }
                selectedNode = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
                popupMenu.getComponent(0).setEnabled(!hasFileChild); // Không cho tạo thư mục nếu có tập tin
                popupMenu.getComponent(1).setEnabled(!hasFolderChild); // Không cho tạo tập tin nếu có thư mục

            }

        } else {
            selectedNode = null;
            popupMenu.getComponent(0).setEnabled(true); // Không cho tạo thư mục nếu có tập tin
            popupMenu.getComponent(1).setEnabled(false); // Không cho tạo tập tin nếu có thư mục
        }
        popupMenu.show(tree, evt.getX(), evt.getY());
    }

//    private void createNode(int id, String nodeName, String type) {
//        if (selectedNode == null) {
//            return;
//        }
//
//        boolean isFolder = type.equals("Thư mục");
//        
//        if (isFolder) {
//            DefaultMutableTreeNode newNode = new DefaultMutableTreeNode(new TreeNodeData(nodeName,id, , true));
//            selectedNode.add(newNode);
//        } else {
//            DefaultMutableTreeNode newNode = new DefaultMutableTreeNode(new TreeNodeData(id, nodeName, false));
//            selectedNode.add(newNode);
//        }
//
//        // Cập nhật lại cây
//        ((DefaultTreeModel) tree.getModel()).reload(selectedNode);
//    }

//    private void showInputDialog() {
//        JDialog dialog = new JDialog((Frame) null, "Nhập tên thư mục", true);
//=======
    private void createTopic() {
        JDialog dialog = new JDialog((Frame) null, "Nhập tên chủ đề mới", true);
        dialog.setLayout(new BorderLayout());

        JTextField textField = new JTextField();
        textField.setPreferredSize(new Dimension(300, 30));
        JButton confirmButton = new JButton("OK");
        JButton cancelButton = new JButton("Hủy");

        JPanel inputPanel = new JPanel();
//        inputPanel.add(new JLabel("Tên thư mục" + ":"));
        inputPanel.add(new JLabel("Tên "));

        inputPanel.add(textField);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(confirmButton);
        buttonPanel.add(cancelButton);

//        confirmButton.addActionListener(e -> {
//            if (textField.getText().trim().equals("")) {
//                JOptionPane.showMessageDialog(null,"Tên topic không được để trống", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
//            }
//            TreeNodeData parentData = (TreeNodeData) selectedNode.getUserObject();         
//            Topic t = new Topic(0, textField.getText(), parentData.id, 1);
//            
//            //Gọi hàm thêm topic
////            int tpID = tBLL.addTopic(t);
//            
//            dialog.dispose();
//            
//            createNode(1, textField.getText(),"Thư mục");

        confirmButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dialog.dispose();
                

                TreeNodeData data = (selectedNode != null) ? (TreeNodeData) selectedNode.getUserObject() : null;
                TopicBLL tBLL = new TopicBLL();
                int tpID = tBLL.createTpID();
                Topic t = new Topic(tpID, textField.getText(), (data != null) ? data.id : 0);

                tBLL.add(t);
                DefaultMutableTreeNode newNode = new DefaultMutableTreeNode(new TreeNodeData(t.getTpTitle(), t.getTpID(), t.getTpParent(), true));

                DefaultTreeModel model = (DefaultTreeModel) tree.getModel();

                if (data == null) {
                    invisibleRoot.add(newNode);
                    model.reload(); // Reload toàn bộ cây nếu thêm vào root
                } else {
                    selectedNode.add(newNode);
                    model.reload(selectedNode); // Reload node cha để cập nhật giao diện
                }
                treeScrollPane.validate();
                treeScrollPane.repaint();
            }
        });

        cancelButton.addActionListener(e -> {
            dialog.dispose();
        });

        dialog.add(inputPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.pack();
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }

//    private void createQuestion() {
//        int questiionID = 0;
//        CustomerAlert c = new CustomerAlert("Gắn hàm tạo câu hỏi ở đây!", 4);
//        selectedNode = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
//        TreeNodeData data = (TreeNodeData) selectedNode.getUserObject();
//        //từ data lấy ra tpID để tạo Question
//        System.out.println("tpID: " + data.tpID + " ,tpParent: " + data.tpParent);
//        //gắn đoạn mã hiện JPanel để tạo câu hỏi
//        
//
//        //Nếu mà người dùng đồng ý tạo thì gắn đoạn mã dưới đây để hiện câu hỏi đã tạo lên giao diện nữa nha, nếu không gắn là nó lưu xuống database mà không cập nhật giao diện á
//        
//    }

    public void createQuestion(ArrayList<Question> questions) {      
        if (!questions.isEmpty()) {
            // Sau khi có danh sách câu hỏi, tạo node
            for (Question q : questions) {               
                TreeNodeData parentData = (TreeNodeData) selectedNode.getUserObject();               
                
                q.setqTopicID(parentData.id);
                int qID = qBLL.addQuestion(q); //thêm câu hỏi
                
                if(qID != -1){
//                    createNode(qID,"id: "+ qID, "File");
                    DefaultMutableTreeNode newNode = new DefaultMutableTreeNode(new TreeNodeData(qID, parentData.id, false));
                    selectedNode.add(newNode);
                    ((DefaultTreeModel) tree.getModel()).reload(selectedNode);
                }               
            }
        }
    }

    //design cách hiển thị từng node
    class CustomTreeCellRenderer extends DefaultTreeCellRenderer {

        private final Icon folderIcon;
        private final Icon fileIcon;

        public CustomTreeCellRenderer() {
            folderIcon = values.resizeImage(getClass().getResource("/images/folder.png"), 25, 25);
            fileIcon = values.resizeImage(getClass().getResource("/images/file.png"), 25, 25);
        }

        @Override
        public Component getTreeCellRendererComponent(JTree tree, Object value, boolean selected, boolean expanded,
                boolean leaf, int row, boolean hasFocus) {
            Component component = super.getTreeCellRendererComponent(tree, value, selected, expanded, leaf, row, hasFocus);
            setOpaque(false);
            setBackgroundNonSelectionColor(null);
            setBackgroundSelectionColor(null);
            setForeground(values.color_chinese_violet);

            DefaultMutableTreeNode node = (DefaultMutableTreeNode) value;
            Object userObject = node.getUserObject();

            if (userObject instanceof TreeNodeData) {
                TreeNodeData nodeData = (TreeNodeData) userObject;
                setText(nodeData.name);
                setIcon(nodeData.isFolder ? folderIcon : fileIcon);
            }
            return component;
        }
    }

    // Lớp lưu trữ dữ liệu node
    class TreeNodeData {        
        public String name;
        public boolean isFolder;
        public int id;
        public int idParent;

        public TreeNodeData(String name, int tpID, int tpParent, boolean isFolder) {
            this.name = name;
            this.id = tpID;
            this.idParent = tpParent;
            this.isFolder = isFolder;
        }

        public TreeNodeData(int questionID, int tpID, boolean isFolder) {
            this.name = questionID + "";
            this.id = questionID;
            this.idParent = tpID;
            this.isFolder = isFolder;
        }

        @Override
        public String toString() {
            return name; // Để hiển thị trong JTree
        }
    }


}
