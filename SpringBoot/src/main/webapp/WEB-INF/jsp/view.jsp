<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>View Details</title>
    <style>
        /* Page background and layout */
        body {
            font-family: "Segoe UI", Arial, sans-serif;
            background: linear-gradient(135deg, #e3f2fd, #bbdefb);
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }

        /* Main container box */
        .view-container {
            background: #ffffff;
            padding: 30px 40px;
            border-radius: 12px;
            box-shadow: 0 8px 20px rgba(0, 0, 0, 0.15);
            width: 420px;
            text-align: left;
            transition: transform 0.2s ease, box-shadow 0.3s ease;
        }

        /* Subtle hover effect on the container */
        .view-container:hover {
            transform: scale(1.02);
            box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);
        }

        /* Header */
        h2 {
            text-align: center;
            color: #1e88e5;
            margin-bottom: 25px;
            font-weight: 600;
        }

        /* Info rows */
        .info {
            background: #f9f9f9;
            padding: 10px 15px;
            border-radius: 8px;
            margin: 10px 0;
            font-size: 16px;
            border: 1px solid #e0e0e0;
        }

        /* Label styling */
        .label {
            display: inline-block;
            width: 120px;
            font-weight: bold;
            color: #333;
        }

        /* Back button */
        .btn-back {
            display: block;
            width: 100%;
            background-color: #1e88e5;
            color: white;
            border: none;
            border-radius: 8px;
            padding: 12px;
            margin-top: 20px;
            text-align: center;
            text-decoration: none;
            font-size: 16px;
            font-weight: 500;
            transition: background-color 0.3s ease;
        }

        .btn-back:hover {
            background-color: #0d47a1;
        }

        /* Optional: subtle fade animation */
        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(-10px); }
            to { opacity: 1; transform: translateY(0); }
        }

        .view-container {
            animation: fadeIn 0.4s ease;
        }
    </style>
</head>
<body>

<div class="view-container">
    <h2>View Details</h2>

    <div class="info">
        <span class="label">ID:</span> ${data.id}
    </div>
    <div class="info">
        <span class="label">Date:</span> ${data.date}
    </div>
    <div class="info">
        <span class="label">Description:</span> ${data.view}
    </div>

    <button><a href="./backhome">Back to List</a></button>
</div>

</body>
</html>
