package org.bea.webapp.cookies.services;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import java.util.Optional;

public class LoginServiceImpl implements LoginService{

    @Override
    public Optional<String> getsSesionUsername(HttpServletRequest request) {

        HttpSession session= request.getSession();

        return Optional.ofNullable((String) session.getAttribute("username"));

    }

    @Override
    public Optional<String> getsSesionPassword(HttpServletRequest request) {

        HttpSession session= request.getSession();

        return Optional.ofNullable((String) session.getAttribute("password"));

    }

}

