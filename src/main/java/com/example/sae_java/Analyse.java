package com.example.sae_java;

import java.lang.reflect.*;
import java.util.*;

public class Analyse {

    /**
     * recupere la classe mère de la classe analysée.
     *
     * @param c classe à analyser
     * @return nom de la classe mère ou un message si elle n'existe pas
     */
    public String afficherClasseMere(Class<?> c) {
        Class<?> classeMere = c.getSuperclass();

        if (classeMere == null) {
            return "Aucune classe mère";
        }

        return classeMere.getName();
    }

    /**
     * cree la liste de Constructeurs pour y être ajouter dans boite
     *
     * @param c classe à analyser
     * @return liste des Constructeur créés (avec leurs paramètres)
     */
    public List<Constructeur> recupererConstructeurs(Class<?> c) {
        List<Constructeur> constructeurs = new ArrayList<>();

        for (Constructor<?> co : c.getDeclaredConstructors()) {
            constructeurs.add(creerConstructeur(c, co));
        }

        return constructeurs;
    }

    /**
     *
     * creer le constructeur
     *
     * @param c  classe qui contient le constructeur
     * @param co constructeur récupéré
     * @return le Constructeur correspondant, avec ses paramètres
     */
    private Constructeur creerConstructeur(Class<?> c, Constructor<?> co) {
        Constructeur constructeur = new Constructeur(
                c.getSimpleName(),
                convertirVisibilite(co.getModifiers()));

        for (Parameter p : co.getParameters()) {
            constructeur.addParametre(new Parametre(p.getName(), p.getType().getSimpleName()));
        }

        return constructeur;
    }

    /**
     * cree les objets Attribut correspondant aux attributs déclarés dans la classe
     *
     * @param c classe à analyser
     * @return liste des Attribut créés
     */
    public List<Attribut> recupererAttributsDeclares(Class<?> c) {
        List<Attribut> attributs = new ArrayList<>();

        for (Field f : c.getDeclaredFields()) {
                attributs.add(creerAttribut(f));
        }

        return attributs;
    }

    /**
     * creer les attributs récuperer depuis la classe importé
     *
     * @param f attribut récupéré
     * @return l'Attribut correspondant
     */
    private Attribut creerAttribut(Field f) {
        return new Attribut(
                f.getName(),
                convertirVisibilite(f.getModifiers()),
                Modifier.isStatic(f.getModifiers()),
                f.getType().getName());
    }

    /**
     * convertit les modificateurs Java
     *
     * @param modificateurs modificateurs renvoyés
     * @return la visibilité correspondante
     */
    private Visibilite convertirVisibilite(int modificateurs) {
        if (Modifier.isPublic(modificateurs)) {
            return Visibilite.PUBLIC;
        }
        if (Modifier.isProtected(modificateurs)) {
            return Visibilite.PROTECTED;
        }
        return Visibilite.PRIVATE;
    }

    /**
     * cree une liste de méthode pour ajouter dans la boite
     *
     * @param c classe pour récupérer les méthodes
     * @return liste des Methode créées (avec leurs paramètres)
     */
    public List<Methode> recupererMethodesDeclarees(Class<?> c) {
        List<Methode> methodes = new ArrayList<>();

        for (Method m : c.getDeclaredMethods()) {
                methodes.add(creerMethode(m));
        }

        return methodes;
    }

    /**
     * creer une méthode
     *
     * @param m méthode récupérée par réflexion
     * @return la Methode correspondante, avec ses paramètres
     */
    private Methode creerMethode(Method m) {
        Methode methode = new Methode(
                m.getName(),
                convertirVisibilite(m.getModifiers()),
                Modifier.isStatic(m.getModifiers()),
                m.getReturnType().getSimpleName(),
                Modifier.isAbstract(m.getModifiers()));

        for (Parameter p : m.getParameters()) {
            methode.addParametre(new Parametre(p.getName(), p.getType().getSimpleName()));
        }

        return methode;
    }

