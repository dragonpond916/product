UPDATE members
SET password_hash = '$2y$10$EpiEGW9yxnIuiVBd6cz.FO4AeDQjFCVBv9lbPUwd7N5qjweGGANGq',
    updated_at = CURRENT_TIMESTAMP
WHERE email IN ('user@product.test', 'admin@product.test');
