 
 // Hélio Cassimiro de Souza Neto
 // Matrícula: 1261940735 
 
 public class App {
     public static void main(String[] args) throws Exception {
        
     Pet pet1 = new Pet();
     Pet pet2 = new Pet();

      pet1.nome = "Margarida";
      pet1.raca = "Labrador";
      pet1.idade = 4;
      pet1.peso = 35;

      pet2.nome = "Olívia";
      pet2.raca = "Caramelo";
      pet2.idade = 3;
      pet2.peso = 24.6;
    
         pet1.apresentar();
         pet1.avaliarPeso(30);

         pet2.apresentar();
         pet2.aniversario();
         pet2.avaliarPeso(28);

    

     }
 }
