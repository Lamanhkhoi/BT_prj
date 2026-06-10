<%-- 
    Document   : Update
    Created on : Jun 10, 2026, 1:41:10 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Update Page</title>
    </head>
    <body>
        <h1>Update Current University Information</h1>
        <p>ID:</p>
        <input type="text" name="updateID">
        <p>Name of the university:</p>
        <input type="text" name="updateUniversity">
        <p>Description:</p>
        <input type="text" name="updateDescription">
        <p>Short name:p>
        <input type="text" name="updateShortname">
        <p>Founded year:</p>
        <input type="text" name="updateFoundedyear">
        <p>Address:</p>
        <input type="text" name="updateAddress">
        <p>City:</p>
        <input type="text" name="updateCity">
        <p>Region:</p>
        <input type="text" name="updateRegion">
        <p>Type:</p>
        <input type="text" name="updateType">
        <p>Faculties:</p>
        <input type="text" name="updateFaculties:">
        <input type="checkbox" ><<p>Marked as draft</p>
        <button name="save">Save to database</button>
    </body>
</html>
