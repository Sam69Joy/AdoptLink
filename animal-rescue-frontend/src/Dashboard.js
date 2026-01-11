import React from 'react';
import { useNavigate } from 'react-router-dom';
import './Dashboard.css';

function Dashboard() {
  const userName = JSON.parse(localStorage.getItem('user'))?.name;
  const navigate = useNavigate();

  const handleLogout = () => {
    localStorage.clear();
    navigate('/login');
  };

  return (
    <div className="dashboard-container">
      <header className="dashboard-header">
        <h1>AdoptLink</h1>
        <button className="logout-button" onClick={handleLogout}>
          Logout
        </button>
      </header>

      <main className="dashboard-main">
        <h2>👋 Welcome, {userName || 'Guest'}</h2>

        <div className="dashboard-buttons">
          <button onClick={() => navigate('/rescue-posts')}>Rescue Posts</button>
          <button onClick={() => navigate('/adoption-posts')}>Animals for Adoption</button>
          <button onClick={() => navigate('/profile')}>Your Profile</button> {/*  Updated */}
        </div>
      </main>
    </div>
  );
}

export default Dashboard;
