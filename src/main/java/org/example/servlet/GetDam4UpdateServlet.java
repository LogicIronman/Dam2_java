package org.example.servlet;

import com.google.gson.Gson;
import org.example.Dao.DamDao;
import org.example.Entity.Dam;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/GetDam4UpdateServlet")
public class GetDam4UpdateServlet extends HttpServlet {
    private final DamDao damDao = new DamDao();
    private final Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        int id = Integer.parseInt(request.getParameter("id"));
        try {
            Dam dam = damDao.findById(id);
            response.getWriter().write(gson.toJson(dam));
        } catch (SQLException e) {
            throw new ServletException("查询水库信息失败", e);
        }
    }
}
