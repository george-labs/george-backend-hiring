# Assumptions per iteration

## Iteration 1
- Assumptions:
  - Words are [a-zA-z]
  - Words can be separated by any kind of separators
- Design:
  - We have the user interaction in the `main` function
  - Have a new helper class named `WordCounter` to be called from `main`
- TDD:
  - Simple case of counting words
  - Do not count numbers as words
  - Recognize words with any separators
  - As the `main` is too small I skipped the integrational test for it in this iteration
## Iteration 2
- Assumptions:
  - stop words file contains one word per line 
  - Do not count them in the word counter
  - Handle stop words with no case sensitivity
- Design:
  - As my priority is to keep the `WordCounter` as simple as possible I keep it as an `object`
  - Pass the stop words from the Main class
  - Both making the `WordCounter` a class and keeping it as an `object` is a good design at this iteration (Maybe we change it in the future)
- TDD:
  - Check the reading for the file (loadStopWords function)
  - Exclude the stop words
  - If all stop words it should return 0
  - Check the case sensitivity
## Iteration 3
- Assumptions:
  - Read from the file if provided
  - If not read it from the console again 
- Design:
  - Parse the argument for filename if provided
  - Read the file and pass the text to the `WordCounter` from the `main`
  - The other design is to have an interface for `TextReader` and have two implementors for it named `FileReader` and `ConsoleReader` but now it is too simple to add them 
- TDD:
  - Check the reading of the file
  - Test the argument parser
  - No tests is needed for the `WordCounter` as it remains the same
## Iteration 4
- Assumptions:
  - Unique words need no case sensitivity
- Design:
  - Add the `WordCountResult` as a DTO to pass to Main class
- TDD:
  - Simple case with unique words count
  - Test case sensitivity for unique words
  - Test the output which is getting printed on the console
  - Test the no of unique words excluding the stop words
## Iteration 5
- Assumption:
  - Hyphened words are counted as one
- Design:
  - Add a new Regex pattern in the `WordCount`
  - Nothing else needs to be changed
- TDD:
  - Test the case for hyphened words
  - Test them with stop words
  - Make sure the unique words are counted correctly with teh hyphened words
## Iteration 6
- Assumptions:
  - Add the average length of the all words excluding the stop words
  - We need to have only up to 2 decimal points in the result being printed
- Design:
  - Add it as part of the `WordCountResult`
  - Calculate its value in the `WordCounter.count`
  - Update the `prepareResult` in the Main class
- TDD:
  - Test the simple case 
  - Test exclusion of the stop words
  - Test hte output of having only two decimal points
## Iteration 7
  - Assumptions:
    - Index is a sorted list of unique words
  - Design:
    - Add another method for parsing the index arg in the main
    - Add a wrapper method for hte parsing to call the other two methods and make them internal that we keep the tests unchanged
    - Pass the `indexEnabled` to the `WordCounter.count` and calculate it if needed
    - Add the index as part of the `WordCountResult` and pass it 
  - TDD:
    - Test the index arg parsing
    - Test the output preparation with index and keep the previous tests unchanged
    - Test the index calculation in the `WordCounterTest` with stop words