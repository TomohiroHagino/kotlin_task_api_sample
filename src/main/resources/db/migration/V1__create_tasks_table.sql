CREATE TABLE IF NOT EXISTS `tasks` (
    `id` varchar(36) NOT NULL PRIMARY KEY,
    `title` varchar(255) NOT NULL,
    `description` text,
    `status` varchar(20) NOT NULL DEFAULT 'PENDING',
    `created_at` datetime NOT NULL,
    `created_by` varchar(100) NOT NULL,
    `updated_at` datetime NOT NULL,
    `updated_by` varchar(100) NOT NULL
);
