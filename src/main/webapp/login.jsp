<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <title>Đăng nhập hệ thống</title>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <!-- Bootstrap -->
  <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
  <style>
    body {
      background: linear-gradient(135deg, #667eea, #764ba2);
      height: 100vh;
      font-family: 'Segoe UI', sans-serif;
    }
    .login-card {
      background: #fff;
      border-radius: 20px;
      box-shadow: 0px 6px 25px rgba(0,0,0,0.15);
      padding: 40px 35px;
    }
    .login-title {
      font-weight: 700;
      color: #333;
    }
    .btn-gradient {
      width: 100%;
      border-radius: 30px;
      background: linear-gradient(to right, #667eea, #764ba2);
      border: none;
      color: #fff;
      font-weight: 600;
      transition: 0.3s;
    }
    .btn-gradient:hover {
      opacity: 0.9;
      transform: translateY(-1px);
    }
    .small-text {
      font-size: 0.9rem;
    }
    .logo {
      width: 70px;
      margin-bottom: 15px;
    }
  </style>
</head>
<body>

<div class="d-flex justify-content-center align-items-center" style="height:100vh;">
  <div class="col-md-4">
    <div class="login-card text-center">
      <img src="https://img.icons8.com/color/96/000000/user-male-circle.png" alt="logo" class="logo"/>
      <h3 class="login-title mb-4">ĐĂNG NHẬP HỆ THỐNG</h3>
      <form action="login" method="post" class="text-left">
        <div class="form-group">
          <label>Email</label>
          <input type="email" class="form-control" name="email" value="${email}">
        </div>
        <div class="form-group">
          <label>Mật khẩu</label>
          <input type="password" class="form-control" name="password" value="${password}">
        </div>
        <div class="form-group form-check">
          <input type="checkbox" class="form-check-input" name="remember" id="remember">
          <label class="form-check-label small-text" for="remember">Nhớ tài khoản</label>
        </div>
        <button type="submit" class="btn btn-gradient">Đăng nhập</button>
      </form>
    </div>
  </div>
</div>

<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.4.1/jquery.min.js"></script>
<script src="https://cdnjs.cloudflare.com/ajax/libs/popper.js/1.14.7/umd/popper.min.js"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.3.1/js/bootstrap.min.js"></script>
</body>
</html>
