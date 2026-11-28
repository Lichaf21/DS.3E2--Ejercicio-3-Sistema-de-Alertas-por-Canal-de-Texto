# DS.3E2--Ejercicio-3-Sistema-de-Alertas-por-Canal-de-Texto

Explicación y Razonamiento de la Solución  

Para este ejercicio, el sistema de monitoreo necesita enviar alertas por consola o por archivo de registro sin que la lógica principal de monitoreo se acople a un canal específico. Apliqué el patrón Factory Method para resolverlo de la siguiente manera:

La interfaz (CanalAlerta): Define el método común enviarAlerta para que el sistema trate a todos los canales de la misma forma sin importar dónde o cómo se envía el mensaje.
Los productos concretos (AlertaConsola y AlertaArchivo): Implementan la interfaz definiendo cómo se procesa y muestra la alerta en la pantalla o cómo se registra simulando la escritura en un archivo de log.
El Creador Abstracto (CreadorAlerta): Contiene la lógica general para enviar la notificación mediante el método notificar y declara el método abstracto crearCanal.
Las fábricas concretas (CreadorAlertaConsola y CreadorAlertaArchivo): Heredan del creador base y se encargan de instanciar el canal de alerta correspondiente a su especialidad.

De este modo, las clases consumidoras solo trabajan con la interfaz abstracta del canal y la creación de los objetos queda totalmente encapsulada en las factorías concretas.

<img width="1077" height="460" alt="image" src="https://github.com/user-attachments/assets/7308de35-0527-469a-8c51-07799c4da9fe" />
