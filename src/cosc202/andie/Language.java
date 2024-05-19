package cosc202.andie;
import java.util.*;
import java.util.prefs.Preferences;


public class Language {

    private Preferences prefs;

    public ResourceBundle bundle;

    private Language language;

    /**
     * <p>
     * A new Language class will obtain the local language preferences set by the user in their last session, 
     * or the local default if no preference has been set. The constructor by default sets the preferred language
     * to English, country New Zealand.
     * </p>
     * 
     * @author Nkanyiso Owethu Ndlovu
     * @version 1.0
     */
    public Language(){
        prefs = Preferences.userNodeForPackage(Language.class);
        Locale.setDefault(new Locale(prefs.get("language", "en"), 
                prefs.get("country", "NZ")));
        bundle = ResourceBundle.getBundle("MessageBundle");
    }
    /*<p>
     * Sets the preferred language of the user.
     *<p>
     * 
     * Tries to set the language of the program to the one chosen by the
     * user in the language menu.
     * @param langauge The language the user wishes to set as their default.
     * @return true if the language was changed succesfully.
     */
    // Note the main issue is here? They may be an issue with the logic of my if statements.
    public Boolean setLanguage(String langauge){
        

        //Getting the current language preferences
        String curreLan = getCurrentLanguage();
        
        //If trying to change to a language which is already set, just make a pop-up panel for users and return false.
        if(curreLan.equalsIgnoreCase(langauge)){
            Andie.createPopupPanel(bundle.getString("alert") + "!", bundle.getString("setLanMessageErr") , "information");
            return false;
        }
        //If the image has been edited pop up an alert the user that their Edited image may be lost.
        if(Andie.imagePanel.image.hasChanged()){
            int n = Andie.createPopupPanel(bundle.getString("alert") + "!", bundle.getString("setLanMessageOptionDialog"), "option");
            if(n == 1 || n == -1) return false;
        }
        //Setting the language preferences based on String language
        
        try{
            if(langauge.equalsIgnoreCase("English")){
                prefs.put("language", "en");
                prefs.put("country", "NZ");
                
            }else if(langauge.equalsIgnoreCase("Māori")){
                prefs.put("language", "mi");
                prefs.put("country", "NZ");
            }
            Andie.createPopupPanel(bundle.getString("lanPopUp_title"), bundle.getString("lanPopUp_message"), "information");
        }catch(NoSuchElementException ea){
            System.out.println("Languages preferences couldn't be updated.\n" + ea.toString());
        }
        return true;
    }

    /**Method that returns the current language 
     * @return String representation of the current Language
    */
    public String getCurrentLanguage(){
        return bundle.getString("set_language");
    }

    /**The method returns the current Language resource bundle
     * @return ResourceBundle consisting of the language bundle;
     */
    public ResourceBundle getLanBundle(){
        return ResourceBundle.getBundle("MessageBundle");
    }
    /**
     * <p>
     * Acessor method for the Language language object
     * </p>
     * @return Language language object
     */
    public Language getLanguage(){
        return language;
    }
}
