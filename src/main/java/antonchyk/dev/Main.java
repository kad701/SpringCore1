package antonchyk.dev;

import antonchyk.dev.config.AppConfig;
import antonchyk.dev.menu.OperationConsoleListener;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        OperationConsoleListener listener = context.getBean(OperationConsoleListener.class);
        listener.runMenu();
    }
}
