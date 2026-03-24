/*SENTENCIA CASE:
WHEN CONDICION_1 THEN RESULTADO_1
WHEN CONDICION_2 THEN RESULTADO_2
...
ELSE RESULTADO_PREDETERMINADO
*/

--CREAR TABLA
CREATE TABLE LIBRO(
    ID_LIBRO NUMBER,
    NOMBRE VARCHAR2(100),
    AUTOR NVARCHAR2(100),
    GENERO NUMBER, --1.DRAMA,2.TERROR,3.CIENCIA FICCION,4.NOVELA,5.TRILLER
    NO_PAGINAS NUMBER,
    PRECIO NUMBER,
    EDITORIAL NVARCHAR2(100),
    CONSTRAINT LIBRO_PK PRIMARY KEY(ID_LIBRO)
);
    
    INSERT INTO LIBRO VALUES (1, 'Cien años de soledad', 'Gabriel García Márquez', 4, 496, 45000, 'Diana');
    INSERT INTO LIBRO VALUES (2, 'It', 'Stephen King', 2, 1136, 65000, 'Debolsillo');
    INSERT INTO LIBRO VALUES (3, 'Dune', 'Frank Herbert', 3, 688, 52000, 'Ediciones B');
    INSERT INTO LIBRO VALUES (4, 'El Código Da Vinci', 'Dan Brown', 5, 656, 48000, 'Planeta');
    INSERT INTO LIBRO VALUES (5, 'Hamlet', 'William Shakespeare', 1, 288, 32000, 'Alianza Editorial');
    INSERT INTO LIBRO VALUES (6, 'El perfume', 'Patrick Süskind', 2, 272, 38000, 'Seix Barral');
    INSERT INTO LIBRO VALUES (7, 'Fundación', 'Isaac Asimov', 3, 320, 42000, 'Debolsillo');
    INSERT INTO LIBRO VALUES (8, 'Orgullo y prejuicio', 'Jane Austen', 4, 432, 36000, 'Penguin Clásicos');
    INSERT INTO LIBRO VALUES (9, 'El resplandor', 'Stephen King', 2, 624, 55000, 'Debolsillo');
    INSERT INTO LIBRO VALUES (10, '1984', 'George Orwell', 3, 368, 40000, 'Debate');
    INSERT INTO LIBRO VALUES (11, 'La ladrona de libros', 'Markus Zusak', 1, 544, 48000, 'Lumen');
    INSERT INTO LIBRO VALUES (12, 'El psicoanalista', 'John Katzenbach', 5, 608, 52000, 'Ediciones B');
    INSERT INTO LIBRO VALUES (13, 'Frankenstein', 'Mary Shelley', 2, 320, 35000, 'Cátedra');
    INSERT INTO LIBRO VALUES (14, 'El nombre del viento', 'Patrick Rothfuss', 3, 880, 59000, 'Plaza y Janés');
    INSERT INTO LIBRO VALUES (15, 'La casa de los espíritus', 'Isabel Allende', 4, 560, 46000, 'Debolsillo');
    INSERT INTO LIBRO VALUES (16, 'Drácula', 'Bram Stoker', 2, 576, 44000, 'Austral');
    INSERT INTO LIBRO VALUES (17, 'Neuromante', 'William Gibson', 3, 320, 41000, 'Minotauro');
    INSERT INTO LIBRO VALUES (18, 'Mujercitas', 'Louisa May Alcott', 4, 432, 38000, 'Penguin Clásicos');
    INSERT INTO LIBRO VALUES (19, 'Los hombres que no amaban a las mujeres', 'Stieg Larsson', 5, 672, 54000, 'Destino');
    INSERT INTO LIBRO VALUES (20, 'Fahrenheit 451', 'Ray Bradbury', 3, 256, 34000, 'Debolsillo');
    
    COMMIT;
    select * from libro;
    
    --sentencia case como complemento en una consulta
    SELECT ID_LIBRO, NOMBRE, AUTOR, (
        CASE GENERO
        WHEN 1 THEN 'DRAMA'
        WHEN 2 THEN 'TERROR'
        WHEN 3 THEN 'CIENCIA FICCION'
        WHEN 4 THEN 'NOVELA'
        WHEN 5 THEN 'TRILLER'
        ELSE 'SIN GENERO'
    END)AS GENERO, NO_PAGINAS, PRECIO, EDITORIAL FROM LIBRO;
    
    --SENTENCIA CASE PARA CLASIFICACION,
    --SABER SI EL LIBRO ES CARO O BARATO SEGUN EL PRECIO, Y AGREGAR UN FORMATO
        SELECT ID_LIBRO, NOMBRE, AUTOR, GENERO, NO_PAGINAS,
        (CASE 
            WHEN PRECIO>40000 THEN 'ES CARO:' || TO_CHAR(PRECIO, '$99,999.99') || 'PESOS'
            WHEN PRECIO<=40000 THEN 'ES BARATO:' || TO_CHAR(PRECIO, '$99,999.99') || 'PESOS'
            ELSE 'PRECIO NO DEFINIDO'
        END) AS PRECIO, EDITORIAL FROM LIBRO;