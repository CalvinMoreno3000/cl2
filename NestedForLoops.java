public class NestedForLoops {
	public static void main(String[] args){

		for(int i = 0; i < 5; i++){
			System.out.println("its so freaking cold outside");
		}

		String[] colors = {"red", "blue", "green"};
		for(int i = 0; i < 3; i++){
			System.out.println(colors[i]);
		}

		System.out.println("----------------");

		String[][] fancyColors = {{"red", "blue", "Green"}, {"Cyan", "magenta", "Turqiouse"}};

		for(int row = 0; row < 2; row++){
			for(int column = 0; column < 3; column++){
				System.out.println(fancyColors[row][column]);
			}
		};

		System.out.println("----------------");

		for(int i = 0; i < 4; i++){
			for(int j = 0; j < 4; j++){
				System.out.println("i: " + i + ", j: " + j);
			}
		}
							/*
					i = rows
					j = columns

					Grid visualization:

					(0,0) (0,1) (0,2) (0,3)
					(1,0) (1,1) (1,2) (1,3)
					(2,0) (2,1) (2,2) (2,3)
					(3,0) (3,1) (3,2) (3,3)
					(4,0) (4,1) (4,2) (4,3)

					Outer loop (i) = rows
					Inner loop (j) = columns

					For each i (row), j runs from 0 to 3 before i moves on.
					*/



	}
}