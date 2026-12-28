import java.util.Scanner;
import java.security.SecureRandom;
import java.util.*;
import java.lang.*;

public class Ex14_24_SpellingCheckerUtility
{
	

	public void actionStartSpellingCheckerUtility( String wordTypedByTheUser )
	{

		Scanner input = new Scanner( System.in );
        SecureRandom generateRandomNumber = new SecureRandom();

        String[] dictionaryWordList = { "serene", "vivid", "quaint", "pristine", "gleeful", "handy",
                                        "tangible", "eloquent", "fervent", "cryptic", "luminous",
                                        "ephemeral", "tenacious", "whimsical", "pensive", "robust",
		                                "sublime", "candid", "zestful", "mundane", "radiant", "default", "birthday" };
										

       String wordEnteredByTheUser = wordTypedByTheUser;
	   
	   String makeAWordEnteredByTheUserInLowerCase = wordEnteredByTheUser.trim().toLowerCase();
	   
	   System.out.println( makeAWordEnteredByTheUserInLowerCase );
	   
	   boolean theWordIsCorrect = scanTheDictionaryLinearlyAndMatchTheWordSpelling( makeAWordEnteredByTheUserInLowerCase, dictionaryWordList );
	   
	   int[] correctedWordIndex = new int[ 1 ];
	   
	   
	   System.out.println();
	   
	   
	   if ( theWordIsCorrect )
		   System.out.printf( "The word %s is correctly spelled\n", makeAWordEnteredByTheUserInLowerCase );
	   else
	   {	   
		   System.out.printf( "The word %s is not correctly spelled\n", makeAWordEnteredByTheUserInLowerCase );
		   
		   if ( checkIfThereIsATranspositionError( makeAWordEnteredByTheUserInLowerCase, dictionaryWordList, correctedWordIndex ) )
		   {
               System.out.println( "Result: Transposition error verified." );
			   System.out.println( "Suggested Correction: " + dictionaryWordList[ correctedWordIndex[ 0 ] ] );
			   
           }
           else if ( checkIfThereIsADoubleLetterReplaceWithSingleLetter( makeAWordEnteredByTheUserInLowerCase, dictionaryWordList, correctedWordIndex ) )
	       {
               System.out.println( "Result: Duplicate key strike identified. " );
			   System.out.println( "Suggested Correction: " + dictionaryWordList[ correctedWordIndex[ 0 ]  ] );
			   
           }
           else if ( checkIfUserHasTypedANearByKey( makeAWordEnteredByTheUserInLowerCase, dictionaryWordList, correctedWordIndex ) )
		   {
			   System.out.println( "Result: Nearby layout matrix key substitution discovered. " );
	           System.out.println( "Suggested Correction: " + dictionaryWordList[ correctedWordIndex[ 0 ] ] );
			   
           }
		   else
			   System.out.println( "Result: No Spatial or structural matches found in the current dictionary bounds." );
		   
		   

	   }

	}
	
	public boolean scanTheDictionaryLinearlyAndMatchTheWordSpelling( String makeAWordEnteredByTheUserInLowerCaseIn, String[] dictionaryWordListIn )
    {

        boolean wordFoundAndMatched = false;
        int wordCounter = 0;
		
        while ( wordCounter < dictionaryWordListIn.length && !wordFoundAndMatched )
        {

		    if ( makeAWordEnteredByTheUserInLowerCaseIn.equals( dictionaryWordListIn[ wordCounter ] ) )
				wordFoundAndMatched = true;
			
			wordCounter++;
	    }
	
	    return wordFoundAndMatched;
	
    }
	
