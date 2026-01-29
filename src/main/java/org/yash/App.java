package org.yash;


import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws LifecycleException {
        System.out.println( "Hello World!" );

//        creates a tomcat server to handle requests from client
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(5500);


        Context context = tomcat.addContext("" , null);
        Tomcat.addServlet(context , "helloservelet" , new HelloServlet());
        context.addServletMappingDecoded("/hello" , "helloservelet");




//        starts and immediately ends the tomcat server
        tomcat.start();

//        to keep server up and running we had a await telling it to wait not end immediately
        tomcat.getServer().await();

    }
}
