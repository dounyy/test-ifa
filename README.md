# SPRAT - Système Pour la Réparation des Appareils Tombés en panne

Le système de gestion pour le repair café "Bricolos & Alcoolos" permet aux gérants de
mieux organiser l'accueil des clients en fonction de l'attente, de facturer les réparations
au prix juste, tout en fournissant des statistiques utiles sur les réparations et les réparateurs.

## Fonctionnalités

1. **Gestion des ateliers :**
   - Lorsqu'un réparateur s'installe à un atelier, il peut le déclarer comme ouvert,
     et indiquer le type d'appareil qu'il est capable de réparer.
   - Lorsqu'un réparateur reçoit un client, il indique qu'il démarre la réparation.
   - À la fin de la réparation, le réparateur enregistre si l'appareil a pu être réparé ou non,
     <i style="color: grey">ainsi que la liste des pièces ayant servi à la réparation, si nécessaire</i>.
   - Lorsqu'il souhaite quitter son poste, le réparateur peut l'indiquer au système (état `CLOSING`).
     Aucun nouveau client ne sera alors affecté à l'atelier, qui sera fermé automatiquement après le passage
     du dernier client (état `CLOSED`).

1. **Accueil des clients :**
   - Lorsqu'un client arrive, il est accueilli par un gérant qui <i style="color: grey">lui attribue un numéro de client
     et</i> saisit le type d'appareil à réparer.
   - Si le type d'appareil n'existe pas, le gérant peut utiliser le code `properties.default-code` et saisir manuellement
     le type d'appareil.
   - Si un atelier correspondant au type d'appareil apporté par le client est immédiatement disponible,
     ou si un atelier est occupé mais que moins de `properties.max-waiting-customers` client(s) est/sont en attente (état `WAITING` ou `IN_PROGRESS`) pour cet atelier,
     le gérant redirige le client vers cet atelier.
   - Sinon, il met en attente le client en lui proposant une consommation.
   - Si aucun réparateur n'est disponible pour le type d'appareil apporté par le client,
     le gérant lui fait un grand sourire amical et le renvoie chez lui.

1. **Facturation :**
   - <i style="color: grey">Lorsque le client passe à la caisse, le gérant obtient les détails de la réparation : pièces
     utilisées pour la réparation, durée de la réparation. Il peut alors saisir ces informations dans
     le système de caisse et éditer la facture du client.</i>

1. **Génération de statistiques :**
   - <i style="color: grey">Le gérant peut récupérer des statistiques sur le nombre de réparations effectuées pour une période donnée,
     un type d'appareil, un réparateur, etc.</i>
   - <i style="color: grey">Les rapports incluent le nombre de réparations par catégorie, la durée moyenne des réparations, etc.</i>


## Informations techniques

Workflow des réparations :
- WAITING > IN_PROGRESS > SUCCEEDED/FAILED
- WAITING > CANCELED
- WAITING > IN_PROGRESS > CANCELED (possible uniquement lorsque le réparateur se rend compte que l'appareil fonctionne correctement !)

Workflow des ateliers :
- OPEN > CLOSING > CLOSED


## Schéma de BDD

![](schema.png)