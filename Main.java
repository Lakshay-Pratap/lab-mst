import java.util.*;
public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        sc.close();
         
        int vw=0,cns=0,dg=0,spc=0;

        for(int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);

            if((c >= 'a' && c <= 'z') ||  (c>= 'A' && c<='Z'))
            {
                if(c=='a' || c == 'A' || c=='e'||c=='E'||c=='I'||c=='i'
                ||c=='O'||c=='o'||c=='U'||c=='u')
                {
                    vw++;
                }
                else{
                    
                    if(cns<3)
                    {
                        cns++;
                    }
                    // else{
                    //     continue;
                    // }
               }
            }
            else if(c >= '0' && c <= '9') 
            {
                dg++;
            }
            else{
                spc++;
            }
        }
        System.out.println("Vowels: "+vw);
        System.out.println("Consonants: "+cns);
        System.out.println("Digits: "+dg);
        System.out.println("special Characters: "+spc);
    }
}
