package org.example;//package org.example;


/*
I am very very very sorry for the incredibly long and in-beneficial code , newbies always tend
to overcomplicate solutions !! But the nevertheless it was a joyful journey.
 */

/*
 The ides of the  solution :-

 We have three inputs , x for Yakko , y for Wakko and z for Dot.
 Within all the configurations of rolling three six faced dies there are cases in which
 Dot has the biggest value call it bigCases and cases where Dot equals any one of them call equalCases
  and cases in which Dot is lesser than any one of them call it lessCases. Dot wins in the
  bigCases and equalCases and loses in the lessCases.

  We first ask what is the probability
  of Dot winning or Dot losing ?
  Recall the that probability of an event from a sample space of
   equally likely occurring events is its amount in the sample space
   divided by the size of all the sample space. So we need to count how many
   equalCases_notLesser_thanOther (in which Dot is also not lesser than the other one),
  lessCases_notEqual_toOther (in which Dot is also not equal to the other one)
     and bigCases (when Dot is strictly bigger than both of them)
     are there in the sample space of all cases for rolling three six faces dies.
     The function verrifyCountingOfCases() in the code did that :-

   count(equalCases_notLesser_thanOther) = 36
   count(lessCases_notEqual_toOther) = 95
   count(bigCases) = 55
   count(shared cases between lessCases and equalCases) = 30

   count(allCases) = 6 * 6 * 6 = 216

    P(Dot winning) = ( 36 +  55 + 30   ) /216 = 121/216
    P(Dot losing ) = 95 / 216

But note that in the problem we are in a situation in which Dot did not roll her
dice yet and we all have the points of Wakko and Yakko and from it we want to infer the
probability of Dot winning.

Note that the higher the points of Wakko and Yakko, the lesser is the probability of
Dot winning, now how can we formalize this in a mathematical way before typing the code ?

When we are given x,y we need to count how many pairs that start with (x,y,...) are there
in our four groups of cases and then for each group divide its probability by that number and sum
the four resulting fractions and this is the answer.








 */
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;
import java.math.BigInteger;

public class firstProbabilityProblemCodeforces {

   static Scanner scanner ;
    public static  class Triple <A,B,C>{

        A first ;
        B second ;
        C third;

        Triple (){

        }

        Triple (A x , B y , C z){

            first = x ;
            second = y ;
            third = z;

        }




    }
    void verifyCountingOfCases(){

        ArrayList<Triple<Integer , Integer , Integer >> bigCase = new ArrayList<>();
        ArrayList<Triple<Integer , Integer , Integer >> onlyLesserCases = new ArrayList<>();

        // This will contain the cases in which Dot is equal to one of them but not lesser than the other
        ArrayList<Triple<Integer , Integer , Integer >> onlyEqualCases = new ArrayList<>();
        ArrayList<Triple<Integer , Integer , Integer >> allCases = new ArrayList<>();

        // This will contain the cases in which Dot is equal to one and lesser than the other
        ArrayList<Triple<Integer , Integer , Integer >> sharedCasesBetweenLessAndEqual = new ArrayList<>();









        for (int x=1 ; x<=6 ; x++){
            for (int y =1; y<=6 ; y++){
                for (int z =1; z<=6; z++){

                    if ((z > y) && (z > x) && ((!((bigCase.contains(new Triple<>(x,y,z)))   )))) {



                        bigCase.add(new Triple<>(x,y,z));

                    }
                    else if (((z < y) || (z < x)) && (!(((z == y) || (z == x))))    && (!((onlyLesserCases.contains(new Triple<>(x,y,z))  ) ))) {


                        onlyLesserCases.add(new Triple <>(x,y,z));



                    }
                    else if (((z == y) || (z == x)) && (!(((z < y) || (z < x))))   && (!( (onlyEqualCases.contains(new Triple<>(x,y,z))   )     ))) {


                        onlyEqualCases.add(new Triple<>(x,y,z));


                    }
                    else {
                        sharedCasesBetweenLessAndEqual.add(new Triple<>(x,y,z));
                    }


                    allCases.add(new Triple<>(x,y,z));



                }

            }
        }


        // testing

//        System.out.print("Those are the bigger cases : - \n");
//
//        for (Triple<Integer, Integer, Integer> t : bigCase){
//            System.out.printf("(%d , %d, %d) " , t.first , t.second , t.third);
//        }
//
//        System.out.print("\n");
//
//
//        System.out.print("Those are the lesser  cases : - \n");
//
//        for (Triple<Integer, Integer, Integer> t : lesserCases){
//            System.out.printf("(%d , %d, %d) " , t.first , t.second , t.third);
//        }
//        System.out.print("\n");
//
//
//
//        System.out.print("Those are the equal cases : - \n");
//
//        for (Triple<Integer, Integer, Integer> t : equalCases){
//            System.out.printf("(%d , %d, %d) " , t.first , t.second , t.third);
//        }
//        System.out.print("\n");
//
//
        ArrayList<Triple<Integer , Integer , Integer>  > errorCases = new ArrayList<>();

        for (Triple <Integer , Integer , Integer> t1 : onlyEqualCases){

            for (Triple <Integer , Integer , Integer> t2 : onlyLesserCases){


                if ( Objects.equals(t1,t2)  ){
                    errorCases.add(t1);
                }
            }


        }

        if (errorCases.isEmpty()){
            System.out.print("The construction of both bigCases and lesserCases is correct\n");
        }
        else {
            System.out.print("The construction is faulty and those are the corrupt triples :- ");
            for (Triple <Integer , Integer , Integer> t: errorCases){
                System.out.printf("(%d , %d, %d) " , t.first , t.second , t.third);
            }


        }

        System.out.printf("""

                         Number of lesser cases = %d\s
                         Number of bigger cases = %d\s
                         Number of equal cases = %d
                         Number of all cases = %d\s
                         Number of excluded cases = %d\s

                         """, onlyLesserCases.size() ,
                bigCase.size() , onlyEqualCases.size() , allCases.size() , sharedCasesBetweenLessAndEqual.size());

        for (Triple<Integer , Integer , Integer> t : sharedCasesBetweenLessAndEqual){
            System.out.printf("(%d, %d, %d) \n" , t.first , t.second , t.third);
        }





//



    }


