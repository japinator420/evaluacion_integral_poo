CREATE DATABASE IF NOT EXISTS creador_personajes_poo
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE creador_personajes_poo;

-- Tabla padre: atributos comunes a todo Personaje
CREATE TABLE personajes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(60) NOT NULL,
    tipo_clase ENUM('GUERRERO', 'MAGO', 'PICARO', 'ARQUERO', 'CLERIGO') NOT NULL,
    nivel INT NOT NULL DEFAULT 1,
    hp_base INT NOT NULL,
    atk_base INT NOT NULL,
    def_base INT NOT NULL,
    creado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_nivel_positivo CHECK (nivel >= 1),
    CONSTRAINT chk_stats_no_negativos CHECK (hp_base >= 0 AND atk_base >= 0 AND def_base >= 0)
) ENGINE=InnoDB;

-- 1. Guerrero
CREATE TABLE guerreros (
    personaje_id INT PRIMARY KEY,
    fuerza INT NOT NULL,
    armadura INT NOT NULL,
    CONSTRAINT fk_guerrero_personaje
        FOREIGN KEY (personaje_id) REFERENCES personajes(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT chk_guerrero_stats CHECK (fuerza >= 0 AND armadura >= 0)
) ENGINE=InnoDB;

-- 2. Mago
CREATE TABLE magos (
    personaje_id INT PRIMARY KEY,
    mana_max INT NOT NULL,
    poder_magico INT NOT NULL,
    CONSTRAINT fk_mago_personaje
        FOREIGN KEY (personaje_id) REFERENCES personajes(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT chk_mago_stats CHECK (mana_max >= 0 AND poder_magico >= 0)
) ENGINE=InnoDB;

-- 3. Picaro
CREATE TABLE picaros (
    personaje_id INT PRIMARY KEY,
    agilidad INT NOT NULL,
    prob_critico DECIMAL(5,2) NOT NULL DEFAULT 10.00,
    CONSTRAINT fk_picaro_personaje
        FOREIGN KEY (personaje_id) REFERENCES personajes(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT chk_picaro_stats CHECK (agilidad >= 0 AND prob_critico BETWEEN 0.00 AND 100.00)
) ENGINE=InnoDB;

-- 4. Arquero
CREATE TABLE arqueros (
    personaje_id INT PRIMARY KEY,
    precision_stat INT NOT NULL,
    alcance INT NOT NULL,
    CONSTRAINT fk_arquero_personaje
        FOREIGN KEY (personaje_id) REFERENCES personajes(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT chk_arquero_stats CHECK (precision_stat >= 0 AND alcance >= 0)
) ENGINE=InnoDB;

-- 5. Clerigo
CREATE TABLE clerigos (
    personaje_id INT PRIMARY KEY,
    fe INT NOT NULL,
    poder_curacion INT NOT NULL,
    CONSTRAINT fk_clerigo_personaje
        FOREIGN KEY (personaje_id) REFERENCES personajes(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT chk_clerigo_stats CHECK (fe >= 0 AND poder_curacion >= 0)
) ENGINE=InnoDB;
