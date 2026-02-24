package com.acme.nuxeo.filter;

import java.io.IOException;
import java.security.Principal;
import java.util.Arrays;
import java.util.List;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.nuxeo.ecm.platform.usermanager.UserManager;
import org.nuxeo.runtime.api.Framework;

public class RestApiAutomationFilter implements Filter {

    private static final Logger LOGGER = LogManager.getLogger();
    private static final String RESTRICTED_GROUP_PROP = "org.nuxeo.restapi.workflow.restricted-group";

    protected List<String> urlsContain = Arrays.asList(
            "/@op/KM.PublishDocument",
            "/@op/Document.GetKmNuxeoExtendedPropertiesOperation",
            "/automation/KM.PublishDocument",
            "/automation/Document.GetKmNuxeoExtendedPropertiesOperation");

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        Principal principal = httpRequest.getUserPrincipal();
        LOGGER.debug("<doFilter> {} {} {}", principal, httpRequest.getServletPath(), httpRequest.getRequestURI());
        String restrictedGroup = Framework.getProperty(RESTRICTED_GROUP_PROP, "restricted-worklow-api-group");
        UserManager um = Framework.getService(UserManager.class);
        if (!restrictedGroup.isBlank() && principal != null && um.getPrincipal(principal.getName()).getGroups().contains(restrictedGroup)) {
            LOGGER.debug("<doFilter>  User in restricted group {}", restrictedGroup);
            if ( !urlsContain.stream().anyMatch(s -> httpRequest.getRequestURI().contains(s)) ) {
                LOGGER.debug("<doFilter>  Restricted URI {} for user {}", httpRequest.getRequestURI(), principal.getName());
                httpResponse.setStatus(HttpServletResponse.SC_FORBIDDEN);
                return;
            }
        }
        chain.doFilter(request, response);
    }

}
