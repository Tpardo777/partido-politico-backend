-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1:3307
-- Tiempo de generación: 07-12-2025 a las 18:11:40
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `db_partidopolitico`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `partidos`
--

CREATE TABLE `partidos` (
  `id` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `eslogan` varchar(255) DEFAULT NULL,
  `presidente` varchar(100) DEFAULT NULL,
  `secretario` varchar(100) DEFAULT NULL,
  `tesorero` varchar(100) DEFAULT NULL,
  `pais` varchar(50) DEFAULT NULL,
  `num_presidentes` int(11) DEFAULT 0,
  `num_gobernadores` int(11) DEFAULT 0,
  `num_alcaldes` int(11) DEFAULT 0,
  `num_concejales` int(11) DEFAULT 0,
  `num_congresistas` int(11) DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `partidos`
--

INSERT INTO `partidos` (`id`, `nombre`, `eslogan`, `presidente`, `secretario`, `tesorero`, `pais`, `num_presidentes`, `num_gobernadores`, `num_alcaldes`, `num_concejales`, `num_congresistas`) VALUES
(3, 'juan alberto rosales', 'María Gómez', 'colombia', 'udc somos mas', 'Colombia', 'yuli garcias', NULL, NULL, NULL, NULL, NULL),
(4, 'thalma rosa pardo', 'Luis Torres', 'Pedro Díaz', 'juan manuel romero', 'colombia', 'Construyendo país', NULL, NULL, NULL, NULL, NULL),
(6, 'thalma rosa julio', 'Luis Torres ', 'juan manuel rosales', 'Colombia', 'mexico', 'Construyendo paz', NULL, NULL, NULL, NULL, NULL),
(8, 'laura maria julio', 'UDC-parcial', 'ivan dario pardo julio', 'Luis Torres v', 'Pedro Díaz m', 'COLOMBIA', NULL, NULL, NULL, NULL, NULL),
(9, 'thalma rosa12', 'Construyendo país', 'María Gómez', 'Luis Torres', 'Pedro Díaz', 'Colombia', NULL, NULL, NULL, NULL, NULL);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuarios`
--

CREATE TABLE `usuarios` (
  `id` bigint(20) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  `password` varchar(255) NOT NULL,
  `reset_token` varchar(255) DEFAULT NULL,
  `reset_token_expiry` datetime(6) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `usuarios`
--

INSERT INTO `usuarios` (`id`, `nombre`, `email`, `password`, `reset_token`, `reset_token_expiry`) VALUES
(2, 'Usuario', 'user@partido.com', '{noop}user456', NULL, NULL),
(3, 'thalma ', 'jesusromero9821@gmail.com', '1234', NULL, NULL),
(4, 'maria', 'maria@prueba.com', '123', NULL, NULL),
(5, 'juan', 'juan@prueba.com', '123', NULL, NULL),
(6, 'thalma rosa1', 'tpardo@gmail.com', '123', NULL, NULL);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `partidos`
--
ALTER TABLE `partidos`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `nombre` (`nombre`);

--
-- Indices de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `partidos`
--
ALTER TABLE `partidos`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
