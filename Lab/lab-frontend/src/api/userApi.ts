import type {
    AuthLog,
    LoginRequest,
    LoginResponse,
    RegisterRequest,
    RegisterResponse
} from "./types/user.ts";
import axiosInstance from "../axios/axios.ts";


const userApi = {
    register: async (data: RegisterRequest) => {
        return await axiosInstance.post<RegisterResponse>('/users/register', data);
    },
    login: async (data: LoginRequest) => {
        return await axiosInstance.post<LoginResponse>('/users/login', data);
    },
    logs: async () => {
        return await axiosInstance.get<AuthLog[]>('/users/auth-logs');
    },
    // update: async (id: string, data: AuthLogFormData) => {
    //     return await axiosInstance.put(`/users/auth-logs/${id}`,data)
    // },
    deleteById: async (id: string) => {
        return await axiosInstance.delete(`/users/auth-logs/${id}`)
    }
};

export default userApi;