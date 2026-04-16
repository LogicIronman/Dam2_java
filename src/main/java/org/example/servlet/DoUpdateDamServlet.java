package org.example.servlet;

import org.example.Dao.DamDao;
import org.example.Entity.Dam;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/DoUpdateDamServlet")
public class DoUpdateDamServlet extends HttpServlet {
    private final DamDao damDao = new DamDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        Dam dam = readDam(request);
        try {
            damDao.update(dam);
            response.sendRedirect(request.getContextPath() + "/damList.html");
        } catch (SQLException e) {
            throw new ServletException("更新水库信息失败", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }

    private Dam readDam(HttpServletRequest request) {
        Dam dam = new Dam();
        dam.setId(Integer.parseInt(request.getParameter("id")));
        dam.setName(request.getParameter("name"));
        dam.setRiver(request.getParameter("river"));
        dam.setCapacity(Double.parseDouble(request.getParameter("capacity")));
        dam.setCompleteDate(request.getParameter("completeDate"));
        return dam;
    }
}
