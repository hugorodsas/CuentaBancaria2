public class MainBanco {
    public static void main(String[] args) {
        CuentaBancaria cuenta =new CuentaBancaria(100);

        try{
            cuenta.retirar(50);
        }catch(SaldoInsuficienteException e){
            System.out.println("Error: "+e.getMessage());
        }
        System.out.println("Saldo atual: "+cuenta.getSaldo());
    }
}
