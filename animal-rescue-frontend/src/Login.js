import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { useNavigate } from 'react-router-dom';
import './Login.css';

function Login() {
  const [formData, setFormData] = useState({
    email: '',
    password: ''
  });

  const [message, setMessage] = useState('');
  const navigate = useNavigate();

  useEffect(() => {
    document.title = "AdoptLink | Login";
  }, []);

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      const res = await axios.post('http://localhost:8080/api/users/login', formData);
      localStorage.setItem("user", JSON.stringify(res.data)); // store session
      setMessage(`Welcome, ${res.data.name}!`);
      navigate('/dashboard'); // redirect to dashboard
    } catch (err) {
      setMessage('Login failed. Please check your email and password.');
    }
  };

  return (
    <div className="login-container">
      <header>
        <h1>AdoptLink</h1>
      </header>

      <h2>🔐 Login</h2>
      <form onSubmit={handleSubmit}>
        <input type="email" name="email" placeholder="Email" onChange={handleChange} required /><br /><br />
        <input type="password" name="password" placeholder="Password" onChange={handleChange} required /><br /><br />
        <button type="submit">Login</button>
      </form>
      {message && <p>{message}</p>}

      <p>Don’t have an account?</p>
      <button onClick={() => navigate('/')}>Go to Register</button>
    </div>
  );
}

export default Login;
