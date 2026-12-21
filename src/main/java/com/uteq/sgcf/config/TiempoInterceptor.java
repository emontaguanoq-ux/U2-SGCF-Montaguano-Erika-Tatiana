
package com.uteq.sgcf.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class TiempoInterceptor implements HandlerInterceptor {

    private static final String TIEMPO_INICIO = "tiempoInicio";

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) {

        request.setAttribute(TIEMPO_INICIO, System.currentTimeMillis());

        return true;
    }

    @Override
    public void afterCompletion(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            Exception ex) {

        long inicio = (long) request.getAttribute(TIEMPO_INICIO);
        long fin = System.currentTimeMillis();
        long tiempoTotal = fin - inicio;

        System.out.println("======= INTERCEPTOR =======");
        System.out.println("URL: " + request.getRequestURL());
        System.out.println("Tiempo de procesamiento: "
                + tiempoTotal + " milisegundos");
        System.out.println("===========================");
    }
}
