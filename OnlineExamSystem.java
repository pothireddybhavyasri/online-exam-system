import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.*;
import java.util.*;

/**
 * Online Exam System (NO TIMER VERSION)
 */
public class OnlineExamSystem {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            QuestionBank qb = QuestionBank.loadFromFile();
            new LoginFrame(qb);
        });
    }
}

/* ------------ MODEL: QUESTION ------------ */
class Question implements Serializable {
    private static final long serialVersionUID = 1L;
    String text;
    String[] opts;
    int correctIndex;

    public Question(String t, String a, String b, String c, String d, int corr) {
        text = t;
        opts = new String[] { a, b, c, d };
        correctIndex = corr;
    }

    public String toString() {
        return text;
    }
}

/* ------------ MODEL: QUESTION BANK ------------ */
class QuestionBank implements Serializable {
    private static final long serialVersionUID = 1L;
    private ArrayList<Question> list = new ArrayList<>();
    private static final String FILE = "questions.dat";

    public void add(Question q) {
        list.add(q);
    }

    public void remove(int i) {
        if (i >= 0 && i < list.size())
            list.remove(i);
    }

    public void update(int i, Question q) {
        if (i >= 0 && i < list.size())
            list.set(i, q);
    }

    public int size() {
        return list.size();
    }

    public ArrayList<Question> getAll() {
        return list;
    }

    public void saveToFile() {
        try (ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream(FILE))) {
            o.writeObject(this);
        } catch (Exception e) {
        }
    }

    public static QuestionBank loadFromFile() {
        File f = new File(FILE);
        if (!f.exists()) {
            QuestionBank qb = new QuestionBank();
            qb.add(new Question("Java is a?", "Language", "OS", "DB", "Game", 0));
            qb.add(new Question("OOPS means?", "Object System", "Optical OS", "Object-Oriented Programming System",
                    "Open OS", 2));
            qb.saveToFile();
            return qb;
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE))) {
            return (QuestionBank) in.readObject();
        } catch (Exception e) {
            return new QuestionBank();
        }
    }
}

/* ------------ LOGIN FRAME ------------ */
class LoginFrame extends JFrame {
    QuestionBank qb;

    public LoginFrame(QuestionBank qb) {
        this.qb = qb;

        setTitle("Exam System - Login");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel p = new JPanel(new GridLayout(4, 1, 10, 10));
        p.setBorder(new EmptyBorder(20, 20, 20, 20));

        JButton adminBtn = new JButton("Admin Login");
        JButton studentBtn = new JButton("Student Login");

        adminBtn.addActionListener(e -> adminLogin());
        studentBtn.addActionListener(e -> studentLogin());

        p.add(new JLabel("ONLINE EXAM SYSTEM", SwingConstants.CENTER));
        p.add(adminBtn);
        p.add(studentBtn);

        add(p);
        setVisible(true);
    }

    void adminLogin() {
        JTextField u = new JTextField();
        JPasswordField p = new JPasswordField();
        Object[] msg = { "User:", u, "Pass:", p };
        int opt = JOptionPane.showConfirmDialog(this, msg, "Admin Login", JOptionPane.OK_CANCEL_OPTION);

        if (opt == JOptionPane.OK_OPTION) {
            if (u.getText().equals("admin") && new String(p.getPassword()).equals("admin")) {
                dispose();
                new AdminFrame(qb);
            } else {
                JOptionPane.showMessageDialog(this, "Incorrect admin login.");
            }
        }
    }

    void studentLogin() {
        String name = JOptionPane.showInputDialog(this, "Enter Name:");
        if (name != null && !name.trim().isEmpty()) {
            dispose();
            new StudentDashboard(qb, name);
        }
    }
}

/* ------------ ADMIN PANEL ------------ */
class AdminFrame extends JFrame {
    QuestionBank qb;
    DefaultListModel<Question> model;

