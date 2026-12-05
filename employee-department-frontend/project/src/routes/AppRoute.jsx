import { Routes, Route, Navigate } from "react-router-dom";

import Login from "../pages/Login";
import Dashboard from "../pages/Dashboard";

import Employees from "../pages/Employee/Employees";
import AddEmployee from "../pages/Employee/AddEmployee";
import EditEmployee from "../pages/Employee/EditEmployee";

import Departments from "../pages/Department/Departments";
import AddDepartment from "../pages/Department/AddDepartment";
import EditDepartment from "../pages/Department/EditDepartment";

import EmployeeProfile from "../pages/Employee/EmployeeProfile";
import EmployeeDepartment from "../pages/Employee/EmployeeDepartment";

import ProtectedRoute from "./ProtectedRoute";


function AppRoute() {

const user = JSON.parse(
    sessionStorage.getItem("user")
);

return (

    <Routes>

       <Route path="/" element={user ? <Navigate to="/dashboard" replace /> : <Login />} />

       <Route path="/dashboard" element={<ProtectedRoute><Dashboard /></ProtectedRoute>} />

       <Route path="/employees" element={<ProtectedRoute><Employees /></ProtectedRoute>} />

       <Route path="/add-employee" element={<ProtectedRoute><AddEmployee /></ProtectedRoute>} />

       <Route path="/edit-employee/:id" element={<ProtectedRoute><EditEmployee /></ProtectedRoute>} />

       <Route path="/departments" element={<ProtectedRoute><Departments /></ProtectedRoute>} />

       <Route path="/add-department" element={<ProtectedRoute><AddDepartment /></ProtectedRoute>} />

       <Route path="/edit-department/:id" element={<ProtectedRoute><EditDepartment /></ProtectedRoute>} />

       <Route path="/profile" element={<ProtectedRoute><EmployeeProfile /></ProtectedRoute>} />

       <Route path="/employee-department" element={<ProtectedRoute><EmployeeDepartment /></ProtectedRoute>} />

       <Route path="*" element={<Navigate to="/" replace />} />

    </Routes>

);
}

export default AppRoute;
