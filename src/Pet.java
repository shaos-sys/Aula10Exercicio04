 public class Pet {

 public String nome;
 public String raca;
 public int idade;
 public double peso;

     public void aniversario(){
     idade++;   
     System.out.println("Meu aniversário! Estou com " + this.idade + " anos!");         
     }
    
     public void avaliarPeso(double pesoIdeal){ 
       if (this.peso < 30) {
        System.out.println(this.nome + " está abaixo do peso ideal! " + " Peso ideal: " + pesoIdeal);        
     } else if (this.peso > 30) {
        System.out.println(this.nome + " está acima do peso ideal! " + " Peso ideal: " + pesoIdeal);      
      } else {
        System.out.println(this.nome + " está no peso ideal!");
      }
     }

        public void apresentar(){
        System.out.println("Olá! Meu nome é " + this.nome + " sou um cachorro da raça " + this.raca + ".");
        System.out.println("Tenho " + this.idade + " anos e peso " + this.peso + " kg.");
        }
    
 }
