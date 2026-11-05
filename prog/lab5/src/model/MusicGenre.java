package model;

/**
 * enumeration with music genres
 */

public enum MusicGenre{
    RAP,
    JAZZ,
    POST_ROCK,
    PUNK_ROCK,
    POST_PUNK;

    /**
     * @return list with all suggested music genres separated by a comma
     */
    public static String names(){
        StringBuilder nameList = new StringBuilder();
        for (var genre : values()){
            nameList.append(genre.name()).append(", ");
        }
        return nameList.substring(0, nameList.length()-2);
    }
}