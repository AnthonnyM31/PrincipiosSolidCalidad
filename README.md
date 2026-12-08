
# Order Management System – Aplicación de SOLID

## 1. Información del equipo

- Grupo: 8
- Integrantes:
  - Anthonny Mosquera
  - Sebastián Vallejo

## 2. Objetivo

Mejorar el diseño del proyecto Order Management System mediante
la aplicación de los cinco principios SOLID, conservando su
comportamiento funcional.

## 3. Aplicación de los principios SOLID

| Principio | Violación identificada | Solución implementada | Beneficio obtenido |
|-----------|------------------------|-----------------------|--------------------|
| SRP       | OrderService procesaba el pedido, armaba el texto de la factura y enviaba la notificación por correo. Tenía tres razones distintas para cambiar en una sola clase. | Se creó InvoiceGenerator, encargada solo del texto de la factura, y OrderConfirmationNotifier, encargada solo del mensaje de confirmación. OrderService quedó como coordinador del flujo: calcular, cobrar, guardar, facturar y notificar. | Cada clase tiene una sola razón de cambio. Cambiar el formato de la factura o el mensaje de confirmación ya no obliga a tocar la lógica de procesamiento, y cada parte se puede probar por separado. |
| OCP       | DiscountCalculator decidía el porcentaje con una cadena de if y else if según el tipo de cliente. Cada política nueva obligaba a modificar el método finalAmount. | Se creó la interfaz DiscountPolicy con las implementaciones RegularDiscountPolicy y PremiumDiscountPolicy. DiscountCalculator recibe la lista de políticas por constructor y aplica la primera que corresponda. Si ninguna aplica, no hay descuento. DiscountPolicies reúne en un solo lugar las políticas disponibles. El descuento VIP del 20 % se incorporó con la nueva clase VipDiscountPolicy, registrada en DiscountPolicies, sin modificar DiscountCalculator. | DiscountCalculator queda cerrado a modificación y abierto a extensión. Una política nueva se agrega como una clase nueva sin tocar la lógica de cálculo, como se comprobó con VIP: 10000 centavos se convierten en 8000. |
| LSP       | El contrato de Payment decía que pay retorna el monto cobrado completo, pero DeferredPayment retorna 0. Como el subtipo no cumplía el contrato, OrderService preguntaba con instanceof si el pago era DeferredPayment para tratarlo de forma especial. | Payment pasó a ser una interfaz con un contrato coherente para todas las modalidades: pay retorna lo cobrado en ese momento, un valor entre 0 y el monto, sin lanzar excepciones. CreditCardPayment cobra el total y DeferredPayment cobra 0. Se eliminó el instanceof y OrderService siempre llama a pay. | Cualquier modalidad de pago se puede sustituir sin que OrderService conozca el tipo concreto. Agregar una modalidad nueva ya no exige cambiar el procesamiento, y se conservan las reglas de cobro inmediato y diferido. |
| ISP       | NotificationService obligaba a implementar sendEmail, sendSMS y sendPush. EmailNotification solo puede enviar correos, por lo que sendSMS y sendPush lanzaban UnsupportedOperationException. El consumidor solo necesitaba el correo. | Se reemplazó NotificationService por la interfaz EmailSender, que solo declara sendEmail. EmailNotification implementa únicamente EmailSender y OrderConfirmationNotifier depende solo de esa capacidad. No se crearon interfaces de SMS ni push porque hoy no tienen consumidores ni implementaciones; si se necesitan, serán interfaces separadas. | Las implementaciones ya no ofrecen métodos que no soportan ni fallan en tiempo de ejecución. Cada consumidor depende solo de lo que usa, y un canal nuevo no afecta a las clases de correo existentes. |
| DIP       | OrderService creaba internamente con new sus dependencias concretas: MemoryOrderRepository, DiscountCalculator y el envío de correo. La lógica de alto nivel dependía de un almacenamiento concreto y no era posible cambiarlo sin modificar OrderService. | Se creó la interfaz OrderRepository con save y find, implementada por MemoryOrderRepository y por el repositorio alternativo ListOrderRepository, que guarda los pedidos en una lista. OrderService recibe todas sus dependencias por constructor y Main arma el sistema en un solo lugar. | OrderService depende de abstracciones y no de detalles. El almacenamiento se puede sustituir desde el exterior sin modificar la lógica de procesamiento. Se comprobó ejecutando el mismo flujo con ambos repositorios, incluido el resultado nulo ante un pedido inexistente. |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | |
| Ocho pruebas de regresión originales | |
| Descuento VIP del 20 % | |
| Pago inmediato y diferido | |
| Generación de facturas y notificaciones | |
| Funcionamiento con un repositorio alternativo | |

## 5. Conclusión grupal

Explica brevemente cuál fue la mejora de diseño más significativa
del proyecto y por qué.

Máximo 100 palabras.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.
