package com.array;

import java.util.ArrayList;
import java.util.Objects;

public class FindDuplicate {

	public static void main(String[] args) {
		ArrayList<Integer> array=new ArrayList<>();
		array.add(1);
		array.add(3);
		array.add(3);
		for(int x:array)
			System.out.print(x+" ");
		System.out.println();
		System.out.println(findDuplicate(array));

	}

	private static int findDuplicate(ArrayList<Integer> array) {
		for(int i=0;i<array.size()-1;i++)
		{
			if(Objects.equals(array.get(i), array.get(i + 1)))
				return array.get(i);
		}
		return 0;
	}

}
