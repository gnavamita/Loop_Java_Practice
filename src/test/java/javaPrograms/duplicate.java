package javaPrograms;

public class duplicate {
    public static void main(String[] args) {
        String str = "Navamita Ghosh n";
        char[] ch = str.toLowerCase().toCharArray();
        int count;

        for (int i=0; i<ch.length; i++){
            count =0;
            if (ch[i]=='0')
                continue;
            for (int j=i+1;j<ch.length;j++){
                if(ch[i] == ch[j] ){

                    ch[j]='0';
                    count++;
                }
            }
            if(count>0)
                System.out.println(ch[i]+" ");
        }
        System.out.println("Strinng1 : "+ str);
        System.out.println("Strinng2 : "+ String.valueOf(ch));
    }
}
