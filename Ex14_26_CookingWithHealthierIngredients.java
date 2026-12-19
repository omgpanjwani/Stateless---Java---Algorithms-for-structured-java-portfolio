/*
Ex 14.26 - ( Cooking with healthier ingredients ) Obesity in america is increasing at an alarming rate.
Check the map from the Centers for Disease control and prevention CDC at www.cdc.gov//nccdphp/...
which shows obesity trends in the usa over the last 20 years.  As obesity increases, so do occurrences of related problems e.ga heart disease,
high blood pressure, high cholestrol and type 2 diabetes
Write a program that helps users choose healthier ingrediens when cooking and helps those allergic to certain foods eg. nuts, gluten
find substitutes The program should read a recipe from a JTextArea and suggest healthier replacements for some of the ingredients.
For simplicity, your program should assume the recipe has no abbreviations for measures such as teaspoons, cups and tablespoons, and uses
numerical digits for quantities e.g. 1 egg, 2 cups rather than spelling them out one egg, two cups.  some common substitutions are shown in fig 14.27
Your program should display a warning such as always consult your physician before making significant changes to your diet.
Your program should take into consideration that replacements are not always one for one for example if a cake recipe calls for three eggs it might
reasonably use six egg whites instead, conversion data for measurements and substitutes can be obtained at websites such as:
www.pioneerthinking.com/eggsub.html
www.gourmetsleuth.com/conversions.htm
Your program should consider the users health concerns, such as high cholestrol, high blood pressure, weight loss, gluten allergy, and so on
For high cholestrol the program should suggest substitutes for eggs and dairy products, if the user wishes to lose weight low calorie substitutes 
for ingredients such as sugar should be suggested

common food substitutions
ingredients												substitutions
1 cup sour cream										1 cup yogurt
1 cup milk												1/2cup evaporated milk and 1/2 cup water
1 teaspoon lemon juice									1/2 teaspoon vinegar
1 cup sugar 											1/2 cup honey, 1 cup molasses or 1/4 cup cup agave nectar
1 cup butter											1 cup margarine or yogurt
1 cup flour												1 cup rye or rice flour
1 cup mayonnaise										1 cup cottage cheese or 1/8 cup mayonnaise and 7/8 cup yogurt
1 egg													2 tablespoons cornstartch, arrowroot flour or potato starch or 2 egg whites or 1/2 of a large banana mashed
1 cup milk												1 cup soy milk
1/4 cup oil												1/4 cup applesauce
white bread												whole-grain bread

*/


import java.util.Scanner;
import java.security.SecureRandom;
import java.util.*;
import java.lang.*;
import java.io.FileNotFoundException;
import java.lang.SecurityException;
import java.util.Formatter;
import java.util.FormatterClosedException;
import java.util.NoSuchElementException;
import java.lang.IllegalStateException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.Arrays;



public class Ex14_26_CookingWithHealthierIngredients
{
	
	


    public int findParallelMatchIndex( String currentLineIn, String[] targetIngredientsKeyWordsIn, String[] medicalConditionsUsersHealthConcernsIn, boolean[] patientsMedicalConditionHealthFlagsIn )
    {
		
        String normalizedLineIn = currentLineIn.toLowerCase();
		
		for ( int i = 0; i < targetIngredientsKeyWordsIn.length; i++ )
		{

            if ( normalizedLineIn.contains( targetIngredientsKeyWordsIn[ i ] ) )
            {

                if ( ( medicalConditionsUsersHealthConcernsIn[ i ].equals( "CHOLESTEROL" ) && patientsMedicalConditionHealthFlagsIn[ 0 ] ) ||
				     ( medicalConditionsUsersHealthConcernsIn[ i ].equals( "DIABETES" )    && patientsMedicalConditionHealthFlagsIn[ 1 ] ) ||
					 ( medicalConditionsUsersHealthConcernsIn[ i ].equals( "CELIAC" )      && patientsMedicalConditionHealthFlagsIn[ 2 ] ) ||
					 ( medicalConditionsUsersHealthConcernsIn[ i ].equals( "LACTOSE" )     && patientsMedicalConditionHealthFlagsIn[ 3 ] ) ||
					 ( medicalConditionsUsersHealthConcernsIn[ i ].equals( "OBESITY" )     && patientsMedicalConditionHealthFlagsIn[ 4 ] ) ||
					 ( medicalConditionsUsersHealthConcernsIn[ i ].equals( "GENERAL" ) ) )
			    {
                    return i;
                }
            }
        }
		
		return -1;
		

	}
	
				

