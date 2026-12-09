import java.util.*;
import javax.swing.*;
import java.awt.*;

class StudentManagementGUI extends JFrame {

    private final StudentManagementSystem system;

    private final JTextArea output = new JTextArea();

    public StudentManagementGUI(StudentManagementSystem system) {

        this.system = system;

        setTitle("iCET Student Management System");

        setSize(900, 600);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        buildWindow();

        setVisible(true);
    }

    private void buildWindow() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JPanel buttons = new JPanel(new GridLayout(3, 3, 8, 8));

        JButton addStudent = new JButton("Add Student");

        JButton updateStudent = new JButton("Update Student");

        JButton viewStudent = new JButton("View Student");

        JButton deleteStudent = new JButton("Delete Student");

        JButton addBatch = new JButton("Add Batch");

        JButton updateBatch = new JButton("Update Batch");

        JButton viewBatch = new JButton("View Batch");

        JButton prf = new JButton("PRF Mark");

        JButton dbms = new JButton("DBMS Mark");

        JButton registration = new JButton("Registration Report");

        JButton eligibility = new JButton("Eligibility Report");


        buttons.add(addStudent);

        buttons.add(updateStudent);

        buttons.add(viewStudent);

        buttons.add(deleteStudent);

        buttons.add(addBatch);

        buttons.add(updateBatch);

        buttons.add(viewBatch);

        buttons.add(prf);

        buttons.add(dbms);


        output.setEditable(false);

        output.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        panel.add(buttons, BorderLayout.NORTH);

        JPanel reports = new JPanel(new GridLayout(1, 2, 8, 8));

        reports.add(registration);

        reports.add(eligibility);

        panel.add(reports, BorderLayout.SOUTH);

        panel.add(new JScrollPane(output), BorderLayout.CENTER);

        getContentPane().add(panel);


        addStudent.addActionListener(e -> addStudent());

        updateStudent.addActionListener(e -> updateStudent());

        viewStudent.addActionListener(e -> viewStudent());

        deleteStudent.addActionListener(e -> deleteStudent());

        addBatch.addActionListener(e -> addBatch());

        updateBatch.addActionListener(e -> updateBatch());

        viewBatch.addActionListener(e -> viewBatch());

        prf.addActionListener(e -> updateMark(true));

        dbms.addActionListener(e -> updateMark(false));

        registration.addActionListener(e -> registrationReport());

