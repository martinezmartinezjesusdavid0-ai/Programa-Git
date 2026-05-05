require('dotenv').config();

const express = require('express');
const conectarDB = require('./config/db');

conectarDB();

const authRoutes = require('./routes/authRoutes');
const citasRoutes = require('./routes/citasRoutes');

const app = express();
app.use(express.json());

app.use('/api/auth', authRoutes);
app.use('/api/citas', citasRoutes);

app.get('/', (req, res) => {
    res.send('API de Citas Médicas funcionando correctamente');
});

app.listen(3000, () => console.log("Servidor corriendo en puerto 3000"));