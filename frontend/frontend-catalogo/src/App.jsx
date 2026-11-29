import { useState, useEffect } from 'react';

// URL del microservicio desplegado en WildFly
const API_URL = 'http://localhost:8080/catalogo-microservicio-1.0-SNAPSHOT/resources/productos';

function App() {
  const [productos, setProductos] = useState([]);
  const [nombre, setNombre] = useState('');
  const [precio, setPrecio] = useState('');
  const [stock, setStock] = useState('');
  const [error, setError] = useState('');

  // Cargar productos (GET)
  const cargarProductos = async () => {
    try {
      const respuesta = await fetch(API_URL);
      if (!respuesta.ok) throw new Error(`HTTP ${respuesta.status}`);
      const datos = await respuesta.json();
      setProductos(datos);
      setError('');
    } catch (err) {
      console.error('Error conectando con el microservicio:', err);
      setError('No se pudo conectar con el microservicio. ¿Está levantado el backend?');
    }
  };

  useEffect(() => {
    cargarProductos();
  }, []);

  // Crear nuevo producto (POST)
  const agregarProducto = async (e) => {
    e.preventDefault();
    const nuevoProducto = {
      nombre,
      precio: parseFloat(precio),
      stock: parseInt(stock, 10),
    };

    try {
      const respuesta = await fetch(API_URL, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(nuevoProducto),
      });
      if (!respuesta.ok) throw new Error(`HTTP ${respuesta.status}`);
      setNombre('');
      setPrecio('');
      setStock('');
      cargarProductos();
    } catch (err) {
      console.error('Error al guardar:', err);
      setError('No se pudo guardar el producto.');
    }
  };

  // Eliminar producto (DELETE)
  const eliminarProducto = async (id) => {
    try {
      await fetch(`${API_URL}/${id}`, { method: 'DELETE' });
      cargarProductos();
    } catch (err) {
      console.error('Error al eliminar:', err);
      setError('No se pudo eliminar el producto.');
    }
  };

  return (
    <div style={{ maxWidth: '700px', margin: '30px auto', fontFamily: 'sans-serif' }}>
      <h2>Microservicio de Catálogo (Jakarta EE + MySQL + React)</h2>

      {error && (
        <p style={{ color: 'white', background: '#c0392b', padding: '8px', borderRadius: '4px' }}>
          {error}
        </p>
      )}

      <form onSubmit={agregarProducto} style={{ display: 'flex', gap: '10px', marginBottom: '20px' }}>
        <input
          type="text"
          placeholder="Nombre del producto"
          value={nombre}
          onChange={(e) => setNombre(e.target.value)}
          required
        />
        <input
          type="number"
          step="0.01"
          placeholder="Precio ($)"
          value={precio}
          onChange={(e) => setPrecio(e.target.value)}
          required
        />
        <input
          type="number"
          placeholder="Stock"
          value={stock}
          onChange={(e) => setStock(e.target.value)}
          required
        />
        <button type="submit">Guardar</button>
      </form>

      <table border="1" cellPadding="8" style={{ width: '100%', borderCollapse: 'collapse' }}>
        <thead>
          <tr>
            <th>ID</th>
            <th>Producto</th>
            <th>Precio</th>
            <th>Stock</th>
            <th>Acción</th>
          </tr>
        </thead>
        <tbody>
          {productos.map((prod) => (
            <tr key={prod.id}>
              <td>{prod.id}</td>
              <td>{prod.nombre}</td>
              <td>${Number(prod.precio).toFixed(2)}</td>
              <td>{prod.stock}</td>
              <td>
                <button onClick={() => eliminarProducto(prod.id)}>Eliminar</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default App;