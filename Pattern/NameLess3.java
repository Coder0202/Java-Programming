class demo  {
    public static void main(String[] args) {
        for (int i = 0; i < 7; i++) { 
            for (int j = 0; j <= i; j++) {
            if(j>=6-i||j<=4+i) 
             {  System.out.println("*");
                    }else{        
              System.out.println(" ");
                }                  
      }
            System.out.println();
        }
    }
}
