package day20;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class HashMapDemo {

	public static void main(String[] args) {
		
		//Declaration
		
//		HashMap map = new HashMap();
//		Map mp = new HashMap();
		
		HashMap<Integer,String> mp = new HashMap<Integer,String>();
		
		//Adding elements
		
		mp.put(101, "Raghul");
		mp.put(102, "Mani");
		mp.put(103, "Jhon");
		mp.put(104, "Leena");
		mp.put(101, "Tom");
		
		//printing the hash map
		System.out.println(mp);//{101=Tom, 102=Mani, 103=Jhon, 104=Leena}
		
		//remove pair
		mp.remove(104);
		System.out.println("After Removing :"+mp); //{101=Tom, 102=Mani, 103=Jhon}

		//To Access values of the key
		System.out.println(mp.get(103)); //Jhon
		
		//To get the keys only
		System.out.println(mp.keySet()); //[101, 102, 103]
		
		//To get the values only
		System.out.println(mp.values()); //[Tom, Mani, Jhon]
		
		//To get as set
		System.out.println(mp.entrySet()); //[101=Tom, 102=Mani, 103=Jhon]
		
		//reading data from hashmap
		
		for(int k:mp.keySet()) {
			System.out.println(k+" "+mp.get(k));//101 Tom
												//102 Mani
												//103 Jhon
		}
		
		//Using Iterator
		
		Iterator<Entry<Integer,String>> it=mp.entrySet().iterator();
		
		while(it.hasNext()){
			Entry<Integer,String> kv =it.next();
			System.out.println(kv.getKey()+" "+kv.getValue());
		}
		
		
		
		

	}

}
