![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Evaluacion Final Transversal – Desarrollo Orientado a Objetos I - LlanquihueTourEFT

## 👤 Autor del proyecto
- **Nombre completo:** Paola Sepulveda Olivares
- **Sección:** 2026_204_OL_PRY2202_24684769_PCT
- **Carrera:** Analista Programador Computacional
- **Sede:** DUOC UC Online

---

## 📘 Descripción general del sistema
Llanquihue Tour es un prototipo en Java que digitaliza la gestión de una agencia de turismo de la Región de 
Los Lagos. El sistema modela clientes, guías, proveedores, paquetes turísticos y reservas, y carga sus datos desde 
archivos .txt validando el RUT con una excepción personalizada. Aplica encapsulamiento, composición, herencia desde
Persona, polimorfismo con la interfaz Registrable y colecciones con ArrayList. Un menú por consola permite consultar,
buscar, filtrar y crear reservas, controlando los cupos para evitar sobreventas. 
El código está organizado en los paquetes model, interfaces, data, util y ui.

---

## 🧱 Estructura general del proyecto

```plaintext

📁 resources/
├── actividadTuristica.txt 
├── cliente.xlsx
├── guia.txt 
├── paqueteTuristico.xlsx
├── proveedorServicio.txt 
├── reserva.xlsx
📁 src/
  📁 cl.duoc.llanquihuetour/ 
├─────── 📁data/ 
├───────────── GestionReservas.java
├───────────── LectorArchivos.java         
├─────── 📁interfaces/    
├───────────── Registrable  
├─────── 📁model/    
├──────────── ActividadTuristica.java
├──────────── Cliente.java
├──────────── Direccion.java
├──────────── Guia.java
├──────────── PaqueteTuristico.java
├──────────── Persona.java
├──────────── ProveedorServicio.java
├──────────── Reserva.java
├──────────── Rut.java
├─────── 📁ui/ 
├──────────── Main.java
├─────── 📁util/ 
├──────────── RutInvalidoException

````

---



## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/paosepulvedao-glitch/LlanquihueTourApp.git
```

2. Abre el proyecto en IntelliJ IDEA.

3. Ejecuta el archivo `Main.java` desde el paquete `ui`, se desplegará la interfaz para ser utilizada con Scanner.

4. Sigue las instrucciones en consola o en la interfaz gráfica (si corresponde).


---

**Repositorio GitHub:** https://github.com/paosepulvedao-glitch/LlanquihueTourApp
**Fecha de entrega:** \[20/12/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones |