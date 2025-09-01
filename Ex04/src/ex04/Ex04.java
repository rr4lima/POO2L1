package ex04;

public class Ex04 {

    public static void main(String[] args) {
        Complexo retorno = new Complexo("Esta é uma frase de exemplo para exercício.");
        int numero = retorno.frase.length();
        System.out.println(numero);
        
        String letra2 = retorno.frase.toUpperCase();
        System.out.println(letra2);
        
        String letra = retorno.frase.toLowerCase();
        System.out.println(letra);
        
        String corte = retorno.frase.substring(7, 28);
        System.out.println(corte);
               
    }

}
