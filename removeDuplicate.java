public class removeDuplicate {
    public static void RemoveDupli(String str,int index,StringBuilder newstr ,boolean map[]){
        //base case
        if(index == str.length())
            {
                System.out.println(newstr);
                return;

        }
        //kaam
        char currCharecter = str.charAt(index);
        if(map[currCharecter - 'a'] == true){
            RemoveDupli(str, index+1, newstr, map);
        }
        else{
            map[currCharecter - 'a']=true;
            RemoveDupli(str, index +1, newstr.append(currCharecter), map);
        } 

    }
    public static void main(String[] args) {
        String str = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaammmmmmmmmmmmmmmaaaaaaaaaaaaaaaaannnnnnnnnnnnn";
        RemoveDupli(str, 0, new StringBuilder(""), new boolean[26]);
    }
}
