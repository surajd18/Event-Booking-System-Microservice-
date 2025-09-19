//package com.suraj.user_service.config;
//
//import com.google.firebase.auth.FirebaseAuth;
//import com.google.firebase.auth.FirebaseToken;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.context.SecurityContext;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//import java.util.Collections;
//
//@Component
//public class FirebaseFilter extends OncePerRequestFilter {
//
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//        System.out.println("In filter of firebase");
//        // Check if already authenticated
//        if (SecurityContextHolder.getContext().getAuthentication() != null &&
//                SecurityContextHolder.getContext().getAuthentication().isAuthenticated()) {
//            System.out.println("User already authenticated");
//            filterChain.doFilter(request, response);
//            return;
//        }
//
//        String path = request.getRequestURI();
//        // Skip Firebase auth for public endpoints
//        if (path.equals("/user/register") || path.equals("/user/login")) {
//            filterChain.doFilter(request, response);
//            return;
//        }
//
//        String authHeader = request.getHeader("Authorization");
//
//        if (authHeader != null && authHeader.startsWith("Bearer ")) {
//            String token = authHeader.substring(7);
//            try {
//                FirebaseToken decodedToken = FirebaseAuth.getInstance().verifyIdToken(token);
//                request.setAttribute("firebaseUser", decodedToken.getUid());
//                String uid = decodedToken.getUid();
//
//                UsernamePasswordAuthenticationToken authentication =
//                        new UsernamePasswordAuthenticationToken(uid,null,
//                        Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER")));
//                SecurityContextHolder.getContext().setAuthentication(authentication);
//                // IMPORTANT: Continue the filter chain after successful verification
//                filterChain.doFilter(request, response);
//                return;
//
//            } catch (Exception e) {
//                System.out.println("Token verification failed: " + e.getMessage());
//                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//                response.getWriter().write("Invalid token");
//                return;
//            }
//        }
//
//        // No token provided for protected endpoint
//        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//        response.getWriter().write("Authorization header required");
//    }
//}
