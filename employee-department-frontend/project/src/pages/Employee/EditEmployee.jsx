import React, { useEffect, useState } from "react";

import {getEmployeeById, updateEmployee} from "../../services/employeeService";

import {useNavigate, useParams} from "react-router-dom";

import Sidebar from "../../layouts/Sidebar";

import "../../assets/styles/EditEmployee.css";

import { toast } from "react-toastify";

function EditEmployee() {

    const { id } = useParams();

    const navigate = useNavigate();


    const [firstName, setFirstName] = useState("");

    const [lastName, setLastName] = useState("");

    const [emailId, setEmailId] = useState("");

    const [phoneNumber, setPhoneNumber] = useState("");

    const [salary, setSalary] = useState("");

    const [departmentId, setDepartmentId] = useState("");

    useEffect(() => {
        loadEmployee();
    }, []);

    const loadEmployee = async () => {

        try {

            const response = await getEmployeeById(id);

            setFirstName(response.data.firstName);

            setLastName(response.data.lastName);

            setEmailId(response.data.emailId);

            setPhoneNumber(response.data.phoneNumber);

            setSalary(response.data.salary);

            setDepartmentId(response.data.departmentId);

        } catch (error) {

            console.log(error);
        }
    };

    const handleSubmit = async (e) => {

        e.preventDefault();

        const employee = {

            firstName,

            lastName,

            emailId,

            phoneNumber,

            salary,

            departmentId
        };

        try {

            await updateEmployee(id, employee);

            toast.success("Employee Updated Successfully");

            navigate("/employees");

        } catch (error) {

            console.log(error);

            toast.error("Failed To Update Employee");
        }
    };

    return (

        <div className="employee-layout">

            <Sidebar />

            <div className="form-container">

                <h2>Edit Employee</h2>

                <form onSubmit={handleSubmit}>


                    <input type="text" placeholder="First Name" value={firstName} onChange={(e) => setFirstName(e.target.value)} required />

                    <input type="text" placeholder="Last Name" value={lastName} onChange={(e) => setLastName(e.target.value)} required />

                    <input type="email" placeholder="Email Id" value={emailId} onChange={(e) => setEmailId(e.target.value)} required />

                    <input type="text" placeholder="Phone Number" value={phoneNumber} onChange={(e) => setPhoneNumber(e.target.value)} required />

                    <input type="number" placeholder="Salary" value={salary} onChange={(e) => setSalary(e.target.value)} required />

                    <input type="number" placeholder="Department Id" value={departmentId} onChange={(e) => setDepartmentId(e.target.value)} required />

                    <button type="submit">Update Employee</button>

                </form>

            </div>

        </div>
    );
}

export default EditEmployee;