package muistipeli;

/**
 * Yksi muistipelin kortti.
 *
 * <p>
 * Kortilla on merkki, esimerkiksi {@code "A"}, ja tieto siitä, onko kuvapuoli
 * ylöspäin. Kortti ei tunne lautaa eikä vuoroja. Säännöt ovat {@link Lauta}-luokassa.
 */
public class Kortti {

    private final String merkki;
    private boolean kuvaPuoliYlos;

    // TODO: Lisää kentät:
    // - private final String merkki: kortin näkyvä merkki, esimerkiksi "A".
    //   Asetetaan konstruktorissa, eikä se muutu sen jälkeen.
    // - private boolean kuvapuoliYlos: onko kuvapuoli ylöspäin.
    //   Uusi kortti on kiinni, joten alkuarvo on false. Ei ole final eikä static.

    /**
     * Luo kortin kuvapuoli alaspäin.
     *
     * @param merkki näkyvä merkki, kun kortti on kuvapuoli ylöspäin
     * @throws IllegalArgumentException jos {@code merkki} on {@code null} tai tyhjä
     */
    //KONSTRUKTORI KORTIN LUONTIIN

    public Kortti(String merkki) {
        // TODO: Jos merkki on null, "" tai pelkkiä välilyöntejä (isBlank()),
        // heitä IllegalArgumentException. Muuten tallenna merkki kenttään.
        // Uusi kortti on kiinni: kuvapuoliYlos jää false.

        if(merkki == null || merkki.isBlank()){
            throw new IllegalArgumentException("Symboli puuttuu");
        }
        this.merkki = merkki;
        
    }

    /**
     * Palauttaa kortin merkin.
     *
     * @return konstruktorissa annettu merkki
     */
    public String haeMerkki() {
        return merkki;
    }

    /**
     * Kertoo, onko kuvapuoli ylöspäin.
     *
     * @return {@code true} jos kuvapuoli on ylöspäin
     */
    public boolean onkoKuvapuoliYlos() {
        return kuvaPuoliYlos;
    }

    /**
     * Kääntää kortin kuvapuoli ylöspäin. Toinen kutsu ei muuta korttia.
     */
    public void kaannaYlos() {
        kuvaPuoliYlos = true;
    }

    /**
     * Kääntää kortin kuvapuoli alaspäin. Toinen kutsu ei muuta korttia.
     */
    public void kaannaAlas() {
        kuvaPuoliYlos = false;
    }
}
