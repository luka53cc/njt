/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fon.si.njt.web.web.klk.config;

import fon.si.njt.web.web.klk.action.AbsAction;
import fon.si.njt.web.web.klk.action.impl.AddAction;
import fon.si.njt.web.web.klk.action.impl.EditAction;
import fon.si.njt.web.web.klk.action.impl.LoginAction;
import fon.si.njt.web.web.klk.action.impl.LogoutAction;
import fon.si.njt.web.web.klk.action.impl.TaskAction;
import org.springframework.context.annotation.Bean;

/**
 *
 * @author Luka
 */
public class AppConfig {

    public AppConfig() {
    }
    
    @Bean(value = "loginAction")
    public AbsAction loginAction(){
        return new LoginAction();
    }
    @Bean(value = "logoutAction")
    public AbsAction logoutAction(){
        return new LogoutAction();
    }
    @Bean(value = "addAction")
    public AbsAction addAction(){
        return new AddAction();
    }
    @Bean(value = "editAction")
    public AbsAction editAction(){
        return new EditAction();
    }
    @Bean(value = "taskAction")
    public AbsAction taskAction(){
        return new TaskAction();
    }
    
    
    
}
