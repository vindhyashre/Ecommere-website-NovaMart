<%@page import="com.eazydeals.dao.WishlistDao"%>
<%@page import="com.eazydeals.entities.User"%>
<%@page import="com.eazydeals.dao.CategoryDao"%>
<%@page import="com.eazydeals.entities.Product"%>
<%@page import="java.util.List"%>
<%@page import="com.eazydeals.helper.ConnectionProvider"%>
<%@page import="com.eazydeals.dao.ProductDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%
User u = (User) session.getAttribute("activeUser");
WishlistDao wishlistDao = new WishlistDao(ConnectionProvider.getConnection());

String searchKey = request.getParameter("search");
String catId = request.getParameter("category");
CategoryDao categoryDao = new CategoryDao(ConnectionProvider.getConnection());
String message = "";

ProductDao productDao = new ProductDao(ConnectionProvider.getConnection());
List<Product> prodList = null;
if (searchKey != null) {
	if (!searchKey.isEmpty()) {
		message = "Showing results for \"" + searchKey + "\"";
	}else{
		message = "No product found!";
	}
	prodList = productDao.getAllProductsBySearchKey(searchKey);

} else if (catId != null && !(catId.trim().equals("0"))) {
	prodList = productDao.getAllProductsByCategoryId(Integer.parseInt(catId.trim()));
	message = "Showing results for \"" + categoryDao.getCategoryName(Integer.parseInt(catId.trim())) + "\"";
} else {
	prodList = productDao.getAllProducts();
	message = "All Products";
}

if (prodList != null && prodList.size() == 0) {

    String categoryName = "Products";

    if (catId != null && !catId.trim().equals("")) {

        categoryName =
            categoryDao.getCategoryName(
                Integer.parseInt(catId.trim())
            );
    }

    message = "No items are available for \""
            + (searchKey != null ? searchKey : categoryName)
            + "\"";

    prodList = productDao.getAllProducts();
}
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>NovaMart-Products</title>
<%@include file="Components/common_css_js.jsp"%>
<style>
.real-price {
	font-size: 22px !important;
	font-weight: 600;
}

.product-price {
	font-size: 17px !important;
	text-decoration: line-through;
}

.product-discount {
	font-size: 15px !important;
	color: #027a3e;
}

.wishlist-icon {
	cursor: pointer;
	position: absolute;
	right: 10px;
	top: 10px;
	width: 36px;
	height: 36px;
	border-radius: 50%;
	border: 1px solid #f0f0f0;
	box-shadow: 0 1px 4px 0 rgba(0, 0, 0, .1);
	padding-right: 40px;
	background: #fff;
}
</style>
</head>
<body style="background-color: #f0f0f0;">
	<!--navbar -->
	<%@include file="Components/navbar.jsp"%>

	<!--show products-->
	<h4 class="text-center mt-2"><%=message%></h4>
	<div class="container my-3">

		<div class="row">
			<%
			for (Product p : prodList) {
			%>
			<div class="col-md-3 mb-4">

    <div class="card h-100 shadow-sm">

       <div class="product-image-box">

    <img src="Images/Product_imgs/<%=p.getProductImages()%>"
         class="card-img-top"
         alt="<%= p.getProductName() %>">

</div>

        <div class="wishlist-icon">

            <%
            if (u != null) {
                if (wishlistDao.getWishlist(u.getUserId(), p.getProductId())) {
            %>

            <button
                onclick="window.open('WishlistServlet?uid=<%=u.getUserId()%>&pid=<%=p.getProductId()%>&op=remove', '_self')"
                class="btn btn-link">

                <i class="fa-solid fa-heart" style="color:red;"></i>

            </button>

            <%
                } else {
            %>

            <button
                onclick="window.open('WishlistServlet?uid=<%=u.getUserId()%>&pid=<%=p.getProductId()%>&op=add', '_self')"
                class="btn btn-link">

                <i class="fa-solid fa-heart" style="color:gray;"></i>

            </button>

            <%
                }
            } else {
            %>

            <button onclick="window.open('login.jsp', '_self')"
                    class="btn btn-link">

                <i class="fa-solid fa-heart" style="color:gray;"></i>

            </button>

            <%
            }
            %>

        </div>

        <div class="card-body text-center">

            <h5 class="card-title">
                <%=p.getProductName()%>
            </h5>

            <div>

                <span class="real-price">
                    ₹<%=p.getProductPriceAfterDiscount()%>
                </span>

                <span class="product-price">
                    ₹<%=p.getProductPrice()%>
                </span>

                <span class="product-discount">
                    <%=p.getProductDiscount()%>% off
                </span>

            </div>

            <div class="mt-3">

                <button type="button"
                        onclick="window.open('viewProduct.jsp?pid=<%=p.getProductId()%>', '_self')"
                        class="btn btn-primary">

                    View Details

                </button>

            </div>

        </div>

    </div>

</div>
			<%
			}
			%>
		</div>
	</div>
</body>
</html>

