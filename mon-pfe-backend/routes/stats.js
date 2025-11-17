const express = require('express');
const router = express.Router();
const User = require('../models/User');

router.get('/overview', async (req, res) => {
  try {
    const activeJobs = 250; // Placeholder
    const companies = await User.countDocuments({ role: 'company' });
    const students = await User.countDocuments({ role: 'student' });

    res.json({
      success: true,
      data: {
        activeJobs,
        companies,
        students
      }
    });
  } catch (error) {
    console.error('Stats error:', error);
    res.status(500).json({
      success: false,
      message: 'Erreur lors de la récupération des statistiques'
    });
  }
});

router.get('/domains', async (req, res) => {
  try {
    // Placeholder data
    res.json({
      success: true,
      data: [
        { domain: 'informatique', count: 125 },
        { domain: 'marketing', count: 45 },
        { domain: 'finance', count: 38 },
        { domain: 'genie', count: 42 }
      ]
    });
  } catch (error) {
    console.error('Domain stats error:', error);
    res.status(500).json({
      success: false,
      message: 'Erreur lors de la récupération des statistiques par domaine'
    });
  }
});

module.exports = router;

