class Solution {
    public String toGoatLatin(String sentence) {
        StringBuilder ans = new StringBuilder();

        String [] words = sentence.split(" ");
        String a = "a";

        for(String word : words){
            String newWord = "";
            char start = word.charAt(0);

            if(isVowel(Character.toLowerCase(start))){
                newWord = word + "ma" + a;
            }
            else{
                newWord = word.substring(1) + start + "ma" + a;
            }
            ans.append(" " + newWord);

            a = a + "a";
        }

        return ans.toString().substring(1);
    }

    public boolean isVowel(char ch){
        if(ch == 'a' || ch == 'i' || ch == 'o' || ch == 'e' || ch == 'u'){
            return true;
        }

        return false;
    }
}