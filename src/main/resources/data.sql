-- Données fictives pour la base H2 en mémoire.
INSERT INTO users (id, title, first_name, last_name, email, organization, date_of_birth,
                   register_date, street, city, state, country, timezone)
VALUES
('10000000-0000-4000-8000-000000000001', 'dr', 'Lina', 'Alaoui', 'lina@example.org', 'Atlas AI',
 '1993-04-12', '2025-01-10 09:00:00', '12 rue des Roses', 'Rabat', 'Rabat-Salé-Kénitra', 'Maroc', '+01:00'),
('10000000-0000-4000-8000-000000000002', 'mr', 'Adam', 'Benali', 'adam@example.org', 'Data Lab',
 '1998-09-21', '2025-01-12 10:30:00', '8 avenue du Parc', 'Lyon', 'Auvergne-Rhône-Alpes', 'France', '+01:00'),
('10000000-0000-4000-8000-000000000003', 'miss', 'Ines', 'Mansouri', 'ines@example.org', 'Vision Lab',
 '2000-02-15', '2025-01-15 14:00:00', '5 rue du Lac', 'Tunis', 'Tunis', 'Tunisie', '+01:00');

INSERT INTO models (id, name, description, framework, version, artifact_url, downloads, publish_date, owner_id)
VALUES
('20000000-0000-4000-8000-000000000001', 'Avis FR', 'Analyse des sentiments dans les avis clients.',
 'pytorch', '1.0.0', 'https://example.org/avis.pt', 120, '2025-02-01 10:00:00', '10000000-0000-4000-8000-000000000001'),
('20000000-0000-4000-8000-000000000002', 'Ventes', 'Prévision des ventes quotidiennes.',
 'xgboost', '2.1.0', 'https://example.org/ventes.json', 42, '2025-02-03 11:00:00', '10000000-0000-4000-8000-000000000002'),
('20000000-0000-4000-8000-000000000003', 'Digits', 'Reconnaissance de chiffres manuscrits.',
 'tensorflow', '1.2.0', 'https://example.org/digits.keras', 305, '2025-02-05 08:00:00', '10000000-0000-4000-8000-000000000003');

INSERT INTO model_tags (model_id, tags) VALUES
('20000000-0000-4000-8000-000000000001', 'nlp'),
('20000000-0000-4000-8000-000000000001', 'classification'),
('20000000-0000-4000-8000-000000000002', 'regression'),
('20000000-0000-4000-8000-000000000002', 'forecasting'),
('20000000-0000-4000-8000-000000000003', 'vision'),
('20000000-0000-4000-8000-000000000003', 'classification');

INSERT INTO evaluations (id, metric, metric_value, dataset_name, comment, publish_date, author_id, model_id)
VALUES
('30000000-0000-4000-8000-000000000001', 'f1', 0.89, 'Avis FR Test', 'Score macro sur trois classes.', '2025-03-01 09:00:00',
 '10000000-0000-4000-8000-000000000002', '20000000-0000-4000-8000-000000000001'),
('30000000-0000-4000-8000-000000000002', 'mae', 4.2, 'Ventes 2024', 'Erreur moyenne en unités vendues.', '2025-03-02 11:00:00',
 '10000000-0000-4000-8000-000000000003', '20000000-0000-4000-8000-000000000002'),
('30000000-0000-4000-8000-000000000003', 'accuracy', 0.98, 'MNIST', 'Test sur 10 000 images.', '2025-03-03 12:00:00',
 '10000000-0000-4000-8000-000000000001', '20000000-0000-4000-8000-000000000003'),
('30000000-0000-4000-8000-000000000004', 'accuracy', 0.91, 'Avis FR Test', 'Test sur 500 avis.', '2025-03-04 14:00:00',
 '10000000-0000-4000-8000-000000000003', '20000000-0000-4000-8000-000000000001');
