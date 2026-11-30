package ru.academits.HelloWorldServletAnnotaion;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.Serial;
import java.util.Collections;
import java.util.Enumeration;

@WebServlet(
        value = "/servlet1",
        initParams = {
                @WebInitParam(name = "servletName1", value = "value1"),
                @WebInitParam(name = "servletName2", value = "value2")
        }
)
public class HelloWorldServletAnn extends HttpServlet {
    @Serial
    private static final long serialVersionUID = 324L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");

        StringBuilder initParamsTable = new StringBuilder();

        initParamsTable.append("""
                <table border="1">
                   <thead>
                     <tr>
                       <th>Param Name</th>
                       <th>Value</th>
                     </tr>
                   </thead>
                   <tbody>
                """);

        Enumeration<String> paramNames = getInitParameterNames();

        for (String name : Collections.list(paramNames)) {
            String value = getInitParameter(name);

            initParamsTable.append("""
                    <tr>
                      <td>%s</td>
                      <td>%s</td>
                    </tr>
                    """.formatted(name, value));
        }

        for (String name : Collections.list(getServletContext().getInitParameterNames())) {
            String value = getServletContext().getInitParameter(name);

            initParamsTable.append("""
                    <tr>
                      <td>%s</td>
                      <td>%s</td>
                    </tr>
                    """.formatted(name, value));
        }

        initParamsTable.append("""
                </tbody>
                </table>
                """);

        resp.getWriter().println("""
                <!DOCTYPE html>
                <html>
                <head>
                    <title>HelloWorldServlet1</title>
                    <meta charset="utf-8">
                </head>
                <body>
                    <h1>HelloWorldServlet1</h1>
                
                %s
                
                </body>
                </html>
                """.formatted(initParamsTable.toString()));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/plain");

        resp.getWriter().println("OK");
    }
}
