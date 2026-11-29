public class Log {
    String contentName;
    int charactersRead;

    public Log(String contentName, int charactersRead){
        this.contentName = contentName;
        this.charactersRead = charactersRead;
    }

    public static int getCharactersRead(int charactersRead){
        return charactersRead;
    }

    public static String getContentName(String contentName){
        return contentName;
    }

    @Override 
    public String toString(){
        return  contentName + " logged for " + charactersRead;
    }
}
