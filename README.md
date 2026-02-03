# CQRS
## Démarrage :
- A exécuter sur la console Chrome :<br>
fetch("http://localhost:8081/commands/orders?product=BOOK&quantity=2", {method: "POST"}).then(r => console.log(r.status))<br>
fetch("http://localhost:8081/commands/orders?product=WINDOW&quantity=5", {method: "POST"}).then(r => console.log(r.status))
- http://localhost:8081/queries/orders : Doit afficher les éléments précédemment insérés


http://localhost:8081/commands/orders?client=Alice&montant=120
    