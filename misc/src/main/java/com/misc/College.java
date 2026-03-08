import java.util.*;

class ExamManager {

    private Map<String, LinkedHashMap<String, Integer>> studentRecords = new HashMap<>();
    private Map<String, LinkedHashMap<String, Integer>> subjectRecords = new HashMap<>();

    public int addRecord(String studentId, String subject, int marks) {
        studentRecords.putIfAbsent(studentId, new LinkedHashMap<>());
        subjectRecords.putIfAbsent(subject, new LinkedHashMap<>());

        LinkedHashMap<String, Integer> subjects = studentRecords.get(studentId);

        if (subjects.containsKey(subject)) {
            if (marks > subjects.get(subject)) {
                subjects.put(subject, marks);
                subjectRecords.get(subject).put(studentId, marks);
            }
        } else {
            subjects.put(subject, marks);
            subjectRecords.get(subject).put(studentId, marks);
        }
        return 1;
    }

    public int removeRecord(String studentId, String subject) {
        if (!studentRecords.containsKey(studentId)) return 0;

        LinkedHashMap<String, Integer> subjects = studentRecords.get(studentId);
        if (!subjects.containsKey(subject)) return 0;

        subjects.remove(subject);
        subjectRecords.get(subject).remove(studentId);

        if (subjectRecords.get(subject).isEmpty())
            subjectRecords.remove(subject);

        if (subjects.isEmpty())
            studentRecords.remove(studentId);

        return 1;
    }

    public String getTopScorer(String subject) {
        if (!subjectRecords.containsKey(subject) || subjectRecords.get(subject).isEmpty())
            return "No Records";

        LinkedHashMap<String, Integer> records = subjectRecords.get(subject);
        int max = Collections.max(records.values());

        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> entry : records.entrySet()) {
            if (entry.getValue() == max) {
                sb.append(entry.getKey()).append(" ").append(max).append("\n");
            }
        }
        return sb.toString().trim();
    }

    public String getResult() {
        if (studentRecords.isEmpty())
            return "No Students";

        List<String> students = new ArrayList<>(studentRecords.keySet());
        Collections.sort(students);

        StringBuilder sb = new StringBuilder();
        for (String student : students) {
            LinkedHashMap<String, Integer> subjects = studentRecords.get(student);
            int sum = 0;
            for (int marks : subjects.values())
                sum += marks;

            double avg = (double) sum / subjects.size();
            sb.append(student)
              .append(" ")
              .append(String.format("%.2f", avg))
              .append("\n");
        }

        return sb.toString().trim();
    }

    public int processCommands(Scanner sc) {
        int N = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < N; i++) {
            String line = sc.nextLine();
            String[] parts = line.split(" ");

            switch (parts[0]) {
                case "ADD":
                    addRecord(parts[1], parts[2], Integer.parseInt(parts[3]));
                    break;

                case "REMOVE":
                    removeRecord(parts[1], parts[2]);
                    break;

                case "TOP":
                    System.out.println(getTopScorer(parts[1]));
                    break;

                case "RESULT":
                    System.out.println(getResult());
                    break;
            }
        }
        return 1;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExamManager manager = new ExamManager();
        manager.processCommands(sc);
        sc.close();
    }
}