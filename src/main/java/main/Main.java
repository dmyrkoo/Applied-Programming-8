// Main.java
package main;

import commands.*;
import model.Potiag;
import services.SkladService;
import utils.FileManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    private final List<Command> commands = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);
    private final SkladService service;

    public Main() {
        Potiag potiag = new Potiag("Lviv-Kyiv Express");
        service = new SkladService(potiag);

        if (FileManager.fileExists()) {
            System.out.println("📂 Знайдено збережені дані. Завантажую...");
            logger.info("Znaideno fail zberezhenykh danykh. Rozpochato zavantazhennia.");
            try {
                logger.info("Pochatok chytannia z failu...");
                service.zavantazhytyZFile();
                logger.info("Dani uspishno zavantazheno z failu.");
            } catch (Exception e) {
                logger.error("Pomylka chytannia failu", e);
                System.err.println("Помилка завантаження даних: " + e.getMessage());
            }
        }

        commands.add(new AddVagonCommand(service));
        commands.add(new ShowSkladCommand(service));
        commands.add(new SortVagonsCommand(service));
        commands.add(new DeleteVagonCommand(service));
        commands.add(new EditVagonCommand(service));
        commands.add(new CalculatePasazhyryCommand(service));
        commands.add(new CalculateBagazhCommand(service));
        commands.add(new FindVagonCommand(service));
        commands.add(new SaveToFileCommand(service));
        commands.add(new LoadFromFileCommand(service));
        commands.add(new ExitCommand(service));
        // Команда для симуляції критичної помилки (тест email-сповіщень)
        commands.add(new SymuliuvatyPomylkuCommand());
        
        logger.info("Systemu iniitsializovano. Zarejestrovano {} komand.", commands.size());
    }

    public void run() {
        logger.info("Zapusk prohramy 'Upravlinnia potiahom'");
        System.out.println("[INFO] Запуск програми 'Управління потягом'");
        printWelcome();

        while (true) {
            printMenu();
            System.out.print("Ваш вибір: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("0")) {
                executeCommand("0");
                System.out.println("Зберігаю дані...");
                logger.info("Korystuvach initsiiuvav zavershennia prohramy. Zberezhennia danykh.");
                try {
                    logger.info("Pochatok zapysu u fail...");
                    service.zberegtyUFile();
                    logger.info("Dani uspishno zberezeno.");
                } catch (Exception e) {
                    logger.error("Pomylka zapysu failu", e);
                    System.err.println("[ERROR] Помилка під час збереження даних при завершенні програми: " + e.getMessage());
                }
                logger.info("Prohrama zavershena.");
                break;
            }

            executeCommand(choice);
            waitForEnter();
        }
    }

    private void printWelcome() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║   СИСТЕМА УПРАВЛІННЯ РУХОМИМ СКЛАДОМ ПОТЯГА      ║");
        System.out.println("║              Лабораторна робота № 6               ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.println();
    }

    private void printMenu() {
        System.out.println("\n┌────────────────────────────────────────────────────┐");
        System.out.println("│          МЕНЮ КЕРУВАННЯ ПОТЯГОМ                    │");
        System.out.println("└────────────────────────────────────────────────────┘");
        for (Command cmd : commands) {
            System.out.println("  " + cmd.getDescription());
        }
        System.out.println("────────────────────────────────────────────────────");
    }

    private void executeCommand(String choice) {
        for (Command cmd : commands) {
            if (cmd.getDescription().startsWith(choice + ".")) {
                logger.info("Vykonannia komandy: {}", choice);
                System.out.println("[INFO] Виконання команди: " + choice);
                try {
                    cmd.execute();
                    logger.debug("Komandu {} vykonano uspishno.", choice);
                } catch (Exception e) {
                    logger.error("Pomylka pid chas vykonannia komandy: " + choice, e);
                    System.err.println("[ERROR] Помилка під час виконання команди: " + choice + " - " + e.getMessage());
                    System.out.println("Сталася помилка при виконанні команди: " + e.getMessage());
                }
                return;
            }
        }
        logger.warn("Nevirnyi vybir korystuvacha: '{}'", choice);
        System.out.println("Невірний вибір!");
    }

    private void waitForEnter() {
        System.out.println("\n[Натисніть Enter для продовження...]");
        scanner.nextLine();
    }

    public static void main(String[] args) {
        new Main().run();
    }
}