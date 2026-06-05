/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/ServletListener.java to edit this template
 */
package fon.si.njt.web.web.klk.listener;

import fon.si.njt.web.web.klk.config.AppConfig;
import fon.si.njt.web.web.klk.dto.Online;
import fon.si.njt.web.web.klk.dto.Status;
import fon.si.njt.web.web.klk.dto.Task;
import fon.si.njt.web.web.klk.dto.User;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Web application lifecycle listener.
 *
 * @author Luka
 */
public class ServletContext implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        
        //application context
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(AppConfig.class);
        sce.getServletContext().setAttribute("applicationContext", applicationContext);
        
        List<User> users=new ArrayList<>();
        
        List<Task> tasks1=new ArrayList<>();
        tasks1.add(new Task("t1", "t", LocalDateTime.now(), Status.AKTIVAN));
        tasks1.add(new Task("t2", "tt", LocalDateTime.now(), Status.AKTIVAN));
        tasks1.add(new Task("t3", "ttt", LocalDateTime.now(), Status.AKTIVAN));
        
        users.add(new User("u1", "p1", tasks1, Online.OFFLINE));
        
        List<Task> tasks2=new ArrayList<>();
        tasks2.add(new Task("t21", "t", LocalDateTime.now(), Status.AKTIVAN));
        tasks2.add(new Task("t22", "tttttt", LocalDateTime.now(), Status.AKTIVAN));
        tasks2.add(new Task("t23", "thgfdshgfd", LocalDateTime.now(), Status.AKTIVAN));
        
        users.add(new User("u2", "p2", tasks2, Online.OFFLINE));
        
        sce.getServletContext().setAttribute("users", users);
        
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
    }
}
