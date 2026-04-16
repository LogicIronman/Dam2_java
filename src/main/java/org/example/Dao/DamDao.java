package org.example.Dao;

import org.example.Entity.Dam;
import org.example.util.JdbcUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DamDao {
    public List<Dam> findAll(String name, String river) throws SQLException {
        StringBuilder sql = new StringBuilder("select id, name, river, capacity, complete_date from dam where 1 = 1");
        List<Object> params = new ArrayList<Object>();
        if (name != null && !name.trim().isEmpty()) {
            sql.append(" and name like ?");
            params.add("%" + name.trim() + "%");
        }
        if (river != null && !river.trim().isEmpty()) {
            sql.append(" and river like ?");
            params.add("%" + river.trim() + "%");
        }
        sql.append(" order by id");

        try (Connection connection = JdbcUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                statement.setObject(i + 1, params.get(i));
            }
            try (ResultSet resultSet = statement.executeQuery()) {
                List<Dam> dams = new ArrayList<Dam>();
                while (resultSet.next()) {
                    dams.add(mapDam(resultSet));
                }
                return dams;
            }
        }
    }

    public Dam findById(int id) throws SQLException {
        String sql = "select id, name, river, capacity, complete_date from dam where id = ?";
        try (Connection connection = JdbcUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapDam(resultSet);
                }
            }
        }
        return null;
    }

    public int add(Dam dam) throws SQLException {
        String sql = "insert into dam(name, river, capacity, complete_date) values (?, ?, ?, ?)";
        try (Connection connection = JdbcUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, dam.getName());
            statement.setString(2, dam.getRiver());
            statement.setDouble(3, dam.getCapacity());
            statement.setString(4, dam.getCompleteDate());
            return statement.executeUpdate();
        }
    }

    public int update(Dam dam) throws SQLException {
        String sql = "update dam set name = ?, river = ?, capacity = ?, complete_date = ? where id = ?";
        try (Connection connection = JdbcUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, dam.getName());
            statement.setString(2, dam.getRiver());
            statement.setDouble(3, dam.getCapacity());
            statement.setString(4, dam.getCompleteDate());
            statement.setInt(5, dam.getId());
            return statement.executeUpdate();
        }
    }

    public int deleteById(int id) throws SQLException {
        String sql = "delete from dam where id = ?";
        try (Connection connection = JdbcUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate();
        }
    }

    private Dam mapDam(ResultSet resultSet) throws SQLException {
        Dam dam = new Dam();
        dam.setId(resultSet.getInt("id"));
        dam.setName(resultSet.getString("name"));
        dam.setRiver(resultSet.getString("river"));
        dam.setCapacity(resultSet.getDouble("capacity"));
        dam.setCompleteDate(resultSet.getString("complete_date"));
        return dam;
    }
}
