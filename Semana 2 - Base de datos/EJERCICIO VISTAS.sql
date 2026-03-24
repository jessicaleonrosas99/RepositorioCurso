CREATE TABLE TRABAJADOR(
    ID NUMBER,
    NOMBRE VARCHAR2(50),
    APELLIDO VARCHAR2(50),
    EDAD NUMBER,
    PUESTO VARCHAR2(50),
    DEPARTAMENTO VARCHAR2(50),
    SALARIO NUMBER
);

--Registros
INSERT INTO TRABAJADOR VALUES (1,'Ana','Lopez',25,'Programador','Sistemas',12000);
INSERT INTO TRABAJADOR VALUES (2,'Luis','Martinez',35,'Analista','Sistemas',15000);
INSERT INTO TRABAJADOR VALUES (3,'Maria','Garcia',28,'Contador','Finanzas',9000);
INSERT INTO TRABAJADOR VALUES (4,'Carlos','Perez',40,'Gerente','Administracion',20000);
INSERT INTO TRABAJADOR VALUES (5,'Sofia','Hernandez',32,'Soporte','Sistemas',11000);
INSERT INTO TRABAJADOR VALUES (6,'Pedro','Ramirez',29,'Auxiliar','Ventas',8000);
INSERT INTO TRABAJADOR VALUES (7,'Laura','Torres',45,'Director','Direccion',25000);

SELECT * FROM V_TRABAJADOR_DATOS;
--Vistas
CREATE VIEW V_TRABAJADOR_DATOS AS
SELECT NOMBRE, PUESTO, SALARIO --Crea una vista que solo muestra estas tres columnas.
FROM TRABAJADOR;

--Vista de departamento de sistemas
CREATE VIEW V_TRABAJADOR_SISTEMAS AS --La vista V_TRABAJADOR_SISTEMAS mostrará el resultado de la consulta que sigue.
SELECT *
FROM TRABAJADOR
WHERE DEPARTAMENTO = 'Sistemas';

SELECT * FROM V_TRABAJADOR_SISTEMAS;
--Vista de trabajadores mayores de 30
CREATE VIEW V_TRABAJADOR_MAYORES30 AS
SELECT *
FROM TRABAJADOR
WHERE EDAD > 30;

SELECT * FROM V_TRABAJADOR_MAYORES30;
--Vista de trabajadores con salario mayor a 10000
CREATE VIEW V_TRABAJADOR_SUELDO10K AS
SELECT *
FROM TRABAJADOR
WHERE SALARIO > 10000;

SELECT * FROM v_trabajador_sueldo10k;
--Vista que categoriza el salario (alto, medio, bajo)
CREATE VIEW V_TRABAJADOR_CATEGORIA AS
SELECT NOMBRE,
       SALARIO,
       CASE --Clasifica el salario en 3 niveles.
           WHEN SALARIO >= 20000 THEN 'ALTO'
           WHEN SALARIO >= 10000 THEN 'MEDIO'
           ELSE 'BAJO'
       END AS CATEGORIA_SALARIO --la info se guardara con as en la columna categoria_salario
FROM TRABAJADOR;

SELECT * FROM V_TRABAJADOR_CATEGORIA;