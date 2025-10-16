package capstonecrm10.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import capstonecrm10.config.MySQLConfig;
import capstonecrm10.entity.Jobs;

public class JobRepository {
	public List<Jobs> findAll(){
		List<Jobs> listJobs = new ArrayList<>();
		String query = "SELECT * FROM jobs";

		Connection connection = MySQLConfig.getConnection();

		try {
			PreparedStatement statement = connection.prepareStatement(query);
			ResultSet resultSet = statement.executeQuery();
			while(resultSet.next()) {
				Jobs jobs = new Jobs();
				jobs.setId(resultSet.getInt("id"));
				jobs.setName(resultSet.getString("name"));
				jobs.setStart_date(resultSet.getDate("start_date"));
				jobs.setEnd_date(resultSet.getDate("end_date"));

				listJobs.add(jobs);
			}

		} catch (Exception e) {
			System.out.println("findAll Jobs "+ e.getMessage());
		}
		return listJobs;

	}

	public Jobs findById(int id) {
        String query = "SELECT * FROM jobs WHERE id = ?";
        try (Connection conn = MySQLConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Jobs job = new Jobs();
                job.setId(rs.getInt("id"));
                job.setName(rs.getString("name"));
                job.setStart_date(rs.getDate("start_date"));
                job.setEnd_date(rs.getDate("end_date"));
                return job;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

	public boolean insert(Jobs job) {
        String query = "INSERT INTO jobs (name, start_date, end_date) VALUES (?, ?, ?)";
        try (Connection conn = MySQLConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, job.getName());
            ps.setDate(2, new java.sql.Date(job.getStart_date().getTime()));
            ps.setDate(3, new java.sql.Date(job.getEnd_date().getTime()));

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

	public boolean update(Jobs job) {
        String query = "UPDATE jobs SET name=?, start_date=?, end_date=? WHERE id=?";
        try (Connection conn = MySQLConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, job.getName());
            ps.setDate(2, new java.sql.Date(job.getStart_date().getTime()));
            ps.setDate(3, new java.sql.Date(job.getEnd_date().getTime()));
            ps.setInt(4, job.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int id) {
        String query = "DELETE FROM jobs WHERE id=?";
        try (Connection conn = MySQLConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
