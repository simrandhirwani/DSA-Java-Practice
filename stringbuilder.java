public class stringbuilder {
     //convert first letter of string to capital
    public static String ToUppercase(String str){
        StringBuilder sb = new StringBuilder("");

        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);

        for(int i = 1;i<=str.length()-1;i++){
            if(str.charAt(i)==' '&& i<=str.length()){
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            }
            else{
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }
    
    public static void main(String[] args) {
        // StringBuilder sb = new StringBuilder("");
        // for(char ch = 'a';ch<= 'z';ch++){
        //     sb.append(ch);
        // }
        // System.out.println(sb);

        String str = "hi i am simran";
        System.out.println(ToUppercase(str));
       
    }
}
