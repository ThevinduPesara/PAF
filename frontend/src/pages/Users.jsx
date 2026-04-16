import React, { useState, useEffect } from 'react'
import { api } from '../api/client'
import toast from 'react-hot-toast'
import { useAuth } from '../context/AuthContext'

export default function Users() {
    const { user: currentUser } = useAuth()
    const [users, setUsers] = useState([])
    const [loading, setLoading] = useState(true)

    useEffect(() => {
        loadUsers()
    }, [])

    const loadUsers = async () => {
        try {
            const { data } = await api.get('/admin/users')
            setUsers(data)
        } catch (e) {
            toast.error('Failed to load users')
        } finally {
            setLoading(false)
        }
    }

    const handleRoleChange = async (userId, newRole) => {
        try {
            await api.patch(`/admin/users/${userId}/role`, { role: newRole })
            toast.success('User role updated successfully')
            setUsers(users.map(u => u.id === userId ? { ...u, role: newRole } : u))
        } catch (e) {
            toast.error('Failed to update user role')
            loadUsers() // Re-fetch to revert the dropdown visually
        }
    }

    if (loading) return <div className="spinner m-10 justify-center flex"></div>

    return (
        <div>
            <div className="page-header">
                <h1 className="page-title">User Directory</h1>
                <p className="page-subtitle">Manage system access and roles</p>
            </div>

            <div className="grid grid-auto mt-6">
                {users.map(u => (
                    <div key={u.id} className="card flex flex-col items-center text-center">
                        <div className="mb-4">
                            {u.picture ? (
                                <img src={u.picture} alt={u.name} className="w-16 h-16 rounded-full object-cover border-2 border-[var(--bg-secondary)]" />
                            ) : (
                                <div className="w-16 h-16 rounded-full bg-[var(--bg-secondary)] text-[var(--text-primary)] font-bold text-xl flex items-center justify-center">
                                    {u.name.charAt(0).toUpperCase()}
                                </div>
                            )}
                        </div>
                        <h3 className="font-semibold text-lg">{u.name}</h3>
                        <p className="text-secondary text-sm mb-4">{u.email}</p>

                        <div className="w-full mt-auto pt-4 border-t border-[var(--border)]">
                            <label className="text-xs text-secondary text-left block mb-1">System Role</label>
                            <select 
                                className="form-control text-sm font-semibold text-center py-2"
                                value={u.role}
                                onChange={(e) => handleRoleChange(u.id, e.target.value)}
                                disabled={u.id === currentUser?.id} // Prevent admin from accidentally demoting themselves completely
                            >
                                <option value="USER">Base User</option>
                                <option value="TECHNICIAN">Technician</option>
                                <option value="ADMIN">Administrator</option>
                            </select>
                        </div>

                        <div className="w-full mt-3 flex justify-between text-xs text-muted">
                            <span>Provider: <span className="uppercase">{u.provider || 'Local'}</span></span>
                            <span>{new Date(u.createdAt).toLocaleDateString()}</span>
                        </div>
                    </div>
                ))}
            </div>
        </div>
    )
}
