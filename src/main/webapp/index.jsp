<%@page import="java.util.List"%>

<%@page import="com.eazydeals.entities.User"%>
<%@page import="com.eazydeals.entities.Category"%>
<%@page import="com.eazydeals.entities.Product"%>

<%@page import="com.eazydeals.dao.CategoryDao"%>
<%@page import="com.eazydeals.dao.ProductDao"%>

<%@page import="com.eazydeals.helper.ConnectionProvider"%>

<%@page errorPage="error_exception.jsp"%>

<%@ page language="java"
	contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%

ProductDao productDao =
	new ProductDao(ConnectionProvider.getConnection());

CategoryDao categoryDao =
	new CategoryDao(ConnectionProvider.getConnection());

List<Category> categoryList =
categoryDao.getAllCategories(); 

List<Product> productList =
	productDao.getAllLatestProducts();

List<Product> topDeals =
	productDao.getDiscountedProducts();


%>
<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>NovaMart-Home</title>

<%@include file="Components/common_css_js.jsp"%>

<style type="text/css">

.cus-card{
	width:170px;
	height:170px;
	border-radius:50%;
	border:none;
	margin:auto;
}

.real-price{
	font-size:20px !important;
	font-weight:600;
}

.product-price{
	font-size:17px !important;
	text-decoration:line-through;
}

.product-discount{
	font-size:15px !important;
	color:#027a3e;
}

</style>

</head>

<body>

	<!-- Navbar -->
	<%@include file="Components/navbar.jsp"%>

	<!-- Category List -->


<div class="container-fluid px-3 py-4"
     style="background-color:#e3f7fc;">

   <div class="category-scroll">

<%
for(Category c : categoryList){
%>

<div class="category-item">

    <a href="products.jsp?category=<%=c.getCategoryId()%>"
       style="text-decoration:none;">

     		   <div class="cus-card">

            <img src="Images/Product_imgs/<%=c.getCategoryImage()%>">

            <h6><%=c.getCategoryName()%></h6>

        </div>

    </a>

</div>

<%
}
%>

</div>

</div>

	<!-- Carousel -->
	<div id="carouselAutoplaying"
		class="carousel slide carousel-dark mt-3 mb-3"
		data-bs-ride="carousel">

		<div class="carousel-inner">

			<div class="carousel-item active">

				<img src="Images/Product_imgs/scroll1.png"
					class="d-block w-100"
					alt="...">

			</div>

			<div class="carousel-item">

				<img src="Images/Product_imgs/scroll2.png"
					class="d-block w-100"
					alt="...">

			</div>

			<div class="carousel-item">

				<img src="Images/Product_imgs/scroll3.png"
					class="d-block w-100"
					alt="...">

			</div>

		</div>

		<button class="carousel-control-prev"
			type="button"
			data-bs-target="#carouselAutoplaying"
			data-bs-slide="prev">

			<span class="carousel-control-prev-icon"
				aria-hidden="true"></span>

			<span class="visually-hidden">
				Previous
			</span>

		</button>

		<button class="carousel-control-next"
			type="button"
			data-bs-target="#carouselAutoplaying"
			data-bs-slide="next">

			<span class="carousel-control-next-icon"
				aria-hidden="true"></span>

			<span class="visually-hidden">
				Next
			</span>

		</button>

	</div>

	<!-- Latest Products -->
	<div class="container-fluid py-3 px-3"
		style="background:#f2f2f2;">

		<div class="row">

			<div class="col-md-4 mb-4">

				<div class="container text-center px-5 py-5">

					<h1>Latest Products</h1>

					<img src="Images/Product_imgs/latest-image.png"
	class="card-img-top"
	style="max-width:100%;
	max-height:200px;
	width:auto;">

				</div>

			</div>

			<%
			for(int i=0;
				i<Math.min(3, productList.size());
				i++){
			%>

			<div class="col">

				<a href="viewProduct.jsp?pid=<%=productList.get(i).getProductId()%>"
					style="text-decoration:none;">

					<div class="card h-100">

						<div class="container text-center">

							<img
								src="Images/Product_imgs/<%=productList.get(i).getProductImages()%>"
								class="card-img-top m-2"
								style="max-width:100%;
								max-height:200px;
								width:auto;">

						</div>

						<div class="card-body">

							<h5 class="card-title text-center">

								<%=productList.get(i).getProductName()%>

							</h5>

							<div class="container text-center">

								<span class="real-price">

									&#8377;
									<%=productList.get(i).getProductPriceAfterDiscount()%>

								</span>

								&ensp;

								<span class="product-price">

									&#8377;
									<%=productList.get(i).getProductPrice()%>

								</span>

								&ensp;

								<span class="product-discount">

									<%=productList.get(i).getProductDiscount()%>
									% off

								</span>

							</div>

						</div>

					</div>

				</a>

			</div>

			<%
			}
			%>

		</div>

	</div>

	<!-- Hot Deals -->
	<div class="container-fluid py-3 px-3"
		style="background:#f0fffe;">

		<h3>Hot Deals</h3>

		<div class="row row-cols-1 row-cols-md-4 g-3">

			<%
			for(int i=0;
				i<Math.min(4, topDeals.size());
				i++){
			%>

			<div class="col">

				<a href="viewProduct.jsp?pid=<%=topDeals.get(i).getProductId()%>"
					style="text-decoration:none;">

					<div class="card h-100">

						<div class="container text-center">

							<img
								src="Images/Product_imgs/<%=topDeals.get(i).getProductImages()%>"
								class="card-img-top m-2"
								style="max-width:100%;
								max-height:200px;
								width:auto;">

						</div>

						<div class="card-body">

							<h5 class="card-title text-center">

								<%=topDeals.get(i).getProductName()%>

							</h5>

							<div class="container text-center">

								<span class="real-price">

									&#8377;
									<%=topDeals.get(i).getProductPriceAfterDiscount()%>

								</span>

								&ensp;

								<span class="product-price">

									&#8377;
									<%=topDeals.get(i).getProductPrice()%>

								</span>

								&ensp;

								<span class="product-discount">

									<%=topDeals.get(i).getProductDiscount()%>
									% off

								</span>

							</div>

						</div>

					</div>

				</a>

			</div>

			<%
			}
			%>

		</div>

	</div>

	<!-- Order Success Message -->
	<%
	String order =
		(String) session.getAttribute("order");

	if(order != null){
	%>

	<script type="text/javascript">

		Swal.fire({
			icon : 'success',
			title : 'Order Placed Successfully!',
			text : 'Thank you for shopping with us.',
			showConfirmButton : false,
			timer : 3000
		});

	</script>

	<%
	}

	session.removeAttribute("order");
	%>

</body>

</html>

