 productwisenohm · JAVA
Copy

import java.util.Scanner;
import java.io.File;
 
class productwisesumnohm{
 
    public static void main(String[] args) {
        
        File f1 = new File("c:\\temp\\SalesEVESession.txt");
        Scanner inp;
        
        String[] products = new String[100];
        double[] totals = new double[100];
        int productCount = 0;
        
        try
        {
            inp = new Scanner(f1);
            
            String dl = inp.nextLine();
            System.out.println(dl);
            
            while (inp.hasNextLine())
            {
                dl = inp.nextLine();
                
                if (dl.trim().isEmpty()) continue;
                
                String[] parts = dl.split("\t");
                
                String prodName = parts[1];
                double uPrice = Double.parseDouble(parts[2]);
                double qty = Double.parseDouble(parts[3]);
                double currentAmt = qty * uPrice;
                
                boolean found = false;
                
                for (int i = 0; i < productCount; i++)
                {
                    if (products[i].equals(prodName))
                    {
                        totals[i] = totals[i] + currentAmt;
                        found = true;
                        break;
                    }
                }
                
                if (found == false)
                {
                    products[productCount] = prodName;
                    totals[productCount] = currentAmt;
                    productCount = productCount + 1;
                }
            }
        }
        catch (Exception e)
        {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println("---------------");
        
        for (int i = 0; i < productCount; i++)
        {
            System.out.println(products[i] + " --- " + totals[i]);
        }
    }
}