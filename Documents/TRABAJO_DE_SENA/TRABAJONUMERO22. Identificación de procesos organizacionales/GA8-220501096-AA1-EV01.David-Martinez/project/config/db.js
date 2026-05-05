const mongoose = require('mongoose');

const conectarDB = async () => {
    if (process.env.NODE_ENV === 'test') return;

    try {
        await mongoose.connect(process.env.DB_URI);
        console.log("Base de datos conectada");
    } catch (error) {
        console.error("Error conexión DB:", error.message);
    }
};

module.exports = conectarDB;