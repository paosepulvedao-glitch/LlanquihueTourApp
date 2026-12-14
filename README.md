![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Evaluacion Formativa Semana 8 – Desarrollo Orientado a Objetos I - LlanquihueTourApp

## 👤 Autor del proyecto
- **Nombre completo:** Paola Sepulveda Olivares
- **Sección:** 2026_204_OL_PRY2202_24684769_PCT
- **Carrera:** Analista Programador Computacional
- **Sede:** DUOC UC Online

---

## 📘 Descripción general del sistema
En este Proyecto correspondiente a la tarea sumativa de la Semana 8, Creamos la interfaz Registrable en el paquete 
model, con el método mostrarResumen(), y la implementamos en ServicioTuristico (con sus tres subclases), 
Trabajadores y Reserva, cada una con su propio mensaje. Después creamos GestorEntidades en data, con una lista 
de tipo Registrable que se recorre con for-each y usa instanceof para aplicar lógica distinta según el tipo. 
Por último armamos VentanaPrincipal, un JFrame con CardLayout, donde se ingresan trabajadores y reservas y 
se muestra el resumen, y se abre desde Main.

---

## 🧱 Estructura general del proyecto

```plaintext
📁 src/
📁 main/
📁 java/      
├──com.llanquihuetour
├───────── data/ 
├─────────────── GestorEntidades.java
├─────────────── GestorServicios.java             
├─────────────── GestorTour.java
├─────────────── GestorTrabajadores.java
├───────── model/    
├─────────────── ExcursionCultural.java
├─────────────── PaseoLacustre.java
├─────────────── Registrable.java
├─────────────── Reserva.java
├─────────────── RutaGastronomica.java
├─────────────── ServicioTuristico.java
├─────────────── Trabajadores.java
├───────── ui/ 
├─────────────── Main.java
├─────────────── VentanaPrincipal.java
📁 resources/
├── tours.txt 
├── trabajadores.xlsx
````

---



## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/paosepulvedao-glitch/LlanquihueTourApp.git
```

2. Abre el proyecto en IntelliJ IDEA.

3. Ejecuta el archivo `Main.java` desde el paquete `ui`, se desplegará la interfaz grafica con JFRAME.
   También se puede ejecutar abriendo el archivo .jar dentro de la carpeta target.(Se requiere JDK 27 o más).

4. Sigue las instrucciones en consola o en la interfaz gráfica (si corresponde).


---

**Repositorio GitHub:** https://github.com/paosepulvedao-glitch/LlanquihueTourApp
**Fecha de entrega:** \[13/12/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones |