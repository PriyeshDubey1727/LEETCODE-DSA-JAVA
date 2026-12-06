class Solution {
    public String decryptMessage(String s) {
        String[] words = s.split(" ");
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            String token = words[i];
            int hashIndex = token.indexOf('#');
            String word = token.substring(0, hashIndex);
            String number = token.substring(hashIndex + 1);
            int num = Integer.parseInt(number);
            num = num % 26;
            for (int j = 0; j < word.length(); j++) {
                char ch = word.charAt(j);
                char decrypted = (char) (
                    (ch - 'a' - num + 26) % 26 + 'a'
                );
                result.append(decrypted);
            }
            if (i < words.length - 1) {
                result.append(" ");
            }
        }
        return result.toString();
    }
}