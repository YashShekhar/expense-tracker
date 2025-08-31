import { Link } from "react-router";
import LoginForm from "../../components/LoginForm";

const Login = () => {
  return (
    <div>
      <h1>Welcome Back</h1>
      <p>Sign in to your expense tracker account</p>
      <LoginForm />
      <p>
        Don't have an account? <Link to="/sign-up">Sign up</Link>
      </p>
    </div>
  );
};

export default Login;
