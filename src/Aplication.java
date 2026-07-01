
public class Aplication {

    public int Convert(String user) {
        int ResultTotal = 0;
        double base = 2;

        if (user.length() <= 8) {
            for (int i = 0; i < user.length(); i++) {
                char letter = user.charAt(i);
                int number = Character.getNumericValue(letter);
                if (number == 0 || number == 1){
                    int expoente = user.length() - 1 - i;
                    double result = Math.pow(base, expoente);
                    int mult = (int) (result * number);
                    ResultTotal += mult;

                } else {
                    System.out.println("Um número diferente foi inserido.");
                }
            }
        }

        System.out.println("Resultado da conversão: ");
        return ResultTotal;
    }
}
