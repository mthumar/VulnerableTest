-- Intentional vulnerability: Hardcoded plain text credentials
INSERT INTO users (username, password, email, role) VALUES ('admin', 'admin123', 'admin@securetrade.com', 'ADMIN');
INSERT INTO users (username, password, email, role) VALUES ('user1', 'password123', 'user1@securetrade.com', 'USER');
INSERT INTO users (username, password, email, role) VALUES ('user2', 'qwerty', 'user2@securetrade.com', 'USER');

INSERT INTO trades (symbol, quantity, price, type, user_id, timestamp) VALUES ('AAPL', 10, 150.00, 'BUY', 2, CURRENT_TIMESTAMP);
INSERT INTO trades (symbol, quantity, price, type, user_id, timestamp) VALUES ('GOOGL', 5, 2800.00, 'BUY', 2, CURRENT_TIMESTAMP);
INSERT INTO trades (symbol, quantity, price, type, user_id, timestamp) VALUES ('MSFT', 20, 299.50, 'SELL', 3, CURRENT_TIMESTAMP);
