/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fon.si.njt.web.web.klk.action.impl;

import fon.si.njt.web.web.klk.action.AbsAction;
import fon.si.njt.web.web.klk.dto.Online;
import fon.si.njt.web.web.klk.dto.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.util.List;

/**
 *
 * @author Luka
 */
public class LoginAction extends AbsAction{

    @Override
    public String execute(HttpServletRequest request) {
        String username= request.getParameter("username");
        String password = request.getParameter("password");
        
        List<User> users = (List<User>) request.getServletContext().getAttribute("users");
        String page="/login.jsp";
        String greska = "Greska, korisnik ne postoji!";
        for (User user : users) {
            if (username.equals(user.getUsername())&& password.equals(user.getPassword())){
                if (user.getOnline().equals(Online.ONLINE)) {
                    greska="Vec je ulogovan!";
                    break;
                }
                user.setOnline(Online.ONLINE);
                HttpSession session = request.getSession(true);
                session.setAttribute("user", user);
                page="/WEB-INF/main.jsp";
                greska="";
                break;
            }
        }
        request.setAttribute("greska", greska);    
        return page;
    }
    
}
