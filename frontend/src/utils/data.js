// import { toast } from "react-toastify";

// // Validation Functions
// export function isName(str) {
//     return !(str == null || str.length < 2 || !/^[a-z ,.'-]+$/i.test(str));
// }

// export function isUsername(str) {
//     return !(str == null || str.length < 3);
// }

// export function isEmail(str) {
//     return !(str == null || str.length < 4 || !/^\w+@[a-zA-Z_]+?\.[a-zA-Z]{2,3}$/.test(str));
// }

// export function isCharacter(str) {
//     return !(str == null || str.length < 2 || !/^[a-zA-Z]+$/.test(str));
// }

// export function isNumber(str) {
//     return !(str == null || str.length < 2 || !/^[0-9]+$/.test(str));
// }

// export function isMobile(str) {
//     return !(str == null || str.length < 11 || !/^[0-9]+$/.test(str));
// }

// export function isPassword(str) {
//     return !(str == null || str.length < 6);
// }

// // Toast Notification
// export function showToast(type, message) {
//     const toastTypes = {
//         success: toast.success,
//         error: toast.error,
//         info: toast.info,
//         warning: toast.warning,
//     };

//     if (toastTypes[type]) {
//         toastTypes[type](message);
//     } else {
//         console.error("Invalid toast type:", type);
//     }
// }



// // Authentication Functions
// export function isLogin(data) {
//     return (
//         (data.status && data.status === 200 && data.data && typeof data.data === "string" && data.data.toUpperCase().includes("<!DOCTYPE HTML>")) ||
//         (data.status && data.status === 403 && data.data && data.data.message === "Access Denied")
//     );
// }

// export function setAuth(token) {
//     if (token == null) {
//         localStorage.removeItem("token");
//     } else {
//         localStorage.setItem("token", token);
//     }
// }

// export function getAuth() {
//     const token = localStorage.getItem("token");
  
//     if (!token) {
//       return null;
//     }
  
//     try {
//       const base64Url = token.split(".")[1];
//       const base64 = base64Url.replace(/-/g, "+").replace(/_/g, "/");
//       const jsonPayload = decodeURIComponent(
//         atob(base64)
//           .split("")
//           .map((c) => "%" + ("00" + c.charCodeAt(0).toString(16)).slice(-2))
//           .join("")
//       );
  
//       const decodedToken = JSON.parse(jsonPayload);
  
//       if (decodedToken.exp * 1000 < Date.now()) {
//         localStorage.removeItem("token");
//         return null;
//       }
  
//       return token; 
//     } catch (error) {
//       localStorage.removeItem("token"); 
//       return null;
//     }
//   }

// // Cookie Functions
// export function setCookie(name, value, days = 30) {
//     const d = new Date();
//     d.setTime(d.getTime() + days * 24 * 60 * 60 * 1000);
//     const expires = `expires=${d.toUTCString()}`;
//     document.cookie = `${name}=${value}; ${expires}; path=/`;
// }

// export function getCookie(name) {
//     const cookieArr = document.cookie.split(";");
//     for (let c of cookieArr) {
//         c = c.trim();
//         if (c.startsWith(name + "=")) {
//             return c.substring(name.length + 1);
//         }
//     }
//     return "";
// }

// // Confirmation Dialog
// export function confirmDialog(message, callback) {
//     const result = window.confirm(message);
//     if (callback) callback(result);
// }

// // Utility Functions
// export function compareOrder(a, b) {
//     return a.order - b.order;
// }

// export function capitalize(str) {
//     return str.charAt(0).toUpperCase() + str.slice(1);
// }

// export function numberWithCommas(x) {
//     return x ? x.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",") : "0";
// }
