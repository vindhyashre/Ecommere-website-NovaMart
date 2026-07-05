package com.eazydeals.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.eazydeals.entities.OrderedProduct;

public class OrderedProductDao {

	private Connection con;

	public OrderedProductDao(Connection con) {
		this.con = con;
	}

	// insert ordered product
	public void insertOrderedProduct(OrderedProduct ordProduct) {

		try {

			String query =
				"insert into ordered_product(product_name, quantity, price, product_image, order_id) values(?, ?, ?, ?, ?)";

			PreparedStatement psmt =
				this.con.prepareStatement(query);

			psmt.setString(1, ordProduct.getName());
			psmt.setInt(2, ordProduct.getQuantity());
			psmt.setFloat(3, ordProduct.getPrice());
			psmt.setString(4, ordProduct.getImage());
			psmt.setInt(5, ordProduct.getOrderId());

			psmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// get ordered products
	public List<OrderedProduct> getAllOrderedProduct(int oid) {

		List<OrderedProduct> list =
			new ArrayList<OrderedProduct>();

		try {

			String query =
				"select * from ordered_product where order_id=?";

			PreparedStatement psmt =
				this.con.prepareStatement(query);

			psmt.setInt(1, oid);

			ResultSet rs = psmt.executeQuery();

			while (rs.next()) {

				OrderedProduct orderProd =
					new OrderedProduct();

				orderProd.setName(
					rs.getString("product_name"));

				orderProd.setQuantity(
					rs.getInt("quantity"));

				orderProd.setPrice(
					rs.getFloat("price"));

				orderProd.setImage(
					rs.getString("product_image"));

				orderProd.setOrderId(
					oid);

				list.add(orderProd);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}
}