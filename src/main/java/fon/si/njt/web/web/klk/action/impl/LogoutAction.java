/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fon.si.njt.web.web.klk.action.impl;

import fon.si.njt.web.web.klk.action.AbsAction;
import fon.si.njt.web.web.klk.dto.Online;
import fon.si.njt.web.web.klk.dto.User;
import jakarta.servlet.http.HttpServletRequest;

/**
 *
 * @author Luka
 */
public class LogoutAction extends AbsAction{

    @Override
    public String execute(HttpServletRequest request) {
        User user = (User) request.getSession().getAttribute("user");
        user.setOnline(Online.OFFLINE);
        request.getSession().invalidate();
        return "";
    }
    
}
