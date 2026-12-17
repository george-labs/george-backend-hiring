# Assumptions per iteration

## Iteration 1

We assume that words are really only use a-z and A-Z and exclude any other unicode chars like e.g. 'ö'

## Iteration 2
We assume stop-words are always valid words IAW iteration1. (no special chars in stopwords)

We dont check for file-size limit of stopwords.txt. Assumption is that it fits well into memory.

Empty lines in the stopwords.txt are ignored

