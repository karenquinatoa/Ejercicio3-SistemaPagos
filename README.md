# Ejercicio 3: Sistema de Pagos y Notificaciones con excepciones personalizadas unchecked

Estructura: `excepciones/`, `interfaces/`, y las clases del ejercicio.

## Preguntas de repaso

**a) ¿Por qué en este ejercicio no se necesita throws en ninguna interface?**
Porque las tres excepciones heredan de `PagoException`, que a su vez hereda de `RuntimeException`, así que son unchecked. El compilador no obliga a declararlas ni a capturarlas. Aun así, conviene documentarlas con `@throws` en los comentarios de cada método para que quien use la interface sepa qué puede fallar.

**b) Si invierte el orden de los catch y coloca PagoException antes de DevolucionNoPermitidaException, ¿qué sucede y por qué?**
No compila: el compilador marca que `DevolucionNoPermitidaException` ya fue capturada. `PagoException` es la clase padre, así que su catch ya atrapa cualquier excepción de pagos, incluida la hija; el catch de la hija sería inalcanzable. Los catch deben ir de lo más específico a lo más general.

**c) ¿Qué ventaja da que las tres excepciones hereden de PagoException en lugar de heredar directamente de RuntimeException?**
Permite capturar todas las excepciones del dominio de pagos con un solo `catch (PagoException e)`, o capturar solo una específica si hace falta. Si heredaran directo de `RuntimeException`, para atrapar todas habría que listarlas una por una o capturar `RuntimeException`, que también atraparía errores que no son de pagos, como un `NullPointerException`. Además se evita capturar `Exception` de forma genérica.

**d) ¿Qué se pierde si en setFechaExpiracion() se lanza la nueva excepción sin pasar la causa?**
Se pierde el detalle técnico del error original: la `DateTimeParseException`, con el texto y la posición exactos donde falló el formato. Sin la causa, `getCause()` devuelve `null` y es más difícil depurar el problema. Al pasar la causa, quien usa la clase solo conoce excepciones del dominio de pagos, pero el error original sigue disponible.

**e) ¿Por qué realizarPago() valida el monto antes de llamar a validar() y verificarIdentidad()?**
Porque validar el monto es lo más básico y barato: no depende del medio de pago ni de ninguna verificación adicional. Si el monto es cero o negativo, no tiene sentido hacer el resto del trabajo. Además, así el error que recibe quien llama es el más claro y real (monto inválido) y no uno de otra validación que no era la causa del problema.

**f) ¿Cambiaría alguna de estas excepciones a checked? Justifique su respuesta.**
No cambiaría ninguna. `DatosPagoInvalidosException` es un error de datos mal enviados; `DevolucionNoPermitidaException` incumple una regla de uso; y `PagoRechazadoException`, tal como se usa aquí (monto inválido, documento sin 10 dígitos, comprobante sin pago previo), también es un error de quien llama al método. Son errores que se corrigen en el código, no situaciones que haya que manejar cada vez. Si fueran checked, habría que agregar `throws` en todas las interfaces y try-catch por todos lados, sin aportar nada. Solo consideraría hacer checked a `PagoRechazadoException` si representara un rechazo real del banco (por ejemplo, fondos insuficientes), que puede ocurrir aunque los datos sean válidos y obliga a decidir qué hacer.
