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


            localStorage.setItem(
                "token",
                res.data.token
            );

            localStorage.setItem(
                "role",
                res.data.role
            );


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

                alert(
                    "Server Not Responding"
                );

            }

        }


        setLoading(false);

    };


    return (

        <div
            className="container-fluid vh-100 d-flex justify-content-center align-items-center"
            style={{
                background:
                    "linear-gradient(135deg,#0d6efd,#6f42c1)"
            }}
        >


            <div
                className="card shadow-lg border-0"
                style={{
                    width: "430px",
                    borderRadius: "20px"
                }}
            >

                <div className="card-body p-5">


                    {/* Login Header */}

                    <div className="text-center mb-4">

                        <img
                            src="https://cdn-icons-png.flaticon.com/512/3135/3135715.png"
                            alt="logo"
                            width="90"
                        />

                        <h2 className="mt-3 fw-bold">
                            Employee Management
                        </h2>

                    </div>


                    <form onSubmit={handleSubmit}>


                        {/* Username */}

                        <div className="mb-3">

                            <label className="fw-bold">
                                Username
                            </label>

                            <input
                                type="text"
                                className="form-control form-control-lg"
                                placeholder="Enter Username"
                                name="username"
                                value={login.username}
                                onChange={handleChange}
                                required
                            />

                        </div>


                        {/* Password */}

                        <div className="mb-2">

                            <label className="fw-bold">
                                Password
                            </label>

                            <input
                                type="password"
                                className="form-control form-control-lg"
                                placeholder="Enter Password"
                                name="password"
                                value={login.password}
                                onChange={handleChange}
                                required
                            />

                        </div>


                        {/* Forgot Password */}

                        <div className="text-end mb-4">

                            <Link
                                to="/forgot-password"
                                className="text-decoration-none fw-semibold"
                            >
                                Forgot Password?
                            </Link>

                        </div>


                        {/* Login Button */}

                        <button
                            className="btn btn-primary btn-lg w-100"
                            disabled={loading}
                            style={{
                                borderRadius: "12px"
                            }}
                        >

                            {loading ? (

                                <>

                                    <span
                                        className="spinner-border spinner-border-sm me-2"
                                    ></span>

                                    Logging In...

                                </>

                            ) : (

                                "Login"

                            )}

                        </button>


                    </form>

                </div>

            </div>

        </div>

    );

}

export default Login;