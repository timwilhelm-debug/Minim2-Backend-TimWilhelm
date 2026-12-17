# EETAC Escape - Backend - Mínim 2

- Nom: Tim Wilhelm
- Grup: G1
- Exercici: EJ2 - Enviament de consultes

## Origen del projecte

Aquest repositori parteix del backend del projecte EETAC Escape del grup G1. Tot el codi és el del grup, excepte la meva aportació de l'EJ2:

- `src/main/java/edu/upc/dsa/models/Question.java` (nou)
- `src/main/java/edu/upc/dsa/services/QuestionService.java` (nou)
- `README.md`

A `src/main/resources/db.properties` s'ha deixat buida la contrasenya de la base de dades. Es configura amb la variable d'entorn `DB_PASSWORD`.

## Objectiu

Afegir al backend una ruta nova que rebi les consultes enviades des de l'app Android.

## Model Question

Fitxer `src/main/java/edu/upc/dsa/models/Question.java`.

Té quatre atributs de tipus `String`: `date`, `title`, `message` i `sender`. També té un constructor buit, un constructor amb paràmetres, getters i setters, i un `toString()` per mostrar la consulta per consola.

## Ruta POST /question

Fitxer `src/main/java/edu/upc/dsa/services/QuestionService.java`.

- URL: `http://localhost:8080/dsaApp/question`
- Mètode: `POST`
- Rep i retorna JSON (`@Consumes` i `@Produces` amb `APPLICATION_JSON`).

El servei es registra automàticament perquè és al paquet `edu.upc.dsa.services`, que `Main` ja carrega.

## Exemple de JSON

```json
{
  "date": "17/12/2026",
  "title": "Nivell 3",
  "message": "¿Cómo se puede pasar la pantalla X?",
  "sender": "admin"
}
```

## Respostes

- `201 Created`: la consulta és correcta. Es mostra per consola i es retorna la mateixa consulta en JSON.
- `400 Bad Request`: la consulta és nul·la o no té missatge. Es retorna `{"error":"Falta el missatge"}`.

## Ruta dummy

La ruta no guarda res i no accedeix a la base de dades, tal com demana l'enunciat. Només rep la consulta, la mostra per consola amb `System.out.println` i respon:

```
Consulta rebuda: Question [date=..., title=..., message=..., sender=...]
```

## Proves realitzades

- Amb `curl`: consulta correcta (201), sense missatge (400), amb el missatge buit (400) i amb el cos buit (400).
- Des de l'app Android: la consulta arriba i es mostra a la consola.

## Pendent

- La persistència no és necessària: segons l'enunciat, la ruta ha de ser dummy i no es demana cap implementació en base de dades.

## Evidències

Les evidències s'entreguen en un fitxer ZIP separat. Inclouen:

- Petició `curl` amb resposta 201 i resposta 400.
- Consola del backend amb la línia "Consulta rebuda".
