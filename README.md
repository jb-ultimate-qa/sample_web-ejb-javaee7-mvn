# Sample WAR with an EJB for WebLogic (javax)

A Maven WAR with Java EE 7 (`javax.*`) and Java 8. It has one stateless EJB, one servlet that calls the EJB, and one
JSP page. The EJB is also declared in `WEB-INF/ejb-jar.xml`, and `WEB-INF/weblogic-ejb-jar.xml` gives it the JNDI name
`ejb/HelloBean`.

- Use it for an EJB check on WebLogic 12.2.1.4 on JDK 8 and on WebLogic 14.1.2 on JDK 17 or 21.
- Do not use it for a `jakarta.*` server, such as Tomcat 10 and later or WildFly 27 and later.

## Run in IntelliJ IDEA Ultimate

1. Install the WebLogic plugin from Marketplace.
2. Open the project. Wait for the Maven import.
3. Add a WebLogic Local run configuration. Set the server home, the domain `user_projects/domains/base_domain`, and the
   user and the password of the domain.
4. On the Deployment tab, add the artifact `web-ejb-javaee7-mvn:war exploded`.
5. Run the configuration.

## Expected result

- The server log shows that the artifact is deployed.
- `GET http://localhost:7001/<context>/hello-ejb` returns a page with "Hello from EJB!".
- `GET http://localhost:7001/<context>/` returns the JSP page with a link to the servlet.

Replace `<context>` with the context path that the run configuration shows after the first deployment.

## Warning

An empty or a wrong password locks the WebLogic user for 30 minutes. Use a separate test user.
