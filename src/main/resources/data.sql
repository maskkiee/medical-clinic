INSERT INTO patients (email, password, id_card_no, first_name, last_name, phone_number, birth_date)
VALUES ( 'anna.kowalska@example.com',     'Tajne#2026', 'ABC123456', 'Anna',  'Kowalska',    '600100200', '1990-05-12' ),
       ( 'jan.nowak@example.com',        'Haslo#2026',  'DEF789012', 'Jan',   'Nowak',       '600200300', '1985-11-03' ),
       ( 'maria.wisniewska@example.com', 'Sekret#2026', 'GHI345678', 'Maria', 'Wiśniewska',  '600300400', '1978-02-28' )
    ON CONFLICT DO NOTHING;