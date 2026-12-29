class Solution {
   /*public boolean isValid(String s) {
    
        Stack<Character> ans=new Stack<>(); 
        
        char check;

        for (char c:s.toCharArray()) {
            
            if(c=='(' || c=='{' || c=='[')
                ans.add(c);
            else
            {

                if(c == ']' || c=='}' || c==')')
                {


                    if(ans.isEmpty())
                        return false;;

                    check=ans.peek();

                    if(c == ']' && check == '[')
                        ans.pop();
                    else if(c == ')' && check == '(')
                        ans.pop();
                    else if(c == '}' && check == '{')
                        ans.pop();
                    else
                        return false;




                }


            }


        }

        if(ans.isEmpty())
            return true;
        else
            return false;
        
    }*/

    //att2

    public boolean isValid(String s) {

        

        char[] arr=s.toCharArray();

        Stack<Character> st=new Stack<>();


        int i=0;

        while (i<arr.length) {
            

           

            if(arr[i]=='(' || arr[i]=='[' || arr[i]=='{')
                st.push(arr[i]);
            else
            {

                if(st.isEmpty()==true && (arr[i]==')' || arr[i]==']' || arr[i]=='}'))
                    return false;

                if(arr[i]==')' && st.peek()=='(')
                    st.pop();
                else if(arr[i]==']' && st.peek()=='[')
                    st.pop();
                else if(arr[i]=='}' && st.peek()=='{')
                    st.pop();
                else
                    return false;


            }

            i++;


        }

        if(st.isEmpty())
            return true;
        else
            return false;

        




    }


}