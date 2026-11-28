package org.example;

 /*

 The idea of the solution :-

        In the platform terminology, x means the g[][x] and y means the
        g[y][].

        They give us first y then x.

        For each diagonal cell in which x == y, it lies in the
        DL spiral if x is even and in the RU spiral if x is odd.

        For each cell in this grid, there are two corresponding
        diagonal cells, one in which we followed the RU or DL
        spiral of the cell we shall meet and the other not. for example 15 has 3 and 13
        as its corresponding parallel diagonal cells. 15 lies in the DL incrementing spiral
        and 13 lies with it in the same spiral but in the decrementing RU direction but 3 do not
        lie in the DL incrementing or RU decrementing spirals so 3 is the unrelated cell and
        13 is the related one.

        Our task now is to find the position of the related (x,y) diagonal cell for any given x , y of a cell and then
        using the equation

         if (x > y ) then the related diagonal cell is (x,x) and if (y> x ) then the related diagonal cell
         is (y,y).

     if (x >y) {

           related = (x,x)
           now we decide weather it lies in the RU or DL incrementing spirals
           if ( x even )
           {
           related lies in the DL spiral
           ans  = related - y
           }
           else if (x odd)
           {
           related lies in the RU

           ans = related + y
           }



     }
       else if (y>x){

           related = (y,y)
           now we decide weather it lies in the RU or DL incrementing spirals

           if ( y even )
           {
           related lies in the DL
           ans = related + (y-x)
           }
           else if (y odd)
           {
           related lies in the RU
           ans = related - (y-x)
           }

        }


         */

import java.util.Scanner;
public class creatingNumberSpiral {

    static void printWithDiagonalRed(long[][] G) {

        for (int i = 0; i < G.length; i++) {
            for (int j = 0; j < G[0].length; j++) {
                if (i == j) {
                    System.out.printf("\u001B[31m%3d\u001B[0m ", G[i][j]);
                } else {
                    System.out.printf("%3d ", G[i][j]);

                }

            }

            System.out.print("\n");
        }

    }

    static void normalPrinting(long[][] G) {

        for (long[] iArr : G) {
            for (long i : iArr) {
                System.out.printf("%3d ", i);
            }

            System.out.print("\n");
        }


    }


    static long[][] buildSpiral() {


        int r = scanner.nextInt();


        long[][] G = new long[r][r];

        // F is the filler value that fills cells of the grid
        int x = 0, y = 0, F = 1;


        for (long i = 1; i <= r - 1; i++) {

            if (i == 1) {
                G[x][y] = F;
            }


            // Down_Left loop ( call it DL)
            if ((i % 2) != 0) {

                // Transitioning from the RU loop to the DL loop

                {
                    y++;
                    G[x][y] = ++F;

                }

                //Downward movement
                for (long j = 0; j < i; j++) {
                    x++;
                    G[x][y] = ++F;

                }

                //Leftward movement
                for (long j = 0; j < i; j++) {
                    y--;
                    G[x][y] = ++F;
                }


                // Transitioning from the DL loop to the RU loop
                if (!((r % 2 == 0) && (i == r - 1))) {
                    x++;
                    G[x][y] = ++F;
                }


            } else
            // Right_Up loop (call it RU)
            {

                //Rightward movement
                for (long j = 0; j < i; j++) {
                    y++;
                    G[x][y] = ++F;
                }

                //Upward movement
                for (long j = 0; j < i; j++) {
                    x--;
                    G[x][y] = ++F;
                }


            }


        }

        return G;

    }

    static Scanner scanner = new Scanner(System.in);

    static long solve(long X, long Y) {


        long ans = 0;
        long r = 0;


        if (X > Y) {
            // the complexity explodes in this loop

//            for (long i =1; i<= X; i++ ){
//                r += ((2*i) -1);
//            }

            // O(1)

            r += ((X) * ((1) + ((2 * X) - 1))) / 2;


            if (X % 2 == 0) {


                // correct
                // O(1)
                ans = r - (X - 1) - (X - Y);

            } else {
                // correct
                // O(1)

                ans = r - Y + 1;
            }


        } else if (Y > X) {
            // the complexity explodes in this loop
//            for (long i =1; i<= Y; i++ ){
//                r += ((2*i) -1);
//            }

            // O(1)

            r += ((Y) * ((1) + ((2 * Y) - 1))) / 2;


            // O(1)

            r -= (Y - 1);


            if (Y % 2 == 0) {
                // correct
                // O(1)

                ans = r + (Y - X);
            } else {
                // correct
                // O(1)

                ans = r - (Y - X);

            }
        } else {

            // the complexity explodes in this loop

//            for (long i =1; i<= X; i++ ){
//                ans += ((2*i) -1);
//            }


            // O(1)

            ans += ((X) * ((1) + ((2 * X) - 1))) / 2;


            // O(1)

            ans -= (X - 1);


        }


        return ans;
    }


}






