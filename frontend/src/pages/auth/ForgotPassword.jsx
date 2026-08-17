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
    // STEP 1 - VERIFY ACCOUNT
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
    // CHANGE ACCOUNT
    // =====================================================

    const changeAccount = () => {

        setForm({
            username: "",
            email: "",
            newPassword: "",
            confirmPassword: ""
        });

        setStep(1);

    };


    return (

        <div className="container-fluid min-vh-100 bg-light">

            <div className="row min-vh-100">

                {/* =================================================
                    LEFT INFORMATION SECTION
                ================================================= */}

                <div className="col-lg-6 d-none d-lg-flex bg-primary text-white align-items-center">

                    <div className="container px-5">

                        <span className="badge bg-white text-primary px-3 py-2 mb-3">
                            Account Security
                        </span>

                        <h1 className="display-5 fw-bold">
                            Secure Your Account
                        </h1>

                        <p className="lead mt-4">
                            Forgot your password? Verify your account
                            information and securely create a new password.
                        </p>


                        {/* SECURITY FEATURES */}

                        <div className="mt-5">

                            <div className="d-flex mb-4">

                                <div className="fs-3 me-3">
                                    🔐
                                </div>

                                <div>

                                    <h5 className="fw-bold">
                                        Secure Verification
                                    </h5>

                                    <p className="mb-0">
                                        Verify your registered account
                                        before resetting your password.
                                    </p>

                                </div>

                            </div>


                            <div className="d-flex mb-4">

                                <div className="fs-3 me-3">
                                    🛡️
                                </div>

                                <div>

                                    <h5 className="fw-bold">
                                        Protected Access
                                    </h5>

                                    <p className="mb-0">
                                        Your account is protected with
                                        secure authentication.
                                    </p>

                                </div>

                            </div>


                            <div className="d-flex">

                                <div className="fs-3 me-3">
                                    ✅
                                </div>

                                <div>

                                    <h5 className="fw-bold">
                                        Easy Password Recovery
                                    </h5>

                                    <p className="mb-0">
                                        Reset your password in a few
                                        simple steps.
                                    </p>

                                </div>

                            </div>

                        </div>

                    </div>

                </div>


                {/* =================================================
                    FORGOT PASSWORD SECTION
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
                                                🔐
                                            </div>

                                            <h2 className="fw-bold">
                                                Forgot Password?
                                            </h2>

                                            <p className="text-muted">
                                                {step === 1
                                                    ? "Verify your account to continue"
                                                    : "Create a new password for your account"
                                                }
                                            </p>

                                        </div>


                                        {/* =================================================
                                            STEP INDICATOR
                                        ================================================= */}

                                        <div className="d-flex align-items-center mb-4">

                                            <div className="text-center">

                                                <span
                                                    className={
                                                        step === 1
                                                            ? "badge bg-primary rounded-circle p-2"
                                                            : "badge bg-success rounded-circle p-2"
                                                    }
                                                >
                                                    1
                                                </span>

                                                <div className="small mt-1">
                                                    Verify
                                                </div>

                                            </div>


                                            <div className="flex-grow-1 mx-2">

                                                <hr className="my-0" />

                                            </div>


                                            <div className="text-center">

                                                <span
                                                    className={
                                                        step === 2
                                                            ? "badge bg-primary rounded-circle p-2"
                                                            : "badge bg-secondary rounded-circle p-2"
                                                    }
                                                >
                                                    2
                                                </span>

                                                <div className="small mt-1">
                                                    Reset
                                                </div>

                                            </div>

                                        </div>


                                        {/* =================================================
                                            STEP 1
                                        ================================================= */}

                                        {step === 1 && (

                                            <form onSubmit={handleVerify}>

                                                <div className="mb-3">

                                                    <label className="form-label fw-semibold">
                                                        Username
                                                    </label>

                                                    <input
                                                        type="text"
                                                        className="form-control form-control-lg"
                                                        name="username"
                                                        placeholder="Enter your username"
                                                        value={form.username}
                                                        onChange={handleChange}
                                                        autoComplete="username"
                                                        required
                                                    />

                                                </div>


                                                <div className="mb-4">

                                                    <label className="form-label fw-semibold">
                                                        Registered Email
                                                    </label>

                                                    <input
                                                        type="email"
                                                        className="form-control form-control-lg"
                                                        name="email"
                                                        placeholder="Enter your registered email"
                                                        value={form.email}
                                                        onChange={handleChange}
                                                        autoComplete="email"
                                                        required
                                                    />

                                                    <div className="form-text">
                                                        Use the email associated with your account.
                                                    </div>

                                                </div>


                                                <button
                                                    type="submit"
                                                    className="btn btn-primary btn-lg w-100"
                                                    disabled={loading}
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


                                                <div className="text-center mt-4">

                                                    <Link
                                                        to="/"
                                                        className="text-decoration-none fw-semibold"
                                                    >
                                                        ← Back to Login
                                                    </Link>

                                                </div>

                                            </form>

                                        )}


                                        {/* =================================================
                                            STEP 2
                                        ================================================= */}

                                        {step === 2 && (

                                            <form onSubmit={handleResetPassword}>


                                                <div className="alert alert-success">

                                                    <div className="fw-bold mb-2">
                                                        ✓ Account Verified
                                                    </div>

                                                    <div className="small">
                                                        Username:{" "}
                                                        <strong>
                                                            {form.username}
                                                        </strong>
                                                    </div>

                                                    <div className="small">
                                                        Email:{" "}
                                                        <strong>
                                                            {form.email}
                                                        </strong>
                                                    </div>

                                                </div>


                                                <div className="mb-3">

                                                    <label className="form-label fw-semibold">
                                                        New Password
                                                    </label>

                                                    <input
                                                        type="password"
                                                        className="form-control form-control-lg"
                                                        name="newPassword"
                                                        placeholder="Enter new password"
                                                        value={form.newPassword}
                                                        onChange={handleChange}
                                                        autoComplete="new-password"
                                                        required
                                                    />

                                                    <div className="form-text">
                                                        Password must contain at least 6 characters.
                                                    </div>

                                                </div>


                                                <div className="mb-4">

                                                    <label className="form-label fw-semibold">
                                                        Confirm Password
                                                    </label>

                                                    <input
                                                        type="password"
                                                        className="form-control form-control-lg"
                                                        name="confirmPassword"
                                                        placeholder="Confirm new password"
                                                        value={form.confirmPassword}
                                                        onChange={handleChange}
                                                        autoComplete="new-password"
                                                        required
                                                    />

                                                </div>


                                                <button
                                                    type="submit"
                                                    className="btn btn-success btn-lg w-100"
                                                    disabled={loading}
                                                >

                                                    {loading ? (

                                                        <>
                                                            <span
                                                                className="spinner-border spinner-border-sm me-2"
                                                            ></span>

                                                            Resetting Password...
                                                        </>

                                                    ) : (

                                                        "Reset Password"

                                                    )}

                                                </button>


                                                <div className="text-center mt-3">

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

                        </div>

                    </div>

                </div>

            </div>

        </div>

    );
}

export default ForgotPassword;