
// classe atratta principale dalla quale poi creo e faccio ereditare gli attributi ed i metodi atratti (cioè senza corpo [in modo da poterlo personalizzare con @override]) alle classi figlie 
public abstract class DipendenteOspedale {
    protected String name;
    protected String surname;

    public DipendenteOspedale(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    public abstract void lavora();
}
