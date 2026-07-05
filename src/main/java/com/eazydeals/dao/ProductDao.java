package com.eazydeals.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.eazydeals.entities.Product;

public class ProductDao {

	private Connection con;

	public ProductDao(Connection con) {
		this.con = con;
	}

	// save product
	public boolean saveProduct(Product product) {

		boolean flag = false;

		try {

			String query = "insert into product(product_name, product_description, product_price, product_quantity, product_discount, product_images, category_id) values(?, ?, ?, ?, ?, ?, ?)";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setString(1, product.getProductName());
			psmt.setString(2, product.getProductDescription());
			psmt.setFloat(3, product.getProductPrice());
			psmt.setInt(4, product.getProductQunatity());
			psmt.setInt(5, product.getProductDiscount());
			psmt.setString(6, product.getProductImages());
			psmt.setInt(7, product.getCategoryId());

			psmt.executeUpdate();

			flag = true;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	// get all products
	public List<Product> getAllProducts() {

		List<Product> list = new ArrayList<Product>();

		try {

			String query = "select * from product";

			Statement statement = this.con.createStatement();

			ResultSet rs = statement.executeQuery(query);

			while (rs.next()) {

				Product product = new Product();

				product.setProductId(rs.getInt("product_id"));
				product.setProductName(rs.getString("product_name"));
				product.setProductDescription(rs.getString("product_description"));
				product.setProductPrice(rs.getFloat("product_price"));
				product.setProductQunatity(rs.getInt("product_quantity"));
				product.setProductDiscount(rs.getInt("product_discount"));
				product.setProductImages(rs.getString("product_images"));
				product.setCategoryId(rs.getInt("category_id"));

				list.add(product);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	// latest products
	public List<Product> getAllLatestProducts() {

		List<Product> list = new ArrayList<Product>();

		try {

			String query = "select * from product order by product_id desc";

			PreparedStatement ps = this.con.prepareStatement(query);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				Product p = new Product();

				p.setProductId(rs.getInt("product_id"));
				p.setProductName(rs.getString("product_name"));
				p.setProductDescription(rs.getString("product_description"));
				p.setProductPrice(rs.getFloat("product_price"));
				p.setProductQunatity(rs.getInt("product_quantity"));
				p.setProductDiscount(rs.getInt("product_discount"));
				p.setProductImages(rs.getString("product_images"));
				p.setCategoryId(rs.getInt("category_id"));

				list.add(p);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	// get product by id
	public Product getProductsByProductId(int pid) {

		Product product = new Product();

		try {

			String query = "select * from product where product_id = ?";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setInt(1, pid);

			ResultSet rs = psmt.executeQuery();

			if (rs.next()) {

				product.setProductId(rs.getInt("product_id"));
				product.setProductName(rs.getString("product_name"));
				product.setProductDescription(rs.getString("product_description"));
				product.setProductPrice(rs.getFloat("product_price"));
				product.setProductQunatity(rs.getInt("product_quantity"));
				product.setProductDiscount(rs.getInt("product_discount"));
				product.setProductImages(rs.getString("product_images"));
				product.setCategoryId(rs.getInt("category_id"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return product;
	}

	// get products by category
	public List<Product> getAllProductsByCategoryId(int catId) {

		List<Product> list = new ArrayList<Product>();

		try {

			String query = "select * from product where category_id = ?";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setInt(1, catId);

			ResultSet rs = psmt.executeQuery();

			while (rs.next()) {

				Product product = new Product();

				product.setProductId(rs.getInt("product_id"));
				product.setProductName(rs.getString("product_name"));
				product.setProductDescription(rs.getString("product_description"));
				product.setProductPrice(rs.getFloat("product_price"));
				product.setProductQunatity(rs.getInt("product_quantity"));
				product.setProductDiscount(rs.getInt("product_discount"));
				product.setProductImages(rs.getString("product_images"));
				product.setCategoryId(rs.getInt("category_id"));

				list.add(product);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	// search products
	public List<Product> getAllProductsBySearchKey(String search) {

		List<Product> list = new ArrayList<Product>();

		try {

			String query = "select * from product where lower(product_name) like ? or lower(product_description) like ?";

			PreparedStatement psmt = this.con.prepareStatement(query);

			search = "%" + search.toLowerCase() + "%";

			psmt.setString(1, search);
			psmt.setString(2, search);

			ResultSet rs = psmt.executeQuery();

			while (rs.next()) {

				Product product = new Product();

				product.setProductId(rs.getInt("product_id"));
				product.setProductName(rs.getString("product_name"));
				product.setProductDescription(rs.getString("product_description"));
				product.setProductPrice(rs.getFloat("product_price"));
				product.setProductQunatity(rs.getInt("product_quantity"));
				product.setProductDiscount(rs.getInt("product_discount"));
				product.setProductImages(rs.getString("product_images"));
				product.setCategoryId(rs.getInt("category_id"));

				list.add(product);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	// discounted products
	public List<Product> getDiscountedProducts() {

		List<Product> list = new ArrayList<Product>();

		try {

			String query = "select * from product order by product_discount desc";

			PreparedStatement ps = this.con.prepareStatement(query);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				Product p = new Product();

				p.setProductId(rs.getInt("product_id"));
				p.setProductName(rs.getString("product_name"));
				p.setProductDescription(rs.getString("product_description"));
				p.setProductPrice(rs.getFloat("product_price"));
				p.setProductQunatity(rs.getInt("product_quantity"));
				p.setProductDiscount(rs.getInt("product_discount"));
				p.setProductImages(rs.getString("product_images"));
				p.setCategoryId(rs.getInt("category_id"));

				list.add(p);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}
	// update product
	public void updateProduct(Product product) {

		try {

			String query = "update product set product_name=?, product_description=?, product_price=?, product_quantity=?, product_discount=?, product_images=? where product_id=?";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setString(1, product.getProductName());
			psmt.setString(2, product.getProductDescription());
			psmt.setFloat(3, product.getProductPrice());
			psmt.setInt(4, product.getProductQunatity());
			psmt.setInt(5, product.getProductDiscount());
			psmt.setString(6, product.getProductImages());
			psmt.setInt(7, product.getProductId());

			psmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// update quantity
	public void updateQuantity(int id, int qty) {

		try {

			String query = "update product set product_quantity=? where product_id=?";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setInt(1, qty);
			psmt.setInt(2, id);

			psmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// delete product
	public void deleteProduct(int pid) {

		try {

			String query = "delete from product where product_id=?";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setInt(1, pid);

			psmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// count products
	public int productCount() {

		int count = 0;

		try {

			String query = "select count(*) from product";

			Statement stmt = con.createStatement();

			ResultSet rs = stmt.executeQuery(query);

			rs.next();

			count = rs.getInt(1);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return count;
	}

	// get product price
	public float getProductPriceById(int pid) {

		float price = 0;

		try {

			String query = "select product_price, product_discount from product where product_id=?";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setInt(1, pid);

			ResultSet rs = psmt.executeQuery();

			rs.next();

			float orgPrice = rs.getFloat(1);

			int discount = rs.getInt(2);

			float discountPrice = (discount / 100.0f) * orgPrice;

			price = orgPrice - discountPrice;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return price;
	}

	// get product quantity
	public int getProductQuantityById(int pid) {

		int qty = 0;

		try {

			String query = "select product_quantity from product where product_id=?";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setInt(1, pid);

			ResultSet rs = psmt.executeQuery();

			rs.next();

			qty = rs.getInt(1);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return qty;
	}
}