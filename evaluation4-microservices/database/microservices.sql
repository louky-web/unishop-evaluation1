-- A executer avec un compte administrateur, apres la base unishop_db de l'evaluation 1.
-- Remplacer CHANGE_ME par un mot de passe (le meme que la variable DB_PASSWORD).
CREATE DATABASE IF NOT EXISTS unishop_produits CHARACTER SET utf8mb4;
CREATE DATABASE IF NOT EXISTS unishop_commandes CHARACTER SET utf8mb4;
CREATE TABLE IF NOT EXISTS unishop_produits.Produit LIKE unishop_db.Produit;
INSERT IGNORE INTO unishop_produits.Produit SELECT * FROM unishop_db.Produit;
CREATE TABLE IF NOT EXISTS unishop_commandes.Client LIKE unishop_db.Client;
CREATE TABLE IF NOT EXISTS unishop_commandes.Commande LIKE unishop_db.Commande;
CREATE TABLE IF NOT EXISTS unishop_commandes.LigneCommande LIKE unishop_db.LigneCommande;
-- Un compte par service : chacun ne voit que sa base
CREATE USER IF NOT EXISTS 'produit_user'@'localhost' IDENTIFIED BY 'CHANGE_ME';
CREATE USER IF NOT EXISTS 'commande_user'@'localhost' IDENTIFIED BY 'CHANGE_ME';
GRANT SELECT, UPDATE ON unishop_produits.* TO 'produit_user'@'localhost';
GRANT SELECT, INSERT, UPDATE ON unishop_commandes.* TO 'commande_user'@'localhost';
