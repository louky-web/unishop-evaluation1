# Evaluation 3 - Architecture SOA (Camunda 7)

Processus BPMN qui orchestre l'API REST de l'evaluation 2.

## Lancement
1. Demarrer MySQL, puis l'API (dossier evaluation2-api-rest, port 8081).
2. Dans ce dossier : `.\mvnw.cmd spring-boot:run`
3. Ouvrir http://localhost:8082 (compte de test : demo / demo).
4. Tasklist > Start process > Passer une commande UniShop.

## Fichiers
- `src/main/resources/commande.bpmn` : processus BPMN 2.0
- `VerifierProduit.java` : GET /api/produits/{id}
- `CreerCommande.java` : POST /api/commandes
- `Compte_rendu_Evaluation_3.pdf`
