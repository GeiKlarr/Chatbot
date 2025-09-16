export function logout() {
  // clear stored auth
  localStorage.removeItem("token");
  sessionStorage.removeItem("token");
}

export function isAuthenticated() {
  return !!localStorage.getItem("auth"); 
}
