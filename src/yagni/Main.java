package yagni;

public class Main {
    public static void main(String[] args) {

        // Пример 1: Используем только нужные данные пользователя
        User user = new User("Aigerim", "aigerim@example.com");
        user.saveToDatabase();

        // Пример 2: Простое чтение файла без ненужных параметров
        FileReader fileReader = new FileReader();
        String content = fileReader.readFile("data.txt");
        System.out.println("File content: " + content);

        // Пример 3: Генерация только нужного отчета
        ReportGenerator reportGenerator = new ReportGenerator();
        reportGenerator.generatePdfReport();
    }
}
