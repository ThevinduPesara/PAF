import React, { useEffect } from 'react'
import { useNavigate, useSearchParams } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

export default function OAuthCallback() {
    const [searchParams] = useSearchParams()
    const { login } = useAuth()
    const navigate = useNavigate()

    useEffect(() => {
        const token = searchParams.get('token')
        if (token) {
            login(token)
            navigate('/resources')
        } else {
            navigate('/login')
        }
    }, [searchParams, login, navigate])

    return (
        <div className="flex items-center justify-center min-h-screen">
            <div className="spinner"></div>
            <p className="ml-3 text-secondary">Completing authentication...</p>
        </div>
    )
}
