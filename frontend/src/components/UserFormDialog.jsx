import React, { useEffect, useState } from "react";
import {
  Dialog, DialogTitle, DialogContent, DialogActions,
  TextField, Button, MenuItem
} from "@mui/material";
import API from "../api";
 
export default function UserFormDialog({ open, onClose, editingUser, refresh }) {
  const [user, setUser] = useState({
    firstName: "",
    lastName: "",
    email: "",
    phoneNumber: "",
    password: "",
    status: true,
    roles: [],
  });
  const [roles, setRoles] = useState([]);
 
  useEffect(() => {
    if (editingUser) {
      setUser({ ...editingUser, password: "" });
    } else {
      setUser({
        firstName: "",
        lastName: "",
        email: "",
        phoneNumber: "",
        password: "",
        status: true,
        roles: [],
      });
    }
    fetchRoles();
  }, [editingUser]);
 
  const fetchRoles = async () => {
    const res = await API.get("/roles");
    setRoles(res.data.map((r) => r.roleName));
  };
 
  const handleChange = (e) => {
    const { name, value } = e.target;
    setUser({ ...user, [name]: value });
  };
 
  const handleSave = async () => {
    if (user.id) {
      await API.put(`/users/${user.id}`, user);
    } else {
      await API.post("/users", user);
    }
    refresh();
    onClose();
  };
 
  return (
    <Dialog open={open} onClose={onClose} fullWidth>
      <DialogTitle>{user.id ? "Edit User" : "Add User"}</DialogTitle>
      <DialogContent>
        <TextField margin="dense" label="First Name" fullWidth name="firstName"
          value={user.firstName} onChange={handleChange} />
        <TextField margin="dense" label="Last Name" fullWidth name="lastName"
          value={user.lastName} onChange={handleChange} />
        <TextField margin="dense" label="Email" fullWidth name="email"
          value={user.email} onChange={handleChange} />
        <TextField margin="dense" label="Phone Number" fullWidth name="phoneNumber"
          value={user.phoneNumber} onChange={handleChange} />
        <TextField margin="dense" label="Password" type="password" fullWidth name="password"
          value={user.password} onChange={handleChange} />
        <TextField select margin="dense" label="Status" fullWidth name="status"
          value={user.status} onChange={handleChange}>
          <MenuItem value={true}>Active</MenuItem>
          <MenuItem value={false}>Inactive</MenuItem>
        </TextField>
        <TextField select margin="dense" label="Roles" fullWidth name="roles" SelectProps={{ multiple: true }}
          value={user.roles} onChange={(e) => setUser({ ...user, roles: e.target.value })}>
          {roles.map((role) => (
            <MenuItem key={role} value={role}>{role}</MenuItem>
          ))}
        </TextField>
      </DialogContent>
      <DialogActions>
        <Button onClick={onClose}>Cancel</Button>
        <Button variant="contained" onClick={handleSave}>Save</Button>
      </DialogActions>
    </Dialog>
  );
}
 