	public boolean checkIfThereIsATranspositionError( String makeAWordEnteredByTheUserInLowerCaseIn, String[] dictionaryWordListIn, int[] correctedWordIndexIn )
	{
		
//	    String suggestedCorrection = "";
        boolean correctionFound = false;
        int dictionaryCounter = 0;

        while ( dictionaryCounter < dictionaryWordListIn.length && !correctionFound )
        {

            String dictionaryWord = dictionaryWordListIn[ dictionaryCounter ];
			
			if ( makeAWordEnteredByTheUserInLowerCaseIn.length() == dictionaryWord.length() )
            {

                int misMatchCounter = 0;
                int firstMismatchIndex = -1;
                int secondMismatchIndex = -1;
                int characterCounter = 0;

                while ( characterCounter < makeAWordEnteredByTheUserInLowerCaseIn.length() )
                {

                    if ( makeAWordEnteredByTheUserInLowerCaseIn.charAt( characterCounter ) != dictionaryWord.charAt(characterCounter ) )
                    {
                        misMatchCounter++;

                        if ( misMatchCounter == 1 )
                        {
                            firstMismatchIndex = characterCounter;
                        }
                        else if ( misMatchCounter == 2 )
                        {
                            secondMismatchIndex = characterCounter;
                        }
                    }

                    characterCounter++;
					
				}

                if ( misMatchCounter == 2 )
                {

                    if ( makeAWordEnteredByTheUserInLowerCaseIn.charAt( firstMismatchIndex ) == dictionaryWord.charAt( secondMismatchIndex ) && makeAWordEnteredByTheUserInLowerCaseIn.charAt( secondMismatchIndex ) == dictionaryWord.charAt( firstMismatchIndex ) )
			        {

  //                      suggestedCorrection = dictionaryWord;
						correctedWordIndexIn[ 0 ] = dictionaryCounter;
						correctionFound = true;
						
					}
				}
				
			}
			
			dictionaryCounter++;
			
			
		}
		
		return correctionFound;
		

    }
	
	public boolean checkIfThereIsADoubleLetterReplaceWithSingleLetter( String makeAWordEnteredByTheUserInLowerCaseIn, String[] dictionaryWordListIn, int[] correctedWordIndexIn )
	{
		
        boolean duplicateCharacterFound = false;
        int dictionaryCounter = 0;
		

        while ( dictionaryCounter < dictionaryWordListIn.length && !duplicateCharacterFound )
        {

            String dictionaryWord = dictionaryWordListIn[ dictionaryCounter ];
			
			if ( makeAWordEnteredByTheUserInLowerCaseIn.length() == dictionaryWord.length() + 1 )
            {
                int matchCounter = 0;
                int characterCounter = 0;
	//			int matchIndexPosition = -1;
				

                while ( characterCounter < makeAWordEnteredByTheUserInLowerCaseIn.length() - 1 && !duplicateCharacterFound )
                {

                    
					char currentChar = makeAWordEnteredByTheUserInLowerCaseIn.charAt( characterCounter );
                    char nextChar = makeAWordEnteredByTheUserInLowerCaseIn.charAt( characterCounter + 1 );
					if ( currentChar == nextChar )
                    {
                        matchCounter++;
						
						String firstPart = makeAWordEnteredByTheUserInLowerCaseIn.substring( 0, characterCounter  );
						String secondPart = makeAWordEnteredByTheUserInLowerCaseIn.substring( characterCounter + 1 );
						String fullString = firstPart.concat( secondPart );
						
						if ( fullString.equals( dictionaryWord ) )
						{	
                            correctedWordIndexIn[ 0 ] = dictionaryCounter;
						    duplicateCharacterFound = true;
						}	
						

					// call another method pass information
				    } 

                    characterCounter++;
                    
				}
				
			
			
            }
			
			dictionaryCounter++;
			
			
		}
		
		return duplicateCharacterFound;


		
	}
	
	





