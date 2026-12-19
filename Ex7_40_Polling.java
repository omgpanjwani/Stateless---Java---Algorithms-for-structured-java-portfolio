/*
Polling - The internet and the web are enabling more people to network, join a cause, voice opinions, and so on.  Recent presidential candidates have used the 
internet intensively to get out their messages and raise money for their campaigns.  In this exercise, you will write a simple polling program that allows
users to rate five social consciousness issues from 1 least important to 10 most important.  Pick five causes that are important to you e.g. political issues,
global environmental issues.  Use a one dimensional array topics of type String to store the five causes.  To summarize the survey responses us a 5 row 10 column
two dimensional array responses of type int each row corresponding to an element in the topics array.  when the program runs it should ask the user to rate each 
issue.  Have your friends and family respond to the survey.  Then have the program display a summary of the results including
a A tabular report with the five topics down the left side and the 10 ratings across the top, listing in each column the number of ratings received for each topics
b To the right of each row show the average of the ratings for that issue
c which issue received the highest point total display both the issue and the point total
d which issue received the lowest point total display both the issue and the point total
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



public class Ex7_40_Polling
{
	
	

    public void zeroOutTwoDResponsesArray( int[][] responsesArrayToSummarizeTheSurveyResponsesIn )
    {

        for ( int row = 0; row < responsesArrayToSummarizeTheSurveyResponsesIn.length; row++ )
        {

			
            for ( int column = 0; column < responsesArrayToSummarizeTheSurveyResponsesIn[ row ].length; column++ )
            {
                responsesArrayToSummarizeTheSurveyResponsesIn[ row ] [ column ] = 0;
			}
          
            System.out.println();
        }
    }
	
	public void printOutTwoDResponsesArrayWithTopics( String[] topicsToStoreFiveCausesIn, int[][] responsesArrayToSummarizeTheSurveyResponsesIn )
	{
	
	    // Print the table header for alignment
		System.out.println( "Political Survey" );
		
        System.out.printf( "%-28s |", "Topic / Cause" );
		for ( int ratings = 1; ratings <= 10; ratings++ )
		{
            System.out.printf( "%4d", ratings );
        }
        
        System.out.println( " | Weighted Average" );
        System.out.println( "-".repeat( 90 ) );
		
		double highestPoints = -1.0;
		double lowestPoints = Double.MAX_VALUE;
		String highestTopic = "";
		String lowestTopic = "";
		
		
		
		for ( int row = 0; row < responsesArrayToSummarizeTheSurveyResponsesIn.length; row++ )
        {

            System.out.printf( "%-30s", topicsToStoreFiveCausesIn[ row ] );
			
			double totalPoints = 0.0;
			int totalVoters = 0;
			
			
            for ( int column = 0; column < responsesArrayToSummarizeTheSurveyResponsesIn[ row ].length; column++ )
            {
                System.out.printf( "%4d", responsesArrayToSummarizeTheSurveyResponsesIn[ row ] [ column ] );
				
				totalPoints = totalPoints + ( responsesArrayToSummarizeTheSurveyResponsesIn[ row ] [ column ] * ( column + 1 ) );
				
				totalVoters = totalVoters + responsesArrayToSummarizeTheSurveyResponsesIn[ row ] [ column ];
				
				
				
			}
			
			double weightedAverage = totalPoints / totalVoters;
			System.out.printf( "%16.2f", weightedAverage );
			
          
            System.out.println();
			
			if ( totalPoints > highestPoints )
			{
				highestPoints = totalPoints;
				highestTopic = topicsToStoreFiveCausesIn[ row ];
			}

            if ( totalPoints < lowestPoints )
            {
                lowestPoints = totalPoints;
                lowestTopic = topicsToStoreFiveCausesIn[ row ];
            }

			
				
        }
		
		System.out.println(); 
        System.out.println( "-".repeat( 90 ) );
        System.out.printf( "Highest point total is:%s ( %.0f points )%n", highestTopic, highestPoints );
        System.out.printf( "Lowest point total is:%s ( %.0f points )%n", lowestTopic, lowestPoints );
		

	}
	
	public void fillOutRandomGeneratedRatings( int[][] responsesArrayToSummarizeTheSurveyResponsesIn, SecureRandom randomNumber )
	{

        for ( int voter = 1; voter <= 50; voter++ )
		{	
		
            for ( int topics = 0; topics < 5; topics++ )
            {

                int simulateRatings = randomNumber.nextInt( 10 ) + 1;
               
                responsesArrayToSummarizeTheSurveyResponsesIn[ topics ] [ simulateRatings - 1 ]++;
            }
        }
		

    }
	

	



	public void actionPollingOfFiveCauses()
	{

        SecureRandom generateRandomNumber = new SecureRandom();

		String[] topicsToStoreFiveCauses = { "Caste Dynamics", "Religious Polarization", "Economic Welfare", "Regionalism", "Dynastics Politics" };
		int[][] responsesArrayToSummarizeTheSurveyResponses = new int[ 5 ][ 10 ];
		
        zeroOutTwoDResponsesArray( responsesArrayToSummarizeTheSurveyResponses );
//        printOutTwoDResponsesArrayWithTopics( topicsToStoreFiveCauses, responsesArrayToSummarizeTheSurveyResponses );
		fillOutRandomGeneratedRatings( responsesArrayToSummarizeTheSurveyResponses, generateRandomNumber );
		printOutTwoDResponsesArrayWithTopics( topicsToStoreFiveCauses, responsesArrayToSummarizeTheSurveyResponses );
		
		
				
		
    }
	
	
	

	

	public static void main( String[] args )
	{

		Ex7_40_Polling polling = new Ex7_40_Polling();
		polling.actionPollingOfFiveCauses();
		
		
		
	}



}    					// end class





