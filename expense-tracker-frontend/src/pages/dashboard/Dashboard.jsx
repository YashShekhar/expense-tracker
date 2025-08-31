import React from "react";
import { useAuth } from "../../../hooks/useAuth";
import { useNavigate } from "react-router";

const Dashboard = () => {
  const { isAuthenticated } = useAuth();
  const navigate = useNavigate();
  {
    isAuthenticated ? <div>dashboard</div> : navigate("/login");
  }
  return <div>Dashboard</div>;
};

export default Dashboard;
