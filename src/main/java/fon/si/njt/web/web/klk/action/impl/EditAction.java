/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fon.si.njt.web.web.klk.action.impl;

import fon.si.njt.web.web.klk.action.AbsAction;
import fon.si.njt.web.web.klk.dto.Task;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

/**
 *
 * @author Luka
 */
public class EditAction extends AbsAction{

    @Override
    public String execute(HttpServletRequest request) {
        String naziv = request.getParameter("naziv");
        String opis = request.getParameter("opis");
        
        HttpSession session = request.getSession(true);
        Task task = (Task) session.getAttribute("task");
        task.setNaziv(naziv);
        task.setOpis(opis);    
        return "";
    }
    
}
