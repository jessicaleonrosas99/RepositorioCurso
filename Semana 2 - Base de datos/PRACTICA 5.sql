/*REALIZAR COMO PRACTICA LOS SIGUIENTE EJERCICIOS
1.- CALCULAR LA SUMA DE LOS DIGITOS DE UN NUMERO 
EJEMPLO: V:=1234, SALIDA = 10.
2.- MOSTRAR LA CUENTA REGRESIVA DE 20 A 0 EN NUMEROS
PARES
3.-CALCULAR LA POTENCIA DE UN NUMERO(3^4)
4.-MOSTRAR LOS CARACTERES DE TU NOMBRE 
'VALOR' = A
'VALOR' = L
5.-MOSTRAR SI UN NUMERO ES PRIMO
6.- MOSTRAR LAS TABLAS DE MILTIPLAR DEL 1 AL 10 
EJEMPLO TABLA DEL 1
        1 * 1 = 1
        ...
        TABLA DEL 2
*/

--1.- CALCULAR LA SUMA DE LOS DIGITOS DE UN NUMERO
DECLARE
    v NUMBER := 1234; --:= ASIGNACION
    suma NUMBER := 0;
BEGIN
    WHILE v > 0 LOOP --mientras sea mayor que 0 repite el bloque de codigo, LOOP empieza el ciclo
        suma := suma + MOD(v,10); -- obtiene el ultimo digito y lo suma, MOD es el residuo
        v := TRUNC(v/10);         -- elimina el ultimo digito, ej. 1234 quita el 4
    END LOOP; 

    DBMS_OUTPUT.PUT_LINE('La suma es: ' || suma);
END;
/

--2.- MOSTRAR LA CUENTA REGRESIVA DE 20 A 0 EN NUMEROS PARES
BEGIN
    FOR i IN REVERSE 0..20 LOOP
        IF MOD(i,2) = 0 THEN --verifica si el numero es par
            DBMS_OUTPUT.PUT_LINE(i);
        END IF;
    END LOOP;
END;
/

--CALCULAR LA POTENCIA DE UN NUMERO(3^4)
DECLARE
    base NUMBER := 3;
    exponente NUMBER := 4;
    resultado NUMBER := 1;
BEGIN
    FOR i IN 1..exponente LOOP --si el exponente es 4 se ejecuta esas veces
        resultado := resultado * base;
    END LOOP;

    DBMS_OUTPUT.PUT_LINE('Resultado: ' || resultado);
END;
/

--4.-MOSTRAR LOS CARACTERES DE TU NOMBRE 'VALOR' = A 'VALOR' = L
DECLARE
    nombre VARCHAR2(20) := 'JESSICA';
BEGIN
    FOR i IN 1..LENGTH(nombre) LOOP --Repite el ciclo desde la posición 1 hasta el número total de letras que tiene nombre
        DBMS_OUTPUT.PUT_LINE('VALOR = ' || SUBSTR(nombre,i,1));
    END LOOP;
END;
/

--5.-MOSTRAR SI UN NUMERO ES PRIMO
DECLARE
    num NUMBER := 7;
    contador NUMBER := 0;
BEGIN
    FOR i IN 1..num LOOP --Recorre todos los números desde 1 hasta num
        IF MOD(num,i) = 0 THEN --Verifica si i es divisor de num, si el residuo(MOD) es 0, significa que hay entero
            contador := contador + 1;
        END IF;
    END LOOP;

    IF contador = 2 THEN --si tienen 2 divisores,1 y el mismo entonces es primo
        DBMS_OUTPUT.PUT_LINE('Es primo');
    ELSE
        DBMS_OUTPUT.PUT_LINE('No es primo');
    END IF;
END;
/

--6.- MOSTRAR LAS TABLAS DE MILTIPLAR DEL 1 AL 10 
BEGIN
    FOR i IN 1..10 LOOP
        DBMS_OUTPUT.PUT_LINE('TABLA DEL ' || i);

        FOR j IN 1..10 LOOP
            DBMS_OUTPUT.PUT_LINE(i || ' * ' || j || ' = ' || (i*j));
        END LOOP;

        DBMS_OUTPUT.PUT_LINE('----------------');
    END LOOP;
END;
/