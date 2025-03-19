package quizcraft.UI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import static java.awt.Component.LEFT_ALIGNMENT;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.JTree;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.tree.TreePath;
import org.apache.poi.ss.usermodel.Cell;
import static org.apache.poi.ss.usermodel.CellType.BOOLEAN;
import static org.apache.poi.ss.usermodel.CellType.NUMERIC;
import static org.apache.poi.ss.usermodel.CellType.STRING;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import quizcraft.BLL.Answer;
import quizcraft.BLL.Question;
import quizcraft.BLL.QuestionBLL;
import quizcraft.BLL.Topic;
import quizcraft.BLL.TopicBLL;

public class TopicGUI extends JPanel implements MouseListener {

    private int width, height;
    private JTree tree;
    private TopicBLL tBLL;
    private JPopupMenu popupMenu, popupQuestionMenu;
    private DefaultMutableTreeNode selectedNode;
    private JPanel rightPanel; // Bảng bên phải
    private DefaultMutableTreeNode invisibleRoot;
    private InputTypeText inputSearch;
    private CircleButton btn_Search;
    private JScrollPane treeScrollPane;
    private JComboBox<String> searchBy;
    private JButton btn_ImportQuestion;

    private boolean canPaste = false; // Biến kiểm soát trạng thái Paste
    private Question copiedQuestion;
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
        inputSearch = new InputTypeText("Tìm theo loại đã chọn", width / 3 + 30, 35, values.color_snow, values.color_thistle, Color.BLACK);
        btn_Search = new CircleButton(37, "/images/search.png", "", values.color_chinese_violet);
        btn_Search.addMouseListener(this);
        String[] type = {"Tên câu hỏi", "Tên chủ đề", "Mã câu hỏi"};
        searchBy = new JComboBox<>(type);

        center.add(inputSearch);
        center.add(new JLabel("  "));
        center.add(searchBy);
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

        btn_ImportQuestion = new JButton("Import");
        btn_ImportQuestion.setIcon(values.resizeImage(getClass().getResource("/images/import.png"), 20, 20));
        btn_ImportQuestion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn_ImportQuestion.addMouseListener(this);
        east.add(btn_ImportQuestion, gbc);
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
        createTreeTopic(1, null);
        tree.setCellRenderer(new CustomTreeCellRenderer());
        tree.putClientProperty("JTree.lineStyle", "None");
        tree.setToggleClickCount(1);

