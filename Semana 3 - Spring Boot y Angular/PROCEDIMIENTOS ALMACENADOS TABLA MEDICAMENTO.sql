SELECT * FROM MEDICAMENTO;

--PROCEDIMIENTO
CREATE OR REPLACE PROCEDURE LISTAR_MEDICAMENTOS( --or replace Si ya existe un procedimiento con ese nombre, lo reemplaza. Esto evita errores de “ya existe” al compilar.
    CURSOR_MED OUT SYS_REFCURSOR --se definen los parámetros del procedimiento, out significa que es un parámetro de salida, SYS_REFCURSOR permite devolver un conjunto de filas (como una tabla temporal)
)
AS
BEGIN
    OPEN CURSOR_MED FOR --Abre el cursor y lo “llena” con el resultado de la consulta SQL
    SELECT * FROM MEDICAMENTO;
END;
/
--Procedimiento para incrementar stock
CREATE OR REPLACE PROCEDURE INCREMENTAR_STOCK(
    P_ID_MEDICAMENTO IN NUMBER,
    P_INCREMENTAR IN NUMBER
)
AS
BEGIN
    UPDATE MEDICAMENTO
    SET STOCK = STOCK + P_INCREMENTAR
    WHERE ID = P_ID_MEDICAMENTO;
END;
/

--Procedimiento para decrementar stock
CREATE OR REPLACE PROCEDURE DECREMENTAR_STOCK(
    P_ID_MEDICAMENTO IN NUMBER,
    P_DECREMENTAR IN NUMBER
)
AS
BEGIN
    UPDATE MEDICAMENTO
    SET STOCK = STOCK - P_DECREMENTAR
    WHERE ID = P_ID_MEDICAMENTO;
END;
/

--Procedimiento para eliminar medicamento
CREATE OR REPLACE PROCEDURE ELIMINAR_MEDICAMENTO(
    P_ID_MEDICAMENTO IN NUMBER
)
AS
BEGIN
    DELETE FROM MEDICAMENTO
    WHERE ID = P_ID_MEDICAMENTO;
END;
/

--Procedimiento para descuento por laboratorio
CREATE OR REPLACE PROCEDURE DESCUENTO_MEDICAMENTO(
    P_LABORATORIO IN VARCHAR2,
    P_DESCUENTO IN NUMBER
)
AS
BEGIN
    UPDATE MEDICAMENTO
    SET PRECIO = PRECIO - (PRECIO * P_DESCUENTO / 100)
    WHERE LABORATORIO = P_LABORATORIO;
END;
/

