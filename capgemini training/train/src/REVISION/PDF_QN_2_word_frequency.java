package REVISION;
import java.util.*;

public class PDF_QN_2_word_frequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new 	Scanner(System.in);
		System.out.println("enter a sentence........");
		String sentence=sc.nextLine();
		
		String[] words=sentence.toLowerCase().split(" ");
		
		HashMap<String,Integer> wordcontains=new HashMap<>();
		for(String word:words) {
			if(wordcontains.containsKey(word)) {
				wordcontains.put(word,wordcontains.get(word)+1);
			}else {
				wordcontains.put(word,1);
			}
		}
		
		System.out.println("word frequencies are........");
		for(String key:wordcontains.keySet()) {
			System.out.println(key+" = "+wordcontains.get(key));
		}
	}

}