        initPopupMenu();
        initPopupQuestionMenu();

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
                                updateRightPanel(nodeData.id); // Cập nhật nội dung bên phải
                            }
                        }
                    }
                }
            }

            private void handleRightClick(MouseEvent evt) {
                System.out.println("chuot phai");
                int row = tree.getRowForLocation(evt.getX(), evt.getY());
                if (row != -1) {
                    tree.setSelectionRow(row);
                    selectedNode = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
                    TreeNodeData data = (TreeNodeData) selectedNode.getUserObject();
                    if (data.isFolder) { // Nếu là thư mục, hiển thị menu chuột phải
                        showPopup(evt);
                    } else {
                        showPopup(evt);
                    }
                } else {
                    System.out.println("vaooooooo");
                    showPopup(evt);
                }
            }
        });

        // Bọc JTree trong JScrollPane
        treeScrollPane = new JScrollPane(tree);
        treeScrollPane.setBorder(new EmptyBorder(5, 0, 5, 0));
        treeScrollPane.setPreferredSize(new Dimension(width / 3, height));

        // Tạo JPanel bên phải (hiển thị nội dung)
        rightPanel = new JPanel();
        rightPanel.setLayout(new BorderLayout());
        JLabel defaultLabel = new JLabel("Chọn câu hỏi để xem chi tiết", SwingConstants.CENTER);
        rightPanel.add(defaultLabel, BorderLayout.CENTER);
        rightPanel.setBackground(values.color_light_snow);
        rightPanel.setOpaque(true);

        // Bọc JPanel trong JScrollPane
        JScrollPane rightScrollPane = new JScrollPane(rightPanel);
        rightScrollPane.setBorder(null);

        // Tạo JSplitPane để chia layout
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, treeScrollPane, rightScrollPane);
        splitPane.setBackground(values.color_light_snow);
        splitPane.setPreferredSize(new Dimension(width, height));
        splitPane.setDividerLocation(250); // Đặt vị trí chia (JTree chiếm 250px)
        splitPane.setResizeWeight(0.3); // JTree chiếm 30% giao diện

        setLayout(new BorderLayout(10, 10));
        add(BorderLayout.NORTH, wrapper);
        add(BorderLayout.CENTER, splitPane);
    }

    //Gắn hiển thị chi tiết câu hỏi ở hàm này
    private void updateRightPanel(int qID) {
        int w = rightPanel.getWidth();
        int h = rightPanel.getHeight();
        //Mã câu hỏi: nodeData.name
        rightPanel.removeAll(); // Xóa nội dung cũ

        Question q = qBLL.searchQuestionByQuestionID(qID);

        if (q != null) {
            QuestionPanel questionDetails = new QuestionPanel(q);
            questionDetails.setQuestionID(qID);
            questionDetails.setDetailQuestionUI();
            rightPanel.add(questionDetails, BorderLayout.CENTER);
        }

        rightPanel.revalidate();
        rightPanel.repaint();
    }

    private void createTreeQuestion(int topicID, DefaultMutableTreeNode parent) {
        QuestionBLL qBLL = new QuestionBLL();
        ArrayList<Question> list = qBLL.searchQuestionsByTopicID(topicID);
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

        JMenuItem pasteItem = new JMenuItem("Dán");
        pasteItem.addActionListener(e -> {
            if (canPaste && copiedQuestion != null) {
                TreeNodeData data = (TreeNodeData) selectedNode.getUserObject();

                Question q = new Question(copiedQuestion.getqContent(),
                        copiedQuestion.getqPictures(), data.id,
                        copiedQuestion.getqLevel(), 1,
                        copiedQuestion.getAwList());
                int qID = qBLL.addQuestion(q);

                DefaultMutableTreeNode newNode = new DefaultMutableTreeNode(
                        new TreeNodeData(qID, data.id, false));
                selectedNode.add(newNode);
                ((DefaultTreeModel) tree.getModel()).reload(selectedNode);

                copiedQuestion = null;
                canPaste = false;
            }
        });

        popupMenu.add(createFolderItem);
        popupMenu.add(createFileItem);
        popupMenu.add(pasteItem);
    }

    private void initPopupQuestionMenu() {
        popupQuestionMenu = new JPopupMenu();

        JMenuItem editQuestion = new JMenuItem("Sửa câu hỏi");
        editQuestion.addActionListener(e -> {
            TreeNodeData data = (TreeNodeData) selectedNode.getUserObject();
            Question q = qBLL.searchQuestionByQuestionID(data.id);
            new QuestionGUI(q);
        });

        JMenuItem copyQuestion = new JMenuItem("Sao chép câu hỏi");
        copyQuestion.addActionListener(e -> {
            canPaste = true; // Cho phép dán sau khi chọn Sao chép

            TreeNodeData data = (TreeNodeData) selectedNode.getUserObject();
            copiedQuestion = qBLL.searchQuestionByQuestionID(data.id);
        });

        JMenuItem delQuestion = new JMenuItem("Xoá câu hỏi");
        delQuestion.addActionListener(e -> deleteQuestion());

        popupQuestionMenu.add(editQuestion);
        popupQuestionMenu.add(delQuestion);
        popupQuestionMenu.add(copyQuestion);
    }

    private void deleteQuestion() {
        DefaultTreeModel model = (DefaultTreeModel) tree.getModel();
        TreeNodeData data = (TreeNodeData) selectedNode.getUserObject();

        if (data != null) {
            DefaultMutableTreeNode parent
                    = (DefaultMutableTreeNode) selectedNode.getParent();
            model.removeNodeFromParent(selectedNode);// Xóa node khỏi parent
            model.reload(parent); // Cập nhật lại cây
        }
        rightPanel.removeAll();
        JLabel defaultLabel = new JLabel("Chọn câu hỏi để xem chi tiết",
                SwingConstants.CENTER);
        rightPanel.add(defaultLabel, BorderLayout.CENTER);
        rightPanel.revalidate();
        rightPanel.repaint();

        if (qBLL.deleteQuestion(data.id)) {
            new CustomerAlert("Xoá câu hỏi thành công!", 1);
        }
    }

    private void showPopup(MouseEvent evt) {
        int row = tree.getRowForLocation(evt.getX(), evt.getY());
        if (row != -1) {
            tree.setSelectionRow(row);
            selectedNode = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();

            if (selectedNode != null) {
                TreeNodeData data = (TreeNodeData) selectedNode.getUserObject();

                if (data.isFolder) {
                    // Nếu là thư mục, hiển thị popupMenu
                    boolean hasFolderChild = false;
                    boolean hasFileChild = false;

                    for (int i = 0; i < selectedNode.getChildCount(); i++) {
                        DefaultMutableTreeNode child = (DefaultMutableTreeNode) selectedNode.getChildAt(i);
                        TreeNodeData childData = (TreeNodeData) child.getUserObject();
                        if (childData.isFolder) {
                            hasFolderChild = true;
                        } else {
                            hasFileChild = true;

                        }
                    }

                    selectedNode = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
                    popupMenu.getComponent(0).setEnabled(!hasFileChild); // Không cho tạo thư mục nếu có tập tin
                    popupMenu.getComponent(1).setEnabled(!hasFolderChild); // Không cho tạo tập tin nếu có thư mục
                    popupMenu.getComponent(2).setEnabled(canPaste); // Chỉ bật Paste nếu đã Cut hoặc Copy

                    popupMenu.show(tree, evt.getX(), evt.getY());
                } else {
                    // Nếu là tập tin, hiển thị popupQuestionMenu
                    popupQuestionMenu.show(tree, evt.getX(), evt.getY());
                }
            }

        } else {
            selectedNode = null;
            popupMenu.getComponent(0).setEnabled(true); // Không cho tạo thư mục nếu có tập tin
            popupMenu.getComponent(1).setEnabled(false); // Không cho tạo tập tin nếu có thư mục
            popupMenu.getComponent(2).setEnabled(canPaste); // Chỉ bật Paste nếu đã Cut hoặc Copy
            popupMenu.show(tree, evt.getX(), evt.getY());
        }

    }

    private void createTopic() {
        JDialog dialog = new JDialog((Frame) null, "Nhập tên chủ đề mới", true);
        dialog.setLayout(new BorderLayout());

        JTextField textField = new JTextField();
        textField.setPreferredSize(new Dimension(300, 30));
        JButton confirmButton = new JButton("OK");
        JButton cancelButton = new JButton("Hủy");

        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Tên "));

        inputPanel.add(textField);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(confirmButton);
        buttonPanel.add(cancelButton);

        confirmButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dialog.dispose();

                TreeNodeData data = (selectedNode != null) ? (TreeNodeData) selectedNode.getUserObject() : null;
                TopicBLL tBLL = new TopicBLL();
                String name = textField.getText().trim();
                if (name.isBlank()) {
                    CustomerAlert c = new CustomerAlert("Tạo thất bại! Tên chủ đề Không được để trống!", 2);
                    return;
                }

                ArrayList<Topic> listByParentID = tBLL.getTopicsByParent((data != null) ? data.id : 1);
                for (Topic t : listByParentID) {
                    if (t.getTpTitle().equalsIgnoreCase(name)) {
                        CustomerAlert c = new CustomerAlert("Tạo thất bại! Tên chủ đề đã tồn tại cùng cấp!", 2);
                        return;
                    }
                }
                int tpID = tBLL.createTpID();

                Topic t = new Topic(tpID, name, (data != null) ? data.id : 1);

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

    public void createQuestion(Question q) {
        if (selectedNode != null) {
            TreeNodeData parentData = (TreeNodeData) selectedNode.getUserObject();

            q.setqTopicID(parentData.id);
            int qID = qBLL.addQuestion(q); //thêm câu hỏi

            if (qID != -1) {
                DefaultMutableTreeNode newNode = new DefaultMutableTreeNode(
                        new TreeNodeData(qID, parentData.id, false));
                selectedNode.add(newNode);
                ((DefaultTreeModel) tree.getModel()).reload(selectedNode);
            }
        }
    }

    private JPanel componentQuestionResult(int number, String title, String path, String inputsearch, String type) {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Color.WHITE);
        wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.Y_AXIS));
        wrapper.setBorder(new EmptyBorder(5, 0, 5, 0));
        wrapper.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        wrapper.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

        JPanel panel = new JPanel(new BorderLayout());

        // Tạo màu tím cho phần khớp
        String highlightColor = "<span style='color: white; background-color: purple;'>";
        String closeTag = "</span>";

        // Xử lý tô màu phần khớp
        String numberText = String.valueOf(number);
        if (inputsearch != null && !inputsearch.isEmpty() && numberText.contains(inputsearch)) {
            if (type.equals("Mã câu hỏi")) {
                numberText = numberText.replace(inputsearch, highlightColor + inputsearch + closeTag);
            }
        }

        String highlightedTitle = title;
        if (inputsearch != null && !inputsearch.isEmpty() && title.toLowerCase().contains(inputsearch.toLowerCase())) {
            if (type.equals("Tên câu hỏi")) {
                highlightedTitle = title.replaceAll("(?i)(" + inputsearch + ")", highlightColor + "$1" + closeTag);
            }
        }

        String highlightedPath = path;
        if (inputsearch != null && !inputsearch.isEmpty() && path.toLowerCase().contains(inputsearch.toLowerCase())) {
            if (type.equals("Tên chủ đề")) {
                highlightedPath = path.replaceAll("(?i)(" + inputsearch + ")", highlightColor + "$1" + closeTag);
            }
        }

        // Phần số thứ tự
        JLabel numberLabel = new JLabel("<html><b>" + numberText + "</b></html>");
        numberLabel.setFont(new Font("Arial", Font.BOLD, 14));
        JPanel numberPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        numberPanel.setBackground(Color.WHITE);
        numberPanel.add(numberLabel);

        // Phần nội dung
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel("<html>" + highlightedTitle + "</html>");
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel pathLabel = new JLabel("<html><font color='gray'>" + highlightedPath + "</font></html>");
        pathLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        contentPanel.add(titleLabel);
        contentPanel.add(pathLabel);

        // Thêm vào panel chính
        panel.add(numberPanel, BorderLayout.WEST);
        panel.add(contentPanel, BorderLayout.CENTER);
        wrapper.add(panel);
        wrapper.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                updateRightPanel(number);
            }
        });
        return wrapper;
    }

    private JPanel searchQuestion(String searchInput, String type) {
        JPanel wrapper_result = new JPanel();
        wrapper_result.setBackground(Color.WHITE);
        wrapper_result.setBorder(new EmptyBorder(0, 5, 0, 5));
        wrapper_result.setLayout(new BoxLayout(wrapper_result, BoxLayout.Y_AXIS));

        QuestionBLL qBLL = new QuestionBLL();
        TopicBLL tBLL = new TopicBLL();
        ArrayList<Question> filteredQuestions = new ArrayList<>();
        boolean flag = true;
        switch (type) {
            case "Tên câu hỏi":
                filteredQuestions = qBLL.filterQuestions(null, searchInput);
                break;
            case "Tên chủ đề":
                filteredQuestions = qBLL.findQuestionsByNameTopic(searchInput);
                break;
            case "Mã câu hỏi":
                Integer qID = null;
                try {
                    qID = Integer.parseInt(searchInput);
                } catch (NumberFormatException ignored) {
                    flag = false;
                    CustomerAlert c = new CustomerAlert("Mã câu hỏi là số!", 2);
                }
                filteredQuestions = qBLL.filterQuestions(qID, null);
                break;
        }

        if (flag) {
            if (filteredQuestions.isEmpty()) {
                JLabel l = new JLabel("Không có kết quả phù hợp", JLabel.CENTER);
                l
                        .setBorder(new EmptyBorder(20, 5, 0, 0));
                wrapper_result.add(l);
            } else {
                for (int i = 0; i < filteredQuestions.size(); i++) {
                    Question q = filteredQuestions.get(i);
                    String path = tBLL.getTopicPath(q.getqTopicID());
                    wrapper_result.add(componentQuestionResult(q.getqID(), q.getqContent(), path, searchInput, type));
                }
            }

        }

        return wrapper_result;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        Object source = e.getSource();
        if (source == btn_Search) {
            if (!inputSearch.getText().trim().isEmpty()) { // Kiểm tra chuỗi không rỗng
//                JPanel panel = new JPanel();
//                panel.setLayout(new FlowLayout()); // Đặt layout để JLabel hiển thị đúng
//                panel.add(new JLabel("Kết quả tìm kiếm"));
//
                treeScrollPane.setViewportView(searchQuestion(inputSearch.getText().trim(), (String) searchBy.getSelectedItem()));
            } else { // Hiện lại cây
                treeScrollPane.setViewportView(tree);
            }
            treeScrollPane.validate();
            treeScrollPane.repaint();
        } else if (source == btn_ImportQuestion) {
//            CustomerAlert c = new CustomerAlert("Import excel câu hỏi", 4);
            showDialogImport();
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    private void setSelectedNodeById(int targetId) {
        DefaultMutableTreeNode root = (DefaultMutableTreeNode) tree.getModel().getRoot();

        if (root == null) {
            System.out.println("Root node is null!");
            return;
        }

        DefaultMutableTreeNode foundNode = findNodeById(root, targetId);

        if (foundNode != null) {
            selectedNode = foundNode;
            tree.setSelectionPath(new TreePath(foundNode.getPath())); // Cập nhật giao diện
        } else {
            System.out.println("Không tìm thấy node có ID = " + targetId);
        }
    }

    // Hàm đệ quy tìm node theo ID
    private DefaultMutableTreeNode findNodeById(DefaultMutableTreeNode node, int targetId) {
        if (node == null) {
            return null;
        }

        Object userObject = node.getUserObject();
        if (userObject instanceof TreeNodeData data) {
            if (data.id == targetId && data.isFolder) {
                return node; // Tìm thấy node cần tìm
            }
        }

        // Duyệt qua các node con
        for (int i = 0; i < node.getChildCount(); i++) {
            DefaultMutableTreeNode found = findNodeById((DefaultMutableTreeNode) node.getChildAt(i), targetId);
            if (found != null) {
                return found;
            }
        }

        return null; // Không tìm thấy
    }

    private void showDialogImport() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(230, 230, 230));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // Load hình ảnh
        ImageIcon imageIcon = new ImageIcon(getClass()
                .getResource("/images/reqQuestions.png")); // Đường dẫn ảnh
        JLabel imageLabel = new JLabel(imageIcon);
        imageLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel label1 = new JLabel("Chọn file excel theo định dạng: <name>.xlsx");
        JLabel label2 = new JLabel("Dữ liệu cần tuân theo định dạng sau:");
        JLabel label3 = new JLabel("- Câu hỏi, Tên chủ đề, độ khó và STT câu đúng không được để trống.");
        JLabel label4 = new JLabel("- Chỉ chọn 1 trong 2 loại đáp án: chữ hoặc hình.");
        JLabel label5 = new JLabel("- Phải có từ 2 đến 5 đáp án và phải có dạng: [Đáp án 1], [Đáp án 2].");
        JLabel label6 = new JLabel("- STT câu đúng là thứ tự đáp án từ 1.");
        JLabel label7 = new JLabel("- Tên chủ đề phải tồn tại trong CSDL và không có chứa chủ đề con.");

        panel.add(label1);
        panel.add(label2);
        panel.add(Box.createVerticalStrut(10)); // Khoảng cách giữa text và ảnh
        panel.add(imageLabel);
        panel.add(Box.createVerticalStrut(10)); // Khoảng cách giữa text và ảnh
        panel.add(label3);
        panel.add(label4);
        panel.add(label5);
        panel.add(label6);
        panel.add(label7);

        int result = JOptionPane.showConfirmDialog(
                null, panel, "Lưu ý", JOptionPane.YES_OPTION,
                JOptionPane.INFORMATION_MESSAGE);

        if (result == JOptionPane.YES_OPTION) {
            JFileChooser fileChooser = new JFileChooser();
            int r = fileChooser.showOpenDialog(null);

            if (r == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();

                // Kiểm tra định dạng file
                if (!selectedFile.getName().endsWith(".xlsx")) {
                    new CustomerAlert("Vui lòng chọn tệp có định dạng .xlsx", 2);
                    return;
                }

                // Kiểm tra file có tồn tại không
                if (!selectedFile.exists()) {
                    new CustomerAlert("Không tìm thấy tập tin đã chọn", 2);
                    return;
                }

                // Import dữ liệu từ Excel
                ArrayList<Question> questions = importExcel(selectedFile);

                if (questions == null || questions.isEmpty()) {
                    new CustomerAlert("Import thất bại", 2);
                    return;
                }

                // Duyệt danh sách câu hỏi và xử lý
                for (Question q : questions) {
                    Topic t = tBLL.searchByID(q.getqTopicID());
                    setSelectedNodeById(q.getqTopicID());
                    createQuestion(q);
                }
                new CustomerAlert("Import thành công", 1);
            }
        }
    }

    public ArrayList<Question> importExcel(File f) {
        ArrayList<Question> questionsList = new ArrayList<>();
        ArrayList<String> invalidQuestions = new ArrayList<>();
        ArrayList<String> invalidAnswers = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(f); Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheetAt(0);
            int rowCount = sheet.getPhysicalNumberOfRows();

            for (int i = 0; i < rowCount; i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    return null;
                }

                try {
                    // Đọc dữ liệu từ các cột
                    String qContent = getCellValue(row.getCell(0)).trim();
                    String qPicture = getCellValue(row.getCell(1)).trim();
                    String tpTitle = getCellValue(row.getCell(2)).trim();
                    String qLevel = getCellValue(row.getCell(3)).trim();
                    String textAnswer = getCellValue(row.getCell(4)).trim();
                    String imgAnswer = getCellValue(row.getCell(5)).trim();
                    String positionRightStr = getCellValue(row.getCell(6)).trim();

                    // Kiểm tra dữ liệu có hợp lệ không
                    if (qContent.isBlank() || qLevel.isBlank()
                            || positionRightStr.isBlank() || tpTitle.isBlank()) {
                        invalidQuestions.add("Dòng " + (i + 1) + ": Thiếu dữ liệu bắt buộc.");
                        break;
                    }

                    // Chuyển đổi vị trí câu đúng
                    int positionRight;
                    try {
                        positionRight = Integer.parseInt(positionRightStr);
                    } catch (NumberFormatException e) {
                        invalidQuestions.add("Dòng " + (i + 1)
                                + ": ID chủ đề hoặc STT câu đúng không phải số.");
                        break;
                    }

                    // Kiểm tra ID chủ đề có tồn tại không  
                    Topic t = tBLL.searchTopicsByTitle(tpTitle);
                    if (t == null) {
                        invalidQuestions.add("Dòng " + (i + 1) + ": Tên chủ đề "
                                + tpTitle + " không tồn tại trong CSDL.");
                        break;
                    } else {
                        ArrayList<Topic> listTopic_ParentNull
                                = tBLL.getTopicsByParent(t.getTpID());
                        if (!listTopic_ParentNull.isEmpty()) {
                            invalidQuestions.add("Dòng " + (i + 1) + ": Tên chủ đề "
                                    + tpTitle + " phải là chủ đề không có chủ đề con.");
                            break;
                        }
                    }

                    // Kiểm tra đáp án có hợp lệ không (sửa lỗi không xác định)
                    if (textAnswer.isBlank() && imgAnswer.isBlank()) {
                        invalidAnswers.add("Dòng " + (i + 1)
                                + ": Câu hỏi phải có ít nhất một loại đáp án.");
                        break;
                    }

                    if (!textAnswer.isBlank() && !imgAnswer.isBlank()) {
                        invalidAnswers.add("Dòng " + (i + 1)
                                + ": Không thể nhập cả đáp án chữ và hình.");
                        break;
                    }

                    ArrayList<String> answerList = new ArrayList<>();
                    ArrayList<Answer> awList = new ArrayList<>();

                    if (!textAnswer.isBlank()) {
                        // Kiểm tra lỗi trước khi gọi extractAnswers
                        answerList = extractAnswers(textAnswer);
                        if (answerList.isEmpty() || answerList.size() < 2
                                || answerList.size() > 5) {
                            invalidAnswers.add("Dòng " + (i + 1)
                                    + ": phải có từ 2 đến 5 đáp án.");
                            break;
                        }

                        if (positionRight > answerList.size() || positionRight < 1) {
                            invalidAnswers.add("Dòng " + (i + 1)
                                    + ": STT câu đúng không hợp lệ.");
                            break;
                        }

                        for (int j = 0; j < answerList.size(); j++) {
                            if (j == (positionRight - 1)) {
                                awList.add(new Answer(answerList.get(i),
                                        "", 1, 1));
                            } else {
                                awList.add(new Answer(answerList.get(i),
                                        "", 0, 1));
                            }
                        }

                    } else if (!imgAnswer.isBlank()) {
                        answerList = extractAnswers(imgAnswer);
                        if (answerList == null || answerList.size() < 2
                                || answerList.size() > 5) {
                            invalidAnswers.add("Dòng " + (i + 1)
                                    + ": phải có từ 2 đến 5 đáp án.");
                            break;
                        }

                        if (positionRight > answerList.size() || positionRight < 1) {
                            invalidAnswers.add("Dòng " + (i + 1)
                                    + ": STT câu đúng không hợp lệ.");
                            break;
                        }

                        for (String s : answerList) {
                            awList.add(new Answer("", s,
                                    positionRight, 1));
                        }
                    }

                    // Nếu dữ liệu hợp lệ, tạo đối tượng Question và thêm vào danh sách
                    Question question = new Question(qContent, qPicture,
                            t.getTpID(), qLevel, 1, awList);
                    questionsList.add(question);

                } catch (Exception e) {
                    e.printStackTrace(); // In lỗi thực tế để debug
                    invalidQuestions.add("Lỗi không xác định ở dòng " + (i + 1) + ".");
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Hiển thị lỗi nếu có
        if (!invalidQuestions.isEmpty() || !invalidAnswers.isEmpty()) {
            showInvalidQuestionDialog(invalidQuestions, invalidAnswers);
            return null;
        }

        return questionsList;
    }

    // Hàm tách chuỗi đáp án, bỏ qua chuỗi rỗng hoặc chỉ có khoảng trắng
    public ArrayList<String> extractAnswers(String input) {
        ArrayList<String> answers = new ArrayList<>();
        Pattern pattern = Pattern.compile("\\[(.*?)\\]");
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {
            String answer = matcher.group(1).trim(); 
            if (!answer.isEmpty()) { // Chỉ thêm nếu không rỗng
                answers.add(answer);
            }
        }
        return answers;
    }

    private String getCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }
        return switch (cell.getCellType()) {
            case STRING ->
                cell.getStringCellValue().trim();
            case NUMERIC ->
                (cell.getNumericCellValue() == (int) cell.getNumericCellValue())
                ? String.valueOf((int) cell.getNumericCellValue())
                : String.valueOf(cell.getNumericCellValue());
            case BOOLEAN ->
                String.valueOf(cell.getBooleanCellValue());
            case FORMULA ->
                cell.getCellFormula();
            default ->
                "";
        };
    }

    public static void showInvalidQuestionDialog(ArrayList<String> invalidQuestions,
            ArrayList<String> invalidAnswers) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(230, 230, 230)); // Màu xám nhạt
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel label = new JLabel("Danh sách câu hỏi và đáp án không hợp lệ:");
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(label);

        // Danh sách câu hỏi không hợp lệ
        if (!invalidQuestions.isEmpty()) {
            panel.add(Box.createVerticalStrut(10));
            panel.add(new JLabel("Câu hỏi không hợp lệ:"));

            JList<String> questionList = new JList<>(invalidQuestions.toArray(new String[0]));
            JScrollPane scrollPane1 = new JScrollPane(questionList);
            questionList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            panel.add(scrollPane1);
        }

        // Danh sách đáp án không hợp lệ
        if (!invalidAnswers.isEmpty()) {
            panel.add(Box.createVerticalStrut(10));
            panel.add(new JLabel("Đáp án không hợp lệ:"));

            JList<String> answerList = new JList<>(invalidAnswers.toArray(new String[0]));
            JScrollPane scrollPane2 = new JScrollPane(answerList);
            answerList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            panel.add(scrollPane2);
        }

        // Hiển thị hộp thoại
        JOptionPane.showMessageDialog(
                null,
                panel,
                "Cảnh báo dữ liệu không hợp lệ",
                JOptionPane.WARNING_MESSAGE
        );
    }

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

    //------------------------------Class Question GUI--------------------------------
    public class QuestionGUI extends JFrame {

        private JPanel questionContainer; // Chứa danh sách các câu hỏi
        private JScrollPane scrollPane;
        private JButton btnAddQuestion, btnSave;
        private ArrayList<QuestionPanel> questionPanels = new ArrayList<>();
        private JPanel pnHeader;

        private ArrayList<Question> questionsList;
        private TopicGUI parentTopic;
        private boolean isEdit = false;
        private Question editQuestion;

        //Constructor dùng để thêm câu hỏi
        public QuestionGUI(TopicGUI parentTopic) {
            this.parentTopic = parentTopic;
            init();
        }

        //Constructor sửa câu hỏi
        public QuestionGUI(Question question) {
            this.editQuestion = question;
            init();
            QuestionPanel qp = new QuestionPanel(question);
            qp.setPreferredSize(new Dimension(600, 600));
            qp.setQuestionID(question.getqID());
            qp.setEditQuestionUI();

            isEdit = true;
            btnAddQuestion.setVisible(false);
            questionPanels.add(qp);
            questionContainer.add(qp);
            questionContainer.revalidate();
            questionContainer.repaint();

        }

        public ArrayList<Question> getQuestionsList() {
            if (questionsList == null) {
                questionsList = new ArrayList<>();
            }
            return questionsList;
        }

        public void setQuestionsList(ArrayList<Question> questionsList) {
            this.questionsList = questionsList;
        }

        public void init() {
            this.setTitle("Nhập câu hỏi trắc nghiệm");
            this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            this.setSize(700, 700);
            this.setLayout(new BorderLayout());

            // Panel chứa danh sách câu hỏi
            questionContainer = new JPanel();
            questionContainer.setLayout(new BoxLayout(questionContainer, BoxLayout.Y_AXIS));

            scrollPane = new JScrollPane(questionContainer);
            scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

            // Panel điều khiển
            JPanel controlPanel = new JPanel();
            btnAddQuestion = new JButton("Thêm câu hỏi");
            btnSave = new JButton("Lưu câu hỏi");

            btnAddQuestion.addActionListener(e -> addNewQuestion());
            btnSave.addActionListener(e -> saveQuestions());

            controlPanel.add(btnAddQuestion);
            controlPanel.add(btnSave);

            add(controlPanel, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);

            setVisible(true);
            setLocationRelativeTo(null);
        }

        // Thêm một câu hỏi mới vào danh sách (UI)
        private void addNewQuestion() {
            QuestionPanel qp = new QuestionPanel(this);
            qp.setPreferredSize(new Dimension(600, 600));
            qp.setQuestionID(questionPanels.size() + 1);
            questionPanels.add(qp);
            questionContainer.add(qp);
            questionContainer.revalidate();
            questionContainer.repaint();
        }

        // Xử lý khi nhấn "Xóa câu hỏi"
        public void removeQuestionPanel(QuestionPanel qp) {
            questionPanels.remove(qp);
            questionContainer.remove(qp);
            questionContainer.revalidate();
            questionContainer.repaint();
        }

        // Lưu dữ liệu câu hỏi
        private void saveQuestions() {
            questionsList = new ArrayList<>();
            for (int i = 0; i < questionPanels.size(); i++) {
                QuestionPanel qp = questionPanels.get(i);

                Question q = qp.getQuestion(); //danh sách câu hỏi đã hợp lệ
                if (q != null) {
                    questionsList.add(q);
                } else {
                    // Nếu có câu hỏi không hợp lệ, không đóng cửa sổ
                    return;
                }
            }
            if (isEdit) {
                if (!questionsList.isEmpty()) {
                    Question q = questionsList.get(0);
                    q.setqID(editQuestion.getqID());
                    q.setqTopicID(editQuestion.getqTopicID());

                    QuestionBLL qBLL = new QuestionBLL();
                    if (qBLL.updateQuestion(q)) {
                        new CustomerAlert("Sửa câu hỏi thành công!", 1);
                    }
                }
            } else {
                // Gửi danh sách câu hỏi về TopicGUI nếu có ít nhất một câu hỏi hợp lệ
                if (!questionsList.isEmpty() && parentTopic != null) {
                    for (Question question : questionsList) {
                        parentTopic.createQuestion(question);
                        new CustomerAlert("Thêm câu hỏi thành công!", 1);
                    }
                }
            }
            this.dispose();
        }
    }

    //------------------------------class QuestionPanel------------------------------------
    public class QuestionPanel extends JPanel {

        private JPanel pnToolbar;
        private JLabel lblID;
        private JButton btnImageQuestion, btnLevel, btnDelete;
        private JPopupMenu popupLevel; //menu chọn level
        private JMenuItem easyItem, mediumItem, difItem;
        private JComboBox<String> cbxAnswerFormat;

        private JPanel pnQA;

        private JPanel pnQuestion;
        private JTextArea txtQuestion;
        private JLabel lblQuestionImage; //Hiển thị ảnh câu hỏi

        private JPanel pnAnswer;
        private JScrollPane answerScrollPane;
        private JTextArea[] txtAnswers;
        private JRadioButton[] radioButtons;
        private ButtonGroup group;
        private JLabel[] lblAnswerImages; //Hiển thị ảnh các câu trả lời
        private JButton[] btnImageAnswers; //các nút chọn ảnh câu trả lời   

        //Câu giá trị không đổi
        private final int numAnswer = 5; //số câu trả lời tối đa của mỗi câu hỏi
        private String ma[] = {"A", "B", "C", "D", "E"};
        private String[] choices = {"Dễ", "Trung bình", "Khó"}; //level câu hỏi

        private String imQuestion; //Lưu ảnh câu hỏi
        private String[] imAnswers = new String[numAnswer]; // Lưu ảnh câu trả lời

        private QuestionGUI parent; //container chứa các câu hỏi
        private boolean isText = true;

        //Constructor thêm câu hỏi
        public QuestionPanel(QuestionGUI parent) {
            this.parent = parent;
            init(numAnswer);
        }

        //Constructor xem chi tiết câu hỏi và sửa câu hỏi
        public QuestionPanel(Question question) {
            //Kiểm tra xem đáp án hình hay chữ để hiển thị giao diện
            if (question.getAwList() != null && !question.getAwList().isEmpty()) {
                String content = question.getAwList().get(0).getAwContent();
                if (content == null || content.trim().isEmpty()) {  // Kiểm tra null và rỗng
                    isText = false;
                }
            }

            init(question.getAwList().size());
            setDataQuestion(question);
        }

        public void init(int numAnswer) {
            setLayout(new BorderLayout(10, 10));
            setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            setBackground(values.color_light_snow);
            setOpaque(true);

            pnToolbar = new JPanel();
            pnToolbar.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
            pnToolbar.setBackground(values.color_chinese_violet);
            pnToolbar.setOpaque(true);

            lblID = new JLabel("Câu 1.");
            lblID.setForeground(values.color_light_snow);

            //khung hiển thị ảnh câu hỏi
            lblQuestionImage = new JLabel();
            lblQuestionImage.setPreferredSize(new Dimension(300, 100));
            lblQuestionImage.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            lblQuestionImage.setHorizontalAlignment(JLabel.CENTER);

            // Chọn ảnh câu hỏi
            btnImageQuestion = createImageButton();
            btnImageQuestion.addActionListener(e -> chooseImage(lblQuestionImage)); // Thêm sự kiện chọn ảnh

            // Nút chọn độ khó
            ImageIcon iconLevel = new ImageIcon(getClass().getResource("/images/tag.png")); // Cập nhật đường dẫn
            Image imLevel = iconLevel.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
            iconLevel = new ImageIcon(imLevel);
            btnLevel = new JButton(iconLevel);
            btnLevel.setPreferredSize(new Dimension(45, 25));
            btnLevel.setBackground(Color.WHITE);
            btnLevel.setOpaque(true);
            btnLevel.setFocusPainted(false);
            btnLevel.setCursor(new Cursor(Cursor.HAND_CURSOR));

            // Tạo menu popup
            popupLevel = new JPopupMenu();

            easyItem = new JMenuItem(choices[0]);
            mediumItem = new JMenuItem(choices[1]);
            difItem = new JMenuItem(choices[2]);

            popupLevel.add(easyItem);
            popupLevel.add(mediumItem);
            popupLevel.add(difItem);

            // Thêm sự kiện khi click
            easyItem.addActionListener(e -> handleLevelSelection(choices[0]));
            mediumItem.addActionListener(e -> handleLevelSelection(choices[1]));
            difItem.addActionListener(e -> handleLevelSelection(choices[2]));

            // Hiển thị menu khi nhấn vào btnLevel
            btnLevel.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    popupLevel.show(btnLevel, e.getX(), e.getY());
                }
            });

            //Combobox chọn dạng đáp án (chữ/hình)
            cbxAnswerFormat = new JComboBox<>();
            cbxAnswerFormat.addItem("Đáp án chữ");
            cbxAnswerFormat.addItem("Đáp án hình");
            cbxAnswerFormat.setPreferredSize(new Dimension(120, 25));
            cbxAnswerFormat.setCursor(new Cursor(Cursor.HAND_CURSOR));

            if (isText) {
                cbxAnswerFormat.setSelectedItem("Đáp án chữ");
            } else {
                cbxAnswerFormat.setSelectedItem("Đáp án hình");
            }

            cbxAnswerFormat.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String selected = (String) cbxAnswerFormat.getSelectedItem();
                    if (!selected.equals("")) {
                        answerScrollPane.getViewport().remove(pnAnswer);

                        if (selected.equals("Đáp án chữ")) {
                            pnAnswer = createTextAnswerPanel(numAnswer);
                        } else {
                            pnAnswer = createImageAnswerPanel(numAnswer);
                        }

                        answerScrollPane.setViewportView(pnAnswer);
                        answerScrollPane.revalidate();
                        answerScrollPane.repaint();
                    }
                }
            });

            btnDelete = new JButton("X");
            btnDelete.setPreferredSize(new Dimension(45, 25));
            btnDelete.setBackground(Color.WHITE);
            btnDelete.setOpaque(true);
            btnDelete.setFocusPainted(false);
            btnDelete.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btnDelete.addActionListener(e -> parent.removeQuestionPanel(this));

            pnToolbar.add(lblID);
            pnToolbar.add(btnImageQuestion);
            pnToolbar.add(btnLevel);
            pnToolbar.add(cbxAnswerFormat);
            pnToolbar.add(btnDelete);

            pnQA = new JPanel();
            pnQA.setLayout(new BoxLayout(pnQA, BoxLayout.Y_AXIS));
            //Cau hoi
            pnQuestion = new JPanel(new BorderLayout());
            pnQuestion.setMinimumSize(new Dimension(500, 200));
            pnQuestion.setPreferredSize(new Dimension(800, 150));
            pnQuestion.setMaximumSize(new Dimension(1500, 400));
            txtQuestion = new JTextArea(3, 30);
            txtQuestion.setLineWrap(true); // Xuống dòng tự động
            txtQuestion.setWrapStyleWord(true); // Xuống dòng theo từ
            txtQuestion.setBorder(BorderFactory.createTitledBorder("Câu hỏi"));
            JScrollPane QuestionScrollPane = new JScrollPane(txtQuestion); // Cuộn nếu văn bản dài

            pnQuestion.add(QuestionScrollPane, BorderLayout.CENTER);

            //dap an
            if (cbxAnswerFormat.getSelectedItem().equals("Đáp án chữ")) {
                pnAnswer = createTextAnswerPanel(numAnswer);
            } else {
                pnAnswer = createImageAnswerPanel(numAnswer);
            }

            answerScrollPane = new JScrollPane(pnAnswer);

            pnQA.add(pnQuestion);
            pnQA.add(Box.createVerticalStrut(10));
            pnQA.add(answerScrollPane);
            add(pnToolbar, BorderLayout.NORTH);
            add(pnQA, BorderLayout.CENTER);
        }

        // Hàm xử lý khi chọn level
        private void handleLevelSelection(String level) {
            btnLevel.setText(level); // Đổi tên nút theo lựa chọn
            btnLevel.setPreferredSize(new Dimension(100, 25));
            btnLevel.setIcon(null);
        }

        // Tạo panel cho đáp án chữ
        private JPanel createTextAnswerPanel(int numAnswer) {
            JPanel pn = new JPanel();
            pn.setLayout(new BoxLayout(pn, BoxLayout.Y_AXIS));

            // Khởi tạo mảng chứa dữ liệu
            txtAnswers = new JTextArea[numAnswer];
            radioButtons = new JRadioButton[numAnswer];
            group = new ButtonGroup();

            for (int i = 0; i < numAnswer; i++) {
                JPanel singleAnswerPanel = new JPanel(new BorderLayout(10, 10));

                radioButtons[i] = new JRadioButton();

                group.add(radioButtons[i]);

                txtAnswers[i] = new JTextArea(2, 25);
                txtAnswers[i].setBorder(BorderFactory.createTitledBorder(ma[i]));
                txtAnswers[i].setLineWrap(true);
                txtAnswers[i].setWrapStyleWord(true);
                JScrollPane scrollPane = new JScrollPane(txtAnswers[i]);

                JPanel panel = new JPanel(new BorderLayout());
                panel.add(scrollPane, BorderLayout.CENTER);

                singleAnswerPanel.add(radioButtons[i], BorderLayout.WEST);
                singleAnswerPanel.add(panel, BorderLayout.CENTER);

                pn.add(singleAnswerPanel);
                pn.add(Box.createVerticalStrut(10));
            }

            radioButtons[0].setSelected(true);
            return pn;
        }

        // Tạo panel cho đáp án hình
        private JPanel createImageAnswerPanel(int numAnswer) {
            JPanel pn = new JPanel();
            pn.setLayout(new GridLayout(0, 2, 5, 5));

            radioButtons = new JRadioButton[numAnswer];
            group = new ButtonGroup();

            lblAnswerImages = new JLabel[numAnswer];
            btnImageAnswers = new JButton[numAnswer];

            for (int i = 0; i < numAnswer; i++) {
                JPanel singleAnswerPanel = new JPanel(new BorderLayout(10, 10));

                radioButtons[i] = new JRadioButton();
                group.add(radioButtons[i]);

                singleAnswerPanel.setLayout(new BoxLayout(singleAnswerPanel, BoxLayout.X_AXIS));
                singleAnswerPanel.setAlignmentX(LEFT_ALIGNMENT);
                singleAnswerPanel.setMinimumSize(new Dimension(80, 80));
                singleAnswerPanel.setPreferredSize(new Dimension(200, 150));
                singleAnswerPanel.setMaximumSize(new Dimension(300, 250));

                lblAnswerImages[i] = new JLabel();
                lblAnswerImages[i].setPreferredSize(new Dimension(100, 100));
                lblAnswerImages[i].setBorder(BorderFactory.createLineBorder(Color.BLACK));
                lblAnswerImages[i].setHorizontalAlignment(JLabel.CENTER);

                btnImageAnswers[i] = createImageButton();
                int index = i; // Tạo biến cố định để tránh lỗi lambda
                btnImageAnswers[i].addActionListener(e -> chooseImage(lblAnswerImages[index]));

                JPanel panel = new JPanel(new BorderLayout());
                panel.add(lblAnswerImages[i], BorderLayout.CENTER);
                panel.add(btnImageAnswers[i], BorderLayout.EAST);

                singleAnswerPanel.add(radioButtons[i]);
                singleAnswerPanel.add(panel);

                pn.add(singleAnswerPanel);
            }

            radioButtons[0].setSelected(true);
            return pn;
        }

        private JButton createImageButton() {
            JButton btn = new JButton();
            btn.setBackground(Color.WHITE);
            btn.setOpaque(true);
            btn.setFocusPainted(false);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.setPreferredSize(new Dimension(45, 25));

            // Kiểm tra và load ảnh
            ImageIcon icon = new ImageIcon(getClass().getResource("/images/img.png")); // Cập nhật đường dẫn
            Image iconImage = icon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
            btn.setIcon(new ImageIcon(iconImage));

            return btn;
        }

        private void chooseImage(JLabel label) {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "png", "gif"));

            int result = fileChooser.showOpenDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                ImageIcon icon = new ImageIcon(selectedFile.getAbsolutePath());
                Image img = icon.getImage().getScaledInstance(160, 160, Image.SCALE_SMOOTH);
                label.setIcon(new ImageIcon(img)); // Cập nhật ảnh vào JLabel
                if (label == lblQuestionImage) {
                    imQuestion = (String) selectedFile.getName();

                    pnQuestion.add(lblQuestionImage, BorderLayout.WEST);
                    pnQuestion.revalidate();
                    pnQuestion.repaint();
                } else {
                    img = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
                    label.setIcon(new ImageIcon(img));

                    for (int i = 0; i < lblAnswerImages.length; i++) {
                        if (label == lblAnswerImages[i]) {
                            imAnswers[i] = selectedFile.getName();
                            break;
                        }
                    }
                }

            }
        }

        // Lấy nội dung 5 đáp án
        public ArrayList<String> getAnswers() {
            ArrayList<String> answers = new ArrayList<>();

            // Kiểm tra null trước khi truy cập mảng
            if (txtAnswers != null && txtAnswers.length > 0) {
                for (int i = 0; i < numAnswer && i < txtAnswers.length; i++) {
                    String answer = txtAnswers[i].getText().trim();
                    if (!answer.isEmpty()) { // Kiểm tra chuỗi rỗng
                        answers.add(answer);
                    }
                }
            }

            return answers;
        }

        // Lấy đáp án đúng
        public int getCorrectAnswerIndex() {
            for (int i = 0; i < numAnswer; i++) {
                if (radioButtons[i].isSelected()) {
                    return i;
                }
            }
            return -1; // Nếu không chọn đáp án nào
        }

        public ArrayList<String> getImAnswers() {
            ArrayList<String> list = new ArrayList<>();

            // Kiểm tra null trước khi truy cập mảng
            if (imAnswers != null && imAnswers.length > 0) {
                for (int i = 0; i < numAnswer; i++) {
                    if (imAnswers[i] != null && !imAnswers[i].trim().isEmpty()) { // Kiểm tra null và chuỗi rỗng
                        list.add(imAnswers[i]);
                    }
                }
            }
            return list;
        }

        public void setQuestionID(int id) {
            lblID.setText("Câu " + id + ".");
        }

        //Lấy câu hỏi đã thêm/ đã sửa
        public Question getQuestion() {
            String qContent = txtQuestion.getText();
            String qLevel = btnLevel.getText();
            String format = cbxAnswerFormat.getSelectedItem().toString();

            if (qContent.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Nội dung câu hỏi không được để trống!", "Cảnh báo",
                        JOptionPane.WARNING_MESSAGE);
                return null;
            }

            if (qLevel.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Hãy chọn độ khó câu hỏi!", "Cảnh báo",
                        JOptionPane.WARNING_MESSAGE);
                return null;
            }

            int index = getCorrectAnswerIndex();
            if (index == -1) {
                JOptionPane.showMessageDialog(null,
                        "Bạn phải chọn ít nhất một đáp án đúng!", "Cảnh báo",
                        JOptionPane.WARNING_MESSAGE);
                return null;
            }

            ArrayList<String> answers = getAnswers();
            ArrayList<String> answersImage = getImAnswers();

            if (answers == null || answersImage == null) {
                JOptionPane.showMessageDialog(null,
                        "Lỗi lấy danh sách câu trả lời!", "Cảnh báo",
                        JOptionPane.ERROR_MESSAGE);
                return null;
            }

            ArrayList<Answer> answersList = new ArrayList<>();
            if (format.equals("Đáp án chữ")) {
                if (answers.size() < 2) {
                    JOptionPane.showMessageDialog(null,
                            "Phải có ít nhất 2 câu trả lời", "Cảnh báo",
                            JOptionPane.WARNING_MESSAGE);
                    return null;
                }

                for (int j = 0; j < answers.size(); j++) {
                    boolean isCorrect = (index == j);
                    Answer a = new Answer(answers.get(j), "",
                            isCorrect ? 1 : 0, 1);
                    answersList.add(a);
                }
                Question q = new Question(qContent, imQuestion, 0,
                        qLevel, 1);
                q.setAwList(answersList);
                return q;
            } else {
                if (answersImage.size() < 2) {
                    JOptionPane.showMessageDialog(null,
                            "Phải có ít nhất 2 hình", "Cảnh báo",
                            JOptionPane.WARNING_MESSAGE);
                    return null;
                }

                for (int j = 0; j < answersImage.size(); j++) {
                    boolean isCorrect = (index == j);
                    Answer a = new Answer("", answersImage.get(j),
                            isCorrect ? 1 : 0, 1);
                    answersList.add(a);
                }
                Question q = new Question(qContent, imQuestion, 0,
                        qLevel, 1);
                q.setAwList(answersList);
                return q;
            }
        }

        //Hiển thị chi tiết câu hỏi
        public void setDataQuestion(Question question) {
            setQuestionID(question.getqID());
            btnLevel.setText(question.getqLevel());
            btnLevel.setPreferredSize(new Dimension(100, 25));
            btnLevel.setIcon(null);

            //ảnh câu hỏi nếu có
            if (question.getqPictures() != null && !question.getqPictures().trim().isEmpty()
                    && !question.getqPictures().equalsIgnoreCase("null")) {
                URL imageUrl = getClass().getResource("/images/" + question.getqPictures());
                if (imageUrl != null) {
                    ImageIcon icon = new ImageIcon(imageUrl);
                    Image iconImage = icon.getImage().getScaledInstance(160, 160,
                            Image.SCALE_SMOOTH);
                    lblQuestionImage.setIcon(new ImageIcon(iconImage));

                    pnQuestion.add(lblQuestionImage, BorderLayout.WEST);
                    pnQuestion.revalidate();
                    pnQuestion.repaint();
                } else {
                    System.out.println("Không tìm thấy ảnh: " + question.getqPictures());
                    pnQuestion.remove(lblQuestionImage);
                    pnQuestion.revalidate();
                    pnQuestion.repaint();
                }
            }

            //Nội dung câu hỏi
            txtQuestion.setText(question.getqContent());
            if (isText) {
                for (int i = 0; i < question.getAwList().size(); i++) {
                    txtAnswers[i].setText(question.getAwList().get(i).getAwContent());

                    if (question.getAwList().get(i).getIsRight() == 1) {
                        radioButtons[i].setSelected(true);
                    }
                }
            } else {
                for (int i = 0; i < question.getAwList().size(); i++) {
                    String imAnswer = question.getAwList().get(i).getAwPictures();
                    if (imAnswer != null && !imAnswer.trim().isEmpty()
                            && !imAnswer.equalsIgnoreCase("null")) {
                        URL answerImageUrl = getClass().getResource("/images/" + imAnswer);
                        if (answerImageUrl != null) {
                            ImageIcon iconAnswer = new ImageIcon(answerImageUrl);
                            Image iconImageAnswer = iconAnswer.getImage()
                                    .getScaledInstance(100, 100,
                                            Image.SCALE_SMOOTH);
                            lblAnswerImages[i].setIcon(new ImageIcon(iconImageAnswer));
                        } else {
                            System.out.println("Không tìm thấy ảnh đáp án: " + imAnswer);
                        }
                    }

                }
            }
        }

        //không cho chỉnh sửa khi xem chi tiết
        public void setDetailQuestionUI() {
            txtQuestion.setEditable(false);
            btnImageQuestion.setEnabled(false);
            btnLevel.setEnabled(false);
            popupLevel.setVisible(false);

            easyItem.setVisible(false);
            mediumItem.setVisible(false);
            difItem.setVisible(false);

            btnDelete.setVisible(false);
            cbxAnswerFormat.setEnabled(false);

            for (JRadioButton radioButton : radioButtons) {
                radioButton.setEnabled(false);
            }

            if (isText) {
                for (JTextArea txtAnswer : txtAnswers) {
                    txtAnswer.setEditable(false);
                }
            } else {
                for (JButton btnImageAnswer : btnImageAnswers) {
                    btnImageAnswer.setEnabled(false);
                }
            }

        }

        public void setEditQuestionUI() {
            btnLevel.setEnabled(false);
            popupLevel.setVisible(false);

            easyItem.setVisible(false);
            mediumItem.setVisible(false);
            difItem.setVisible(false);

            btnDelete.setVisible(false);
            cbxAnswerFormat.setEnabled(false);
        }
    }
}
