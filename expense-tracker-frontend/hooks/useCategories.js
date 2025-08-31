import { useEffect, useState } from "react";
import { CategoryService } from "../src/lib/category";

export function useCategories() {
    const [categories, setCategories] = useState([]);
    const [isLoading, setIsLoading] = useState(false);

    const fetchCategories = async () => {
        try {
            setIsLoading(true)
            const data = await CategoryService.getAll();
            setCategories(data);
        } catch (error) {
            console.log(error)
        } finally {
            setIsLoading(false)
        }
    }

    const createCategory = async (categoryData) => {
        try {
            const newCategory = await CategoryService.create(categoryData)
            setCategories((prev) => [...prev, newCategory])
            console.log('category added successfully')
            return newCategory
        } catch (error) {
            console.log(error)
        }
    }

    const deleteCategory = async (id) => {
        try {
            await CategoryService.delete(id)
            setCategories((prev) => prev.filter((cat) => cat.id !== id))
            console.log('successfully deleted category')
        } catch (error) {
            console.log(error)
            throw error
        }
    }

    useEffect(() => {
        fetchCategories()
    }, [])

    return {
        categories,
        isLoading,
        createCategory,
        deleteCategory,
        refetch: fetchCategories
    }
}