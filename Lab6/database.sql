DROP TABLE IF EXISTS movie_actors;
DROP TABLE IF EXISTS movies;
DROP TABLE IF EXISTS actors;
DROP TABLE IF EXISTS genres;

CREATE TABLE genres (id SERIAL PRIMARY KEY, name VARCHAR(50) UNIQUE NOT NULL);
CREATE TABLE movies (id SERIAL PRIMARY KEY, title VARCHAR(200) NOT NULL,release_date DATE, duration INT,score DOUBLE PRECISION,genre_id INT,FOREIGN KEY (genre_id) REFERENCES genres(id));
CREATE TABLE actors (id SERIAL PRIMARY KEY,name VARCHAR(100) NOT NULL);

CREATE TABLE movie_actors (movie_id INT,actor_id INT,PRIMARY KEY (movie_id, actor_id),FOREIGN KEY (movie_id) REFERENCES movies(id),FOREIGN KEY (actor_id) REFERENCES actors(id));