<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!doctype html>
<html lang="en">
<head>
    <!-- Required meta tags -->
    <meta charset="utf-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1, shrink-to-fit=no">
    <!-- Bootstrap CSS -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css"
          integrity="sha384-xOolHFLEh07PJGoPkLv1IbcEPTNtaed2xpHsD9ESMhqIYd0nLMwNLD69Npy4HI+N"
          crossorigin="anonymous">
    <title>Hello, world!</title>
</head>
<body style="background: #e2e2e2;">
<div class="container mt-4">
    <div class="row">
        <div class="col-md-8 offset-md-2">
            <div class="card">
                <div class="card-body">
                    <h3 class="text-center">Complex Form</h3>
                </div>

                <!-- ✅ Corrected form start -->
                <form action="handleform" method="post">
                    <div class="card-body">
                        <div class="form-group">
                            <label for="name">Your Name</label>
                            <input name="name" type="text" class="form-control" id="name" placeholder="Enter Name" required/>
                        </div>

                        <div class="form-group">
                            <label for="id">Your Id</label>
                            <input name="id" type="number" class="form-control" id="id" placeholder="Enter ID" required/>
                        </div>

                        <div class="form-group">
                            <label for="dob">Your DOB</label>
                            <input name="dob" type="date" class="form-control" id="dob" placeholder="dd-MM-yyyy" required/>
                        </div>

                        <div class="form-group">
                            <label for="courses">Select Courses</label>
                            <select name="courses" class="form-control" id="courses" multiple>
                                <option>Java</option>
                                <option>Python</option>
                                <option>C++</option>
                                <option>Spring</option>
                                <option>Hibernate</option>
                            </select>
                        </div>

                        <div class="form-group">
                            <span class="mr-3">Select Gender</span>
                            <div class="form-check form-check-inline">
                                <input class="form-check-input" type="radio" name="gender" id="male" value="male" required/>
                                <label class="form-check-label" for="male">Male</label>
                            </div>
                            <div class="form-check form-check-inline">
                                <input class="form-check-input" type="radio" name="gender" id="female" value="female"/>
                                <label class="form-check-label" for="female">Female</label>
                            </div>
                        </div>

                        <div class="form-group">
                            <label for="type">Select Type</label>
                            <select class="form-control" name="type" id="type">
                                <option value="oldstudent">Old Student</option>
                                <option value="newstudent">Normal Student</option>
                            </select>
                        </div>

                        <div class="card mt-4">
                            <div class="card-body">
                                <p>Your Address</p>
                                <div class="form-group">
                                    <label for="street">Street</label>
                                    <input name="address.street" type="text" class="form-control" id="street" placeholder="Enter Street"/>
                                </div>

                                <div class="form-group">
                                    <label for="city">City</label>
                                    <input name="address.city" type="text" class="form-control" id="city" placeholder="Enter City"/>
                                </div>
                            </div>
                        </div>

                        <!-- ✅ Submit button inside the form -->
                        <div class="container text-center mt-4">
                            <button type="submit" class="btn btn-primary">Submit</button>
                        </div>
                    </div>
                </form>
                <!-- ✅ Corrected form end -->

            </div>
        </div>
    </div>
</div>

<!-- Optional JavaScript; choose one of the two! -->

<!-- Option 1: jQuery and Bootstrap Bundle (includes Popper) -->
<script src="https://cdn.jsdelivr.net/npm/jquery@3.5.1/dist/jquery.slim.min.js"
        integrity="sha384-DfXdz2htPH0lsSSs5nCTpuj/zy4C+OGpamoFVy38MVBnE+IbbVYUew+OrCXaRkfj"
        crossorigin="anonymous"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/js/bootstrap.bundle.min.js"
        integrity="sha384-Fy6S3B9q64WdZWQUiU+q4/2Lc9npb8tCaSX9FK7E8HnRr0Jz8D6OP9dO5Vg3Q9ct"
        crossorigin="anonymous"></script>

</body>
</html>
