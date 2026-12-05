import { Link } from "react-router-dom";
import { FaEdit, FaTrash } from "react-icons/fa";
import { deleteDepartment } from "../services/departmentService";

function DepartmentTable({ departments, deleteDepartment }) {

    return (
        <table>
            <thead>
                <tr>
                    <th>Department_Id</th>
                    <th>Department_Name</th>
                    <th>Actions</th>
                </tr>
            </thead>

            <tbody>
                {departments.map((department) => (
                    <tr key={department.departmentId}>
                        <td>{department.departmentId}</td>
                        <td>{department.departmentName}</td>

                        <td>
                            <Link to={`/edit-department/${department.departmentId}`}>
                            <button className="edit-btn"><FaEdit /></button>
                           </Link>

                            <button
                               className={
                               department.status === "ACTIVE" ? "active-btn" : "inactive-btn"
                              }
                              onClick={() =>
                              toggleStatus(department.departmentId)
                              }
                             >
                             {department.status}
                            </button>
                        </td>
                    </tr>
                ))}
            </tbody>
        </table>
    );
}
export default DepartmentTable;