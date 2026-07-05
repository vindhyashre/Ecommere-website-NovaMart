package com.eazydeals.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

import com.eazydeals.dao.AdminDao;
import com.eazydeals.dao.UserDao;
import com.eazydeals.entities.Admin;
import com.eazydeals.entities.Message;
import com.eazydeals.entities.User;
import com.eazydeals.helper.ConnectionProvider;

public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String login = request.getParameter("login");
		if (login.trim().equals("user")) {
			try {
				String userEmail = request.getParameter("user_email");
				String userPassword = request.getParameter("user_password");

				// getting user through entered email and passsword
				UserDao userDao = new UserDao(ConnectionProvider.getConnection());
				User user = userDao.getUserByEmailPassword(userEmail, userPassword);

				// storing current user in session
				HttpSession session = request.getSession();
				if (user != null) {
					session.setAttribute("activeUser", user);
					response.sendRedirect("index.jsp");
				} else {
					Message message = new Message("Invalid details! Try again!!", "error", "alert-danger");
					session.setAttribute("message", message);
					response.sendRedirect("login.jsp");
					return;
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		} else if (login.trim().equals("admin")) {
			try {
				String userName = request.getParameter("email");
				String password = request.getParameter("password");

				System.out.println("Entered Email: [" + userName + "]");
				System.out.println("Entered Password: [" + password + "]");
				
				AdminDao adminDao = new AdminDao(ConnectionProvider.getConnection());
				Admin admin = adminDao.getAdminByEmailPassword(userName, password);
				System.out.println("Admin Found: " + admin);
				System.out.println("Admin Object = " + admin);

				HttpSession session = request.getSession();

				if (admin != null) {
				    System.out.println("LOGIN SUCCESS");
				    session.setAttribute("activeAdmin", admin);
				    response.sendRedirect("admin.jsp");
				} else {
				    System.out.println("LOGIN FAILED");

				    Message message = new Message(
				        "Invalid details! Try again!!",
				        "error",
				        "alert-danger"
				    );

				    session.setAttribute("message", message);
				    response.sendRedirect("adminlogin.jsp");
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

}
