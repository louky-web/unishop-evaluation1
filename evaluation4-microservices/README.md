# Evaluation 4 - Architecture microservices

![Schema](schema.png)

| Service | Port | Base |
|---|---|---|
| gateway-service | 9000 | - |
| produit-service | 9001 | unishop_produits |
| commande-service | 9002 | unishop_commandes |

## Lancement
1. Demarrer MySQL (port 3308) et executer `database/microservices.sql`.
2. Dans une fenetre par service (produit, commande, gateway) :
   `$env:DB_PASSWORD = "..."` puis `.\mvnw.cmd spring-boot:run`
3. Point d'entree : http://localhost:9000/api/produits

Compte rendu : `Compte_rendu_Evaluation_4.pdf`