    /**
     * cree une Boite pour le diagramme
     *
     * @param c classe à analyser
     * @return la Boite correspondant à la classe
     */
    public Boite creerBoite(Class<?> c) {
        Boite boite = new Boite(c.getName(), determinerTypeBoite(c),Modifier.isAbstract(c.getModifiers()) && !c.isInterface());

        for (Attribut a : recupererAttributsDeclares(c)) {
            boite.addAttributs(a);
        }
        for(Constructeur co : recupererConstructeurs(c)){
            boite.addMethodes(co);
        }
        for (Methode m : recupererMethodesDeclarees(c)) {
            boite.addMethodes(m);
        }

        return boite;
    }
    /**
     * determine le type de boite (classe, interface...) d'une classe.
     *
     * @param c classe à analyser
     * @return le TypeBoite correspondant
     */
    private TypeBoite determinerTypeBoite(Class<?> c) {
        if (c.isInterface()) {
            return TypeBoite.INTERFACE;
        }
        if (c.isEnum()) {
            return TypeBoite.ENUM;
        }
        return TypeBoite.CLASS;
    }

    /**
     * trouve les relations entre les classes importées
     *
     * @param classes classes importées
     * @param boites  boites du diagramme
     * @return liste des Relation trouvées
     */
    public List<Relation> recupererRelations(List<Class<?>> classes, List<Boite> boites) {
        Map<String, Boite> boitesParNom = new HashMap<>();
        for (Boite b : boites) {
            boitesParNom.put(b.getNom(), b);
        }
        List<Relation> relations = new ArrayList<>();

        for (Class<?> c : classes) {
            Boite source = boitesParNom.get(c.getName());
            if (source == null) {
                continue;
            }

            // heritage : classe mère
            ajouterRelation(relations, source, c.getSuperclass(), TypeRelation.HERITAGE, boitesParNom);

            // interfaces : implémentation pour une classe, héritage pour une interface
            TypeRelation typeInterface;
            if (c.isInterface()) {
                typeInterface = TypeRelation.HERITAGE;
            } else {
                typeInterface = TypeRelation.IMPLEMENTATION;
            }
            for (Class<?> i : c.getInterfaces()) {
                ajouterRelation(relations, source, i, typeInterface, boitesParNom);
            }

            // association : types des attributs
            Set<Class<?>> associes = new LinkedHashSet<>();
            for (Field f : c.getDeclaredFields()) {
                ajouterTypes(f.getType(), associes);
            }
            for (Class<?> cible : associes) {
                ajouterRelation(relations, source, cible, TypeRelation.ASSOCIATION, boitesParNom);
            }

            // dependance : types des paramètres et des retours des méthodes (sauf ceux déjà associés)
            Set<Class<?>> utilises = new LinkedHashSet<>();
            for (Method m : c.getDeclaredMethods()) {
                ajouterTypes(m.getReturnType(), utilises);
                for (Type p : m.getParameterTypes()) {
                    ajouterTypes(p, utilises);
                }
            }
            utilises.removeAll(associes);
            utilises.remove(c);
            for (Class<?> cible : utilises) {
                ajouterRelation(relations, source, cible, TypeRelation.DEPENDANCE, boitesParNom);
            }
        }

        return relations;
    }

    /**
     * ajoute une relation si une boite existe pour la classe cible.
     *
     * @param relations    liste à compléter
     * @param source       boite d'origine de la relation
     * @param cible        classe visée
     * @param type         type de la relation
     * @param boitesParNom boites du diagramme trier par nom
     */
    private void ajouterRelation(List<Relation> relations, Boite source, Class<?> cible, TypeRelation type,
                                 Map<String, Boite> boitesParNom) {
        if (cible == null) {
            return;
        }

        Boite boiteCible = boitesParNom.get(cible.getName());
        if (boiteCible != null) {
            relations.add(creerRelation(source, boiteCible, type));
        }
    }

    /**
     * creer une relation.
     *
     * @param source boite d'origine
     * @param cible  boite visée
     * @param type   type de la relation
     * @return la Relation correspondante
     */
    private Relation creerRelation(Boite source, Boite cible, TypeRelation type) {
        return new Relation(source, cible, type);
    }

    /**
     * ajoute la classe d'un type, et celles de ses paramètres
     *
     * @param type     type à analyser
     * @param resultat ensemble à compléter
     */
    private void ajouterTypes(Type type, Set<Class<?>> resultat) {
        if (type instanceof Class) {
            Class<?> cl = (Class<?>) type;
            if (cl.isArray()) {
                resultat.add(cl.getComponentType());
            } else {
                resultat.add(cl);
            }
        } else if (type instanceof ParameterizedType) {
            ParameterizedType pt = (ParameterizedType) type;
            resultat.add((Class<?>) pt.getRawType());
            for (Type argument : pt.getActualTypeArguments()) {
                ajouterTypes(argument, resultat);
            }
        }
    }
}
