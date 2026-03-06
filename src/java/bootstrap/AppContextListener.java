package bootstrap;

import javax.servlet.annotation.WebListener;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import util.AppTimeUtil;

@WebListener
public class AppContextListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        java.util.TimeZone.setDefault(AppTimeUtil.getTimeZone());
        System.out.println("App started");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("App stopped");
    }
}
