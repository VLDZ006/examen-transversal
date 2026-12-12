CREATE DATABASE tienda_verona;
use tienda_verona;

create table comprador(
                          rut varchar(15) PRIMARY KEY,
                          nombre varchar(60) not null,
                          apellido varchar(60) not null,
                          es_socio boolean not null DEFAULT false
);

create table prenda(
                       codigo varchar(15) PRIMARY KEY,
                       tipo varchar(20) not null,
                       nombre varchar(80) not null,
                       precio double not null,
                       talla varchar(5) not null,
                       color varchar(30) not null,
                       marca varchar(40) not null,
                       fecha_ingreso date not null,
                       estado varchar(20) not null,
                       rut_comprador varchar(15) not null,
                       tipo_manga varchar(20),
                       material varchar(30),
                       tipo_corte varchar(20),
                       tipo_tela varchar(30),
                       tipo_cuello varchar(20),
                       tipo_boton varchar(20),
                       FOREIGN KEY (rut_comprador) REFERENCES comprador(rut)
);

