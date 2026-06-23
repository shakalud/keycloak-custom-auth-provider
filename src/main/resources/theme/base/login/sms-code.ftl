<!DOCTYPE html>
<html>
<head>
    <title>SMS Code Verification</title>
    <style>
        body {
            background-color: #f4f4f4;
            font-family: Arial, sans-serif;
            display: flex;
            height: 100vh;
            justify-content: center;
            align-items: center;
            margin: 0;
        }

        .kc-form-wrapper {
            background-color: #fff;
            padding: 2rem;
            border-radius: 5px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
            width: 300px;
        }

        .kc-form-wrapper h1 {
            font-size: 1.5rem;
            margin-bottom: 1rem;
            text-align: center;
        }

        .kc-form-wrapper input[type="text"],
        .kc-form-wrapper input[type="submit"] {
            width: 100%;
            padding: 0.75rem;
            margin: 0.5rem 0;
            border: 1px solid #ccc;
            border-radius: 3px;
            box-sizing: border-box;
            font-size: 1rem;
        }

        .kc-form-wrapper input[type="submit"] {
            background-color: #3c8dbc;
            color: white;
            border: none;
            cursor: pointer;
        }

        .kc-form-wrapper input[type="submit"]:hover {
            background-color: #367fa9;
        }
    </style>
</head>
<body>
<div class="kc-form-wrapper">
    <h1>Enter SMS code</h1>
    <form id="kc-sms-code-form" action="${url.loginAction}" method="post">
        <input type="text" id="sms_code" name="sms_code" placeholder="SMS code" autofocus />
        <input type="submit" value="Verify" />
    </form>
</div>
</body>
</html>
