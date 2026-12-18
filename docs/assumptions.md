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
