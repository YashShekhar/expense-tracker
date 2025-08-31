const API_BASE_URL = "http://localhost:8080"

export class AuthService {
    static async login(credentials) {
        const response = await fetch(`${API_BASE_URL}/api/auth/login`, {
            method: 'POST',
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(credentials)
        })

        if (!response.ok) {
            throw new Error('Login Failed');
        }
        return response.json();
    }

    static async register(userDate) {
        const response = await fetch(`${API_BASE_URL}/api/auth/register`, {
            method: 'POST',
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(userDate)
        })

        if (!response.ok) {
            throw new Error('Registration failed')
        }
        return response.json()
    }

    static getToken() {
        if (typeof window === 'undefined') return
        return localStorage.getItem("auth_token")
    }

    static setToken(token) {
        if (typeof window === 'undefined') return
        return localStorage.setItem("auth_token", token)
    }

    static removeToken() {
        if (typeof window === 'undefined') return
        localStorage.removeItem("auth_token")
    }

    static isAuthenticated() {
        return !this.getToken()
    }
}