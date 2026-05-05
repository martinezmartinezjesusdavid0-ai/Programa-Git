const User = require('../models/User');
const jwt = require('jsonwebtoken');

exports.registrar = async (req, res) => {
    try {
        const { nombre, email, password } = req.body;

        const existe = await User.findOne({ email });
        if (existe) {
            return res.status(400).json({ mensaje: "El usuario ya existe" });
        }

        const usuario = new User({ nombre, email, password });
        await usuario.save();

        res.status(201).json({ mensaje: "Usuario registrado" });

    } catch (error) {
        res.status(500).json({ error: error.message });
    }
};

exports.login = async (req, res) => {
    try {
        const { email, password } = req.body;

        const usuario = await User.findOne({ email });
        if (!usuario) {
            return res.status(404).json({ mensaje: "Usuario no encontrado" });
        }

        const valido = await usuario.comparePassword(password);
        if (!valido) {
            return res.status(401).json({ mensaje: "Contraseña incorrecta" });
        }

        const token = jwt.sign(
            { id: usuario._id },
            process.env.JWT_SECRET,
            { expiresIn: '1h' }
        );

        res.json({ token });

    } catch (error) {
        res.status(500).json({ error: error.message });
    }
};