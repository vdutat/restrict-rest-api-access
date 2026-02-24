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


public class RestApiWorkflowFilter implements Filter {
    
    private static final Logger LOGGER = LogManager.getLogger();
    private static final String RESTRICTED_GROUP_PROP = "org.nuxeo.restapi.workflow.restricted-group";
    private static final String AUTOMATION_URI = "/automation/";
    
    protected List<String> urlsContain = Arrays.asList("/api/v1/workflow", "/api/v1/task");
    protected List<String> urlsEndWith = Arrays.asList("/@task", "/@workflow");
    protected List<String> automationUrlsContain = Arrays.asList(
            "Context.StartWorkflow",
            "WorkflowInstance.Cancel",
            "WorkflowTask.Complete", "Workflow.CompleteTaskOperation",
            "cancelWorkflow",
            "WorkflowTask.Complete", "Workflow.CompleteTaskOperation",
            "Task.Create` `Workflow.CreateTask",
            "Workflow.GetOpenTasks", "Context.GetOpenTasks",
            "Context.GetTaskNames",
            "Task.GetAssigned", "Workflow.GetTask",
            "notifyInitiatorEndOfWorkflow",
            "Workflow.ResumeNode", "Workflow.ResumeNodeOperation",
            "Workflow.SetNodeVariable", "Context.SetWorkflowNodeVar",
            "Context.SetWorkflowVar",
            "Context.StartWorkflow",
            "terminateWorkflow",
            "Workflow.UserTaskPageProvider");

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        Principal principal = httpRequest.getUserPrincipal();
        LOGGER.info("<doFilter> {} {} {}", principal, httpRequest.getServletPath(), httpRequest.getRequestURI());
        String restrictedGroup = Framework.getProperty(RESTRICTED_GROUP_PROP);
        restrictedGroup = "restricted-worklow-api-group";
        UserManager um = Framework.getService(UserManager.class);
        if (!restrictedGroup.isBlank() && principal != null && um.getPrincipal(principal.getName()).getGroups().contains(restrictedGroup)) {
            LOGGER.info("<doFilter>  User in restricted group {}", restrictedGroup);
            if (httpRequest.getRequestURI().contains(AUTOMATION_URI)) {
                if (!automationUrlsContain.stream().anyMatch(s -> httpRequest.getRequestURI().contains(s))
                        ) {
                    LOGGER.info("<doFilter>  1. Restricted URI {} for user {}", httpRequest.getRequestURI(), principal.getName());
                    httpResponse.setStatus(HttpServletResponse.SC_FORBIDDEN);
                    return;
                }
            } else {
                if (!urlsContain.stream().anyMatch(s -> httpRequest.getRequestURI().contains(s))
                        && !urlsEndWith.stream().anyMatch(s -> httpRequest.getRequestURI().endsWith(s))
                        ) {
                    LOGGER.info("<doFilter>  2. Restricted URI {} for user {}", httpRequest.getRequestURI(), principal.getName());
                    httpResponse.setStatus(HttpServletResponse.SC_FORBIDDEN);
                    return;
                }
                
            }
        }
        chain.doFilter(request, response);
    }

}
