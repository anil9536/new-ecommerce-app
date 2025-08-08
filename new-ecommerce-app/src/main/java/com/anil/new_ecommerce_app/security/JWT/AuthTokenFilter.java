package com.anil.new_ecommerce_app.security.JWT;

import com.anil.new_ecommerce_app.security.service.UserDetailsImpl;
import com.anil.new_ecommerce_app.security.service.UserDetailsServiceImpl;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Component
public class AuthTokenFilter extends OncePerRequestFilter
{
    @Autowired
    JWTUtils jwtUtils;

    @Autowired
    UserDetailsServiceImpl userDetailsService;

    Logger logger = LoggerFactory.getLogger(AuthTokenFilter.class);
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
    logger.debug("AuthToken Token Filter Called for URI: {}",request.getRequestURI());
    try {
        String jwt = parseJWT(request);
        if(jwt != null && jwtUtils.validateToken(jwt))
        {
            String userName = jwtUtils.getUsernameFromToken(jwt);
            UserDetails userDetails =  userDetailsService.loadUserByUsername(userName);
            UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(
                    userDetails,null,userDetails.getAuthorities()
            );
            usernamePasswordAuthenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
        }
    } catch (Exception e) {
        logger.error("Cannot set user authentication: {}", e);
    }
        filterChain.doFilter(request, response);
    }

    private String parseJWT(HttpServletRequest request)
    {
        String jwt = jwtUtils.getJwtFromHeader(request);
        logger.debug("AuthTokenFilter :{}",jwt);
        return jwt;
    }
}
