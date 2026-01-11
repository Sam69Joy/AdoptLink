import React, { useEffect, useState } from 'react';
import axios from 'axios';
import './Profile.css';
import { useNavigate } from 'react-router-dom';

function Profile() {
  const navigate = useNavigate();
  const user = JSON.parse(localStorage.getItem('user'));
  const [animals, setAnimals] = useState([]);
  const [message, setMessage] = useState('');

  useEffect(() => {
    if (!user || !user.id) return;
    console.log("Fetching posts for user ID:", user.id); //  Add this
    axios
      .get(`http://localhost:8080/api/animals/created-by/${user.id}`)
      .then((res) => setAnimals(res.data))
      .catch(() => setMessage('Failed to load your posts.'));
  }, [user]);

  const handleDelete = async (animalId) => {
    try {
      await axios.delete(`http://localhost:8080/api/animals/${animalId}?userId=${user.id}`);
      setAnimals((prev) => prev.filter((a) => a.id !== animalId));
      setMessage('Post deleted successfully.');
    } catch {
      setMessage('Error deleting the post.');
    }
  };

  return (
    <div className="profile-container">
      <h2>👤 Your Profile</h2>
      <p><strong>Name:</strong> {user?.name}</p>
      <p><strong>Email:</strong> {user?.email}</p>

      <button className="back-button" onClick={() => navigate('/dashboard')}>
        ← Back to Dashboard
      </button>

      <h3>📝 Your Animal Posts</h3>
      {message && <p className="status-message">{message}</p>}

      <div className="animal-list">
        {animals.length === 0 ? (
          <p>No posts yet.</p>
        ) : (
          animals.map((animal) => (
            <div key={animal.id} className="animal-card">
              <img src={animal.imageUrl} alt={animal.name} className="animal-image" />
              <h4>{animal.name}</h4>
              <p><strong>Type:</strong> {animal.type}</p>
              <p><strong>Post Type:</strong> {animal.postType}</p>
              <p><strong>Location:</strong> {animal.location}</p>
              <button onClick={() => handleDelete(animal.id)} className="delete-button">
                🗑 Delete
              </button>
            </div>
          ))
        )}
      </div>
    </div>
  );
}

export default Profile;
