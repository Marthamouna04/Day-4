public class PowerOfNumber{
    public int getPowerOfNumber(int base,int exp){
        int result = 1;
        for(int i = 1; i <= exp; i++){
            result = result*base;
        }
            return result;
    }
    public static void main(String[] args){
        PowerOfNumber obj = new PowerOfNumber();
        System.out.println("power of 2^5 : "+ obj.getPowerOfNumber(2,5));
    }
}
