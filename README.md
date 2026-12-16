<div align="center">

# 🕵️ Analizador rápido de un sitio web

**Analizador rápido de un sitio web: IP, puertos abiertos y cabeceras HTTP, con interfaz gráfica.**

![Java](https://img.shields.io/badge/Java-21%2B-orange)
![Maven](https://img.shields.io/badge/build-Maven-C71A36)
![UI](https://img.shields.io/badge/UI-Swing-blue)
![Uso](https://img.shields.io/badge/uso-solo%20con%20autorización-red)
![Licencia](https://img.shields.io/badge/licencia-MIT-green)

</div>

---

## ⚠️ Aviso legal e importante

> Esta herramienta resuelve la IP de un dominio, **escanea puertos comunes** (incluyendo SSH, bases de datos, correo, etc.) y consulta cabeceras HTTP del sitio.
>
> **Úsala únicamente en dominios de tu propiedad o sobre los que tengas autorización explícita.** Escanear puertos de sistemas de terceros sin permiso puede constituir un delito en la mayoría de los países. El autor y los colaboradores de este repositorio no se hacen responsables del uso indebido de esta herramienta.

## 📸 Capturas reales (compilado y ejecutado)

**1. Diálogo de entrada — se pide la URL a analizar:**

<p align="center">
  <img width="292" height="72" alt="image" src="https://github.com/user-attachments/assets/985f8b27-dfd9-486a-8218-545a32b2c374" />
</p>

**2. Resultado del escaneo de puertos:**

<p align="center">
  <img width="262" height="92" alt="image" src="https://github.com/user-attachments/assets/029c4b65-0aa1-45c6-a3f4-2b25aaaa2a27" />
</p>

**3. Resultado final del análisis (IP, servidor, cabeceras):**

<p align="center">
  <img width="296" height="192" alt="image" src="https://github.com/user-attachments/assets/045cc4d2-dcc8-4e73-82ea-19c9508a8baf" />
</p>

> Capturas tomadas compilando el proyecto con `javac`/Maven y ejecutándolo contra un dominio público de prueba.

## 📑 Tabla de contenido

- [Descripción](#-descripción)
- [Características](#-características)
- [Tecnologías](#-tecnologías)
- [Requisitos previos](#-requisitos-previos)
- [Instalación y compilación](#-instalación-y-compilación)
- [Uso](#-uso)
- [Estructura del proyecto](#-estructura-del-proyecto)
- [Cómo funciona](#-cómo-funciona)
- [Roadmap](#-roadmap)
- [Contribuir](#-contribuir)
- [Licencia](#-licencia)
- [Autor](#-autor)

## 📖 Descripción

**Haker** es una pequeña utilidad de escritorio en Java (Swing) que, a partir de una URL ingresada por el usuario, realiza un análisis rápido:

1. Resuelve la **dirección IP** del dominio.
2. Escanea una lista de **puertos comunes** para ver cuáles están abiertos.
3. Consulta **cabeceras HTTP** relevantes del sitio (servidor, tecnología, políticas de frames, etc.).
4. Detecta heurísticamente si el sitio está construido con **WordPress**.
5. Muestra todo el resultado en ventanas emergentes (`JOptionPane`).

Todo el flujo es guiado por diálogos, sin necesidad de usar la consola.

## ✨ Características

- 🌐 **Resolución de IP** a partir de la URL ingresada
- 🚪 **Escaneo de 15 puertos comunes**: FTP, SSH, SMTP, DNS, HTTP/HTTPS, POP3, IMAP, SMTPS, IMAPS, POP3S, MySQL, PostgreSQL y HTTP alternativo
- 📋 **Lectura de cabeceras HTTP**: `Server`, `X-Powered-By`, `X-Frame-Options`, `Content-Type`, `Content-Length`, `Connection`, `Date`
- 🧩 **Detección de WordPress** buscando patrones (`wp-content`, `wp-includes`, `wordpress`) en el HTML de la página
- 🖱️ **Interfaz 100% gráfica**: no requiere terminal, todo se maneja con cuadros de diálogo de Swing

## 🛠️ Tecnologías

| Categoría | Herramienta |
|---|---|
| Lenguaje | Java 21+ |
| Interfaz gráfica | Java Swing (`JOptionPane`) |
| Red | `java.net` (`HttpURLConnection`, `Socket`, `InetAddress`) |
| Expresiones regulares | `java.util.regex` |
| Gestión de proyecto | Maven (`exec-maven-plugin`) |

## 📋 Requisitos previos

- [JDK 21 o superior](https://adoptium.net/)
- [Apache Maven](https://maven.apache.org/) 3.8+ (opcional, también se puede compilar manualmente)
- Entorno con soporte gráfico para visualizar los diálogos de Swing

## 🚀 Instalación y compilación

```bash
# 1. Clonar el repositorio
git clone https://github.com/Aldair-Desarrollador-de-Software/Haker-java.git
cd Haker-java/Haker

# 2. Compilar con Maven
mvn clean compile
```

**Compilación manual sin Maven:**

```bash
cd Haker/src/main/java
javac com/mycompany/haker/Haker.java
```

## ▶️ Uso

**Con Maven:**

```bash
mvn exec:java
```

**Compilación manual:**

```bash
java -cp . com.mycompany.haker.Haker
```

Al ejecutarse:

1. Aparece un diálogo pidiendo la URL a analizar (ej. `https://ejemplo.com`).
2. Se muestra un primer resultado con los **puertos abiertos** detectados.
3. Al cerrar ese aviso, se muestra el **resultado final**: IP, tipo de servidor, cabeceras HTTP y si el sitio parece ser WordPress.

## 📂 Estructura del proyecto

```text
Haker-java/
└── Haker/
    ├── pom.xml                              # Configuración de Maven
    └── src/
        └── main/
            └── java/
                └── com/mycompany/haker/
                    └── Haker.java            # Lógica de análisis + interfaz gráfica
```

## ⚙️ Cómo funciona

| Función | Propósito |
|---|---|
| `main()` | Pide la URL al usuario y orquesta el resto del análisis |
| `scanPorts()` / `isPortOpen()` | Prueba la conexión TCP a 15 puertos comunes con timeout de 2 segundos cada uno |
| `getHeaderField()` | Hace una petición `HEAD` y extrae una cabecera HTTP específica |
| `isWordPressSite()` | Descarga el HTML de la página y busca patrones típicos de WordPress |
| `showResults()` | Arma y muestra el resumen final en un `JOptionPane` |

## 🗺️ Roadmap

- [ ] Exportar el resultado a un archivo de texto o JSON
- [ ] Permitir configurar la lista de puertos a escanear
- [ ] Detección de más CMS además de WordPress (Joomla, Drupal, etc.)
- [ ] Barra de progreso durante el escaneo de puertos
- [ ] Versión de línea de comandos (sin interfaz gráfica)

## 🤝 Contribuir

1. Haz un *fork* del proyecto
2. Crea una rama: `git checkout -b feature/nueva-funcionalidad`
3. Realiza tus cambios y *commit*: `git commit -m "feat: agrega nueva funcionalidad"`
4. Sube la rama: `git push origin feature/nueva-funcionalidad`
5. Abre un *Pull Request*

## 📄 Licencia

Distribuido bajo la licencia **MIT**. Consulta el archivo [LICENSE](LICENSE) para más información.

## 👨‍💻 Autor

**Aldair** – Desarrollador de Software

- GitHub: [@Aldair-Desarrollador-de-Software](https://github.com/Aldair-Desarrollador-de-Software)

---

<div align="center">⚠️ Recuerda: usa esta herramienta de forma ética y solo con autorización explícita ⚠️</div>
