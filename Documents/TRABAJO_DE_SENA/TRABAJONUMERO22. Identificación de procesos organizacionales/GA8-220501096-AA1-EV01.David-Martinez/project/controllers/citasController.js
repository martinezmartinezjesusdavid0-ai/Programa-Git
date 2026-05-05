const Cita = require('../models/Cita');

exports.crearCita = async (req, res) => {
    try {
        const nuevaCita = new Cita(req.body);
        await nuevaCita.save();
        res.status(201).json(nuevaCita);
    } catch (error) {
        res.status(500).json({ error: error.message });
    }
};

exports.obtenerCitas = async (req, res) => {
    const citas = await Cita.find();
    res.json(citas);
};