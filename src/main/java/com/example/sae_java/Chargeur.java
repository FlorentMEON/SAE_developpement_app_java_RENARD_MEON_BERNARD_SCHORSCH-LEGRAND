package com.example.sae_java;

public class Chargeur extends ClassLoader {

    Chargeur() {
        super(Importateur.class.getClassLoader());
    }

    /**
     * definit une classe à partir du contenu d'un fichier .class.
     *
     * @param octets contenu du fichier .class
     * @return la classe définie
     */
    public Class<?> definir(byte[] octets) {
        return defineClass(null, octets, 0, octets.length);
    }
}
