import java.util.Scanner;

public class Main {
   public Main() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      Library var2 = new Library(5);

      while(true) {
         System.out.println("\n--- Library Management System ---");
         System.out.println("1. Add Book");
         System.out.println("2. Display Books");
         System.out.println("3. Issue Book");
         System.out.println("4. Return Book");
         System.out.println("5. Exit");
         System.out.print("Enter your choice: ");

         int var3;

         try {
            var3 = var1.nextInt();
            var1.nextLine();
         } catch (Exception e) {
            System.out.println("Please enter a number only!");
            var1.nextLine();
            continue;
         }

         switch (var3) {
            case 1:
               System.out.print("Enter book name: ");
               String var4 = var1.nextLine();
               var2.addBook(var4);
               break;
            case 2:
               var2.displayBooks();
               break;
            case 3:
               System.out.print("Enter book name to issue: ");
               String var5 = var1.nextLine();
               var2.issueBook(var5);
               break;
            case 4:
               System.out.print("Enter book name to return: ");
               String var6 = var1.nextLine();
               var2.returnBook(var6);
               break;
            case 5:
               System.out.println("Thank you! Exiting...");
               var1.close();
               return;
            default:
               System.out.println("Invalid choice!");
         }
      }
   }
}
