import java.util.*;

public class LocalDemo {
    public static void main(String[] args) {
        Locale l = new Locale.Builder().setLanguage("pa").setRegion("IN").build(); // Punjabi language, India region
        Locale.setDefault(l);
        System.out.println("Default Locale Language: " + Locale.getDefault().getDisplayLanguage());
        System.out.println("Default Locale Country: " + Locale.getDefault().getDisplayCountry());
    }
}
