package practise03072025;

import java.util.HashSet;
import java.util.Set;

public class Duplicate_in_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	 //int names[]= {11,22,33,44,58,22,11};
		String str[]={"hello world","hello","hello","hello","hi"};
		int count=0;
		//char names[]=str.toCharArray();
		/*for(int i=0;i<names.length;i++) {
			for(int j=i+1;j<names.length;j++) {
				if(names[i]==(names[j])) {
					System.out.println("duplicate is:"+names[i]);
				}
				
			}
			
		}*/
		Set <String> store=new HashSet<String>();
		for(String name:str) {
			if(store.add(name)==false) {
				System.out.println("duplicate element:"+name);
			}
		}
		

	}

}
