package com.eazydeals.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.eazydeals.entities.User;

public class UserDao {

	private Connection con;

	public UserDao(Connection con) {
		super();
		this.con = con;
	}

	// save user
	public boolean saveUser(User user) {

		boolean flag = false;

		try {

			String query = "insert into user(user_name, user_email, user_password, user_phone, user_gender, user_address, user_city, user_pincode, user_state) values(?, ?, ?, ?, ?, ?, ?, ?, ?)";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setString(1, user.getUserName());
			psmt.setString(2, user.getUserEmail());
			psmt.setString(3, user.getUserPassword());
			psmt.setString(4, user.getUserPhone());
			psmt.setString(5, user.getUserGender());
			psmt.setString(6, user.getUserAddress());
			psmt.setString(7, user.getUserCity());
			psmt.setString(8, user.getUserPincode());
			psmt.setString(9, user.getUserState());

			psmt.executeUpdate();

			flag = true;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return flag;
	}

	// login user
	public User getUserByEmailPassword(String userEmail, String userPassword) {

		User user = null;

		try {

			String query = "select * from user where user_email=? and user_password=?";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setString(1, userEmail);
			psmt.setString(2, userPassword);

			ResultSet set = psmt.executeQuery();

			while (set.next()) {

				user = new User();

				user.setUserId(set.getInt("user_id"));
				user.setUserName(set.getString("user_name"));
				user.setUserEmail(set.getString("user_email"));
				user.setUserPassword(set.getString("user_password"));
				user.setUserPhone(set.getString("user_phone"));
				user.setUserGender(set.getString("user_gender"));
				user.setDateTime(set.getTimestamp("date_time"));
				user.setUserAddress(set.getString("user_address"));
				user.setUserCity(set.getString("user_city"));
				user.setUserPincode(set.getString("user_pincode"));
				user.setUserState(set.getString("user_state"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return user;
	}

	// get all users
	public List<User> getAllUser() {

		List<User> list = new ArrayList<User>();

		try {

			String query = "select * from user";

			Statement statement = this.con.createStatement();

			ResultSet set = statement.executeQuery(query);

			while (set.next()) {

				User user = new User();

				user.setUserId(set.getInt("user_id"));
				user.setUserName(set.getString("user_name"));
				user.setUserEmail(set.getString("user_email"));
				user.setUserPassword(set.getString("user_password"));
				user.setUserPhone(set.getString("user_phone"));
				user.setUserGender(set.getString("user_gender"));
				user.setDateTime(set.getTimestamp("date_time"));
				user.setUserAddress(set.getString("user_address"));
				user.setUserCity(set.getString("user_city"));
				user.setUserPincode(set.getString("user_pincode"));
				user.setUserState(set.getString("user_state"));

				list.add(user);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	// update user address
	public void updateUserAddresss(User user) {

		try {

			String query = "update user set user_address=?, user_city=?, user_pincode=?, user_state=? where user_id=?";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setString(1, user.getUserAddress());
			psmt.setString(2, user.getUserCity());
			psmt.setString(3, user.getUserPincode());
			psmt.setString(4, user.getUserState());
			psmt.setInt(5, user.getUserId());

			psmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// update password
	public void updateUserPasswordByEmail(String password, String mail) {

		try {

			String query = "update user set user_password=? where user_email=?";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setString(1, password);
			psmt.setString(2, mail);

			psmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// update user
	public void updateUser(User user) {

		try {

			String query = "update user set user_name=?, user_email=?, user_phone=?, user_gender=?, user_address=?, user_city=?, user_pincode=?, user_state=? where user_id=?";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setString(1, user.getUserName());
			psmt.setString(2, user.getUserEmail());
			psmt.setString(3, user.getUserPhone());
			psmt.setString(4, user.getUserGender());
			psmt.setString(5, user.getUserAddress());
			psmt.setString(6, user.getUserCity());
			psmt.setString(7, user.getUserPincode());
			psmt.setString(8, user.getUserState());
			psmt.setInt(9, user.getUserId());

			psmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// user count
	public int userCount() {

		int count = 0;

		try {

			String query = "select count(*) from user";

			Statement stmt = con.createStatement();

			ResultSet rs = stmt.executeQuery(query);

			rs.next();

			count = rs.getInt(1);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return count;
	}

	// get user address
	public String getUserAddress(int uid) {

		String address = "";

		try {

			String query = "select user_address, user_city, user_pincode, user_state from user where user_id=?";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setInt(1, uid);

			ResultSet rs = psmt.executeQuery();

			rs.next();

			address = rs.getString(1) + ", "
					+ rs.getString(2) + "-"
					+ rs.getString(3) + ", "
					+ rs.getString(4);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return address;
	}

	// get username
	public String getUserName(int uid) {

		String name = "";

		try {

			String query = "select user_name from user where user_id=?";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setInt(1, uid);

			ResultSet rs = psmt.executeQuery();

			rs.next();

			name = rs.getString(1);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return name;
	}

	// get user email
	public String getUserEmail(int uid) {

		String email = "";

		try {

			String query = "select user_email from user where user_id=?";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setInt(1, uid);

			ResultSet rs = psmt.executeQuery();

			rs.next();

			email = rs.getString(1);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return email;
	}

	// get user phone
	public String getUserPhone(int uid) {

		String phone = "";

		try {

			String query = "select user_phone from user where user_id=?";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setInt(1, uid);

			ResultSet rs = psmt.executeQuery();

			rs.next();

			phone = rs.getString(1);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return phone;
	}

	// delete user
	public void deleteUser(int uid) {

		try {

			String query = "delete from user where user_id=?";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setInt(1, uid);

			psmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// get all emails
	public List<String> getAllEmail() {

		List<String> list = new ArrayList<>();

		try {

			String query = "select user_email from user";

			Statement statement = this.con.createStatement();

			ResultSet set = statement.executeQuery(query);

			while (set.next()) {

				list.add(set.getString(1));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}
}