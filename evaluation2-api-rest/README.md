# Évaluation 2 – Refactoring et API REST (Spring Boot)

Lancer MySQL (port 3308, base `unishop_db` de l'évaluation 1), puis dans PowerShell :

```powershell
# Mot de passe de l'utilisateur unishop_user
$env:DB_PASSWORD = "votre_mot_de_passe"
.\mvnw.cmd spring-boot:run
```

API : http://localhost:8081/api/produits