	public boolean checkIfUserHasTypedANearByKey( String makeAWordEnteredByTheUserInLowerCaseIn, String[] dictionaryWordListIn, int[] correctedWordIndexIn )
	{
	
        char[][] qwertyKeyboardLayoutMatrix = { { 'q', 'w', 'e', 'r', 't', 'y', 'u', 'i', 'o', 'p' },       // Row 0 (10 columns)
                                                { 'a', 's', 'd', 'f', 'g', 'h', 'j', 'k', 'l', ' ' },       // Row 1 (padded)
		                                        { 'z', 'x', 'c', 'v', 'b', 'n', 'm', ' ', ' ', ' ' } };     // Row 2 (padded)
												
        boolean oneMismatchFound = false;
        int dictionaryCounter = 0;

        while ( dictionaryCounter < dictionaryWordListIn.length && !oneMismatchFound )
        {

            String dictionaryWord = dictionaryWordListIn[ dictionaryCounter ];
			
			if ( makeAWordEnteredByTheUserInLowerCaseIn.length() == dictionaryWord.length() )
            {
                int misMatchCounter = 0;
                int characterCounter = 0;
				int misMatchIndexPosition = -1;
				

                while ( characterCounter < makeAWordEnteredByTheUserInLowerCaseIn.length() )
                {

                    
					if ( makeAWordEnteredByTheUserInLowerCaseIn.charAt( characterCounter ) != dictionaryWord.charAt(characterCounter ) )
                    {
                        misMatchCounter++;
						
		                if ( misMatchCounter == 1 )
                        {
					        misMatchIndexPosition = characterCounter;
							
					    }
						
					// call another method pass information
				    } 

                    characterCounter++;
                    
				}
				
				if ( misMatchCounter == 1 )
				{

                    char userChar = makeAWordEnteredByTheUserInLowerCaseIn.charAt( misMatchIndexPosition );
                    char dictionaryChar = dictionaryWord.charAt( misMatchIndexPosition );
                    
                    // scan grid array to collect row and column indexes
                    int userRow = findRowIndex( userChar, qwertyKeyboardLayoutMatrix );
                    int userCol = findColumnIndex( userChar, qwertyKeyboardLayoutMatrix );

                    int dictionaryRow = findRowIndex( dictionaryChar, qwertyKeyboardLayoutMatrix );
                    int dictionaryColumn = findColumnIndex( dictionaryChar, qwertyKeyboardLayoutMatrix );

                    int rowDistance = Math.abs( userRow - dictionaryRow );
                    int columnDistance = Math.abs( userCol - dictionaryColumn );
					
					if ( rowDistance <= 1 && columnDistance <= 1 )
					{
						oneMismatchFound = true;
						correctedWordIndexIn[ 0 ] = dictionaryCounter;
					}
				
			   }
			
			
            }
			
			dictionaryCounter++;
			
			
		}
		
		return oneMismatchFound;
	
	}
	

    public int findRowIndex( char targetChar, char[][] matrixIn )
    {

        int rowFound = -1; 
        int r = 0;

        while ( r < matrixIn.length && rowFound == -1 )
        {

            int c = 0;

            while ( c < matrixIn[ r ].length && rowFound == -1 )
            {

                if ( matrixIn[ r ] [ c ] == targetChar )
                {
                    rowFound = r;
                }
                c++;
			}
            r++;

        }
		
		return rowFound;
		

    }

	
    public int findColumnIndex( char targetChar, char[][] matrixIn )
    {

        int columnFound = -1; 
        int r = 0;

        while ( r < matrixIn.length && columnFound == -1 )
        {

            int c = 0;

            while ( c < matrixIn[ r ].length && columnFound == -1 )
            {

                if ( matrixIn[ r ] [ c ] == targetChar )
                {
                    columnFound = c;
                }
                c++;
			}
            r++;

        }
		
		return columnFound;
		
		

    }

				

	

	public static void main( String[] args )
	{

		Ex14_24_SpellingCheckerUtility checkEnteredWordAgainstDictionaryWordsForSpellingMistake = new Ex14_24_SpellingCheckerUtility();
		
		checkEnteredWordAgainstDictionaryWordsForSpellingMistake.actionStartSpellingCheckerUtility( "serene" );
		checkEnteredWordAgainstDictionaryWordsForSpellingMistake.actionStartSpellingCheckerUtility( "roubst" );
		checkEnteredWordAgainstDictionaryWordsForSpellingMistake.actionStartSpellingCheckerUtility( "vivid" );
		checkEnteredWordAgainstDictionaryWordsForSpellingMistake.actionStartSpellingCheckerUtility( "hanndy" );
		checkEnteredWordAgainstDictionaryWordsForSpellingMistake.actionStartSpellingCheckerUtility( "tangivle" );
		checkEnteredWordAgainstDictionaryWordsForSpellingMistake.actionStartSpellingCheckerUtility( "mischievioussfyr" );
		
		
		
	}



}    					// end class