	public void actionCookingWithHealthierIngredients()
	{

        SecureRandom generateRandomNumber = new SecureRandom();




	    String recipeInput = "1 cup sour cream\n" +
		                     "1 cup milk\n" +
						     "1 teaspoon lemon juice\n" +
						     "1 cup sugar\n" +
						     "1 cup butter\n" +
						     "1 cup flour\n" +
							 "1 cup mayonnaise\n" +
						     "1 egg\n" +
							 "1/4 cup oil\n" +
		                     "white bread\n";

/*

	    String recipeInput = "1 cup sour cream\n" +
		                     "1 cup milk\n" +
						     "1 teaspoon lemon juice\n" +
						     "1 cup sugar\n" +
						     "1 cup butter\n" +
						     "1 cup flour\n" +
		                     "white bread\n";

*/


	    // Diagnostic filters manually set to test the clinical states
		// 0 = CHOLESTROL 1 = DIABETES 2 = CELIAC 3 = LACTOSE 4 = OBESITY
		boolean[] patientsMedicalConditionHealthFlags = { true, false , false, false, true };
		
		// array 1 the trigger keywords to look for in the recipe line
		String[] targetIngredientsKeyWords = { "sour cream", "milk", "lemon juice", "sugar", "butter", "flour", "mayonnaise", "egg", "oil", "white bread" };

        // array 2 medical conditions assigned to each specific ingredient row
		String[] medicalConditionsUsersHealthConcerns = { "OBESITY", "LACTOSE", "GENERAL", "DIABETES", "CHOLESTEROL", "CELIAC", "OBESITY", "CHOLESTEROL", "OBESITY", "CELIAC" };
		

		

        // the exact clinical alternatives text block parallel index
        String[] healthyOptionsSubstitutions = { "1 cup yogurt [ low Calorie ]",
                                                 "1/2 cup evaporated milk and 1/2 cup water or 1 cup soy milk",
                                                 "1/2 teaspoon vinegar [ sodium safe ]",
												 "1/2 cup honey, 1 cup molasses or 1/4 cup agave nectar",
												 "1 cup margarine or yogurt [ low saturated fat ]",
												 "1 cup rye or rice flour [ Gluten free alternative ]",
												 "1 cup cottage cheese or 1/8 cup mayonnaise and 7/8 cup yogurt[ low fat ]",
												 "2 tablespoons cornstarch, 2 egg whites or 1/2 mashed banana",
												 "1/4 cup applesauce [ fat reduction ]",
											     "whole-grain bread [ complex carbohydrate ]"
		                                         };												 
		





        // why this is beautiful if the recipe line contains "butter" your loop automatically knows it is at index 4
	    // and instantly pulls the text from the healthyOptionsSubstitutions array
						 
		String[] clinicalRationales = { "Cuts extra fat / calories",
                                        "Avoids dairy triggers",
                                        "Matching sour alternative",
                                        "Prevents blood sugar spikes",
                                        "Lowers bad cholesterol",
                                        "Gluton-free choice",
                                        "Lowers total lipid count",
                                        "Removes cholesterol yolk",
                                        "Replaces fat with moisture",
		                                "Uses high fibre grains" }; 										
										


        // String accumulator engine
        String masterReportTranscript = "=".repeat( 80 ) + "\n";
        masterReportTranscript += "! CLINICAL DIETARY WARNING NOTICE:\n";
      	masterReportTranscript += "  Always consult your physician before making significant changes to your diet.\n" + "=".repeat( 80 ) + "\n";
        masterReportTranscript += String.format( "[ PATIENT SCREENING FLAGS ]: CHOL=%s | DIABETES=%s | CELIAC=%s | LACTOSE=%s | OBESE=%s%n%n",
		    patientsMedicalConditionHealthFlags[ 0 ] ? "YES" : "NO",
			patientsMedicalConditionHealthFlags[ 1 ] ? "YES" : "NO",
			patientsMedicalConditionHealthFlags[ 2 ] ? "YES" : "NO",
			patientsMedicalConditionHealthFlags[ 3 ] ? "YES" : "NO",
			patientsMedicalConditionHealthFlags[ 4 ] ? "YES" : "NO" );
		masterReportTranscript += String.format( "%-20s---> %-25s | %s%n", "ORIGINAL COMPONENT", "HEALTHY SUBSTITUTION OPTIONS", "CLINICAL RATIONALE" ) + "=".repeat( 80 ) + "\n";
		
		String[] recipeLines = recipeInput.split( "\n" );

        for ( int row = 0; row < recipeLines.length; row++ )
		{
			int matchIndex = findParallelMatchIndex( recipeLines[ row ], targetIngredientsKeyWords, medicalConditionsUsersHealthConcerns, patientsMedicalConditionHealthFlags );
			
//			System.out.println( matchIndex );

            if ( matchIndex != - 1 )
			{
                masterReportTranscript += String.format( "%-20s --->  %-25s | %s%n",
			        recipeLines[ row ], healthyOptionsSubstitutions[ matchIndex ], clinicalRationales[ matchIndex ] );
			}
            else
            {
                masterReportTranscript += String.format( "%-20s --->  %-25s | Passed (No filter)\n", recipeLines[ row ], recipeLines[ row ] + " [unaltered]" );
				
            }
        }

        System.out.print( masterReportTranscript + "=".repeat( 80 ) + "\n" );

   		
			
	}
		


	public static void main( String[] args )
	{

		Ex14_26_CookingWithHealthierIngredients cookingRecipe = new Ex14_26_CookingWithHealthierIngredients();
		cookingRecipe.actionCookingWithHealthierIngredients();
		
		
		
		
		
	}



}    					// end class





