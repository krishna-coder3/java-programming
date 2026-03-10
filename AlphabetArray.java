public class AlphabetArray
{
    public static void main(String[] args)
    {
        char[] alphabets = new char[26];

        // array me a se z store karna
        for(int i = 0; i < 26; i++)
        {
            alphabets[i] = (char)('a' + i);
        }

        // print karna
        for(int i = 0; i < 26; i++)
        {
            System.out.println(alphabets[i] + " ");
        }
    }
}