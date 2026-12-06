# JOptionPaneDemo

Ejemplo de la **Semana 6 · Sesión 11** del curso *Introducción a la Algoritmia* (Cibertec).
Muestra las 4 ventanitas de `JOptionPane` en un programa Java Swing.

## Cómo abrirlo

1. En **Git Bash**, dentro de tu carpeta `eclipse-workspace`:

   ```bash
   git clone https://github.com/cibertec-academy/joptionpane-20261206042806.git
   ```

2. En **Eclipse**: **File › Import… › General › Existing Projects into Workspace › Browse**, elige la carpeta `joptionpane-20261206042806` › **Finish**.
3. Abre `src/demo/JOptionPaneDemo.java` y ejecútalo: **Run As › Java Application**.

## Qué hace cada botón

| Botón | Método | Devuelve |
|---|---|---|
| 1. Mensaje | `showMessageDialog` | nada (solo avisa) |
| 2. Confirmar | `showConfirmDialog` | `int`: `YES_OPTION`, `NO_OPTION` o `CLOSED_OPTION` |
| 3. Pedir dato | `showInputDialog` | `String` (o `null` si cancela) |
| 4. Elegir | `showOptionDialog` | posición del botón (0, 1, 2…) o `-1` |
| 5. Error | `showMessageDialog` + `ERROR_MESSAGE` | nada (ícono rojo) |
| 6. Advertencia | `showMessageDialog` + `WARNING_MESSAGE` | nada (ícono amarillo) |

Este repositorio es **de solo lectura**: clónalo y prueba en tu PC.
