# Distributed E-Commerce System - IntelliJ IDEA Structure

## Folder Structure to Create in IntelliJ (Maven Web Project)

```
ECommerceSystem/
├── pom.xml
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── ecommerce/
│       │           ├── beans/
│       │           │   ├── UserBean.java
│       │           │   ├── ProductBean.java
│       │           │   ├── OrderBean.java
│       │           │   └── CartBean.java
│       │           ├── dao/
│       │           │   ├── UserDAO.java
│       │           │   ├── ProductDAO.java
│       │           │   ├── OrderDAO.java
│       │           │   └── CartDAO.java
│       │           ├── hibernate/
│       │           │   └── HibernateUtil.java
│       │           ├── rmi/
│       │           │   ├── PaymentService.java
│       │           │   └── PaymentServiceImpl.java
│       │           └── servlets/
│       │               ├── LoginServlet.java
│       │               ├── RegisterServlet.java
│       │               ├── ProductServlet.java
│       │               ├── CartServlet.java
│       │               ├── OrderServlet.java
│       │               └── AdminServlet.java
│       ├── resources/
│       │   └── hibernate.cfg.xml
│       └── webapp/
│           ├── WEB-INF/
│           │   └── web.xml
│           ├── css/
│           │   └── style.css
│           ├── index.jsp
│           ├── login.jsp
│           ├── register.jsp
│           ├── products.jsp
│           ├── cart.jsp
│           ├── orders.jsp
│           └── admin.jsp
```

## Setup Steps in IntelliJ IDEA

1. File > New > Project > Maven Archetype
2. Choose: maven-archetype-webapp
3. GroupId: com.ecommerce
4. ArtifactId: ECommerceSystem
5. Add Tomcat server: Run > Edit Configurations > + > Tomcat Server > Local
6. Set deployment artifact to: ECommerceSystem:war exploded
