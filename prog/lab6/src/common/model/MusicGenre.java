package common.model;
public enum MusicGenre { RAP, JAZZ, POST_ROCK, PUNK_ROCK, POST_PUNK;

    public static String names() {
        StringBuilder sb = new StringBuilder();
        for (var g : values()) sb.append(g.name()).append(", ");
        return sb.substring(0, sb.length() - 2);
    }
}