INSERT INTO users (user_id, name, email)
VALUES
    (1, 'itk-admin', 'admin@itk.ru'),
    (2, 'itk-user', 'user@itk.ru')
ON CONFLICT (email) DO NOTHING;