        eligibility.addActionListener(e -> eligibilityReport());
    }


    private String ask(String message) {

        return JOptionPane.showInputDialog(this, message);
    }




    private void addStudent() {

        try {

            String batchText = ask("Enter Batch Number");

           
            if (batchText == null)
             return;
 
            int batch = Integer.parseInt(batchText);


            if (!system.checkBacthStatus(batch)) {

                JOptionPane.showMessageDialog(this, "This Batch is already closed or does not exist");

                return;
            }


            String nic = ask("Enter NIC number");

			if (nic.length() != 12) {
				JOptionPane.showMessageDialog(this, "NIC must be exactly 12 characters!");
			} else {



            if (system.checkNIC(nic)) {

                JOptionPane.showMessageDialog(this, "This Student is already added to the system");

                return;
            }


            String name = ask("Enter Student Name");
		if (name == null) return;


            String[] modeOptions = {"PHYSICAL", "ONLINE"};

            int modeChoice = JOptionPane.showOptionDialog(
                    this,
                    "Select Lecturer Mode",
                    "Lecturer Mode",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    modeOptions,
                    modeOptions[0]
		);


            if (modeChoice == -1) return;


            int mode_Lecturer = 1;

            if (modeChoice == 1) {

                mode_Lecturer = 0;
            }


            String id = system.generateStudenID(mode_Lecturer, batch);


            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Student Registration No - " + id + "\n\nAdd this student?",
                    "Generated Student ID",
                    JOptionPane.YES_NO_OPTION
            );


            if (confirm != JOptionPane.YES_OPTION) return;


            Student s = new Student(id, nic, name, -1, -1);

            Student[] old = system.getStudents();

            Student[] next = Arrays.copyOf(old, old.length + 1);

            next[next.length - 1] = s;

            system.setStudents(next);


            output.setText(
                    "Student added successfully!\n\n"
                    + "Student Registration No : " + id + "\n"
                    + "Student Name            : " + name + "\n"
                    + "Student NIC             : " + nic + "\n"
                    + "Batch Number             : " + batch + "\n"
                    + "Lecturer Mode            : "
                    + (mode_Lecturer == 1 ? "PHYSICAL" : "ONLINE")
                    + "\n"
                    + "\nThe student is now saved in the system."
            );

        } }

        catch (Exception ex) {

            JOptionPane.showMessageDialog(this, "Invalid input");
        }
    }


    private void updateStudent() {

        String id = ask("Enter Student Registration No");

        int index = system.findStudentIndex(id);

        if (index == -1) {

            JOptionPane.showMessageDialog(this, "Invalid Registration Number!");

            return;
        }


        String[] options = {
                "Student Name",
                "Student NIC"
        };


        int choice = JOptionPane.showOptionDialog(
                this,
                "What do you want to update?",
                "Update Student",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );


        Student s = system.getStudents()[index];


        if (choice == 0) {

            s.setName(
                    ask("Enter student name to update")
            );

            output.setText(
                    "Student name updated successfully..."
            );
        }

        else if (choice == 1) {

            String nic = ask(
                    "Enter student NIC to update"
            );


            if (!system.checkNIC(nic)) {

                s.setNic(nic);

                output.setText(
                        "Student NIC updated successfully"
                );
            }

            else {

                output.setText(
                        "This student is already added to the system"
                );
            }
        }
    }


    private void viewStudent() {

        String id = ask("Enter Student Registration No");

        if (id == null) return;


        int index = system.findStudentIndex(id);

        if (index == -1) {

            output.setText(
                    "This student does not exist in the system."
            );

            return;
        }


        Student s = system.getStudents()[index];

        double gpa = 0.0;


        if (s.getPrfMark() >= 0 && s.getDbmsMark() >= 0) {

            gpa = (
                    StudentManagementSystem.calculateGPA(
                            s.getPrfMark()
                    )
                    +
                    StudentManagementSystem.calculateGPA(
                            s.getDbmsMark()
                    )
            ) / 2.0;
        }


        output.setText(
                "Student Details\n"
                + "----------------------------------------\n"
                + "Registration No : " + s.getRegNo() + "\n"
                + "Student Name    : " + s.getName() + "\n"
                + "Student NIC     : " + s.getNic() + "\n"
                + "PRF Marks       : " + markText(s.getPrfMark()) + "\n"
                + "DBMS Marks      : " + markText(s.getDbmsMark()) + "\n"
                + "GPA             : " + gpa
        );
    }


    private String markText(int mark) {

        if (mark == -1) return "Absent";

        if (mark == -2) return "Not conducted";

        return String.valueOf(mark);
    }


    private void deleteStudent() {

        String id = ask("Enter Student Registration No");

        int index = system.findStudentIndex(id);

        if (index == -1) {

            output.setText(
                    "This student does not exist in the system"
            );

            return;
        }


        if (
                JOptionPane.showConfirmDialog(
                        this,
                        "Delete this student profile?",
                        "Confirm",
                        JOptionPane.YES_NO_OPTION
                )
                == JOptionPane.YES_OPTION
        ) {

            Student[] old = system.getStudents();

            Student[] next = new Student[old.length - 1];


            for (
                    int i = 0, j = 0;
                    i < old.length;
                    i++
            ) {

                if (i != index) {

                    next[j++] = old[i];
                }
            }


            system.setStudents(next);

            output.setText(
                    "Student was successfully deleted from the system"
            );
        }
    }


    private void addBatch() {

        try {

            int number = Integer.parseInt(
                    ask("Enter Batch No")
            );


            if (system.findBatchIndex(number) != -1) {

                output.setText(
                        "This batch already exists."
                );

                return;
            }


            Batch[] old = system.getBatches();

            Batch[] next = Arrays.copyOf(
                    old,
                    old.length + 1
            );


            next[next.length - 1] =
                    new Batch(
                            number,
                            StudentManagementSystem.ENROLLMENTOPEN
                    );

            system.setBatches(next);


            output.setText(
                    "Batch was successfully added to system."
            );
        }

        catch (Exception ex) {

            output.setText(
                    "Invalid input"
            );
        }
    }


    private void updateBatch() {

        try {

            int number = Integer.parseInt(
                    ask("Enter Batch Number")
            );

            int index = system.findBatchIndex(number);

            if (index == -1) {

                output.setText(
                        "Batch not found."
                );

                return;
            }


            int newNumber = Integer.parseInt(
                    ask("Enter new Batch Number")
            );


            int status = Integer.parseInt(
                    ask("Enter status (1-OPEN, 0-CLOSED)")
            );


            Batch b = system.getBatches()[index];

            b.setBatchNumber(newNumber);

            b.setStatus(status);


            output.setText(
                    "Batch successfully updated."
            );
        }

        catch (Exception ex) {

            output.setText(
                    "Invalid input"
            );
        }
    }


    private void viewBatch() {

        try {

            int number = Integer.parseInt(
                    ask("Enter Batch No")
            );


            int index = system.findBatchIndex(number);

            if (index == -1) {

                output.setText(
                        "Batch not found."
                );

                return;
            }


            int count = 0;


            for (Student s : system.getStudents()) {

                if (
                        s.getRegNo().contains(
                                "" + number
                        )
                ) {

                    count++;
                }
            }


            Batch b = system.getBatches()[index];


            output.setText(
                    "Batch No : "
                    + b.getBatchNumber()
                    + "\nStudent Count : "
                    + count
                    + "\nStatus : "
                    + (
                            b.getStatus() == 1
                            ? "ENROLLMENTOPEN"
                            : "ENROLLMENTCLOSED"
                    )
            );
        }

        catch (Exception ex) {

            output.setText(
                    "Invalid input"
            );
        }
    }


    private void updateMark(boolean isPrf) {

        try {

            String id = ask(
                    "Enter Student Registration NO"
            );


            int index = system.findStudentIndex(id);


            if (index == -1) {

                output.setText(
                        "Student not found."
                );

                return;
            }


            int mark = Integer.parseInt(
                    ask(
                            "Enter new "
                            + (isPrf ? "PRF" : "DBMS")
                            + " Mark"
                    )
            );


            if (isPrf) {

                system.getStudents()[index].setPrfMark(mark);
            }

            else {

                system.getStudents()[index].setDbmsMark(mark);
            }


            output.setText(
                    "Student successfully updated."
            );
        }

        catch (Exception ex) {

            output.setText(
                    "Invalid input"
            );
        }
    }


    private void registrationReport() {

        StringBuilder text = new StringBuilder();


        text.append(
                String.format(
                        "%-4s %-15s %-25s %-15s %-12s %-12s%n",
                        "No",
                        "Registration No",
                        "Student Name",
                        "NIC",
                        "PRF Marks",
                        "DBMS Marks"
                )
        );


        for (
                int i = 0;
                i < system.getStudents().length;
                i++
        ) {

            Student s = system.getStudents()[i];


            text.append(
                    String.format(
                            "%-4s %-15s %-25s %-15s %-12s %-12s%n",
                            i + 1,
                            s.getRegNo(),
                            s.getName(),
                            s.getNic(),
                            s.getPrfMark(),
                            s.getDbmsMark()
                    )
            );
        }


        output.setText(
                text.toString()
        );
    }


    private void eligibilityReport() {

        StringBuilder text = new StringBuilder();


        text.append(
                String.format(
                        "%-4s %-15s %-25s %-15s %-12s %-12s %-12s%n",
                        "No",
                        "Registration No",
                        "Student Name",
                        "NIC",
                        "PRF Marks",
                        "DBMS Marks",
                        "GPA"
                )
        );


        int count = 1;


        for (Student s : system.getStudents()) {

            if (
                    s.getPrfMark() == -1
                    ||
                    s.getDbmsMark() == -1
            ) {

                continue;
            }


            double gpa = StudentManagementSystem.calculateGPA(
                    (s.getPrfMark() + s.getDbmsMark()) / 2.0
            );


            if (
                    gpa > 3.25
                    &&
                    s.getPrfMark() > 50
                    &&
                    s.getDbmsMark() > 50
            ) {

                text.append(
                        String.format(
                                "%-4s %-15s %-25s %-15s %-12s %-12s %-12.2f%n",
                                count++,
                                s.getRegNo(),
                                s.getName(),
                                s.getNic(),
                                s.getPrfMark(),
                                s.getDbmsMark(),
                                gpa
                        )
                );
            }
        }


        output.setText(
                text.toString()
        );
    }
}
