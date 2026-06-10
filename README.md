# Student Assistant Chatbot

A Java Servlet + JSP + JDBC web application using Bootstrap 5, MySQL, and Gemini API.

## Features
- Student registration/login/logout with session management
- AI chatbot powered by Gemini
- Notes upload/download/delete/search
- Placement question generation
- Resume analyzer
- Admin login and student management

## Setup
1. Create MySQL database and run db/schema.sql
2. Configure DB_URL, DB_USER, DB_PASSWORD, GEMINI_API_KEY environment variables
3. Deploy the generated WAR to Apache Tomcat 10

## Deployment
- Build with Maven: mvn clean package
- Copy target/StudentChatbot.war to Tomcat webapps
- Start Tomcat and open http://localhost:8080/StudentChatbot/
