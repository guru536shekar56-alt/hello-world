package com.basics;

public class movies {

	static String industry;
	static {
		industry = "tollywood";
	}
	int movieId;
	String movie_Name;
	
	public static void main(String[] args) {

		movies mov = new movies();
		System.out.println("the details of movies");
		mov.movieId = 101;
		mov.movie_Name ="pushpa";
		System.out.println(mov.movieId);
		System.out.println(mov.movie_Name);
		
		System.out.println(mov.movieId);
		System.out.println(mov.movie_Name);
		mov.movieId = 102;
		mov.movie_Name = "RRR";
		System.out. println(mov.movieId);
		System.out.println(mov.movie_Name);
		
		System.out.println(industry);
		
	}
}
