public class Gato extends Animal implements Color{
    private String sonido;

    public Gato(String sonido) {
        this.sonido = sonido;
    }
    
    @Override
    public String hacerSonido(){
        return sonido;
    }

    @Override
    public String colorAnimal(){
        return colorAnimal();
    }
}