    void solve (){
        {
//        int pEqualCase = 36;
//        int pBiggerCase = 55;
//        int pLesserCase = 95;
//        int pEqualAndLesser = 30 ;

            scanner = new Scanner(System.in);

            int x = scanner.nextInt() , y = scanner.nextInt();

            int countWinningCases =0;


//        for (int i =1 ; i<=6; i++) {
//            if ((i > y) && (i > x)) {
//
//
//                countWinningCases++;
//
//
//            }
//            else if (((i < y) || (i < x)) && (!(((i == y) || (i == x))))) {
//
//
//                // We do not need to count the losing cases
//                    countInLesserCases++;
//
//
//            }
//            else if (((i == y) || (i == x)) && (!(((i < y) || (i < x))))) {
//
//                countWinningCases++;
//
//            } else {
//
//
//                countWinningCases++;
//
//            }
//            }
//        }

            int ans =  6 - Math.max(x,y) +1;

//        if (x == y){
//            ans = (6 - x +1);
//        }
//        else {
//            ans = 6 - ( (Math.max(x,y) - Math.min(x,y) - 1)  + (  Math.min(x,y) -1    ) );
//        }

            int d = 6;
            BigInteger g = BigInteger.valueOf(ans).gcd(BigInteger.valueOf(d));
            int gcd = g.intValue();

            while (gcd != 1){
                ans /= gcd;
                d /= gcd;

                g = BigInteger.valueOf(ans).gcd(BigInteger.valueOf(d));
                gcd = g.intValue();


            }


            System.out.printf("%d/%d" , ans , d );




//
//         those are the nested loops that count
//        for (int x=1 ; x<=6 ; x++){
//              for (int y =1; y<=6 ; y++){
//                  for (int z =1; z<=6; z++){
//
//                      if ((z > y) && (z > x) ) {
//
//                          if ((X == x) && (Y == y)){
//                              countInBigCases++;
//                          }
//
//
//
//
//                      }
//                      else if (((z < y) || (z < x)) && (!(((z == y) || (z == x))))) {
//
//                          if ((X == x) && (Y == y)){
//                              countInLesserCases++;
//                          }
//
//
//
//
//
//                      }
//                      else if (((z == y) || (z == x)) && (!(((z < y) || (z < x)))) ) {
//
//
//                          if ((X == x) && (Y == y)){
//                              countInEqualCases++;
//                          }
//
//
//                      }
//                      else {
//
//                          if ((X == x) && (Y == y)){
//                              countInEqualAndLess++;
//                          }
//
//                      }
//
//
//
//
//
//                  }
//
//              }
//          }


//        BigInteger numAns = BigInteger.valueOf(countInBigCases + countInEqualAndLess + countInEqualCases);

//          int gcd = numAns.gcd( BigInteger.valueOf(c)   ).intValue();
//        while (gcd != 1){
//
//            c /= gcd;
//
//            n/= gcd;
//
//            gcd = numAns.gcd( BigInteger.valueOf(c)   ).intValue();
//
//
//        }





        }

    }



}

