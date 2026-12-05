import React, { useEffect, useState } from "react";

import Sidebar from "../../layouts/Sidebar";

import "../../assets/styles/EmployeeProfile.css";

import { getEmployeeProfile } from "../../services/employeeService";

function EmployeeProfile() {
    const [employee, setEmployee] = useState(null);

    const user = JSON.parse(
        sessionStorage.getItem("user")
    );

    useEffect(() => {
        fetchProfile();
    }, []);

    const fetchProfile = async () => {
        try {
            if (!user || !user.username) {
                return;
            }

            const response = await getEmployeeProfile(
                user.username
            );

            setEmployee(response.data);
        } catch (error) {
            console.log(error);
        }
    };

    return (
        <div className="profile-layout">
            <Sidebar />

            <div className="profile-container">
                <h1 className="profile-title">My Profile</h1>

                {employee && (
                    <table className="profile-table">
                        <tbody>
                            <tr>
                                <th>Employee ID</th>
                                <td>{employee.employeeId}</td>
                            </tr>

                            <tr>
                                <th>Employee Name</th>
                                <td>
                                    {employee.firstName}{" "}
                                    {employee.lastName}
                                </td>
                            </tr>

                            <tr>
                                <th>Email</th>
                                <td>{employee.emailId}</td>
                            </tr>

                            <tr>
                                <th>Phone Number</th>
                                <td>{employee.phoneNumber}</td>
                            </tr>

                            <tr>
                                <th>Department Name</th>
                                <td>{employee.departmentName}</td>
                            </tr>

                            <tr>
                                <th>Salary</th>
                                <td>{employee.salary}</td>
                            </tr>

                            <tr>
                                <th>Status</th>
                                <td>{employee.status}</td>
                            </tr>
                        </tbody>
                    </table>
                )}
            </div>
        </div>
    );
}

export default EmployeeProfile;