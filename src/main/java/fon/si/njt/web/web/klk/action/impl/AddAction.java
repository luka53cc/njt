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
import java.time.LocalDateTime;

/**
 *
 * @author Luka
 */
public class AddAction extends AbsAction{

    @Override
    public String execute(HttpServletRequest request) {
        String naziv=request.getParameter("naziv");
        String opis=request.getParameter("opis");
        
        Task t = new Task(naziv, opis, LocalDateTime.now(), Status.AKTIVAN);
        
        User user=(User) request.getSession().getAttribute("user");
        user.getTasks().add(t);
        return "";
    }
    
}
