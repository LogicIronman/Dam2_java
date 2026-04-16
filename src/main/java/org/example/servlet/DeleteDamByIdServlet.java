package org.example.servlet;

import org.example.Dao.DamDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/DeleteDamByIdServlet")
public class DeleteDamByIdServlet extends HttpServlet {
    private final DamDao damDao = new DamDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        try {
            damDao.deleteById(id);
            response.sendRedirect(request.getContextPath() + "/damList.html");
        } catch (SQLException e) {
            throw new ServletException("删除水库信息失败", e);
        }
    }
}
