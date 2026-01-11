// src/AnimalsForAdoption.js
import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import axios from 'axios';
import './AnimalsForAdoption.css';

function AnimalsForAdoption() {
  const [animals, setAnimals] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const navigate = useNavigate();

  useEffect(() => {
    const fetchAdoptionAnimals = async () => {
      try {
        const response = await axios.get('http://localhost:8080/api/animals/post-type/adoption');
        setAnimals(response.data);
      } catch (err) {
        console.error(err);
        setError('Failed to load animals for adoption.');
      } finally {
        setLoading(false);
      }
    };

    fetchAdoptionAnimals();
  }, []);

  return (
    <div className="adoption-posts-container">

      <center>
      <h1>AdoptLink</h1>
     </center>  

      <h2>🐶 Animals for Adoption</h2>

      <button className="back-button" onClick={() => navigate('/dashboard')}>
        ← Back to Dashboard
      </button>

      {loading && <p>Loading adoption posts...</p>}
      {error && <p className="error">{error}</p>}

      <div className="adoption-posts-list">
        {animals.map((animal) => (
          <div key={animal.id} className="adoption-card">
            <img src={animal.imageUrl} alt={animal.name} className="animal-image" />
            <h3>{animal.name}</h3>
            <p><strong>Type:</strong> {animal.type}</p>
            <p><strong>Breed:</strong> {animal.breed}</p>
            <p><strong>Description:</strong> {animal.description}</p>
            <p><strong>Location:</strong> {animal.location}</p>
            <a href={animal.mapLink} target="_blank" rel="noopener noreferrer">
              📍 View on Map
            </a>
          </div>
        ))}
      </div>
    </div>
  );
}

export default AnimalsForAdoption;
