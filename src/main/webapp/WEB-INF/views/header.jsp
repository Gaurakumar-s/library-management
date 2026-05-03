<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle} - Library Manager</title>
    <style>
        /* --- Reset & Base --- */
        *, *::before, *::after { box-sizing: border-box; margin: 0; padding: 0; }

        body {
            font-family: Arial, Helvetica, sans-serif;
            background: #f8f9fa;
            color: #333;
            min-height: 100vh;
        }

        /* --- Navbar --- */
        nav {
            background: #343a40;
            padding: 0 2rem;
            display: flex;
            align-items: center;
            height: 60px;
            border-bottom: 1px solid #23272b;
        }
        .nav-brand {
            color: #fff;
            font-size: 1.25rem;
            font-weight: bold;
            text-decoration: none;
            margin-right: 2rem;
        }
        .nav-links { display: flex; gap: 1rem; }
        .nav-links a {
            color: #ccc;
            text-decoration: none;
            padding: 0.5rem;
            font-size: 1rem;
        }
        .nav-links a:hover, .nav-links a.active { color: #fff; }

        /* --- Container --- */
        .container { max-width: 1100px; margin: 2rem auto; padding: 0 1.5rem; }

        /* --- Page header --- */
        .page-header {
            display: flex;
            align-items: center;
            justify-content: space-between;
            margin-bottom: 1.5rem;
            border-bottom: 1px solid #dee2e6;
            padding-bottom: 0.5rem;
        }
        .page-header h1 { font-size: 1.5rem; color: #333; }

        /* --- Cards --- */
        .card {
            background: #fff;
            border: 1px solid #dee2e6;
            border-radius: 4px;
            padding: 1.5rem;
            margin-bottom: 1.5rem;
        }

        /* --- Alerts --- */
        .alert {
            padding: 1rem;
            border-radius: 4px;
            margin-bottom: 1rem;
            border: 1px solid transparent;
        }
        .alert-success { background: #d4edda; color: #155724; border-color: #c3e6cb; }
        .alert-error   { background: #f8d7da; color: #721c24; border-color: #f5c6cb; }

        /* --- Buttons --- */
        .btn {
            display: inline-block;
            padding: 0.375rem 0.75rem;
            border: 1px solid transparent;
            border-radius: 4px;
            font-size: 1rem;
            cursor: pointer; text-decoration: none;
            text-align: center;
        }
        .btn-primary   { background: #007bff; color: #fff; border-color: #007bff; }
        .btn-primary:hover { background: #0069d9; }
        .btn-success   { background: #28a745; color: #fff; border-color: #28a745; }
        .btn-success:hover { background: #218838; }
        .btn-warning   { background: #ffc107; color: #212529; border-color: #ffc107; }
        .btn-warning:hover { background: #e0a800; }
        .btn-danger    { background: #dc3545; color: #fff; border-color: #dc3545; }
        .btn-danger:hover { background: #c82333; }
        .btn-secondary { background: #6c757d; color: #fff; border-color: #6c757d; }
        .btn-secondary:hover { background: #5a6268; }
        .btn-sm { padding: 0.25rem 0.5rem; font-size: 0.875rem; }

        /* --- Table --- */
        table { width: 100%; border-collapse: collapse; margin-bottom: 1rem; }
        th {
            background: #f8f9fa;
            color: #495057;
            font-weight: bold;
            padding: 0.75rem;
            text-align: left;
            border-bottom: 2px solid #dee2e6;
            border-top: 1px solid #dee2e6;
        }
        td { padding: 0.75rem; border-bottom: 1px solid #dee2e6; vertical-align: top; }
        tr:hover td { background: #f1f3f5; }

        /* --- Form --- */
        .form-group { margin-bottom: 1rem; }
        .form-group label {
            display: inline-block;
            margin-bottom: 0.5rem;
            font-weight: bold;
        }
        .form-control {
            display: block;
            width: 100%;
            padding: 0.375rem 0.75rem;
            font-size: 1rem;
            line-height: 1.5;
            color: #495057;
            background-color: #fff;
            background-clip: padding-box;
            border: 1px solid #ced4da;
            border-radius: 0.25rem;
            transition: border-color 0.15s ease-in-out, box-shadow 0.15s ease-in-out;
        }
        .form-control:focus {
            border-color: #80bdff;
            outline: 0;
            box-shadow: 0 0 0 0.2rem rgba(0, 123, 255, 0.25);
        }
        .form-control.error { border-color: #dc3545; }
        .field-error { color: #dc3545; font-size: 0.875rem; margin-top: 0.25rem; }
        .form-row { display: grid; grid-template-columns: 1fr 1fr; gap: 1rem; }

        /* --- Stats cards --- */
        .stats-grid { display: grid; grid-template-columns: repeat(3, 1fr); gap: 1rem; margin-bottom: 2rem; }
        .stat-card {
            background: #fff;
            border: 1px solid #dee2e6;
            border-radius: 4px;
            padding: 1.5rem;
            text-align: center;
        }
        .stat-card.blue  { border-top: 4px solid #007bff; }
        .stat-card.green { border-top: 4px solid #28a745; }
        .stat-card.purple{ border-top: 4px solid #6f42c1; }
        .stat-number { font-size: 2rem; font-weight: bold; margin-bottom: 0.5rem; }
        .stat-card.blue  .stat-number { color: #007bff; }
        .stat-card.green .stat-number { color: #28a745; }
        .stat-card.purple .stat-number { color: #6f42c1; }
        .stat-label { color: #6c757d; font-size: 1rem; text-transform: uppercase; }

        /* --- Empty state --- */
        .empty-state { text-align: center; padding: 2rem; color: #6c757d; border: 1px dashed #dee2e6; border-radius: 4px; }
        .empty-state p { margin-top: 1rem; }

        /* --- Responsive --- */
        @media (max-width: 768px) {
            .form-row { grid-template-columns: 1fr; }
            .stats-grid { grid-template-columns: 1fr; }
            nav { padding: 0 1rem; }
        }
    </style>
</head>
<body>
<nav>
    <a class="nav-brand" href="${pageContext.request.contextPath}/">Library Manager</a>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/books">Books</a>
        <a href="${pageContext.request.contextPath}/authors">Authors</a>
    </div>
</nav>
<div class="container">
    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">${errorMessage}</div>
    </c:if>
