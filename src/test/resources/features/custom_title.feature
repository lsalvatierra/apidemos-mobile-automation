#language: es
@CustomTitle @Regresion
Característica: Personalización de la barra de título de la actividad
  Como usuario de la aplicación ApiDemos
  Quiero cambiar el texto del título izquierdo
  Para comprobar la actualización inmediata de la interfaz gráfica

  @Exitoso
  Escenario: Modificar el título superior izquierdo exitosamente
    Dado que el usuario abre la aplicación y navega a Custom Title
    Cuando ingresa el nuevo texto "QA Physical Device" y pulsa cambiar
    Entonces el título superior izquierdo debe mostrar "QA Physical Device"