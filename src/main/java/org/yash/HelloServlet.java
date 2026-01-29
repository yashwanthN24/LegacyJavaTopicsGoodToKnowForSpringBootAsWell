package org.yash;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


public class HelloServlet extends HttpServlet {

    public void service(HttpServletRequest req , HttpServletResponse res) throws IOException {
        System.out.println("In Service");

        res.setContentType("text/html");

        PrintWriter out = res.getWriter();
        out.println("Yashwanth is very good");
        out.println("<h2>Hello world</h2>");
    }

}
