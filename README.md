# TP 30 · Jenkins et Docker

Application Point of Sale inspirée du projet de départ
[lachgar/jenkins](https://github.com/lachgar/jenkins).
Le pipeline récupère le dépôt, construit le JAR, crée l’image Docker
et remplace le conteneur de démonstration. Il fonctionne sur un agent
Linux ou Windows ayant accès à Docker et à Java 17.

Dans Jenkins, déclarer un outil Maven nommé `maven` et créer un job
**Pipeline script from SCM** sur la branche `main`. Le plug-in GitHub
écoute les push via `/github-webhook/`. Pour utiliser ngrok, pointer
le webhook GitHub vers cette route sur l’URL du tunnel et choisir
l’événement push et `application/json`.

L’application déployée écoute sur le port local 8585. Elle expose
`/`, `/user` et `/presentation`.
