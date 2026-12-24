import axios from "axios";
const URL = "http://localhost:1677/api/auth";

export async function login(email, password){
     const response = await axios.post(`${URL}/login`, {
        email,
        password
    });

    return response.data;
}

export async function register(email, password, nombre, username, rol){
    const response = await axios.post(`${URL}/register`,{
        email,
        password,
        nombre, 
        username,   
        rol
    });
    return response.data;

}

export async function forgotPass(email){
    const response = await axios.post(`${URL}/forgot-password`,{
        email
    });
    return response.data;
}

export async function resetPass(token, password){
    const response = await axios.post(`${URL}/reset-password`,{
        token,
        password
    });
    return response.data;

}