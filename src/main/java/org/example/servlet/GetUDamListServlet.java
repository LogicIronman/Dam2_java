package org.example.servlet;

import com.google.gson.Gson;
import org.example.Dao.DamDao;
import org.example.Entity.Dam;
import org.example.Entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/GetUDamListServlet")
public class GetUDamListServlet extends HttpServlet {
    private final DamDao damDao = new DamDao();
    private final Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        String name = request.getParameter("name");
        String river = request.getParameter("river");
        User user = (User) request.getSession().getAttribute("user");

        try {
            List<Dam> dams = damDao.findAll(name, river);
            Map<String, Object> result = new HashMap<String, Object>();
            result.put("userName", user == null ? "" : user.getName());
            result.put("dams", dams);
            response.getWriter().write(gson.toJson(result));
        } catch (SQLException e) {
            throw new ServletException("查询水库列表失败", e);
        }
    }
}
