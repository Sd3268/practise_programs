package practise03072025;

public class Remove_junk_char {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     String str="!@#$^&* hello world *****";
     str=str.replaceAll("[^a-zA-Z0-9]", "");
     System.out.println(str);
     
	}

}
