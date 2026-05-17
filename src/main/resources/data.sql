-- Тестовые данные (таблицы создаст Hibernate через @Entity классы)

INSERT INTO department_heads (full_name, phone, email, cabinet) VALUES
('Петров Сергей Иванович', '+7 (495) 123-45-67', 'petrov@university.ru', '505');

INSERT INTO curricula (name, description, direction_code) VALUES
('Программная инженерия', 'Подготовка разработчиков ПО', '09.03.04'),
('Информационные системы', 'Базы данных и информационные технологии', '09.03.02');

INSERT INTO disciplines (name, teacher, semester, curriculum_id, rpd_content, fos_content) VALUES
('Java-разработка', 'Иванов А.А.', 3, 1,
 '1. Цели и задачи курса\n2. Основы Java\n3. Объектно-ориентированное программирование',
 '1. Тестовые задания\n2. Практические работы\n3. Экзаменационные вопросы'),
('Базы данных', 'Сидорова Е.В.', 4, 2,
 '1. SQL\n2. Нормализация\n3. Транзакции',
 '1. Лабораторные работы\n2. Тесты\n3. Курсовой проект');