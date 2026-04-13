
public class Main{
    public static void main(String[] args) {
        Aparelho legPress = new Aparelho("legPress","inferiores",300);
        System.out.println(legPress.getNome());
        legPress.setNome("leg 45");
        System.out.println(legPress.getNome());


        Aparelho extensora = new Aparelho("extensora","inferiores",300);
        System.out.println(extensora.toString());

    }

}