![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Evaluacion Formativa Semana 7 – Desarrollo Orientado a Objetos I - LlanquihueTourApp

## 👤 Autor del proyecto
- **Nombre completo:** Paola Sepulveda Olivares
- **Sección:** 2026_204_OL_PRY2202_24684769_PCT
- **Carrera:** Analista Programador Computacional
- **Sede:** DUOC UC Online

---

## 📘 Descripción general del sistema
Este proyecto corresponde a mi tarea formativa correspondiente a la semana 7 del actual
bimestre. Trata de la aplicacion de polimorfismo y colecciones genericas sobre la jerarquia de clases de los
servicios turisticos de LlanquihueTourApp. El metodo mostrarInformacion() esta definido en la superclase
ServicioTuristico y se sobreescribe en cada subclase (RutaGastronomica, PaseoLacustre y ExcursionCultural) con la
informacion especifica de cada tipo de servicio. En GestorServicios los servicios se guardan en una lista de tipo
`List<ServicioTuristico>` y desde Main se recorre con un for-each, de manera que cada objeto muestra su propia
informacion segun su tipo. Esto permite que el sistema este mas organizado y que se pueda ampliar a futuro con
nuevos tipos de servicios sin modificar el codigo existente.

---

## 🧱 Estructura general del proyecto

```plaintext
📁 src/
📁 main/
📁 java/      
├──com.llanquihuetour
├───────── data/ 
├─────────────── GestorServicios.java             
├─────────────── GestorTour.java
├─────────────── GestorTrabajadores.java
├───────── model/    
├─────────────── ExcursionCultural.java
├─────────────── PaseoLacustre.java
├─────────────── Reserva.java
├─────────────── RutaGastronomica.java
├─────────────── ServicioTuristico.java
├─────────────── Trabajadores.java
├───────── ui/ 
├─────────────── Main.java
📁 resources/
├── tours.txt 
├── trabajadores.xlsx
````

---



## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/paosepulvedao-glitch/Sumativa2_Semana5_LlanquihueTour.git
```

2. Abre el proyecto en IntelliJ IDEA.

3. Ejecuta el archivo `Main.java` desde el paquete `ui`. También se puede ejecutar abriendo
   el archivo .jar dentro de la carpeta target.(Se requiere JDK 27 o más).

4. Sigue las instrucciones en consola o en la interfaz gráfica (si corresponde).


---

**Repositorio GitHub:** https://github.com/paosepulvedao-glitch/Sumativa2_Semana5_LlanquihueTour
**Fecha de entrega:** \[07/12/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones |