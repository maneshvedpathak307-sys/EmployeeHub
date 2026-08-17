import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import API from "../../services/api";

function Login() {

    const navigate = useNavigate();

    const [login, setLogin] = useState({
        username: "",
        password: ""
    });

    const [loading, setLoading] = useState(false);

    const handleChange = (e) => {
        setLogin({
            ...login,
            [e.target.name]: e.target.value
        });
    };

    const handleSubmit = async (e) => {

        e.preventDefault();

        setLoading(true);

        try {

            const res = await API.post(
                "/auth/login",
                login
            );

            localStorage.setItem("token", res.data.token);
            localStorage.setItem("role", res.data.role);

            if (res.data.username) {
                localStorage.setItem(
                    "username",
                    res.data.username
                );
            }

            if (res.data.employeeId) {
                localStorage.setItem(
                    "employeeId",
                    res.data.employeeId
                );
            }

            if (res.data.role === "ADMIN") {
                navigate("/admin/dashboard");
            } else {
                navigate("/employee-dashboard");
            }

        } catch (error) {

            console.error(error);

            if (error.response) {

                alert(
                    error.response.data ||
                    "Invalid username or password."
                );

            } else {

                alert("Server Not Responding");

            }

        } finally {

            setLoading(false);

        }
    };

    return (

        <div className="container-fluid min-vh-100 bg-light">

            <div className="row min-vh-100">

                {/* =================================================
                    LEFT BRANDING SECTION
                ================================================= */}

                <div className="col-lg-6 d-none d-lg-flex bg-primary text-white align-items-center">

                    <div className="container px-5">

                        <div className="mb-4">

                            <span className="badge bg-white text-primary px-3 py-2 mb-3">
                                Employee Management System
                            </span>

                            <h1 className="display-5 fw-bold">
                                Manage Your Workforce
                                <br />
                                With Confidence
                            </h1>

                            <p className="lead mt-4">
                                A centralized platform to manage employees,
                                attendance, leaves, payroll and organizational
                                information efficiently.
                            </p>

                        </div>


                        {/* FEATURES */}

                        <div className="row g-3 mt-4">

                            <div className="col-6">

                                <div className="d-flex align-items-center">

                                    <div className="fs-3 me-3">
                                        👥
                                    </div>

                                    <div>
                                        <h6 className="mb-1 fw-bold">
                                            Employee Management
                                        </h6>

                                        <small>
                                            Manage employee information
                                        </small>
                                    </div>

                                </div>

                            </div>


                            <div className="col-6">

                                <div className="d-flex align-items-center">

                                    <div className="fs-3 me-3">
                                        🕐
                                    </div>

                                    <div>
                                        <h6 className="mb-1 fw-bold">
                                            Attendance
                                        </h6>

                                        <small>
                                            Track employee attendance
                                        </small>
                                    </div>

                                </div>

                            </div>


                            <div className="col-6">

                                <div className="d-flex align-items-center">

                                    <div className="fs-3 me-3">
                                        📅
                                    </div>

                                    <div>
                                        <h6 className="mb-1 fw-bold">
                                            Leave Management
                                        </h6>

                                        <small>
                                            Manage employee leaves
                                        </small>
                                    </div>

                                </div>

                            </div>


                            <div className="col-6">

                                <div className="d-flex align-items-center">

                                    <div className="fs-3 me-3">
                                        💰
                                    </div>

                                    <div>
                                        <h6 className="mb-1 fw-bold">
                                            Payroll
                                        </h6>

                                        <small>
                                            Manage salary information
                                        </small>
                                    </div>

                                </div>

                            </div>

                        </div>

                    </div>

                </div>


                {/* =================================================
                    LOGIN SECTION
                ================================================= */}

                <div className="col-lg-6 d-flex align-items-center justify-content-center">

                    <div className="container px-4">

                        <div className="row justify-content-center">

                            <div className="col-md-9 col-lg-8 col-xl-7">

                                <div className="card border-0 shadow-sm">

                                    <div className="card-body p-4 p-md-5">

                                        {/* HEADER */}

                                        <div className="text-center mb-4">

                                            <div className="bg-primary text-white rounded-circle d-inline-flex align-items-center justify-content-center p-3 mb-3 fs-2">
                                                👤
                                            </div>

                                            <h2 className="fw-bold mb-2">
                                                Welcome Back
                                            </h2>

                                            <p className="text-muted mb-0">
                                                Sign in to your Employee Management account
                                            </p>

                                        </div>


                                        {/* FORM */}

                                        <form onSubmit={handleSubmit}>

                                            {/* USERNAME */}

                                            <div className="mb-3">

                                                <label className="form-label fw-semibold">
                                                    Username
                                                </label>

                                                <input
                                                    type="text"
                                                    className="form-control form-control-lg"
                                                    placeholder="Enter your username"
                                                    name="username"
                                                    value={login.username}
                                                    onChange={handleChange}
                                                    autoComplete="username"
                                                    required
                                                />

                                            </div>


                                            {/* PASSWORD */}

                                            <div className="mb-2">

                                                <label className="form-label fw-semibold">
                                                    Password
                                                </label>

                                                <input
                                                    type="password"
                                                    className="form-control form-control-lg"
                                                    placeholder="Enter your password"
                                                    name="password"
                                                    value={login.password}
                                                    onChange={handleChange}
                                                    autoComplete="current-password"
                                                    required
                                                />

                                            </div>


                                            {/* FORGOT PASSWORD */}

                                            <div className="text-end mb-4">

                                                <Link
                                                    to="/forgot-password"
                                                    className="text-decoration-none fw-semibold"
                                                >
                                                    Forgot Password?
                                                </Link>

                                            </div>


                                            {/* LOGIN */}

                                            <button
                                                type="submit"
                                                className="btn btn-primary btn-lg w-100"
                                                disabled={loading}
                                            >

                                                {loading ? (

                                                    <>
                                                        <span
                                                            className="spinner-border spinner-border-sm me-2"
                                                            role="status"
                                                        ></span>

                                                        Signing In...
                                                    </>

                                                ) : (

                                                    "Sign In"

                                                )}

                                            </button>

                                        </form>


                                        {/* FOOTER */}

                                        <div className="text-center mt-4">

                                            <small className="text-muted">
                                                Secure Employee Management System
                                            </small>

                                        </div>

                                    </div>

                                </div>

                            </div>

                        </div>

                    </div>

                </div>

            </div>

        </div>

    );
}

export default Login;