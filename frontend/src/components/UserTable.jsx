import React, { useEffect, useState } from "react";
import {
  Table, TableBody, TableCell, TableContainer, TableHead, TableRow,
  Paper, IconButton, Tooltip, TextField, Button, TableSortLabel,
  TablePagination, MenuItem, Select, FormControl, InputLabel
} from "@mui/material";
import { Edit, Delete } from "@mui/icons-material";
import API from "../api";
 
export default function UserTable({ onEdit }) {
  const [users, setUsers] = useState([]);
  const [search, setSearch] = useState("");
  const [statusFilter, setStatusFilter] = useState("ALL");
  const [roleFilter, setRoleFilter] = useState("ALL");
 
  // sorting
  const [order, setOrder] = useState("asc");
  const [orderBy, setOrderBy] = useState("id");
 
  // pagination
  const [page, setPage] = useState(0);
  const [rowsPerPage, setRowsPerPage] = useState(5);
 
  useEffect(() => {
    fetchUsers();
  }, []);
 
  const fetchUsers = async () => {
    const res = await API.get("/users");
    setUsers(res.data);
  };
 
  const deleteUser = async (id) => {
    if (window.confirm("Delete this user?")) {
      await API.delete(`/users/${id}`);
      fetchUsers();
    }
  };
 
  // sorting logic
  const handleSort = (property) => {
    const isAsc = orderBy === property && order === "asc";
    setOrder(isAsc ? "desc" : "asc");
    setOrderBy(property);
  };
 
  const sortedUsers = [...users].sort((a, b) => {
    if (!a[orderBy] || !b[orderBy]) return 0;
    return order === "asc"
      ? a[orderBy].toString().localeCompare(b[orderBy].toString())
      : b[orderBy].toString().localeCompare(a[orderBy].toString());
  });
 
  // filter + search
  const filteredUsers = sortedUsers.filter((u) => {
    const matchesSearch =
      `${u.firstName} ${u.lastName} ${u.email}`
        .toLowerCase()
        .includes(search.toLowerCase());
 
    const matchesStatus =
      statusFilter === "ALL" ||
      (statusFilter === "ACTIVE" && u.status) ||
      (statusFilter === "INACTIVE" && !u.status);
 
    const matchesRole =
      roleFilter === "ALL" ||
      (u.roles && u.roles.includes(roleFilter));
 
    return matchesSearch && matchesStatus && matchesRole;
  });
 
  // pagination
  const paginatedUsers = filteredUsers.slice(
    page * rowsPerPage,
    page * rowsPerPage + rowsPerPage
  );
 
  return (
    <Paper sx={{ padding: 2 }}>
      {/* Toolbar with search & filters */}
      <div style={{ display: "flex", gap: "10px", marginBottom: "15px" }}>
        <TextField
          size="small"
          label="Search"
          value={search}
          onChange={(e) => setSearch(e.target.value)}
        />
        <FormControl size="small">
          <InputLabel>Status</InputLabel>
          <Select
            value={statusFilter}
            label="Status"
            onChange={(e) => setStatusFilter(e.target.value)}
            style={{ minWidth: "120px" }}
          >
            <MenuItem value="ALL">All</MenuItem>
            <MenuItem value="ACTIVE">Active</MenuItem>
            <MenuItem value="INACTIVE">Inactive</MenuItem>
          </Select>
        </FormControl>
        <FormControl size="small">
          <InputLabel>Role</InputLabel>
          <Select
            value={roleFilter}
            label="Role"
            onChange={(e) => setRoleFilter(e.target.value)}
            style={{ minWidth: "120px" }}
          >
            <MenuItem value="ALL">All</MenuItem>
            <MenuItem value="USER">User</MenuItem>
            <MenuItem value="ADMIN">Admin</MenuItem>
            {/* you can fetch roles dynamically if needed */}
          </Select>
        </FormControl>
        <Button variant="contained" onClick={() => onEdit(null)}>+ Add User</Button>
      </div>
 
      {/* User table */}
      <TableContainer>
        <Table>
          <TableHead>
            <TableRow>
              {["id", "firstName", "email", "phoneNumber", "status"].map((col) => (
                <TableCell key={col}>
                  <TableSortLabel
                    active={orderBy === col}
                    direction={orderBy === col ? order : "asc"}
                    onClick={() => handleSort(col)}
                  >
                    {col.toUpperCase()}
                  </TableSortLabel>
                </TableCell>
              ))}
              <TableCell>Roles</TableCell>
              <TableCell>Actions</TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {paginatedUsers.map((u) => (
              <TableRow key={u.id}>
                <TableCell>{u.id}</TableCell>
                <TableCell>{u.firstName} {u.lastName}</TableCell>
                <TableCell>{u.email}</TableCell>
                <TableCell>{u.phoneNumber}</TableCell>
                <TableCell>{u.status ? "Active" : "Inactive"}</TableCell>
                <TableCell>{u.roles.join(", ")}</TableCell>
                <TableCell>
                  <Tooltip title="Edit">
                    <IconButton color="primary" onClick={() => onEdit(u)}>
                      <Edit />
                    </IconButton>
                  </Tooltip>
                  <Tooltip title="Delete">
                    <IconButton color="error" onClick={() => deleteUser(u.id)}>
                      <Delete />
                    </IconButton>
                  </Tooltip>
                </TableCell>
              </TableRow>
            ))}
          </TableBody>
        </Table>
      </TableContainer>
 
      {/* Pagination controls */}
      <TablePagination
        component="div"
        count={filteredUsers.length}
        page={page}
        onPageChange={(e, newPage) => setPage(newPage)}
        rowsPerPage={rowsPerPage}
        onRowsPerPageChange={(e) => {
          setRowsPerPage(parseInt(e.target.value, 10));
          setPage(0);
        }}
      />
    </Paper>
  );
}
 