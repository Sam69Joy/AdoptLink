import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import Register from './Register';
import Login from './Login';
import Dashboard from './Dashboard';
import RescuePosts from './RescuePosts';
import AnimalsForAdoption from './AnimalsForAdoption';
import Profile from './Profile'; //  Import Profile
import ProtectedRoute from './components/ProtectedRoute';

function App() {
  return (
    <Router>
      <Routes>
        <Route path="/" element={<Register />} />
        <Route path="/login" element={<Login />} />
        <Route
          path="/dashboard"
          element={
            <ProtectedRoute>
              <Dashboard />
            </ProtectedRoute>
          }
        />
        <Route
          path="/rescue-posts"
          element={
            <ProtectedRoute>
              <RescuePosts />
            </ProtectedRoute>
          }
        />
        <Route
          path="/adoption-posts"
          element={
            <ProtectedRoute>
              <AnimalsForAdoption />
            </ProtectedRoute>
          }
        />
        <Route
          path="/profile"
          element={
            <ProtectedRoute>
              <Profile />
            </ProtectedRoute>
          }
        />
      </Routes>
    </Router>
  );
}

export default App;
