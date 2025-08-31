import { AuthService } from "./auth"

const API_BASE_URL = "http://localhost:8080"

export class CategoryService {
    static async getAll() {
        const token = AuthService.getToken()

        if (!token) throw new Error('No authentication token')

        const response = await fetch(`${API_BASE_URL}/api/categories`, {
            method: "GET",
            headers: {
                "Authorization": `Bearer ${token}`,
                "Content-Type": "application/json"
            }
        })

        if (!response.ok) {
            throw new Error('failed to fetch categories')
        }

        return response.json()
    }

    static async create(categoryData) {
        const token = AuthService.getToken();

        if (!token) throw new Error('No authentication token')

        const response = await fetch(`${API_BASE_URL}/api/categories`, {
            method: "POST",
            headers: {
                Authorization: `Bearer ${token}`,
                "Content-Type": "application/json"
            },
            body: JSON.stringify(categoryData)
        })

        if (!response.ok) {
            throw new Error(`Failed to create category`)
        }
        return response.json()
    }

    static async delete(id) {
        const token = AuthService.getToken()

        if (!token) throw new Error('No authentication token')

        const response = await fetch(`${API_BASE_URL}/api/catgories/${id}`, {
            method: "DELETE",
            headers: {
                Authorization: `Bearer ${token}`
            }

        })
        if (!response.ok) throw new Error('Failed to delete category')
    }
}