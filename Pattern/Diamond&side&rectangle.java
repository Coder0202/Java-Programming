class Diamondsiderectangle  {
    public static void main(String[] args) {
        for (int i = 1; i < 9; i++) { 
            for (int j = 1; j <= 9; j++) {
            if(i==1||j==4+i||j==6-i||j==1||j==9) 
             {  System.out.print("*");
                    }else if(i==8||j==13-i||j==i-3){        
              System.out.print("*");
                }else{System.out.print(" ");}                  
      }
            System.out.println();
        }
    }
}
