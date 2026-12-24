# Example game transcript

A real terminal session of the console game with scripted input and fixed fleets. The setup screens are left out because they show private input. Bob repeats a guess and Alice tries an out-of-bounds one; neither loses the turn.

```text
Alice (hits 0/16, misses 0), enter row col: 0 0
Alice fires at (0,0): HIT
Bob (hits 0/16, misses 0), enter row col: 9 0
Bob fires at (9,0): HIT
Alice (hits 1/16, misses 0), enter row col: 0 1
Alice fires at (0,1): HIT
Bob (hits 1/16, misses 0), enter row col: 0 5
Bob fires at (0,5): MISS
Alice (hits 2/16, misses 0), enter row col: 10 4
Rejected: Out of bounds: row and column must be between 0 and 9. Try again.
Alice (hits 2/16, misses 0), enter row col: 0 2
Alice fires at (0,2): HIT
Bob (hits 1/16, misses 1), enter row col: 9 1
Bob fires at (9,1): HIT
Alice (hits 3/16, misses 0), enter row col: 0 3
Alice fires at (0,3): HIT
Bob (hits 2/16, misses 1), enter row col: 9 0
Rejected: You already guessed (9,0). Try again.
Bob (hits 2/16, misses 1), enter row col: 9 2
Bob fires at (9,2): HIT
Alice (hits 4/16, misses 0), enter row col: 0 4
Alice fires at (0,4): HIT
Bob (hits 3/16, misses 1), enter row col: 2 2
Bob fires at (2,2): MISS
Alice (hits 5/16, misses 0), enter row col: 1 1
Alice fires at (1,1): MISS
Bob (hits 3/16, misses 2), enter row col: 7 0
Bob fires at (7,0): HIT
Alice (hits 5/16, misses 1), enter row col: 2 0
Alice fires at (2,0): HIT
Bob (hits 4/16, misses 2), enter row col: 7 1
Bob fires at (7,1): HIT
Alice (hits 6/16, misses 1), enter row col: 2 1
Alice fires at (2,1): HIT
Bob (hits 5/16, misses 2), enter row col: 4 4
Bob fires at (4,4): MISS
Alice (hits 7/16, misses 1), enter row col: 2 2
Alice fires at (2,2): HIT
Bob (hits 5/16, misses 3), enter row col: 5 0
Bob fires at (5,0): HIT
Alice (hits 8/16, misses 1), enter row col: 2 3
Alice fires at (2,3): HIT
Bob (hits 6/16, misses 3), enter row col: 5 1
Bob fires at (5,1): HIT
Alice (hits 9/16, misses 1), enter row col: 4 0
Alice fires at (4,0): HIT
Bob (hits 7/16, misses 3), enter row col: 6 6
Bob fires at (6,6): MISS
Alice (hits 10/16, misses 1), enter row col: 4 1
Alice fires at (4,1): HIT
Bob (hits 7/16, misses 4), enter row col: 3 0
Bob fires at (3,0): HIT
Alice (hits 11/16, misses 1), enter row col: 4 2
Alice fires at (4,2): HIT
Bob (hits 8/16, misses 4), enter row col: 8 8
Bob fires at (8,8): MISS
Alice (hits 12/16, misses 1), enter row col: 6 0
Alice fires at (6,0): HIT
Bob (hits 8/16, misses 5), enter row col: 1 0
Bob fires at (1,0): HIT
Alice (hits 13/16, misses 1), enter row col: 6 1
Alice fires at (6,1): HIT
Bob (hits 9/16, misses 5), enter row col: 0 9
Bob fires at (0,9): MISS
Alice (hits 14/16, misses 1), enter row col: 8 0
Alice fires at (8,0): HIT
Bob (hits 9/16, misses 6), enter row col: 5 9
Bob fires at (5,9): MISS
Alice (hits 15/16, misses 1), enter row col: 8 1
Alice fires at (8,1): HIT
GAME OVER. Alice wins with 16 hits.
```
