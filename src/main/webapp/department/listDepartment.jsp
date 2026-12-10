<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Department List</title>
    <style>
        :root {
            --bg-page: #f4f6f9;
            --bg-surface: #ffffff;
            --text-primary: #1e293b;
            --text-secondary: #64748b;
            --border-color: #e2e8f0;
            --primary: #2563eb;
            --primary-hover: #1d4ed8;
            --edit-bg: #eff6ff;
            --edit-text: #2563eb;
            --edit-hover: #dbeafe;
            --delete-bg: #fef2f2;
            --delete-text: #dc2626;
            --delete-hover: #fee2e2;
        }

        * {
            box-sizing: border-box;
            margin: 0;
            padding: 0;
        }

        body {
            font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif;
            background-color: var(--bg-page);
            color: var(--text-primary);
            padding: 40px 20px;
            line-height: 1.5;
        }

        .container {
            max-width: 960px;
            margin: 0 auto;
            background-color: var(--bg-surface);
            border: 1px solid var(--border-color);
            border-radius: 8px;
            padding: 32px;
        }

        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 24px;
            flex-wrap: wrap;
            gap: 16px;
        }

        h2 {
            font-size: 1.5rem;
            font-weight: 600;
            color: var(--text-primary);
            letter-spacing: -0.02em;
        }

        .btn-add {
            display: inline-block;
            background-color: var(--primary);
            color: #ffffff;
            text-decoration: none;
            font-size: 0.875rem;
            font-weight: 500;
            padding: 10px 18px;
            border-radius: 6px;
            transition: background-color 0.15s ease;
        }

        .btn-add:hover {
            background-color: var(--primary-hover);
        }

        .table-wrapper {
            overflow-x: auto;
            border: 1px solid var(--border-color);
            border-radius: 6px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            text-align: left;
            font-size: 0.925rem;
        }

        thead {
            background-color: #f8fafc;
            border-bottom: 1px solid var(--border-color);
        }

        th {
            padding: 14px 16px;
            font-size: 0.75rem;
            font-weight: 600;
            text-transform: uppercase;
            letter-spacing: 0.05em;
            color: var(--text-secondary);
        }

        td {
            padding: 14px 16px;
            border-bottom: 1px solid var(--border-color);
            color: var(--text-primary);
        }

        tbody tr:last-child td {
            border-bottom: none;
        }

        tbody tr:hover {
            background-color: #f8fafc;
        }

        .col-id {
            width: 80px;
            font-weight: 500;
            color: var(--text-secondary);
        }

        .col-name {
            font-weight: 600;
        }

        .col-actions {
            width: 170px;
            white-space: nowrap;
        }

        .action-btn {
            display: inline-block;
            padding: 6px 12px;
            font-size: 0.8125rem;
            font-weight: 500;
            text-decoration: none;
            border-radius: 4px;
            transition: background-color 0.15s ease;
        }

        .btn-edit {
            background-color: var(--edit-bg);
            color: var(--edit-text);
            margin-right: 6px;
        }

        .btn-edit:hover {
            background-color: var(--edit-hover);
        }

        .btn-delete {
            background-color: var(--delete-bg);
            color: var(--delete-text);
        }

        .btn-delete:hover {
            background-color: var(--delete-hover);
        }

        .empty-state {
            text-align: center;
            padding: 40px 16px;
            color: var(--text-secondary);
            font-size: 0.95rem;
        }
    </style>
</head>
<body>

    <div class="container">
        <div class="header">
            <h2>Department List</h2>
            <a href="${pageContext.request.contextPath}/department/addDepartment.jsp" class="btn-add">+ Add New Department</a>
        </div>

        <div class="table-wrapper">
            <table>
                <thead>
                    <tr>
                        <th class="col-id">ID</th>
                        <th>Department Name</th>
                        <th>Description</th>
                        <th class="col-actions">Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="dept" items="${departments}">
                        <tr>
                            <td class="col-id">#${dept.id}</td>
                            <td class="col-name"><c:out value="${dept.name}" /></td>
                            <td><c:out value="${dept.description}" /></td>
                            <td class="col-actions">
                                <a href="${pageContext.request.contextPath}/EditDepartment?id=${dept.id}" class="action-btn btn-edit">Edit</a>
                                <a href="${pageContext.request.contextPath}/DeleteDepartment?id=${dept.id}" 
                                   class="action-btn btn-delete"
                                   onclick="return confirm('Are you sure you want to delete this department?');">Delete</a>
                            </td>
                        </tr>
                    </c:forEach>

                    <c:if test="${empty departments}">
                        <tr>
                            <td colspan="4" class="empty-state">
                                No departments found. Click <strong>+ Add New Department</strong> to create one.
                            </td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>

</body>
</html>
