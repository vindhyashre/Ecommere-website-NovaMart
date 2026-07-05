package com.eazydeals.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.eazydeals.entities.Admin;

public class AdminDao {

	private Connection con;

	public AdminDao(Connection con) {
		this.con = con;
	}

	// save admin
	public boolean saveAdmin(Admin admin) {

		boolean flag = false;

		try {

			String query =
				"insert into admin(admin_name, admin_email, admin_password, admin_phone) values(?, ?, ?, ?)";

			PreparedStatement psmt =
				this.con.prepareStatement(query);

			psmt.setString(1, admin.getName());
			psmt.setString(2, admin.getEmail());
			psmt.setString(3, admin.getPassword());
			psmt.setString(4, admin.getPhone());

			psmt.executeUpdate();

			flag = true;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return flag;
	}

	// admin login
	public Admin getAdminByEmailPassword(String email, String password) {

		Admin admin = null;

		try {

			String query =
				"select * from admin where admin_email=? and admin_password=?";

			PreparedStatement psmt =
				this.con.prepareStatement(query);

			psmt.setString(1, email);
			psmt.setString(2, password);

			ResultSet set = psmt.executeQuery();

			while (set.next()) {

				admin = new Admin();

				admin.setId(set.getInt("admin_id"));

				admin.setName(
					set.getString("admin_name"));

				admin.setEmail(
					set.getString("admin_email"));

				admin.setPassword(
					set.getString("admin_password"));

				admin.setPhone(
					set.getString("admin_phone"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return admin;
	}

	// get all admins
	public List<Admin> getAllAdmin() {

		List<Admin> list =
			new ArrayList<Admin>();

		try {

			String query = "select * from admin";

			Statement statement =
				this.con.createStatement();

			ResultSet rs =
				statement.executeQuery(query);

			while (rs.next()) {

				Admin admin = new Admin();

				admin.setId(
					rs.getInt("admin_id"));

				admin.setName(
					rs.getString("admin_name"));

				admin.setEmail(
					rs.getString("admin_email"));

				admin.setPhone(
					rs.getString("admin_phone"));

				admin.setPassword(
					rs.getString("admin_password"));

				list.add(admin);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	// delete admin
	public boolean deleteAdmin(int id) {

		boolean flag = false;

		try {

			String query =
				"delete from admin where admin_id=?";

			PreparedStatement psmt =
				this.con.prepareStatement(query);

			psmt.setInt(1, id);

			psmt.executeUpdate();

			flag = true;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
}