package org.example;

import java.io.IOException;
import java.io.PrintStream;

/*

SSM8B is an abbreviation for the phrase " Seven-Segment LED display Mapper for eight-bits Binary numbers "
 This data structure represents the truth table for the circuit that takes 8-bit binary numbers and output
 three 7-bit configurations for the three 7-segment LED displays that display the binary number in 10-base
 decimal representation.
 */

public class SSM8B {

     int [][] values ;
     int [][][] LED_configurations;

     // CORRECT
     private int [] convert_to_8bitBinary(int x){

         int [] bin =  new int[]{0, 0, 0, 0, 0, 0, 0, 0,0};

         int i =8;
         while (x != 0){

             if (x%2 ==1){
                 bin[i] = 1;
             }
             x/=2;
             i--;


         }








         return bin;
     }
    private void fill_binary_values(){

         for (int i =0; i<=511 ; i++){

             values[i] = convert_to_8bitBinary(i);


         }


    }



    private void testing_configure_7LEDSegment_function(){

        for (int i =0 ; i<=9; i++){
            {
                int [] s = (configure_7LEDSegment(i));
                // prints one number 
                {
                    System.out.print(' ');

                    if (s[0] == 1) {
                        System.out.print('-');

                    } else {
                        System.out.print(' ');

                    }

                    System.out.print(' ');
                    System.out.print("\n");


                    if (s[5] == 1) {
                        System.out.print('|');

                    } else {
                        System.out.print(' ');

                    }

                    System.out.print(' ');


                    if (s[1] == 1) {
                        System.out.print('|');

                    } else {
                        System.out.print(' ');

                    }

                    System.out.print("\n");
                    System.out.print(' ');

                    if (s[6] == 1) {
                        System.out.print('_');

                    } else {
                        System.out.print(' ');

                    }


                    System.out.print(' ');

                    System.out.print("\n");


                    if (s[4] == 1) {
                        System.out.print('|');

                    } else {
                        System.out.print(' ');

                    }

                    System.out.print(' ');


                    if (s[2] == 1) {
                        System.out.print('|');

                    } else {
                        System.out.print(' ');

                    }

                    System.out.print("\n");

                    System.out.print(' ');


                    if (s[3] == 1) {
                        System.out.print('_');

                    } else {
                        System.out.print(' ');

                    }

                    System.out.print(' ');


                }

















                System.out.print('\n');
                System.out.print('\n');
                System.out.print('\n');



            }

        }
    }
    private int [] configure_7LEDSegment (int x) {

        int [ ] segment = new int[7];

        segment = switch (x) {
            case 0 -> new int[]{1, 1, 1, 1, 1, 1, 0};
            case 1 -> new int[]{0, 1, 1, 0, 0, 0, 0};
            case 2 -> new int[]{1, 1, 0, 1, 1, 0, 1};
            case 3 -> new int[]{1, 1, 1, 1, 0, 0, 1};
            case 4 -> new int[]{0, 1, 1, 0, 0, 1, 1};
            case 5 -> new int[]{1, 0, 1, 1, 0, 1, 1};
            case 6 -> new int[]{1, 0, 1, 1, 1, 1, 1};
            case 7 -> new int[]{1, 1, 1, 0, 0, 0, 1};
            case 8 -> new int[]{1, 1, 1, 1, 1, 1, 1};
            case 9 -> new int[]{1, 1, 1, 0, 0, 1, 1};
            default -> segment;
        };

        return  segment;
    }
    private void fill_LED_configurations(){



         for (int i = 0; i<=511 ; i++){

             int onesDigit = i%10 , tensDigit = (i/10) %10 , hundredsDigit = i/100;



             for (int j =0; j<3; j++){

                switch (j) {
                     case 0 :
                         LED_configurations[i][j] = configure_7LEDSegment(hundredsDigit);
                         break;

                    case 1 :
                        LED_configurations[i][j] = configure_7LEDSegment(tensDigit);
                        break;

                    case 2 :
                        LED_configurations[i][j] = configure_7LEDSegment(onesDigit);
                        break;
                }


             }
         }

    }

