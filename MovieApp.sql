-- Tạo bảng movies
CREATE TABLE movies (
    id SERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    director VARCHAR(255),
    release_year INT
);

-- 1. Procedure: Thêm phim
CREATE OR REPLACE PROCEDURE add_movie(p_title TEXT, p_director TEXT, p_year INT)
LANGUAGE plpgsql AS $$
BEGIN
    INSERT INTO movies (title, director, release_year) VALUES (p_title, p_director, p_year);
END; $$;

-- 2. Procedure: Xóa phim
CREATE OR REPLACE PROCEDURE delete_movie(p_id INT)
LANGUAGE plpgsql AS $$
BEGIN
    DELETE FROM movies WHERE id = p_id;
END; $$;

-- 3. Procedure: Cập nhật phim
CREATE OR REPLACE PROCEDURE update_movie(p_id INT, p_title TEXT, p_director TEXT, p_year INT)
LANGUAGE plpgsql AS $$
BEGIN
    UPDATE movies SET title = p_title, director = p_director, release_year = p_year WHERE id = p_id;
END; $$;

-- 4. Function: Liệt kê phim (PostgreSQL thường dùng Function để trả về tập kết quả)
CREATE OR REPLACE FUNCTION list_movies() 
RETURNS TABLE(id INT, title VARCHAR, director VARCHAR, release_year INT) 
LANGUAGE plpgsql AS $$
BEGIN
    RETURN QUERY SELECT m.id, m.title, m.director, m.release_year FROM movies m;
END; $$;