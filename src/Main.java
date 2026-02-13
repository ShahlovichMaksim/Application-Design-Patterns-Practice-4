import java.util.Scanner;
interface Document{
    void open();
}

class Report implements Document {
    @Override
    public void open() {
        System.out.println("Открыт отчет (Report).");
    }
}

// Класс "Resume"
class Resume implements Document {
    @Override
    public void open() {
        System.out.println("Открыто резюме (Resume).");
    }
}

// Класс "Letter"
class Letter implements Document {
    @Override
    public void open() {
        System.out.println("Открыто письмо (Letter).");
    }
}

// Новый класс "Invoice"
class Invoice implements Document {
    @Override
    public void open() {
        System.out.println("Открыт счет (Invoice).");
    }
}

// Абстрактный создатель документов
abstract class DocumentCreator {
    public abstract Document createDocument();
}

class ReportCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new Report();
    }
}

// Создатель резюме
class ResumeCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new Resume();
    }
}

// Создатель письма
class LetterCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new Letter();
    }
}

// Создатель счета
class InvoiceCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new Invoice();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Выберите тип документа:");
        System.out.println("1. Отчет (Report)");
        System.out.println("2. Резюме (Resume)");
        System.out.println("3. Письмо (Letter)");
        System.out.println("4. Счет (Invoice)");
        System.out.print("Введите номер типа документа: ");

        int choice = 0;
        while (true) {
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
                if (choice >= 1 && choice <= 4) {
                    break;
                }
            } else {
                scanner.nextLine();
            }
            System.out.print("Пожалуйста, введите корректный номер (1-4): ");
        }
        DocumentCreator creator = null;

        switch (choice) {
            case 1:
                creator = new ReportCreator();
                break;
            case 2:
                creator = new ResumeCreator();
                break;
            case 3:
                creator = new LetterCreator();
                break;
            case 4:
                creator = new InvoiceCreator();
                break;
            default:
                System.out.println("Неизвестный тип документа!");
        }

        if (creator != null) {
            Document doc = creator.createDocument();
            doc.open();
        }
        scanner.close();
    }
}