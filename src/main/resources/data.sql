INSERT INTO authors (name) VALUES ('Victor Hugo');
INSERT INTO authors (name) VALUES ('Albert Camus');

INSERT INTO categories (name) VALUES ('Roman');
INSERT INTO categories (name) VALUES ('Philosophie');

INSERT INTO books (title, author_id, category_id) VALUES ('Les Misérables', 1, 1);
INSERT INTO books (title, author_id, category_id) VALUES ('L''Étranger', 2, 1);
INSERT INTO books (title, author_id, category_id) VALUES ('Le Mythe de Sisyphe', 2, 2);
