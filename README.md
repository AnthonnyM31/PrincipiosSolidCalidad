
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
| LSP       |                        |                       |                    |
| ISP       |                        |                       |                    |
| DIP       |                        |                       |                    |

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
