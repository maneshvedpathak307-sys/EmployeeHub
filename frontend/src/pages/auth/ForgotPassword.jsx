import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import API from "../../services/api";

function ForgotPassword() {

    const navigate = useNavigate();

    const [step, setStep] = useState(1);

    const [form, setForm] = useState({
        username: "",
        email: "",
        newPassword: "",
        confirmPassword: ""
    });

    const [loading, setLoading] = useState(false);


    // =====================================================
    // HANDLE INPUT
    // =====================================================

    const handleChange = (e) => {

        setForm({
            ...form,
            [e.target.name]: e.target.value
        });

    };


    // =====================================================
    // STEP 1 - VERIFY USERNAME + EMAIL
    // =====================================================

    const handleVerify = async (e) => {

        e.preventDefault();

        if (!form.username.trim()) {

            alert("Please enter your username.");
            return;

        }

        if (!form.email.trim()) {

            alert("Please enter your email.");
            return;

        }

        setLoading(true);

        try {

            const response = await API.post(
                "/auth/forgot-password",
                {
                    username: form.username,
                    email: form.email
                }
            );

            alert(
                response.data ||
                "Account verified. You can reset your password."
            );

            setStep(2);

        } catch (error) {

            console.error(error);

            alert(
                error.response?.data ||
                "Username and email could not be verified."
            );

        } finally {

            setLoading(false);

        }

    };


    // =====================================================
    // STEP 2 - RESET PASSWORD
    // =====================================================

    const handleResetPassword = async (e) => {

        e.preventDefault();


        if (form.newPassword.length < 6) {

            alert(
                "Password must contain at least 6 characters."
            );

            return;

        }


        if (
            form.newPassword !==
            form.confirmPassword
        ) {

            alert(
                "New Password and Confirm Password do not match."
            );

            return;

        }


        setLoading(true);

        try {

            const response = await API.post(
                "/auth/reset-password",
                {
                    username: form.username,
                    email: form.email,
                    newPassword: form.newPassword,
                    confirmPassword: form.confirmPassword
                }
            );


            alert(
                response.data ||
                "Password reset successfully."
            );


            // Go back to login page
            navigate("/");

        } catch (error) {

            console.error(error);

            alert(
                error.response?.data ||
                "Unable to reset password."
            );

        } finally {

            setLoading(false);

        }

    };


    // =====================================================
    // CHANGE USERNAME / EMAIL
    // =====================================================

    const changeAccount = () => {

        setForm({
            ...form,
            newPassword: "",
            confirmPassword: ""
        });

        setStep(1);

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
                    width: "450px",
                    borderRadius: "20px"
                }}
            >

                <div className="card-body p-5">


                    {/* =====================================================
                        HEADER
                    ===================================================== */}

                    <div className="text-center mb-4">

                        <img
                            src="https://cdn-icons-png.flaticon.com/512/3064/3064197.png"
                            alt="Forgot Password"
                            width="80"
                        />

                        <h2 className="mt-3 fw-bold">
                            Forgot Password?
                        </h2>

                        <p className="text-muted">
                            Reset your Employee Management account password.
                        </p>

                    </div>


                    {/* =====================================================
                        STEP 1
                    ===================================================== */}

                    {step === 1 && (

                        <form onSubmit={handleVerify}>


                            {/* USERNAME */}

                            <div className="mb-3">

                                <label className="form-label fw-bold">
                                    Username
                                </label>

                                <input
                                    type="text"
                                    className="form-control form-control-lg"
                                    name="username"
                                    placeholder="Enter your username"
                                    value={form.username}
                                    onChange={handleChange}
                                    required
                                />

                            </div>


                            {/* EMAIL */}

                            <div className="mb-4">

                                <label className="form-label fw-bold">
                                    Email
                                </label>

                                <input
                                    type="email"
                                    className="form-control form-control-lg"
                                    name="email"
                                    placeholder="Enter your registered email"
                                    value={form.email}
                                    onChange={handleChange}
                                    required
                                />

                                <small className="text-muted">
                                    Enter the email associated with your account.
                                </small>

                            </div>


                            {/* VERIFY BUTTON */}

                            <button
                                type="submit"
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

                                        Verifying...

                                    </>

                                ) : (

                                    "Verify Account"

                                )}

                            </button>


                            {/* BACK TO LOGIN */}

                            <div className="text-center mt-4">

                                <Link
                                    to="/"
                                    className="text-decoration-none"
                                >
                                    ← Back to Login
                                </Link>

                            </div>

                        </form>

                    )}


                    {/* =====================================================
                        STEP 2
                    ===================================================== */}

                    {step === 2 && (

                        <form onSubmit={handleResetPassword}>


                            {/* VERIFIED MESSAGE */}

                            <div className="alert alert-success">

                                <strong>
                                    Account Verified ✓
                                </strong>

                                <br />

                                Username:

                                <strong className="ms-1">
                                    {form.username}
                                </strong>

                                <br />

                                Email:

                                <strong className="ms-1">
                                    {form.email}
                                </strong>

                            </div>


                            {/* NEW PASSWORD */}

                            <div className="mb-3">

                                <label className="form-label fw-bold">
                                    New Password
                                </label>

                                <input
                                    type="password"
                                    className="form-control form-control-lg"
                                    name="newPassword"
                                    placeholder="Enter New Password"
                                    value={form.newPassword}
                                    onChange={handleChange}
                                    required
                                />

                                <small className="text-muted">
                                    Password must contain at least 6 characters.
                                </small>

                            </div>


                            {/* CONFIRM PASSWORD */}

                            <div className="mb-4">

                                <label className="form-label fw-bold">
                                    Confirm Password
                                </label>

                                <input
                                    type="password"
                                    className="form-control form-control-lg"
                                    name="confirmPassword"
                                    placeholder="Confirm New Password"
                                    value={form.confirmPassword}
                                    onChange={handleChange}
                                    required
                                />

                            </div>


                            {/* RESET BUTTON */}

                            <button
                                type="submit"
                                className="btn btn-success btn-lg w-100"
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

                                        Resetting Password...

                                    </>

                                ) : (

                                    "🔐 Reset Password"

                                )}

                            </button>


                            {/* CHANGE ACCOUNT */}

                            <div className="text-center mt-4">

                                <button
                                    type="button"
                                    className="btn btn-link text-decoration-none"
                                    onClick={changeAccount}
                                >
                                    ← Change Username / Email
                                </button>

                            </div>

                        </form>

                    )}

                </div>

            </div>

        </div>

    );

}

export default ForgotPassword;