    public AdminFrame(QuestionBank qb) {
        this.qb = qb;

        setTitle("Admin - Manage Questions");
        setSize(800, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        model = new DefaultListModel<>();
        qb.getAll().forEach(model::addElement);

        JList<Question> list = new JList<>(model);
        JScrollPane sp = new JScrollPane(list);

        JTextArea qTxt = new JTextArea(4, 20);
        JTextField a = new JTextField();
        JTextField b = new JTextField();
        JTextField c = new JTextField();
        JTextField d = new JTextField();
        JComboBox<String> corr = new JComboBox<>(new String[] { "A", "B", "C", "D" });

        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.add(new JLabel("Question:"));
        form.add(new JScrollPane(qTxt));
        form.add(new JLabel("A:"));
        form.add(a);
        form.add(new JLabel("B:"));
        form.add(b);
        form.add(new JLabel("C:"));
        form.add(c);
        form.add(new JLabel("D:"));
        form.add(d);
        form.add(new JLabel("Correct:"));
        form.add(corr);

        JButton add = new JButton("Add");
        JButton upd = new JButton("Update");
        JButton del = new JButton("Delete");
        JButton back = new JButton("Back");

        add.addActionListener(e -> {
            Question q = new Question(qTxt.getText(), a.getText(), b.getText(), c.getText(), d.getText(),
                    corr.getSelectedIndex());
            qb.add(q);
            model.addElement(q);
            qb.saveToFile();
        });

        upd.addActionListener(e -> {
            int i = list.getSelectedIndex();
            if (i < 0)
                return;
            Question q = new Question(qTxt.getText(), a.getText(), b.getText(), c.getText(), d.getText(),
                    corr.getSelectedIndex());
            qb.update(i, q);
            model.set(i, q);
            qb.saveToFile();
        });

        del.addActionListener(e -> {
            int i = list.getSelectedIndex();
            if (i >= 0) {
                qb.remove(i);
                model.remove(i);
                qb.saveToFile();
            }
        });

        back.addActionListener(e -> {
            dispose();
            new LoginFrame(qb);
        });

        list.addListSelectionListener(e -> {
            int i = list.getSelectedIndex();
            if (i >= 0) {
                Question q = model.get(i);
                qTxt.setText(q.text);
                a.setText(q.opts[0]);
                b.setText(q.opts[1]);
                c.setText(q.opts[2]);
                d.setText(q.opts[3]);
                corr.setSelectedIndex(q.correctIndex);
            }
        });

        JPanel btnPanel = new JPanel();
        btnPanel.add(add);
        btnPanel.add(upd);
        btnPanel.add(del);
        btnPanel.add(back);

        add(sp, BorderLayout.WEST);
        add(form, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}

/* ------------ STUDENT DASHBOARD ------------ */
class StudentDashboard extends JFrame {
    QuestionBank qb;
    String name;

    public StudentDashboard(QuestionBank qb, String name) {
        this.qb = qb;
        this.name = name;

        setTitle("Student Dashboard");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton start = new JButton("Start Exam");
        JButton logout = new JButton("Logout");

        start.addActionListener(e -> {
            dispose();
            new ExamWindow(qb, name);
        });

        logout.addActionListener(e -> {
            dispose();
            new LoginFrame(qb);
        });

        JPanel p = new JPanel(new GridLayout(3, 1, 10, 10));
        p.setBorder(new EmptyBorder(20, 20, 20, 20));
        p.add(new JLabel("Welcome " + name, SwingConstants.CENTER));
        p.add(start);
        p.add(logout);

        add(p);
        setVisible(true);
    }
}

/* ------------ EXAM WINDOW (NO TIMER) ------------ */
class ExamWindow extends JFrame {
    QuestionBank qb;
    String student;

    ArrayList<Question> questions;
    int[] answers;
    int index = 0;

    JTextArea qArea;
    JRadioButton[] opts = new JRadioButton[4];
    ButtonGroup bg = new ButtonGroup();

    public ExamWindow(QuestionBank qb, String student) {
        this.qb = qb;
        this.student = student;

        setTitle("Exam - " + student);
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // shuffle & take all questions
        questions = new ArrayList<>(qb.getAll());
        Collections.shuffle(questions);

        answers = new int[questions.size()];
        Arrays.fill(answers, -1);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(new EmptyBorder(10, 10, 10, 10));
        add(main);

        qArea = new JTextArea();
        qArea.setEditable(false);
        qArea.setLineWrap(true);
        qArea.setFont(new Font("Serif", Font.PLAIN, 16));

        JPanel optPanel = new JPanel();
        optPanel.setLayout(new BoxLayout(optPanel, BoxLayout.Y_AXIS));

        for (int i = 0; i < 4; i++) {
            opts[i] = new JRadioButton();
            opts[i].setActionCommand(String.valueOf(i));
            bg.add(opts[i]);
            optPanel.add(opts[i]);

            int finalI = i;
            opts[i].addActionListener(e -> answers[index] = finalI);
        }

        JButton prev = new JButton("Previous");
        JButton next = new JButton("Next");
        JButton submit = new JButton("Submit Exam");

        prev.addActionListener(e -> {
            if (index > 0)
                index--;
            showQuestion();
        });

        next.addActionListener(e -> {
            if (index < questions.size() - 1)
                index++;
            showQuestion();
        });

        submit.addActionListener(e -> finishExam());

        JPanel bottom = new JPanel();
        bottom.add(prev);
        bottom.add(next);
        bottom.add(submit);

        main.add(new JScrollPane(qArea), BorderLayout.NORTH);
        main.add(optPanel, BorderLayout.CENTER);
        main.add(bottom, BorderLayout.SOUTH);

        showQuestion();
        setVisible(true);
    }

    void showQuestion() {
        Question q = questions.get(index);
        qArea.setText((index + 1) + ". " + q.text);

        bg.clearSelection();
        for (int i = 0; i < 4; i++) {
            opts[i].setText((char) ('A' + i) + ") " + q.opts[i]);
        }

        if (answers[index] != -1)
            opts[answers[index]].setSelected(true);
    }

    void finishExam() {
        int correct = 0, attempted = 0;

        for (int i = 0; i < questions.size(); i++) {
            if (answers[i] != -1)
                attempted++;
            if (answers[i] == questions.get(i).correctIndex)
                correct++;
        }

        int wrong = attempted - correct;
        double accuracy = attempted == 0 ? 0 : (correct * 100.0 / attempted);

        JOptionPane.showMessageDialog(this,
                "RESULT\n\n" +
                        "Total Questions: " + questions.size() +
                        "\nAttempted: " + attempted +
                        "\nCorrect: " + correct +
                        "\nWrong: " + wrong +
                        "\nAccuracy: " + String.format("%.2f", accuracy) + "%");

        dispose();
        new LoginFrame(qb);
    }
}
