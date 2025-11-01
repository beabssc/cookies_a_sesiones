package org.bea.webapp.cookies.services;

import jakarta.servlet.http.HttpServletRequest;

import java.util.Optional;

public interface LoginService {

Optional<String> getsSesionUsername (HttpServletRequest request);

Optional<String> getsSesionPassword (HttpServletRequest request);


}
