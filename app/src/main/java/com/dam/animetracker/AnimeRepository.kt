package com.dam.animetracker

object AnimeRepository {
    var animes = mutableListOf(
        Anime(
            id = 1,
            name = "Death Note",
            synopsis = "Un brillante estudiante de secundaria descubre un cuaderno sobrenatural que le permite matar a cualquiera cuyo nombre escriba en Ã©l.",
            status = "Finalizado",
            coverResId = R.drawable.cover_death_note,
            seasons = listOf(
                Season(
                    id = 1,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(1, 1, "Renacimiento", 100.0f, 20),
                        Episode(2, 2, "ConfrontaciÃ³n", 93.3f, 20),
                        Episode(3, 3, "Intercambio", 97.1f, 20),
                        Episode(4, 4, "PersecuciÃ³n", 96.9f, 20),
                        Episode(5, 5, "TÃ¡cticas", 95.5f, 20),
                        Episode(6, 6, "Herida abierta", 95.8f, 20),
                        Episode(7, 7, "TentaciÃ³n", 93.9f, 20),
                        Episode(8, 8, "Horizonte", 96.5f, 20),
                        Episode(9, 9, "Contacto", 97.1f, 20),
                        Episode(10, 10, "Sospecha", 97.1f, 20),
                        Episode(11, 11, "IntrusiÃ³n", 97.6f, 20),
                        Episode(12, 12, "Amor", 93.8f, 20),
                        Episode(13, 13, "ConfesiÃ³n", 93.9f, 20),
                        Episode(14, 14, "Amistad", 94.3f, 20),
                        Episode(15, 15, "Apuesta", 94.1f, 20),
                        Episode(16, 16, "DecisiÃ³n", 95.7f, 20),
                        Episode(17, 17, "EjecuciÃ³n", 96.9f, 20),
                        Episode(18, 18, "Alianza", 96.0f, 20),
                        Episode(19, 19, "ResurrecciÃ³n", 95.3f, 20),
                        Episode(20, 20, "Despedida", 95.1f, 20),
                        Episode(21, 21, "DistracciÃ³n", 94.3f, 20),
                        Episode(22, 22, "InducciÃ³n", 94.1f, 20),
                        Episode(23, 23, "FrenesÃ­", 94.3f, 20),
                        Episode(24, 24, "ResurrecciÃ³n", 97.2f, 20),
                        Episode(25, 25, "Silencio", 97.3f, 20),
                        Episode(26, 26, "RegeneraciÃ³n", 93.8f, 20),
                        Episode(27, 27, "Secuestro", 94.0f, 20),
                        Episode(28, 28, "Impaciencia", 93.5f, 20),
                        Episode(29, 29, "Padre", 93.5f, 20),
                        Episode(30, 30, "Justicia", 93.9f, 20),
                        Episode(31, 31, "Transferencia", 94.3f, 20),
                        Episode(32, 32, "SelecciÃ³n", 94.1f, 20),
                        Episode(33, 33, "Desprecio", 95.7f, 20),
                        Episode(34, 34, "Vigilancia", 95.3f, 20),
                        Episode(35, 35, "Malicia", 96.0f, 20),
                        Episode(36, 36, "28 de enero", 95.6f, 20),
                        Episode(37, 37, "Nuevo Mundo", 97.4f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 2,
            name = "Cowboy Bebop",
            synopsis = "Un grupo de cazarrecompensas viaja a bordo de la nave Bebop por todo el sistema solar.",
            status = "Finalizado",
            coverResId = R.drawable.cover_cowboy_bebop,
            seasons = listOf(
                Season(
                    id = 2,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(38, 1, "Blues del perro callejero", 93.3f, 20),
                        Episode(39, 2, "Perro callejero de Strut", 93.6f, 20),
                        Episode(40, 3, "Mujer de la suerte", 93.1f, 20),
                        Episode(41, 4, "Puerta de enlace de metal pesado", 91.2f, 20),
                        Episode(42, 5, "Balada de los Ã¡ngeles caÃ­dos", 93.5f, 20),
                        Episode(43, 6, "SimpatÃ­a por el diablo", 93.1f, 20),
                        Episode(44, 7, "Reina del heavy metal", 93.6f, 20),
                        Episode(45, 8, "Vals por Venus", 93.3f, 20),
                        Episode(46, 9, "Atascamiento en Jamming", 93.1f, 20),
                        Episode(47, 10, "ElegÃ­a de Ganimedes", 93.5f, 20),
                        Episode(48, 11, "Juguetes en el Ã¡tico", 91.7f, 20),
                        Episode(49, 12, "JÃºpiter Jazz (Parte 1)", 93.8f, 20),
                        Episode(50, 13, "JÃºpiter Jazz (Parte 2)", 93.9f, 20),
                        Episode(51, 14, "Bohemia de la suerte", 93.6f, 20),
                        Episode(52, 15, "Mi bella Faje", 93.3f, 20),
                        Episode(53, 16, "Serenata del perro negro", 93.5f, 20),
                        Episode(54, 17, "Samba de las setas", 93.8f, 20),
                        Episode(55, 18, "Habla como un niÃ±o", 94.0f, 20),
                        Episode(56, 19, "Caballos salvajes", 93.1f, 20),
                        Episode(57, 20, "Pierrot el loco", 93.5f, 20),
                        Episode(58, 21, "El Boogie de Boogie Woogie", 93.6f, 20),
                        Episode(59, 22, "CharlatÃ¡n de vaqueros", 93.3f, 20),
                        Episode(60, 23, "AraÃ±azos cerebrales", 93.5f, 20),
                        Episode(61, 24, "El Hard Luck Woman", 93.9f, 20),
                        Episode(62, 25, "El flautista real (Parte 1)", 94.1f, 20),
                        Episode(63, 26, "El flautista real (Parte 2)", 94.3f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 3,
            name = "One Punch Man",
            synopsis = "Saitama es un hÃ©roe que puede derrotar a cualquier enemigo con un solo golpe.",
            status = "Finalizado",
            coverResId = R.drawable.cover_one_punch_man,
            seasons = listOf(
                Season(
                    id = 3,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(64, 1, "El hombre mÃ¡s fuerte", 97.4f, 20),
                        Episode(65, 2, "El androide solitario", 97.3f, 20),
                        Episode(66, 3, "El cientÃ­fico obsesivo", 97.2f, 20),
                        Episode(67, 4, "El ninja moderno", 97.1f, 20),
                        Episode(68, 5, "El maestro supremo", 97.5f, 20),
                        Episode(69, 6, "La ciudad aterradora", 97.1f, 20),
                        Episode(70, 7, "El discÃ­pulo supremo", 97.2f, 20),
                        Episode(71, 8, "El Rey del Mar Profundo", 97.4f, 20),
                        Episode(72, 9, "Justicia inquebrantable", 97.4f, 20),
                        Episode(73, 10, "El peligro sin precedentes", 97.1f, 20),
                        Episode(74, 11, "El dominador del universo", 97.5f, 20),
                        Episode(75, 12, "El hÃ©roe mÃ¡s fuerte", 97.6f, 20)
                    )
                ),
                Season(
                    id = 4,
                    name = "Temporada 2",
                    episodes = listOf(
                        Episode(76, 1, "El regreso del hÃ©roe", 93.8f, 20),
                        Episode(77, 2, "El monstruo humano", 93.9f, 20),
                        Episode(78, 3, "La caza comienza", 94.0f, 20),
                        Episode(79, 4, "Bate de metal", 93.5f, 20),
                        Episode(80, 5, "Torneo de artes marciales", 93.5f, 20),
                        Episode(81, 6, "La sublevaciÃ³n de los monstruos", 93.8f, 20),
                        Episode(82, 7, "Clase S", 94.3f, 20),
                        Episode(83, 8, "La resistencia de los fuertes", 93.9f, 20),
                        Episode(84, 9, "Las preocupaciones del mÃ¡s fuerte", 93.9f, 20),
                        Episode(85, 10, "El asedio de la justicia", 94.1f, 20),
                        Episode(86, 11, "El orgullo de cada uno", 94.3f, 20),
                        Episode(87, 12, "Limpiando el desorden del maestro", 94.4f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 4,
            name = "Jujutsu Kaisen",
            synopsis = "Un estudiante de secundaria se une a una organizaciÃ³n secreta de hechiceros para matar una poderosa maldiciÃ³n de la que se ha convertido en huÃ©sped.",
            status = "En emisiÃ³n",
            coverResId = R.drawable.cover_jujutsu_kaisen,
            seasons = listOf(
                Season(
                    id = 5,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(88, 1, "Ryomen Sukuna", 94.7f, 20),
                        Episode(89, 2, "Por mÃ­ mismo", 94.6f, 20),
                        Episode(90, 3, "Chica de acero", 94.4f, 20),
                        Episode(91, 4, "El Ãºtero maldito", 94.9f, 20),
                        Episode(92, 5, "El Ãºtero maldito (Parte 2)", 95.0f, 20),
                        Episode(93, 6, "Tras la lluvia", 94.3f, 20),
                        Episode(94, 7, "Asalto", 95.1f, 20),
                        Episode(95, 8, "Aburrimiento", 94.4f, 20),
                        Episode(96, 9, "El sabio y el castigador", 94.6f, 20),
                        Episode(97, 10, "MutaciÃ³n pasiva", 94.7f, 20),
                        Episode(98, 11, "Firmeza y odio", 94.9f, 20),
                        Episode(99, 12, "Para ti, algÃºn dÃ­a", 95.0f, 20),
                        Episode(100, 13, "MaÃ±ana", 94.6f, 20),
                        Episode(101, 14, "Evento de intercambio con Kioto", 94.4f, 20),
                        Episode(102, 15, "Evento de intercambio (G 1)", 94.6f, 20),
                        Episode(103, 16, "Evento de intercambio (G 2)", 94.7f, 20),
                        Episode(104, 17, "Evento de intercambio (G 3)", 94.9f, 20),
                        Episode(105, 18, "Sabio", 94.6f, 20),
                        Episode(106, 19, "Destello negro", 95.1f, 20),
                        Episode(107, 20, "No estÃ¡ndar", 95.2f, 20),
                        Episode(108, 21, "El festival", 94.4f, 20),
                        Episode(109, 22, "El origen de la obediencia", 94.6f, 20),
                        Episode(110, 23, "El origen de la obediencia (Parte 2)", 94.7f, 20),
                        Episode(111, 24, "CÃ³mplices", 95.0f, 20)
                    )
                ),
                Season(
                    id = 6,
                    name = "Temporada 2",
                    episodes = listOf(
                        Episode(112, 1, "Inventario oculto", 94.9f, 20),
                        Episode(113, 2, "Inventario oculto (Parte 2)", 95.0f, 20),
                        Episode(114, 3, "Inventario oculto (Parte 3)", 95.1f, 20),
                        Episode(115, 4, "Inventario oculto (Parte 4)", 95.2f, 20),
                        Episode(116, 5, "Muerte prematura", 95.3f, 20),
                        Episode(117, 6, "SerÃ­a asÃ­", 94.4f, 20),
                        Episode(118, 7, "El festival de la tarde", 94.7f, 20),
                        Episode(119, 8, "El incidente de Shibuya", 95.0f, 20),
                        Episode(120, 9, "El incidente de Shibuya (Parte 2)", 95.1f, 20),
                        Episode(121, 10, "PandemÃ³nium", 95.2f, 20),
                        Episode(122, 11, "Espiritismo", 94.9f, 20),
                        Episode(123, 12, "Cuchilla desafilada", 95.0f, 20),
                        Episode(124, 13, "Escamas rojas", 95.1f, 20),
                        Episode(125, 14, "Oscuridades", 95.2f, 20),
                        Episode(126, 15, "FluctuaciÃ³n", 95.3f, 20),
                        Episode(127, 16, "Trueno", 95.5f, 20),
                        Episode(128, 17, "ExpiaciÃ³n", 95.6f, 20),
                        Episode(129, 18, "Bien y mal", 95.1f, 20),
                        Episode(130, 19, "Bien y mal (Parte 2)", 95.2f, 20),
                        Episode(131, 20, "Bien y mal (Parte 3)", 95.3f, 20),
                        Episode(132, 21, "Metamorfosis", 95.5f, 20),
                        Episode(133, 22, "Metamorfosis (Parte 2)", 95.6f, 20),
                        Episode(134, 23, "El incidente de Shibuya: Cierre", 95.7f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 5,
            name = "Cyberpunk: Edgerunners",
            synopsis = "Un chico de la calle intenta sobrevivir en una ciudad obsesionada con la tecnologÃ­a y las modificaciones corporales del futuro.",
            status = "Finalizado",
            coverResId = R.drawable.cover_cyberpunk,
            seasons = listOf(
                Season(
                    id = 7,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(135, 1, "Let You Down", 94.7f, 20),
                        Episode(136, 2, "Like A Boy", 94.6f, 20),
                        Episode(137, 3, "Smooth Criminal", 94.9f, 20),
                        Episode(138, 4, "Lucky You", 95.0f, 20),
                        Episode(139, 5, "All Eyez On Me", 94.9f, 20),
                        Episode(140, 6, "Girl on Fire", 95.1f, 20),
                        Episode(141, 7, "Stronger", 95.0f, 20),
                        Episode(142, 8, "Stay", 95.2f, 20),
                        Episode(143, 9, "Humanity", 95.3f, 20),
                        Episode(144, 10, "My Moon My Man", 95.7f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 6,
            name = "Neon Genesis Evangelion",
            synopsis = "Quince aÃ±os despuÃ©s de un cataclismo mundial, Shinji se une a NERV para pilotar un mecha gigante y luchar contra los Ãngeles.",
            status = "Finalizado",
            coverResId = R.drawable.cover_evangelion,
            seasons = listOf(
                Season(
                    id = 8,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(145, 1, "El ataque del Ã¡ngel", 94.1f, 20),
                        Episode(146, 2, "Un techo desconocido", 94.3f, 20),
                        Episode(147, 3, "El telÃ©fono que no suena", 93.9f, 20),
                        Episode(148, 4, "Lluvia, despuÃ©s de la huida", 94.1f, 20),
                        Episode(149, 5, "Rei, al otro lado de su corazÃ³n", 94.4f, 20),
                        Episode(150, 6, "Batalla decisiva en el Distrito 3", 94.7f, 20),
                        Episode(151, 7, "Construido por el hombre", 93.8f, 20),
                        Episode(152, 8, "Asuka llega a JapÃ³n", 94.6f, 20),
                        Episode(153, 9, "Un instante, los corazones se superponen", 94.7f, 20),
                        Episode(154, 10, "El buceador de magma", 93.5f, 20),
                        Episode(155, 11, "En la oscuridad inmÃ³vil", 93.8f, 20),
                        Episode(156, 12, "El valor de un milagro", 94.3f, 20),
                        Episode(157, 13, "La invasiÃ³n del Ã¡ngel", 94.1f, 20),
                        Episode(158, 14, "Seele, el lugar del espÃ­ritu", 94.4f, 20),
                        Episode(159, 15, "Mentiras y silencio", 94.6f, 20),
                        Episode(160, 16, "Al borde de la muerte", 94.9f, 20),
                        Episode(161, 17, "El cuarto niÃ±o", 94.7f, 20),
                        Episode(162, 18, "ElecciÃ³n de vida", 95.0f, 20),
                        Episode(163, 19, "La batalla del hombre", 95.1f, 20),
                        Episode(164, 20, "El espejo del alma", 94.7f, 20),
                        Episode(165, 21, "El nacimiento de NERV", 94.9f, 20),
                        Episode(166, 22, "Al menos, sÃ© humano", 95.0f, 20),
                        Episode(167, 23, "LÃ¡grimas", 95.1f, 20),
                        Episode(168, 24, "El Ãºltimo enviado", 95.2f, 20),
                        Episode(169, 25, "Un mundo que se acaba", 94.6f, 20),
                        Episode(170, 26, "La bestia que gritÃ³ amor en el corazÃ³n del mundo", 94.7f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 7,
            name = "Samurai Champloo",
            synopsis = "Mugen, Jin y Fuu viajan juntos por el JapÃ³n de la era Edo buscando al samurÃ¡i que huele a girasoles.",
            status = "Finalizado",
            coverResId = R.drawable.cover_samurai_champloo,
            seasons = listOf(
                Season(
                    id = 9,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(171, 1, "Tempestad de pÃ©talos", 94.1f, 20),
                        Episode(172, 2, "Alboroto del pelirrojo", 93.9f, 20),
                        Episode(173, 3, "TÃ¡ctica del infierno (Parte 1)", 94.3f, 20),
                        Episode(174, 4, "TÃ¡ctica del infierno (Parte 2)", 94.4f, 20),
                        Episode(175, 5, "Pinturas a mano", 93.8f, 20),
                        Episode(176, 6, "Forastero pelirrojo", 93.9f, 20),
                        Episode(177, 7, "Alrededor de la esquina", 93.5f, 20),
                        Episode(178, 8, "El arte de la guerra", 94.1f, 20),
                        Episode(179, 9, "EspÃ­ritus malvados", 93.8f, 20),
                        Episode(180, 10, "El bandido de fuego", 94.3f, 20),
                        Episode(181, 11, "El Ã¡ngel del juego", 94.4f, 20),
                        Episode(182, 12, "El descuido", 93.5f, 20),
                        Episode(183, 13, "EngaÃ±o", 93.9f, 20),
                        Episode(184, 14, "La mujer de la oscuridad", 94.6f, 20),
                        Episode(185, 15, "El rastro de la pÃ³lvora", 94.1f, 20),
                        Episode(186, 16, "El vals de la muerte", 94.7f, 20),
                        Episode(187, 17, "El vals de la muerte (Parte 2)", 94.9f, 20),
                        Episode(188, 18, "El arte de la escritura", 93.8f, 20),
                        Episode(189, 19, "La fe de la mentira", 93.9f, 20),
                        Episode(190, 20, "La elegÃ­a del viaje (Parte 1)", 94.4f, 20),
                        Episode(191, 21, "La elegÃ­a del viaje (Parte 2)", 94.6f, 20),
                        Episode(192, 22, "Desorden cÃ³smico", 94.7f, 20),
                        Episode(193, 23, "El bÃ©isbol de los muertos", 95.1f, 20),
                        Episode(194, 24, "Encuentro (Parte 1)", 95.0f, 20),
                        Episode(195, 25, "Encuentro (Parte 2)", 95.1f, 20),
                        Episode(196, 26, "Encuentro (Parte 3)", 95.2f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 8,
            name = "Demon Slayer (Kimetsu no Yaiba)",
            synopsis = "Tanjiro Kamado se convierte en un cazador de demonios tras la matanza de su familia para encontrar una cura para su hermana Nezuko.",
            status = "Finalizado",
            coverResId = R.drawable.cover_demon_slayer,
            seasons = listOf(
                Season(
                    id = 10,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(197, 1, "Crueldad", 94.9f, 20),
                        Episode(198, 2, "El instructor, Sakonji Urokodaki", 94.4f, 20),
                        Episode(199, 3, "Sabito y Makomo", 94.6f, 20),
                        Episode(200, 4, "SelecciÃ³n final", 94.9f, 20),
                        Episode(201, 5, "Mi propio acero", 94.4f, 20),
                        Episode(202, 6, "El espadachÃ­n que acompaÃ±a a un demonio", 94.6f, 20),
                        Episode(203, 7, "Muzan Kibutsuji", 94.7f, 20),
                        Episode(204, 8, "El aroma de la sangre encantadora", 94.6f, 20),
                        Episode(205, 9, "Demonios de los temblores", 94.4f, 20),
                        Episode(206, 10, "Juntos por siempre", 94.7f, 20),
                        Episode(207, 11, "La mansiÃ³n de los tambores", 94.6f, 20),
                        Episode(208, 12, "El jabalÃ­ muestra sus colmillos", 94.9f, 20),
                        Episode(209, 13, "Algo mÃ¡s importante que la vida", 94.7f, 20),
                        Episode(210, 14, "La casa con el blasÃ³n de la glicina", 94.3f, 20),
                        Episode(211, 15, "El monte Natagumo", 94.4f, 20),
                        Episode(212, 16, "Dejar que alguien mÃ¡s vaya primero", 94.6f, 20),
                        Episode(213, 17, "Dominar una sola cosa", 95.1f, 20),
                        Episode(214, 18, "Un lazo falso", 94.7f, 20),
                        Episode(215, 19, "Hinokami", 95.8f, 20),
                        Episode(216, 20, "Familia fingida", 94.9f, 20),
                        Episode(217, 21, "Contra las reglas", 95.0f, 20),
                        Episode(218, 22, "El patrÃ³n", 94.6f, 20),
                        Episode(219, 23, "ReuniÃ³n de los Pilares", 94.7f, 20),
                        Episode(220, 24, "Entrenamiento de recuperaciÃ³n", 94.4f, 20),
                        Episode(221, 25, "Tsuguko, Kanao Tsuyuri", 94.6f, 20),
                        Episode(222, 26, "Una nueva misiÃ³n", 94.9f, 20)
                    )
                ),
                Season(
                    id = 11,
                    name = "Temporada 2 (Tren Infinito & Distrito Rojo)",
                    episodes = listOf(
                        Episode(223, 1, "Kyojuro Rengoku", 95.1f, 20),
                        Episode(224, 2, "Un sueÃ±o profundo", 94.7f, 20),
                        Episode(225, 3, "Si es verdad", 94.9f, 20),
                        Episode(226, 4, "Insulto", 95.0f, 20),
                        Episode(227, 5, "Adelante", 95.1f, 20),
                        Episode(228, 6, "Akaza", 95.5f, 20),
                        Episode(229, 7, "Brilla en tu corazÃ³n", 95.7f, 20),
                        Episode(230, 8, "Uzui Tengen", 94.9f, 20),
                        Episode(231, 9, "InfiltraciÃ³n", 94.7f, 20),
                        Episode(232, 10, "Â¿QuiÃ©n eres?", 94.9f, 20),
                        Episode(233, 11, "Esta noche", 95.0f, 20),
                        Episode(234, 12, "Â¡Vamos a ser llamativos!", 95.1f, 20),
                        Episode(235, 13, "Capas de recuerdos", 95.2f, 20),
                        Episode(236, 14, "TransformaciÃ³n", 95.5f, 20),
                        Episode(237, 15, "ReuniÃ³n", 95.2f, 20),
                        Episode(238, 16, "Derrotar a una Luna Superior", 95.6f, 20),
                        Episode(239, 17, "Nunca nos rendiremos", 95.7f, 20),
                        Episode(240, 18, "Pase lo que pase", 95.7f, 20)
                    )
                ),
                Season(
                    id = 12,
                    name = "Temporada 3 (Aldea de los Herreros)",
                    episodes = listOf(
                        Episode(241, 1, "El sueÃ±o de alguien", 94.9f, 20),
                        Episode(242, 2, "Muichiro Tokito", 94.7f, 20),
                        Episode(243, 3, "Una espada de hace 300 aÃ±os", 94.9f, 20),
                        Episode(244, 4, "Gracias, Tokito", 95.0f, 20),
                        Episode(245, 5, "Los villanos mÃ¡s temibles", 95.1f, 20),
                        Episode(246, 6, "El pilar de la niebla", 95.2f, 20),
                        Episode(247, 7, "La espada de Kanamori", 95.0f, 20),
                        Episode(248, 8, "Muichiro el pilar", 95.3f, 20),
                        Episode(249, 9, "Mitsuri Kanroji", 95.1f, 20),
                        Episode(250, 10, "Amor ardiente", 95.2f, 20),
                        Episode(251, 11, "Lazos conectados", 95.5f, 20)
                    )
                ),
                Season(
                    id = 13,
                    name = "Temporada 4 (Entrenamiento de los Pilares)",
                    episodes = listOf(
                        Episode(252, 1, "La derrota de Muzan", 95.1f, 20),
                        Episode(253, 2, "El dolor de Giyu Tomioka", 95.0f, 20),
                        Episode(254, 3, "El entrenamiento de Tanjiro", 94.9f, 20),
                        Episode(255, 4, "Una sonrisa en el rostro", 94.7f, 20),
                        Episode(256, 5, "Hasta el final", 95.1f, 20),
                        Episode(257, 6, "El Pilar de la Roca", 95.2f, 20),
                        Episode(258, 7, "Gyomei Himejima", 95.3f, 20),
                        Episode(259, 8, "ReuniÃ³n en el Castillo Infinito", 95.7f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 9,
            name = "Steins;Gate",
            synopsis = "Okabe Rintarou y sus amigos descubren cÃ³mo enviar mensajes al pasado, alterando asÃ­ el futuro.",
            status = "Finalizado",
            coverResId = R.drawable.cover_steins_gate,
            seasons = listOf(
                Season(
                    id = 14,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(260, 1, "PrÃ³logo del principio y el fin", 94.4f, 20),
                        Episode(261, 2, "Paranoia de los niveles de tiempo", 94.3f, 20),
                        Episode(262, 3, "Paranoia de la interpretaciÃ³n paralela", 94.4f, 20),
                        Episode(263, 4, "Rendezvous de la interpretaciÃ³n abstracta", 94.3f, 20),
                        Episode(264, 5, "Rendezvous de la carga estÃ¡tica", 94.4f, 20),
                        Episode(265, 6, "Divergencia de la mariposa", 94.6f, 20),
                        Episode(266, 7, "Divergencia de la singularidad", 94.7f, 20),
                        Episode(267, 8, "TeorÃ­a del caos de la homeostasis (I)", 94.6f, 20),
                        Episode(268, 9, "TeorÃ­a del caos de la homeostasis (II)", 94.7f, 20),
                        Episode(269, 10, "TeorÃ­a del caos de la homeostasis (III)", 94.9f, 20),
                        Episode(270, 11, "El dogma del horizonte de sucesos", 95.0f, 20),
                        Episode(271, 12, "El dogma del erial", 95.5f, 20),
                        Episode(272, 13, "Necrosis de la metafÃ­sica", 95.6f, 20),
                        Episode(273, 14, "Necrosis de la futilidad", 95.3f, 20),
                        Episode(274, 15, "Necrosis de la lÃ­nea de la muerte", 95.2f, 20),
                        Episode(275, 16, "Sacrificio de la gestiÃ³n", 95.5f, 20),
                        Episode(276, 17, "Sacrificio de la corrupciÃ³n", 95.3f, 20),
                        Episode(277, 18, "Sacrificio de la androginia", 95.5f, 20),
                        Episode(278, 19, "Sacrificio de la cascada", 95.6f, 20),
                        Episode(279, 20, "Sacrificio de la queja", 95.7f, 20),
                        Episode(280, 21, "El colapso del principio", 95.7f, 20),
                        Episode(281, 22, "El colapso de la existencia", 95.8f, 20),
                        Episode(282, 23, "Horizonte de sucesos de la frontera", 96.0f, 20),
                        Episode(283, 24, "El punto de logro", 96.1f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 10,
            name = "Code Geass: Lelouch of the Rebellion",
            synopsis = "Lelouch obtiene el misterioso poder del Geass y lidera una rebeliÃ³n contra el sagrado imperio de Britannia.",
            status = "Finalizado",
            coverResId = R.drawable.cover_code_geass,
            seasons = listOf(
                Season(
                    id = 15,
                    name = "Temporada 1 (R1)",
                    episodes = listOf(
                        Episode(284, 1, "El dÃ­a que naciÃ³ el demonio", 94.7f, 20),
                        Episode(285, 2, "El despertar del caballero blanco", 94.6f, 20),
                        Episode(286, 3, "El falso compaÃ±ero de clase", 94.4f, 20),
                        Episode(287, 4, "Su nombre es Zero", 94.9f, 20),
                        Episode(288, 5, "La princesa y la bruja", 94.7f, 20),
                        Episode(289, 6, "La mÃ¡scara robada", 94.4f, 20),
                        Episode(290, 7, "Atacad a Cornelia", 94.9f, 20),
                        Episode(291, 8, "La Orden de los Caballeros Negros", 95.0f, 20),
                        Episode(292, 9, "Refrain", 94.6f, 20),
                        Episode(293, 10, "La danza del Guren", 94.9f, 20),
                        Episode(294, 11, "La batalla de Narita", 95.1f, 20),
                        Episode(295, 12, "El mensajero de Kioto", 94.7f, 20),
                        Episode(296, 13, "Shirley ante la pistola", 95.2f, 20),
                        Episode(297, 14, "Geass contra Geass", 95.1f, 20),
                        Episode(298, 15, "Cheque mate", 95.0f, 20),
                        Episode(299, 16, "Se busca a Nunnally", 94.7f, 20),
                        Episode(300, 17, "Caballero", 94.9f, 20),
                        Episode(301, 18, "La orden de arrestar a Suzaku Kururugi", 95.0f, 20),
                        Episode(302, 19, "La isla de los dioses", 94.9f, 20),
                        Episode(303, 20, "La batalla de Kyushu", 95.1f, 20),
                        Episode(304, 21, "El anuncio del festival escolar", 94.6f, 20),
                        Episode(305, 22, "Euphemia manchada de sangre", 95.7f, 20),
                        Episode(306, 23, "Al menos con dolor", 95.6f, 20),
                        Episode(307, 24, "El colapso de los cimientos", 95.5f, 20),
                        Episode(308, 25, "Zero", 95.7f, 20)
                    )
                ),
                Season(
                    id = 16,
                    name = "Temporada 2 (R2)",
                    episodes = listOf(
                        Episode(309, 1, "El dÃ­a en que el demonio despertÃ³", 95.1f, 20),
                        Episode(310, 2, "Plan para la independencia de JapÃ³n", 95.0f, 20),
                        Episode(311, 3, "El rastro en la academia", 94.7f, 20),
                        Episode(312, 4, "El patÃ­bulo del contraataque", 94.9f, 20),
                        Episode(313, 5, "Caballeros de la mesa redonda", 95.0f, 20),
                        Episode(314, 6, "OperaciÃ³n: Ataque sorpresa en el PacÃ­fico", 95.1f, 20),
                        Episode(315, 7, "La mÃ¡scara abandonada", 94.9f, 20),
                        Episode(316, 8, "El millÃ³n de Zeros", 95.0f, 20),
                        Episode(317, 9, "La novia de la Ciudad Prohibida", 94.9f, 20),
                        Episode(318, 10, "Cuando brilla el Shen Hu", 95.1f, 20),
                        Episode(319, 11, "El festival de los hombres", 94.6f, 20),
                        Episode(320, 12, "El ataque de Love", 94.7f, 20),
                        Episode(321, 13, "El asesino del pasado", 95.2f, 20),
                        Episode(322, 14, "La caza del Geass", 95.1f, 20),
                        Episode(323, 15, "El mundo de C", 95.5f, 20),
                        Episode(324, 16, "ResoluciÃ³n", 95.3f, 20),
                        Episode(325, 17, "Tierra de sentimientos", 95.0f, 20),
                        Episode(326, 18, "La batalla de Tokio", 95.6f, 20),
                        Episode(327, 19, "TraiciÃ³n", 95.5f, 20),
                        Episode(328, 20, "El emperador no es digno", 95.2f, 20),
                        Episode(329, 21, "La conexiÃ³n de Ragnarok", 95.6f, 20),
                        Episode(330, 22, "El emperador Lelouch", 95.7f, 20),
                        Episode(331, 23, "La mÃ¡scara de Schneizel", 95.6f, 20),
                        Episode(332, 24, "El cielo de Damocles", 95.7f, 20),
                        Episode(333, 25, "Re;", 96.0f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 11,
            name = "Mob Psycho 100",
            synopsis = "Mob es un chico con enormes poderes psÃ­quicos que intenta vivir una vida normal suprimiendo sus emociones.",
            status = "Finalizado",
            coverResId = R.drawable.cover_mob_psycho,
            seasons = listOf(
                Season(
                    id = 17,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(334, 1, "El autoproclamado psÃ­quico: Reigen Arataka", 94.9f, 20),
                        Episode(335, 2, "Dudas sobre la juventud", 94.7f, 20),
                        Episode(336, 3, "InvitaciÃ³n a una reuniÃ³n", 94.6f, 20),
                        Episode(337, 4, "Evento exclusivo para idiotas", 94.7f, 20),
                        Episode(338, 5, "OCHIMUSHA y poderes psÃ­quicos", 95.1f, 20),
                        Episode(339, 6, "Discordia", 94.9f, 20),
                        Episode(340, 7, "ExaltaciÃ³n: He obtenido la pÃ©rdida", 95.0f, 20),
                        Episode(341, 8, "El hermano mayor se inclina", 95.1f, 20),
                        Episode(342, 9, "\"Garra\": 7.Âª DivisiÃ³n", 95.2f, 20),
                        Episode(343, 10, "La mirada malvada", 95.0f, 20),
                        Episode(344, 11, "Maestro", 95.5f, 20),
                        Episode(345, 12, "Mob y Reigen", 95.7f, 20)
                    )
                ),
                Season(
                    id = 18,
                    name = "Temporada 2",
                    episodes = listOf(
                        Episode(346, 1, "En pedazos: Alguien estÃ¡ mirando", 95.1f, 20),
                        Episode(347, 2, "Leyendas urbanas", 95.0f, 20),
                        Episode(348, 3, "Un peligro tras otro", 94.9f, 20),
                        Episode(349, 4, "Dentro: EspÃ­ritu maligno", 95.2f, 20),
                        Episode(350, 5, "Discordia: ElecciÃ³n", 95.5f, 20),
                        Episode(351, 6, "Solo para pobres", 95.0f, 20),
                        Episode(352, 7, "Acorralado: Verdadera identidad", 95.7f, 20),
                        Episode(353, 8, "Incluso asÃ­: Seguimos adelante", 95.6f, 20),
                        Episode(354, 9, "\"Garra\": ResurrecciÃ³n", 95.2f, 20),
                        Episode(355, 10, "ColisiÃ³n: El poder del aire", 95.5f, 20),
                        Episode(356, 11, "GuÃ­a: El sensor", 95.6f, 20),
                        Episode(357, 12, "La batalla por la rehabilitaciÃ³n social", 95.7f, 20),
                        Episode(358, 13, "El combate final", 95.8f, 20)
                    )
                ),
                Season(
                    id = 19,
                    name = "Temporada 3",
                    episodes = listOf(
                        Episode(359, 1, "Futuros planes", 95.0f, 20),
                        Episode(360, 2, "El espectro de Yokai", 94.9f, 20),
                        Episode(361, 3, "Llegando a ser un dios", 95.1f, 20),
                        Episode(362, 4, "Ãrbol divino", 95.2f, 20),
                        Episode(363, 5, "El Ã¡rbol divino (2)", 95.1f, 20),
                        Episode(364, 6, "Ãrbol divino (3)", 95.5f, 20),
                        Episode(365, 7, "TransmisiÃ³n", 95.2f, 20),
                        Episode(366, 8, "TransmisiÃ³n (2)", 95.1f, 20),
                        Episode(367, 9, "Mob (1)", 95.6f, 20),
                        Episode(368, 10, "Mob (2)", 95.7f, 20),
                        Episode(369, 11, "Mob (3)", 95.7f, 20),
                        Episode(370, 12, "ConfesiÃ³n", 95.9f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 12,
            name = "Parasyte: The Maxim",
            synopsis = "Un adolescente se ve envuelto en una guerra secreta tras ser parcialmente infectado por un alienÃ­gena parÃ¡sito que se apodera de su mano derecha.",
            status = "Finalizado",
            coverResId = R.drawable.cover_parasyte,
            seasons = listOf(
                Season(
                    id = 20,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(371, 1, "Metamorfosis", 94.4f, 20),
                        Episode(372, 2, "Carne y hueso", 94.3f, 20),
                        Episode(373, 3, "Banquete", 94.6f, 20),
                        Episode(374, 4, "Rostro enmaraÃ±ado", 94.7f, 20),
                        Episode(375, 5, "ExtraÃ±o", 94.4f, 20),
                        Episode(376, 6, "El sol tambiÃ©n sale", 94.9f, 20),
                        Episode(377, 7, "Algo oscuro en el camino", 94.6f, 20),
                        Episode(378, 8, "Punto de ebulliciÃ³n", 94.7f, 20),
                        Episode(379, 9, "MÃ¡s allÃ¡ del bien y del mal", 95.0f, 20),
                        Episode(380, 10, "Lo que el hombre ve", 94.9f, 20),
                        Episode(381, 11, "El pÃ¡jaro azul", 94.6f, 20),
                        Episode(382, 12, "El corazÃ³n palpitante", 95.2f, 20),
                        Episode(383, 13, "Hola, bebÃ©", 95.0f, 20),
                        Episode(384, 14, "El gen egoÃ­sta", 94.9f, 20),
                        Episode(385, 15, "Algo que viene por aquÃ­", 95.1f, 20),
                        Episode(386, 16, "Los seis caminos", 95.0f, 20),
                        Episode(387, 17, "El detective aventurero", 94.9f, 20),
                        Episode(388, 18, "EgoÃ­smo humano", 95.3f, 20),
                        Episode(389, 19, "Sangre frÃ­a", 95.2f, 20),
                        Episode(390, 20, "Crimen y castigo", 95.5f, 20),
                        Episode(391, 21, "El sexo y el espÃ­ritu", 95.3f, 20),
                        Episode(392, 22, "Quietud y agitaciÃ³n", 95.6f, 20),
                        Episode(393, 23, "Vida y muerte", 95.7f, 20),
                        Episode(394, 24, "El parÃ¡sito", 95.7f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 13,
            name = "Erased (Boku dake ga Inai Machi)",
            synopsis = "Satoru puede viajar al pasado segundos antes de que ocurra una tragedia. Cuando lo acusan de asesinato, retrocede 18 aÃ±os para salvar a una compaÃ±era de clase.",
            status = "Finalizado",
            coverResId = R.drawable.cover_erased,
            seasons = listOf(
                Season(
                    id = 21,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(395, 1, "El futuro ante mis ojos", 94.9f, 20),
                        Episode(396, 2, "Palma de la mano", 94.7f, 20),
                        Episode(397, 3, "MoretÃ³n", 94.6f, 20),
                        Episode(398, 4, "Logro", 95.0f, 20),
                        Episode(399, 5, "Huida", 94.9f, 20),
                        Episode(400, 6, "El fin del camino", 95.1f, 20),
                        Episode(401, 7, "Escurridizo", 95.2f, 20),
                        Episode(402, 8, "Espiral", 95.5f, 20),
                        Episode(403, 9, "Clausura", 95.3f, 20),
                        Episode(404, 10, "JÃºbilo", 95.6f, 20),
                        Episode(405, 11, "Futuro", 94.9f, 20),
                        Episode(406, 12, "Tesoro", 94.7f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 14,
            name = "Violet Evergarden",
            synopsis = "Tras una gran guerra, Violet, una antigua soldado sin emociones, se convierte en escritora de cartas para comprender el significado de 'Te amo'.",
            status = "Finalizado",
            coverResId = R.drawable.cover_violet_evergarden,
            seasons = listOf(
                Season(
                    id = 22,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(407, 1, "\"Te amo\" y las Auto Memory Dolls", 94.7f, 20),
                        Episode(408, 2, "Nunca volverÃ¡", 94.6f, 20),
                        Episode(409, 3, "Espero que seas una buena Auto Memory Doll", 94.9f, 20),
                        Episode(410, 4, "No eres una herramienta, sino una persona", 95.0f, 20),
                        Episode(411, 5, "TÃº escribes cartas que unen a las personas", 94.9f, 20),
                        Episode(412, 6, "Bajo el cielo estrellado de otro lugar", 95.1f, 20),
                        Episode(413, 7, "â€”", 95.5f, 20),
                        Episode(414, 8, "â€”", 95.3f, 20),
                        Episode(415, 9, "Violet Evergarden", 95.6f, 20),
                        Episode(416, 10, "Una persona amada siempre te cuidarÃ¡", 96.0f, 20),
                        Episode(417, 11, "No quiero que nadie mÃ¡s muera", 95.5f, 20),
                        Episode(418, 12, "â€”", 95.3f, 20),
                        Episode(419, 13, "Auto Memory Doll y \"Te amo\"", 95.7f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 15,
            name = "Hellsing Ultimate",
            synopsis = "La organizaciÃ³n Hellsing y su arma mÃ¡s poderosa, el vampiro Alucard, protegen a Inglaterra de las amenazas sobrenaturales.",
            status = "Finalizado",
            coverResId = R.drawable.cover_hellsing,
            seasons = listOf(
                Season(
                    id = 23,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(420, 1, "Hellsing I", 94.6f, 20),
                        Episode(421, 2, "Hellsing II", 94.7f, 20),
                        Episode(422, 3, "Hellsing III", 94.9f, 20),
                        Episode(423, 4, "Hellsing IV", 95.0f, 20),
                        Episode(424, 5, "Hellsing V", 94.9f, 20),
                        Episode(425, 6, "Hellsing VI", 95.1f, 20),
                        Episode(426, 7, "Hellsing VII", 95.2f, 20),
                        Episode(427, 8, "Hellsing VIII", 95.5f, 20),
                        Episode(428, 9, "Hellsing IX", 95.3f, 20),
                        Episode(429, 10, "Hellsing X", 95.6f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 16,
            name = "Kill la Kill",
            synopsis = "Ryuko Matoi busca al asesino de su padre en una academia donde los estudiantes usan uniformes que les otorgan poderes sobrehumanos.",
            status = "Finalizado",
            coverResId = R.drawable.cover_kill_la_kill,
            seasons = listOf(
                Season(
                    id = 24,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(430, 1, "Si solo tuviera espinas como un cardo", 94.6f, 20),
                        Episode(431, 2, "Tan sexy que me voy a desmayar", 94.7f, 20),
                        Episode(432, 3, "Basura", 94.4f, 20),
                        Episode(433, 4, "Una maÃ±ana muy miserable", 94.9f, 20),
                        Episode(434, 5, "Gatillo", 94.7f, 20),
                        Episode(435, 6, "No me ignores", 94.6f, 20),
                        Episode(436, 7, "Una chica que no puede evitarlo", 95.0f, 20),
                        Episode(437, 8, "Me secarÃ© mis propias lÃ¡grimas", 94.9f, 20),
                        Episode(438, 9, "Una oportunidad Ãºnica", 94.7f, 20),
                        Episode(439, 10, "No me digas que eres tÃº", 95.1f, 20),
                        Episode(440, 11, "No quiero oÃ­rlo", 95.0f, 20),
                        Episode(441, 12, "EscÃºpelo todo", 95.2f, 20),
                        Episode(442, 13, "Loco por ti", 94.9f, 20),
                        Episode(443, 14, "Siente el viento", 95.0f, 20),
                        Episode(444, 15, "No me detengas", 95.1f, 20),
                        Episode(445, 16, "La chica no puede evitarlo", 95.3f, 20),
                        Episode(446, 17, "Dime por quÃ©", 95.2f, 20),
                        Episode(447, 18, "Me muevo bajo mi propio impulso", 95.5f, 20),
                        Episode(448, 19, "Siempre llueve en mi corazÃ³n", 95.3f, 20),
                        Episode(449, 20, "Lejos de la multitud enloquecida", 95.6f, 20),
                        Episode(450, 21, "Incompleta", 95.7f, 20),
                        Episode(451, 22, "Dime cÃ³mo te sientes", 95.7f, 20),
                        Episode(452, 23, "ImitaciÃ³n cristal", 95.8f, 20),
                        Episode(453, 24, "Pasando a travÃ©s de la oscuridad", 96.0f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 17,
            name = "Blue Lock",
            synopsis = "Trescientos delanteros compiten en un programa de entrenamiento implacable para convertirse en el mejor goleador de JapÃ³n.",
            status = "Finalizado",
            coverResId = R.drawable.cover_blue_lock,
            seasons = listOf(
                Season(
                    id = 25,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(454, 1, "SueÃ±o", 94.7f, 20),
                        Episode(455, 2, "Monstruo", 94.9f, 20),
                        Episode(456, 3, "El cero del delantero", 94.6f, 20),
                        Episode(457, 4, "PremoniciÃ³n", 94.7f, 20),
                        Episode(458, 5, "Renacer", 95.0f, 20),
                        Episode(459, 6, "Lo siento", 94.9f, 20),
                        Episode(460, 7, "Rush", 95.1f, 20),
                        Episode(461, 8, "El Ã©xito de la fÃ³rmula", 95.0f, 20),
                        Episode(462, 9, "Despertar", 95.2f, 20),
                        Episode(463, 10, "Tal cual", 94.9f, 20),
                        Episode(464, 11, "El Ãºltimo trozo", 95.5f, 20),
                        Episode(465, 12, "Segunda selecciÃ³n", 95.3f, 20),
                        Episode(466, 13, "Top 3", 95.6f, 20),
                        Episode(467, 14, "Genios y gente corriente", 95.2f, 20),
                        Episode(468, 15, "Devorar", 95.5f, 20),
                        Episode(469, 16, "Triestratagema", 95.3f, 20),
                        Episode(470, 17, "Burro", 95.6f, 20),
                        Episode(471, 18, "El escenario del protagonista", 95.7f, 20),
                        Episode(472, 19, "Dancing Boy", 95.6f, 20),
                        Episode(473, 20, "SupervÃ­nculo", 95.7f, 20),
                        Episode(474, 21, "No existo", 95.8f, 20),
                        Episode(475, 22, "Voz", 95.7f, 20),
                        Episode(476, 23, "Suerte", 95.9f, 20),
                        Episode(477, 24, "El momento ha llegado", 96.0f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 18,
            name = "Vinland Saga",
            synopsis = "Thorfinn, el hijo de uno de los mejores guerreros vikingos, busca venganza contra el asesino de su padre mientras crece en el campo de batalla.",
            status = "Finalizado",
            coverResId = R.drawable.cover_vinland_saga,
            seasons = listOf(
                Season(
                    id = 26,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(478, 1, "En algÃºn lugar que no sea aquÃ­", 94.9f, 20),
                        Episode(479, 2, "Espada", 94.7f, 20),
                        Episode(480, 3, "Troll", 94.6f, 20),
                        Episode(481, 4, "Un enemigo verdadero", 95.0f, 20),
                        Episode(482, 5, "El hijo del Troll", 94.9f, 20),
                        Episode(483, 6, "El viaje comienza", 94.7f, 20),
                        Episode(484, 7, "Normandos", 95.1f, 20),
                        Episode(485, 8, "MÃ¡s allÃ¡ del borde del mar", 95.0f, 20),
                        Episode(486, 9, "La batalla del puente de Londres", 95.2f, 20),
                        Episode(487, 10, "Ragnarok", 95.3f, 20),
                        Episode(488, 11, "Una apuesta", 95.1f, 20),
                        Episode(489, 12, "La tierra en la orilla opuesta", 95.2f, 20),
                        Episode(490, 13, "Hijo de un niÃ±o", 95.0f, 20),
                        Episode(491, 14, "La luz del amanecer", 95.5f, 20),
                        Episode(492, 15, "DespuÃ©s de Yule", 95.3f, 20),
                        Episode(493, 16, "Historia de bestias", 95.2f, 20),
                        Episode(494, 17, "Siervo", 95.1f, 20),
                        Episode(495, 18, "Fuera de la cuna", 95.6f, 20),
                        Episode(496, 19, "Frente unida", 95.5f, 20),
                        Episode(497, 20, "Corona", 95.7f, 20),
                        Episode(498, 21, "ReuniÃ³n", 95.6f, 20),
                        Episode(499, 22, "Lobo solitario", 95.7f, 20),
                        Episode(500, 23, "Errar el camino", 95.8f, 20),
                        Episode(501, 24, "El final del prÃ³logo", 96.0f, 20)
                    )
                ),
                Season(
                    id = 27,
                    name = "Temporada 2",
                    episodes = listOf(
                        Episode(502, 1, "Esclavos", 95.1f, 20),
                        Episode(503, 2, "La granja de Ketil", 95.0f, 20),
                        Episode(504, 3, "Serpiente", 94.9f, 20),
                        Episode(505, 4, "El despertar", 95.2f, 20),
                        Episode(506, 5, "Camino de sangre", 95.1f, 20),
                        Episode(507, 6, "Quiero un caballo", 95.0f, 20),
                        Episode(508, 7, "Hierro y sal", 95.3f, 20),
                        Episode(509, 8, "Un hombre vacÃ­o", 95.5f, 20),
                        Episode(510, 9, "Juramento", 95.6f, 20),
                        Episode(511, 10, "La maldiciÃ³n de la corona", 95.2f, 20),
                        Episode(512, 11, "El rey y la espada", 95.3f, 20),
                        Episode(513, 12, "Por lo que se perdiÃ³", 95.5f, 20),
                        Episode(514, 13, "SueÃ±os de libertad", 95.6f, 20),
                        Episode(515, 14, "Libertad", 95.7f, 20),
                        Episode(516, 15, "Tormenta", 95.7f, 20),
                        Episode(517, 16, "Causa", 95.6f, 20),
                        Episode(518, 17, "Camino a casa", 95.7f, 20),
                        Episode(519, 18, "El primer mÃ©todo", 95.7f, 20),
                        Episode(520, 19, "La batalla de la granja de Ketil", 95.8f, 20),
                        Episode(521, 20, "Dolor", 95.9f, 20),
                        Episode(522, 21, "ValentÃ­a", 95.7f, 20),
                        Episode(523, 22, "Emperador de la rebeliÃ³n", 96.0f, 20),
                        Episode(524, 23, "Dos caminos", 96.1f, 20),
                        Episode(525, 24, "Hogar", 96.2f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 19,
            name = "Chainsaw Man",
            synopsis = "Denji, un joven con una motosierra demonÃ­aca en la cabeza, se convierte en un cazador de demonios para pagar sus deudas.",
            status = "Finalizado",
            coverResId = R.drawable.cover_chainsaw_man,
            seasons = listOf(
                Season(
                    id = 28,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(526, 1, "Perro y motosierra", 95.1f, 20),
                        Episode(527, 2, "Llegada a Tokio", 95.0f, 20),
                        Episode(528, 3, "El paradero de Meowy", 94.9f, 20),
                        Episode(529, 4, "Rescate", 95.2f, 20),
                        Episode(530, 5, "Demonio Pistola", 95.3f, 20),
                        Episode(531, 6, "Matad a Denji", 95.5f, 20),
                        Episode(532, 7, "El sabor de un beso", 95.1f, 20),
                        Episode(533, 8, "Disparos", 95.6f, 20),
                        Episode(534, 9, "Desde Kioto", 95.7f, 20),
                        Episode(535, 10, "MÃ¡s magullado y golpeado", 95.5f, 20),
                        Episode(536, 11, "Comienza la misiÃ³n", 95.7f, 20),
                        Episode(537, 12, "Katana vs. Motosierra", 96.0f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 20,
            name = "Dr. Stone",
            synopsis = "Tras un misterioso evento que petrificÃ³ a la humanidad, Senku, un genio adolescente, despierta e intenta reconstruir la civilizaciÃ³n con la ciencia.",
            status = "Finalizado",
            coverResId = R.drawable.cover_dr_stone,
            seasons = listOf(
                Season(
                    id = 29,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(538, 1, "Mundo de piedra", 94.7f, 20),
                        Episode(539, 2, "Rey del mundo de piedra", 94.6f, 20),
                        Episode(540, 3, "Armas de la ciencia", 94.9f, 20),
                        Episode(541, 4, "Disparad la seÃ±al", 95.0f, 20),
                        Episode(542, 5, "Stone World The Beginning", 94.9f, 20),
                        Episode(543, 6, "Dos naciones del mundo de piedra", 95.1f, 20),
                        Episode(544, 7, "Donde estÃ¡n 2 millones de aÃ±os", 95.2f, 20),
                        Episode(545, 8, "Stone Road", 95.1f, 20),
                        Episode(546, 9, "Preparad la luz de la ciencia", 95.3f, 20),
                        Episode(547, 10, "Una alianza de sangre", 95.5f, 20),
                        Episode(548, 11, "Clear World", 95.2f, 20),
                        Episode(549, 12, "Buddies Back to Back", 95.6f, 20),
                        Episode(550, 13, "El guerrero enmascarado", 95.5f, 20),
                        Episode(551, 14, "Master of Flame", 95.7f, 20),
                        Episode(552, 15, "La culminaciÃ³n de 2 millones de aÃ±os", 95.7f, 20),
                        Episode(553, 16, "Historia para la eternidad", 95.8f, 20),
                        Episode(554, 17, "Cien noches y mil cielos", 96.0f, 20),
                        Episode(555, 18, "Stone Wars", 95.9f, 20),
                        Episode(556, 19, "Hacia la modernidad", 95.7f, 20),
                        Episode(557, 20, "La era de la energÃ­a", 95.6f, 20),
                        Episode(558, 21, "Club de artesanÃ­a espartano", 95.5f, 20),
                        Episode(559, 22, "El tesoro", 95.3f, 20),
                        Episode(560, 23, "Ola de ciencia", 95.2f, 20),
                        Episode(561, 24, "Voces de una distancia infinita", 95.5f, 20)
                    )
                ),
                Season(
                    id = 30,
                    name = "Temporada 2 (Stone Wars)",
                    episodes = listOf(
                        Episode(562, 1, "Stone Wars Beginning", 95.0f, 20),
                        Episode(563, 2, "Hotline", 95.1f, 20),
                        Episode(564, 3, "Llamada de los muertos", 95.2f, 20),
                        Episode(565, 4, "Ataque total", 95.5f, 20),
                        Episode(566, 5, "Steam Gorilla", 95.3f, 20),
                        Episode(567, 6, "Prison Break", 95.6f, 20),
                        Episode(568, 7, "MisiÃ³n secreta", 95.5f, 20),
                        Episode(569, 8, "Final Battle", 95.7f, 20),
                        Episode(570, 9, "Destruir y salvar", 95.8f, 20),
                        Episode(571, 10, "La humanidad mÃ¡s fuerte", 96.0f, 20),
                        Episode(572, 11, "Prologue of Dr. Stone", 96.2f, 20)
                    )
                )
            )
        ),
        Anime(
            id = 21,
            name = "Solo Leveling Temporada 1",
            synopsis = "En un mundo donde cazadores combaten monstruos en portales, Sung Jin-Woo, el cazador mÃ¡s dÃ©bil de todos, recibe una segunda oportunidad tras sobrevivir a una mazmorra doble oculta.",
            status = "Finalizado",
            coverResId = R.drawable.cover_solo_leveling,
            seasons = listOf(
                Season(
                    id = 31,
                    name = "Temporada 1",
                    episodes = listOf(
                        Episode(573, 1, "Hace diez aÃ±os...", 95.0f, 20),
                        Episode(574, 2, "Si tuviera una oportunidad mÃ¡s", 95.5f, 20),
                        Episode(575, 3, "Es como un juego", 95.1f, 20),
                        Episode(576, 4, "Tengo que volverme mÃ¡s fuerte", 95.8f, 20),
                        Episode(577, 5, "Un trato excelente", 95.3f, 20),
                        Episode(578, 6, "Comienza la verdadera cacerÃ­a", 96.0f, 20),
                        Episode(579, 7, "Veamos hasta dÃ³nde puedo llegar", 96.1f, 20),
                        Episode(580, 8, "Especial: Recapitulativo", 94.0f, 20),
                        Episode(581, 9, "Esto es frustrante", 95.7f, 20),
                        Episode(582, 10, "Has estado ocultando tus habilidades", 96.2f, 20),
                        Episode(583, 11, "Â¿QuiÃ©n es este?", 96.0f, 20),
                        Episode(584, 12, "Un caballero que protege un trono vacÃ­o", 96.5f, 20),
                        Episode(585, 13, "Surge el nuevo monarca", 97.0f, 20)
                    )
                )
        )
    )

    fun getAnimeById(id: Int): Anime? = animes.find { it.id == id }
    fun getSeasonById(id: Int): Season? = animes.flatMap { it.seasons }.find { it.id == id }

    fun addVoteToEpisode(episodeId: Int, rating: Float) {
        val episode = animes.flatMap { it.seasons }.flatMap { it.episodes }.find { it.id == episodeId }
        episode?.let {
            if (it.userRating != null) {
                // Actualiza el voto anterior
                it.ratingSum -= it.userRating!!
                it.ratingSum += rating
                it.userRating = rating
            } else {
                // Primera vez votando
                it.ratingSum += rating
                it.votesCount += 1
                it.userRating = rating
            }
        }
    }
}
