class Animal {
    public void Fazersom(){
        System.out.println("Fazendo som");
    }
}
class Cachorro extends Animal {
    @Override
    public void Fazersom(){
        System.out.println("Latindo");
    }
}
public class TesteSobrescrita{
    public static void main(String[] args) {
        Animal meuAnimal = new Animal();
        Animal meuCachorro = new Cachorro();

        //chamadas de metodos 
        meuAnimal.Fazersom();
        meuCachorro.Fazersom();
    }
}