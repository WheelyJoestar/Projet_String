public class Main {
    public static void main(String[] args) {
        String texte = "mamamamamamalollmao";

        // codez ici question 1 ( caractère à l'indice 8 )
        System.out.println(texte.charAt(8));
        // codez ici question 2 ( indice du premier e )
        System.out.println(texte.indexOf("e"));
        // codez ici question 3 ( indice du dernier e )
        System.out.println(texte.lastIndexOf("e"));
        // codez ici question 4 ( nombre de caractères de la phrase )
        System.out.println(texte.length());
        // codez ici question 5 ( commence par une majuscule ) ( chercher dans classe Character )
        System.out.println(Character.isUpperCase(texte.charAt(0)));
        // codez ici question 6 ( nombre d'occurences d'un mot )
        String word = "mama";
        String texte2 = texte;
        int compteur = 0;
        while (!texte2.isEmpty()){
            if (texte2.contains(word)){
                compteur++;
            }
            else {
                break;
            }
            texte2 = texte2.substring(texte2.indexOf(word) + 1);
            System.out.println(texte2);
            }
        System.out.println(compteur);
        }
    }

