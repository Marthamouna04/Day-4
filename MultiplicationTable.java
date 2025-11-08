public class MultiplicationTable{
    public void printMultiplicationOfTable(int num){
      
        for(int i = 1;i <= 10;i++){
            System.out.println(num+"X"+i+"="+(num *i));
        }
    }
    public static void main(String[] args){
           
        MultiplicationTable obj = new MultiplicationTable();
        obj.printMultiplicationOfTable(3);
    }
}