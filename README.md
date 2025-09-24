
# Proyecto: Sistema de Tienda de Videojuegos (MVC)

Este proyecto es un MVP de una tienda de videojuegos implementada en Java utilizando el patrón Modelo-Vista-Controlador (MVC). Permite gestionar usuarios (admin y cliente), videojuegos y ventas, simulando transacciones con saldo.

## Estructura del proyecto

```
proyecto_final/
├── Main.java
├── controller/
│   ├── UsuarioController.java
│   ├── VentaController.java
│   └── VideojuegoController.java
├── model/
│   ├── Usuario.java
│   ├── Venta.java
│   └── Videojuego.java
└── README.md
```

## Características principales
- Registro y login de usuarios (admin y cliente)
- Gestión CRUD de usuarios y videojuegos
- Compra de videojuegos con saldo
- Transferencia de dinero entre cliente y administrador
- Historial de ventas y compras
- Manejo de errores y mensajes claros para entradas por teclado
- Documentación con JavaDoc en todas las clases

## Requisitos
- Java 17 o superior
- Compilador y entorno de ejecución Java (JDK)

## Ejecución
1. Compila el proyecto:
   ```bash
   javac Main.java controller/*.java model/*.java
   ```
2. Ejecuta la aplicación:
   ```bash
   java Main
   ```




## Flujo de funcionamiento

```mermaid
flowchart TD
   A[Inicio] --> B{¿Registrar o Iniciar sesión?}
   B -->|Registrar| C[Registro de usuario]
   B -->|Iniciar sesión| D[Login]
   C --> D
   D --> E{¿Rol?}
   E -->|Administrador| F[Menú Administrador]
   E -->|Cliente| G[Menú Cliente]
   F --> F1[Gestionar usuarios]
   F --> F2[Gestionar videojuegos]
   F --> F3[Ver historial de ventas]
   F --> F4[Consultar saldo]
   G --> G1[Ver videojuegos]
   G --> G2[Comprar videojuego]
   G --> G3[Ver historial de compras]
   G --> G4[Consultar saldo]
   G2 --> H{¿Saldo suficiente?}
   H -->|Sí| I[Realizar compra]
   H -->|No| J[Mensaje de error]
   I --> G4
   F3 --> F4
   G3 --> G4
```


1. **Inicio**: Al ejecutar la aplicación, se muestra el menú principal para iniciar sesión, registrarse o salir.
2. **Registro/Login**: Puedes registrarte como cliente o administrador, indicando tu saldo inicial. También puedes iniciar sesión con usuarios ya existentes.
3. **Menú según rol**:
    - **Administrador**:
       - Gestiona usuarios (CRUD)
       - Gestiona videojuegos (CRUD)
       - Consulta historial de ventas
       - Consulta su saldo
    - **Cliente**:
       - Consulta videojuegos disponibles
       - Compra videojuegos (si tiene saldo suficiente)
       - Consulta historial de compras
       - Consulta su saldo
4. **Compra**: Al comprar un videojuego, se descuenta el saldo del cliente y se suma al administrador.
5. **Historial**: Tanto el cliente como el administrador pueden consultar el historial de compras/ventas en cualquier momento.
6. **Validaciones**: El sistema valida todas las entradas y muestra mensajes claros ante errores o acciones no permitidas.

## Ejemplo de uso
- Al iniciar, puedes registrarte como cliente o admin, indicando tu saldo inicial.
- El cliente puede comprar videojuegos si tiene suficiente dinero; el admin recibe el monto de la venta.
- Puedes consultar tu saldo y ver el historial de compras/ventas.

## Documentación
Toda la lógica está documentada con JavaDoc en las clases y métodos principales. Puedes generar la documentación HTML con:
```bash
javadoc Main.java controller/*.java model/*.java -d doc
```

## Autor
- sarboleda72

---
¡Gracias por revisar este MVP! Para dudas o mejoras, abre un issue en el repositorio.