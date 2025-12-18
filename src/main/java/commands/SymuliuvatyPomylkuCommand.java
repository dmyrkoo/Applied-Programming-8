// SymuliuvatyPomylkuCommand.java
package commands;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Команда для симуляції критичної помилки.
 * Використовується для демонстрації надсилання email-сповіщень через Log4j2 SMTP Appender.
 */
public class SymuliuvatyPomylkuCommand implements Command {
    private static final Logger logger = LogManager.getLogger(SymuliuvatyPomylkuCommand.class);

    @Override
    public void execute() {
        // Логування інформаційного повідомлення (транслітерація)
        logger.info("Administrator zapustyv symuliatsiiu krytychnoi pomylky.");
        
        // Логування помилки - це активує SMTP Appender і надішле email
        logger.error("ТЕСТОВА ПОМИЛКА: Це симуляція критичного збою для перевірки надсилання пошти.");
        
        // Вивід у консоль українською
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║  ⚠️  СИМУЛЯЦІЯ КРИТИЧНОЇ ПОМИЛКИ                                ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║  Критичну помилку симульовано.                                 ║");
        System.out.println("║  Перевірте вашу електронну пошту та лог-файл (logs/app.log).   ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
    }

    @Override
    public String getDescription() {
        return "99. Симулювати критичну помилку (тест email)";
    }
}

