package com.eazydeals.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.eazydeals.entities.Category;

public class CategoryDao {

	private Connection con;

	public CategoryDao(Connection con) {
		this.con = con;
	}

	// save category
	public boolean saveCategory(Category category) {

		boolean flag = false;

		try {

			String query =
				"insert into category(category_name, category_image) values(?, ?)";

			PreparedStatement psmt =
				this.con.prepareStatement(query);

			psmt.setString(1, category.getCategoryName());
			psmt.setString(2, category.getCategoryImage());

			psmt.executeUpdate();

			flag = true;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return flag;
	}

	// get all categories
	public List<Category> getAllCategories() {

		List<Category> list = new ArrayList<>();

		try {

			String query = "select * from category";

			Statement statement =
				this.con.createStatement();

			ResultSet rs =
				statement.executeQuery(query);

			while (rs.next()) {

				Category category = new Category();

				category.setCategoryId(
					rs.getInt("category_id"));

				category.setCategoryName(
					rs.getString("category_name"));

				category.setCategoryImage(
					rs.getString("category_image"));

				list.add(category);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	// get category by id
	public Category getCategoryById(int cid) {

		Category category = new Category();

		try {

			String query =
				"select * from category where category_id=?";

			PreparedStatement psmt =
				this.con.prepareStatement(query);

			psmt.setInt(1, cid);

			ResultSet rs = psmt.executeQuery();

			while (rs.next()) {

				category.setCategoryId(
					rs.getInt("category_id"));

				category.setCategoryName(
					rs.getString("category_name"));

				category.setCategoryImage(
					rs.getString("category_image"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return category;
	}

	// get category name
	public String getCategoryName(int catId) {

		String category = "";

		try {

			String query =
				"select * from category where category_id=?";

			PreparedStatement psmt =
				this.con.prepareStatement(query);

			psmt.setInt(1, catId);

			ResultSet rs = psmt.executeQuery();

			while (rs.next()) {

				category =
					rs.getString("category_name");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return category;
	}

	// update category
	public void updateCategory(Category cat) {

		try {

			String query =
				"update category set category_name=?, category_image=? where category_id=?";

			PreparedStatement psmt =
				this.con.prepareStatement(query);

			psmt.setString(1, cat.getCategoryName());

			psmt.setString(2, cat.getCategoryImage());

			psmt.setInt(3, cat.getCategoryId());

			psmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// delete category
	public void deleteCategory(int cid) {

		try {

			String query =
				"delete from category where category_id=?";

			PreparedStatement psmt =
				this.con.prepareStatement(query);

			psmt.setInt(1, cid);

			psmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// category count
	public int categoryCount() {

		int count = 0;

		try {

			String query =
				"select count(*) from category";

			Statement stmt =
				con.createStatement();

			ResultSet rs =
				stmt.executeQuery(query);

			rs.next();

			count = rs.getInt(1);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return count;
	}
}