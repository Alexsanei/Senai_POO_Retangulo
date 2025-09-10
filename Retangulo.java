public class Retangulo {

    double altura;
    double largura;

    
    public void calcularArea() {
        double area = largura * altura;
        System.out.println("Área: " + area);
    }

    public void calcularPerimetro() {
        double perimetro = 2 * (largura + altura);
        System.out.println("Perímetro: " + perimetro);
    }

    public void exibirArea() {
        calcularArea(); 
    }

    public void exibirPerimetro() {
        calcularPerimetro(); 
    }

    public void mostrarInfo() {
        System.out.println("Altura: " + altura);
        System.out.println("Largura: " + largura);
        exibirArea();
        exibirPerimetro();
    }
}