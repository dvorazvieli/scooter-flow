package com.example.scooterflow.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtils jwtUtils;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // 1. חילוץ הטוקן מה-Header של הבקשה
        String headerAuth = request.getHeader("Authorization");
        System.out.println("=== AUTH HEADER: " + headerAuth + " | PATH: " + request.getRequestURI());

        System.out.println("DEBUG AUTH HEADER: " + headerAuth);


        if (headerAuth != null && headerAuth.startsWith("Bearer ")) {
            String token = headerAuth.substring(7);

            // 2. בדיקה אם הטוקן תקין באמצעות ה-Utils
            if (jwtUtils.validateToken(token)) {
                String username = jwtUtils.getUsernameFromToken(token);

                // 3. יצירת אובייקט האימות עם רשימת הרשאות ריקה (ArrayList)
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(username, null, new ArrayList<>());

                // חיבור פרטי הבקשה (כמו IP ו-Session) לאובייקט האימות
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // עדכון ה-SecurityContext שהמשתמש מזוהה ומורשה
                SecurityContextHolder.getContext().setAuthentication(authentication);
                System.out.println("Token is valid for user: " + username);
                // הדפסת בדיקה ללוגים של ה-Java
                System.out.println("DEBUG: User " + username + " successfully authenticated via JWT");
            } else {
                System.out.println("DEBUG: JWT Token validation failed");
            }
        }

        filterChain.doFilter(request, response);
    }
}