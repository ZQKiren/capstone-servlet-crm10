package capstonecrm10.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import capstonecrm10.config.MySQLConfig;
import capstonecrm10.entity.Users;
import capstonecrm10.service.UserService;

@WebServlet(name = "authController", urlPatterns = {"/login", "/logout"})
public class AuthController extends HttpServlet {

    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

        if ("/login".equals(path)) {          
            Cookie[] listCookies = req.getCookies();
            String email = "";
            String password = "";

            if (listCookies != null) {
                for (Cookie cookie : listCookies) {
                    String name = cookie.getName();
                    String value = cookie.getValue();
                    if ("email".equals(name)) {
                        email = value;
                    }
                    if ("password".equals(name)) {
                        password = value;
                    }
                }
            }

            req.setAttribute("email", email);
            req.setAttribute("password", password);

            resp.sendRedirect(req.getContextPath() + "/index");
            return;
        }

        if ("/logout".equals(path)) {          
            HttpSession session = req.getSession(false);
            if (session != null) {
                session.invalidate();
            }

            Cookie[] cookies = req.getCookies();
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    if ("email".equals(cookie.getName()) ||
                        "password".equals(cookie.getName()) ||
                        "role".equals(cookie.getName())) {

                        cookie.setValue("");
                        cookie.setMaxAge(0);
                        resp.addCookie(cookie);
                    }
                }
            }

            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        
        resp.sendRedirect(req.getContextPath() + "/login");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

        if ("/login".equals(path)) {           
            String email = req.getParameter("email");
            String password = req.getParameter("password");
            String remember = req.getParameter("remember");

            String query = "SELECT * \n"
                    + "FROM users u\n"
                    + "WHERE u.email = ? AND u.password = ?";

            Connection connection = MySQLConfig.getConnection();

            try {
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                preparedStatement.setString(1, email);
                preparedStatement.setString(2, password);

                ResultSet resultSet = preparedStatement.executeQuery();
                List<Users> listUsers = new ArrayList<>();

                while (resultSet.next()) {
                    Users users = new Users();
                    users.setId(resultSet.getInt("id"));
                    users.setFullName(resultSet.getString("fullname"));
                    users.setRoleId(resultSet.getInt("role_id"));
                    listUsers.add(users);
                }

                if (listUsers.isEmpty()) {
                    System.out.println("Đăng nhập thất bại");
                } else {
                    System.out.println("Đăng nhập thành công");

                    Cookie cRole = new Cookie("role", listUsers.get(0).getRoleId() + "");
                    cRole.setMaxAge(8 * 60 * 60);
                    resp.addCookie(cRole);

                    Users userId = userService.getUserByEmail(email);
                    Cookie cidUser = new Cookie("idUser", userId.getId() + "");
                    cidUser.setMaxAge(8 * 60 * 60);
                    resp.addCookie(cidUser);

                    if (remember != null) {
                        Cookie cEmail = new Cookie("email", email);
                        cEmail.setMaxAge(1 * 60);

                        Cookie cPassword = new Cookie("password", password);
                        cPassword.setMaxAge(1 * 60);

                        resp.addCookie(cEmail);
                        resp.addCookie(cPassword);
                    }
                }

            } catch (Exception e) {
                System.out.println("Lỗi thực thi câu truy vấn : " + e.getMessage());
            }

            resp.sendRedirect(req.getContextPath() + "/index");
            return;
        }

        resp.sendRedirect(req.getContextPath() + "/login");
    }
}
