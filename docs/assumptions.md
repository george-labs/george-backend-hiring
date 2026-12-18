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
