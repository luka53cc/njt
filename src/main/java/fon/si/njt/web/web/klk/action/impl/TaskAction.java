/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fon.si.njt.web.web.klk.action.impl;

import fon.si.njt.web.web.klk.action.AbsAction;
import fon.si.njt.web.web.klk.dto.Status;
import fon.si.njt.web.web.klk.dto.Task;
import fon.si.njt.web.web.klk.dto.User;
import jakarta.servlet.http.HttpServletRequest;

/**
 *
 * @author Luka
 */
public class TaskAction extends AbsAction{

    @Override
    public String execute(HttpServletRequest request) {
        String path = request.getPathInfo();
        String page="/WEB-INF/main.jsp";
        User user = (User) request.getSession().getAttribute("user");
        if (user==null) {
            return "/login.jsp";
        }
        
        
        if (path.startsWith("/izmeni")) {
            String[] delovi = path.split("/");
            String naziv = delovi[delovi.length-1];
            Task selected=new Task();
            for (Task task : user.getTasks()) {
                if (task.getNaziv().equals(naziv)) {
                    selected=task;
                    page="/WEB-INF/pages/izmeni.jsp";
                    break;
                }
            }
            request.getSession(true).setAttribute("task", selected);
            
            
        }else if (path.startsWith("/obrisi")) {
            String[] delovi = path.split("/");
            String naziv = delovi[delovi.length-1];
            for (Task task : user.getTasks()) {
                if (task.getNaziv().equals(naziv)) {
                    user.getTasks().remove(task);
                    break;
                }
            }
            page="/WEB-INF/main.jsp";
            
        }else if (path.startsWith("/promeni-status")) {
            String[] delovi = path.split("/");
            String naziv = delovi[delovi.length-1];
            for (Task task : user.getTasks()) {
                if (task.getNaziv().equals(naziv)) {
                    if (task.getStatus().equals(Status.AKTIVAN)) {
                        task.setStatus(Status.ZAVRSEN);
                    }else task.setStatus(Status.AKTIVAN);
                    break;
                }
            }
            page="/WEB-INF/main.jsp";
                    
        }else if(path.startsWith("/add")){
            page="/WEB-INF/pages/dodajNov.jsp";
        }

        return page;
    }
    
}
