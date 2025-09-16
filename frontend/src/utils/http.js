import axios from "axios";

const BASE_URL = "http://localhost:8060";

// ✅ Create axios instance
const api = axios.create({
  baseURL: BASE_URL,
});

// ✅ Attach token automatically to every request
api.interceptors.request.use((config) => {
  const token = localStorage.getItem("token");
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

// --------------------- //
// Wrapper Functions
// --------------------- //

export async function get(url) {
  try {
    const response = await api.get(url);
    return response.data;
  } catch (error) {
    return error.response?.data || { error: "An error occurred" };
  }
}

export async function post(url, data) {
  try {
    const response = await api.post(url, data);
    return response.data;
  } catch (error) {
    return error.response?.data || { error: "An error occurred" };
  }
}

export async function patch(url, data) {
  try {
    const response = await api.patch(url, data);
    return response.data;
  } catch (error) {
    return error.response?.data || { error: "An error occurred" };
  }
}

export async function put(url, data) {
  try {
    const response = await api.put(url, data);
    return response.data;
  } catch (error) {
    return error.response?.data || { error: "An error occurred" };
  }
}

export async function del(url) {
  try {
    const response = await api.delete(url);
    return response.data;
  } catch (error) {
    return error.response?.data || { error: "An error occurred" };
  }
}