    public void printTable () throws IOException {


         PrintStream file = new PrintStream("outPut.txt");

         System.setOut(file);


         for (int i = 256 ; i>=1; i/=2){

             System.out.printf("%3s" , i );
             System.out.print(' ');

         }

         System.out.print('\n');

         // printing the header row
        {
            // 1. printing the X variables
            System.out.printf("%-4s" , " i");

            for (int i = 1; i <= 9; i++) {
                System.out.printf("X%d", i);
                System.out.print(' ');
            }

            // 2. printing the 3 LED segment variables
            for (int i = 0; i < 3; i++) {
                for (int j = 1; j <= 7; j++) {
                    switch (j) {
                        case 1:
                            System.out.printf("a%d ", i);
                            break;

                        case 2:
                            System.out.printf("b%d ", i);
                            break;

                        case 3:
                            System.out.printf("c%d ", i);
                            break;

                        case 4:
                            System.out.printf("d%d ", i);
                            break;

                        case 5:
                            System.out.printf("e%d ", i);
                            break;

                        case 6:
                            System.out.printf("f%d ", i);
                            break;

                        case 7:
                            System.out.printf("g%d ", i);
                            break;
                    }

                }
            }

            System.out.print('\n');
        }


        for (int i =0; i<=511 ; i++){
            System.out.printf("%3s " , i);

            for (int j =0; j<9; j++){
                System.out.printf("%2s " , values[i][j]);
            }

            for (int k = 0; k < 3; k++){
                for (int q = 0 ; q < 7 ; q++){
                    System.out.printf("%2s " , LED_configurations[i][k][q]);
                }
            }

            System.out.print('\n');
        }


    }


    
    private void print_number_of_7segment(int [] binaryString_of_7segment ){

         // prints one box of a number
        {

//            Screen [y][x] = ' ';
            System.out.print(' ');


            if (binaryString_of_7segment[0] == 1) {
//                Screen[y][++x] = '-';
                System.out.print('-');

            } else {
//                Screen[y][++x] = ' ';

                System.out.print(' ');

            }

//            Screen[y][++x] = ' ';

            System.out.print(' ');

//            y++;
//            x-=2;
            System.out.print("\n");


            if (binaryString_of_7segment[5] == 1) {
//                Screen[y][x] = '|';
                System.out.print('|');

            } else {
//                Screen[y][x] = ' ';

                System.out.print(' ');

            }

//            Screen[y][++x] = ' ';

            System.out.print(' ');


            if (binaryString_of_7segment[1] == 1) {
//                Screen[y][++x] = '|';

                System.out.print('|');

            } else {
//                Screen[y][++x] = ' ';

                System.out.print(' ');

            }


//            y++;
//            x-=2;

            System.out.print("\n");
//            Screen[y][x] = ' ';

            System.out.print(' ');

            if (binaryString_of_7segment[6] == 1) {
//                Screen[y][++x] = '_';

                System.out.print('_');

            } else {
//                Screen[y][++x] = ' ';

                System.out.print(' ');

            }

//            Screen[y][++x] = ' ';


            System.out.print(' ');

//            y++;

            System.out.print("\n");

//            x-=2;

            if (binaryString_of_7segment[4] == 1) {
//                Screen[y][x] = '|';

                System.out.print('|');

            } else {
//                Screen[y][x] = ' ';

                System.out.print(' ');

            }

//            Screen[y][++x] = ' ';


            System.out.print(' ');



            if (binaryString_of_7segment[2] == 1) {
//                Screen[y][++x] = '|';

                System.out.print('|');

            } else {
//                Screen[y][++x] = ' ';

                System.out.print(' ');
//
            }


//            y++;
//            x-=2;
            System.out.print("\n");

//            Screen[y][x] = ' ';

            System.out.print(' ');


            if (binaryString_of_7segment[3] == 1) {
//                Screen[y][++x] = '_';

                System.out.print('_');

            } else {
//                Screen[y][++x] = ' ';

                System.out.print(' ');

            }

//            Screen[y][++x] = ' ';

            System.out.print(' ');
            System.out.print('\n');


        }
         
         
    }
    public void print_Screen(){

         for (int  I =0 ; I <=511;  I++){

             //   this print the numbers upon each other and not horizontally in the screen !
             for (int  J =0;  J <3;  J++){
                 
                 print_number_of_7segment(LED_configurations[I][J] );


             }

             for (int i =0; i<2; i++){
                 System.out.print('\n');
             }


         }


    }


    
    public void convert_9bitBinary_into_decimal_andPrint(){

         for ( int [] bin : values){
             int sum = 0;
             for (int i =bin.length -1 , v=0; i >=0 && v<bin.length; i-- , v++){

                 if (bin[i] == 1){
                     sum += Math.powExact(2,v);
                 }


             }
             System.out.println(sum);
         }

         

    }

    SSM8B (){

        values = new int[512][8];

        LED_configurations = new int[512][3][7];



        fill_binary_values();

        fill_LED_configurations();










    }
}
