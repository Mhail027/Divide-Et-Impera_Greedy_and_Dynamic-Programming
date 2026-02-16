README
====

***Title: Divide Et Impera, Greedy and Dynamic Programming***

**Author: Necula Mihail**

**Group: 323CAa**

**University year: 2024 - 2025**

---

Chapter 1 - Ferry
====

<h3>&nbsp;&nbsp;&nbsp;Solution</h3>

<pre style="font-family: inherit; font-size: inherit; line-height: inherit; color: inherit; background: transparent; border: none">
We must find the minimum max weight for all ferries so that all cars can be moved from one
side of the river to the other.

The max weight for ferries must be at least equal with the maximum weight of the cars. If not,
we have cars which would not be allowed on ferries. In the worst case, we put all the cars on
same ferry and the max weight will be equal with sum of all cars. So, we have an interval
[max(cars), sum(cars)] in which we must search the minimum max. We consider just the
integers from this interval. We can split the interval in two parts:
    -> first with invalid max weights,
    -> second with valid max weights for ferries to transport the cars.

To find the minimum valid max weight, we'll use Divide et Impera approach, similar with binary
search. At every step we decide if we go in left or right subarray, until we have an array of
length 0. To decide in which subarray we go, we take the middle value from the current
interval. If the middle is a valid max weight, we go on left subarray and update the current
min max with it. Else, we go in the right subarray.
</pre>

<h3>&nbsp;&nbsp;&nbsp;Complexity</h3>

<pre style="font-family: inherit; font-size: inherit; line-height: inherit; color: inherit; background: transparent; border: none">
Space complexity is Θ(n), where n is the number of cars, because we must save the weights of
all cars.

Time complexity is O(n * log m), where m = sum(cars weights) - max(cars weights) and
n = number of cars. The search domain has initial m + 1 numbers and is halved after every
evaluation of the middle value. The evaluation to see if the middle is valid or not takes
O(n) because we must go through all cars and simulate how we would put them on ferries. 
</pre>

Chapter 2 - Stocks
====

<h3>&nbsp;&nbsp;&nbsp;Solution</h3>

<pre style="font-family: inherit; font-size: inherit; line-height: inherit; color: inherit; background: transparent; border: none">
We'll go through more worlds. In first world, we have just the first stock. In the second one,
we have the first two. In the third one, we have the first three. We continue until reach the
world with all stocks.

In every world, we'll use Dynamic Programming approach with 2 axes. So, to save all this info
we'll use a tridimensional array, where:
    maxProfit[i][j][k] = the maximum profit from the ith world having a budget of j dollars and
                                a maximum loss of k dollars
    maxProfit[i][j][k] = max(max profit without to buy the ith stock, max profit buying the ith stock)
    maxProfit[i][j][j] = max(maxProfit[i - 1][j][k], profit(i) + maxProfit[i - 1][j - cost(i)][k - maxLoss(i)])
                               , if cost(i) <= budget(i)
                               maxProfit[i - 1][j][k], else

We will fill the table of every world, line by line  starting with the first one and finishing with
the last one. Every line is completed from left to right. The solution of the problem will be
maxProfit[nr. of stocks][budget][maximum loss].

We can observe that when we are at the ith world, we need info just from the previous world.
To be space efficient, we'll save just the current and the previous worlds. Instead of saving
simultaneously n matrices, where n is the number of stocks, we'll save just 2.
</pre>

<h3>&nbsp;&nbsp;&nbsp;Complexity</h3>

<pre style="font-family: inherit; font-size: inherit; line-height: inherit; color: inherit; background: transparent; border: none">
Space complexity is Θ(n + m * k), where n = number of stocks, m = budget and
m = maximum loss. This happens because we have a vector in which save info
about every stock + a tridimensional array with 2 entries and every entry is a
table m x k.

Time complexity is Θ(n * m * k), where n = number of stocks, m = budget and
m = maximum loss. We have n worlds, each with a table m x k. So we must
determinate n * m * k values and we need constant time to calculate each value.
</pre>

Chapter 3 - Nostory
====

<h3>&nbsp;&nbsp;&nbsp;Solution</h3>

<pre style="font-family: inherit; font-size: inherit; line-height: inherit; color: inherit; background: transparent; border: none">
For the first task, the approach is easier. Because we have un unlimited number
of swaps, we can bring in one of the two lists the biggest numbers. To get the
maximum score, we add the greatest n numbers from the 2 lists, where n = size of
a list.

The second task is a little harder. We will follow a Greedy approach. For every
swap, we'll take the best number which is not consider it for score and we'll
swap it with the worst number which is added in score. This change is done,
just if will bring an improvement. We do not need to use all swaps.

The problem with this? The time. To make an optimization we will use the fact
that after we make a change, we do not need to use those 2 numbers again.
Let's say that x is the first place in a battle before the swap, and y will take
its place. y was the best second place and now is on a first place. Do not need
to touch it again. x was the worst first place and now is a second place, where
it will remain for the rest of his life because all first places are greater.
Also, we will not making changes anymore to the battles in which are x and y. 

To save time, we'll create two lists firstPlaces and secondPlaces, where
firstPlaces[i] = max(A[i], B[i]) and secondPlace[i] = min(A[i], B[i]). Sort
them and after we go through these 2 lists simultaneously and answer
to a question: We do benefit if secondPlace[i] takes the place of firstPLace[i].
If yes and we have swaps left, make the change and go further. If not,
stop there.

The max score will be sum of all firstPlaces.
</pre>

<h3>&nbsp;&nbsp;&nbsp;Complexity</h3>

<pre style="font-family: inherit; font-size: inherit; line-height: inherit; color: inherit; background: transparent; border: none">
Space complexity is Θ(n), where n = size of list A (B). This happens because
we have 4 lists of size n: A, B, the list for first places and the one for second
places.

Time complexity is Θ(n * log n), where n = size of list A (B), because the quick
sort is the most expensive operation from algorithm.
</pre>

Chapter 4 - Walsh
====

<h3>&nbsp;&nbsp;&nbsp;Solution</h3>

<pre style="font-family: inherit; font-size: inherit; line-height: inherit; color: inherit; background: transparent; border: none">
A Walsh table is formed from another four. This problem literally screams
Divide et Impera. At every step we decide in which one of this four we go
and actualize x and y. We do this, until get at a base case. After we put
the hands on the value from the base case, we negate it how many time
we chose the bottom right table.
</pre>

<h3>&nbsp;&nbsp;&nbsp;Complexity</h3>

<pre style="font-family: inherit; font-size: inherit; line-height: inherit; color: inherit; background: transparent; border: none">
Space complexity is Θ(1).

Time complexity is Θ(k * log n), where k = number of questions and n = size of
Wash table. To answer at every question, we need Θ(log n) because the size of
current table halves at every step. Also, we answer at every question before to
read the next one.
</pre>

Chapter 5 - BadGpt
====

<h3>&nbsp;&nbsp;&nbsp;Solution</h3>

<pre style="font-family: inherit; font-size: inherit; line-height: inherit; color: inherit; background: transparent; border: none">
Every time we find a group of n's or u's, we must determinate how many possible
interpretation could have. To find the number of interpretations of the string,
we multiply the numbers of possible interpretations for every group of
n's and u's.

To find the number of possible combinations for a group of u's or n's, we use
Dynamic Programming. This problem is similar with the staircase one, because
we can chose to jump over 1 letter and to let it n / u or jump over 2 letters and to
to transform them to m / w.

To solve the staircase problem, we follow the next formula:
    ways of climbing n stairs = ways(n - 1) + ways(n - 2),
where ways(0) = 0 and ways(1) = 1.

Moreover, the staircase problem is similar with the Fibonacci one. The only
difference is that the ways vector is a fibonacci sequence shifted with 1
position to the left and with first elem different.

To get nth fibonacci element, one of the most efficient method is to use
matrix exponentiation and Divide et Impera.
    A^n = ((F n+1, F n) , (F n, F n - 1)), where A = ((F 2, F 1), (F 1, F 0))
                                                                and F i = ith fibonacci term
    A^n = (A^(n/2))^2, if n is even
    A^n = A * (A^(n/2))^2, if n is odd
</pre>

<h3>&nbsp;&nbsp;&nbsp;Complexity</h3>

<pre style="font-family: inherit; font-size: inherit; line-height: inherit; color: inherit; background: transparent; border: none">
Space complexity is Θ(log n), where n = max(lengths of groups with n's or u's).
Every time we read a letter and the number of consecutive apps, we determinate
how many interpretations could have and multiply it at number of interpretations of
the string before to read the current group. Space is constant for groups which are
not n's or u's. For groups of n's or u's, we need Θ(log m), where m is the size of
the group. To find the number of interpretation of the group, we will search the
m + 1 th elem of fibonacci sequence. When we calculate this, we use a Divide et
Impera approach which use the stack recursion, which will lead to having log m
levels on stack.

Time complexity is O(g * log n), where g = number of compressed groups and
n = max(lengths of groups with n's or u's). In the worst case, we need to call
the fibonacci function g times. Every time will take O(log n) to get nth fibonacci
term because we use a Divide et Impera approach which break a problem in a
subproblem of 2 times less than the current dimension.
</pre>

Chapter 6 - Prinel
====

<h3>&nbsp;&nbsp;&nbsp;Solution</h3>

<pre style="font-family: inherit; font-size: inherit; line-height: inherit; color: inherit; background: transparent; border: none">
This problem can be reduced to the backpack one. Every number is an object.
Its weight is the minimum number of operation to get the number (1) to target.
Its value is the target. The capacity of the backpack is the number of Prinel's
operations.

We know everything, excepting the minimum operations to get to targets. To find
them, we will use a Dynamic Programming approach a little different. We need to
find all costs to get to numbers from the interval [1, max target]. So, we need
to fill an array. To do this, we start from left. When we are at target i, we
already have minimum number of operations to get to it. What we will do is to
propagate this fact in the future. We go through all divisors of target i and
follow each of them separately. If get us to a target j in less operations than
what we know, update the entry j from array.

Now, that we have all the info, we complete the matrix corresponding to backpack
problem, following the next rule:
    maxPoints[i][j] = max points having first i targets unlocked and j operations
    maxPoints[i][j] = max(max points getting at the target i, max points without to get at the target i)
    maxPoints[i][j] = max(points(i) + maxPoints[i - 1][j - minOperations(i)], maxPoints[i - 1][j - 1])
We take in consideration the first case, in which make the effort to get to the
target i, just if Prinel has enough operations to get there.
</pre>

<h3>&nbsp;&nbsp;&nbsp;Complexity</h3>

<pre style="font-family: inherit; font-size: inherit; line-height: inherit; color: inherit; background: transparent; border: none">
Space complexity is Θ(m + n), where m = max target, k = number of Prinel's
operations. Θ(m) is for first Dynamic Programming approach, to find  the
minimum number of operations for every target. Θ(k) comes from the second
Dynamic Programming approach, always needing to save just 2 lines from matrix.

Time complexity is Θ(m * sqrt(m) + n * k), where m = max target, n = number of
targets, k = number of Prinel's operations. First DP approach has the complexity
equal with Θ(sqrt(1) + sqrt(2) + sqrt(3) + sqrt(4) + ... + sqrt(max target)), because
for every number from interval [1, max target] we need to go through almost all its
divisors. The divisors of a number x are found in Θ(sqrt x). The previous sum is
approximately integral of sqrt(n) from 1 to max target. After we do the calculation,
gets Θ(maxTarget * sqrt(maxTarget)). For the second DP approach, we need to fill a
matrix n x k. Every entry from this table is found in Θ(1).
</pre>

Chapter 7 - Crypto
====

<h3>&nbsp;&nbsp;&nbsp;Solution</h3>

<pre style="font-family: inherit; font-size: inherit; line-height: inherit; color: inherit; background: transparent; border: none">
First we must determinate how many letters are in alphabet. Let's note this with c.
Every time we will have a question mark, the string will branch in c more strings.
Let's note the number of question mark with q. At final, we will have c^q possible
passwords.

To find how many time the subsequence appears in the q^n strings, we use a Dynamic
Programming approach. We have to complete a matrix apps, with the dimension
size(substring) x size(string), with the next meaning:
    apps[i][j] = appearances of subseq[0...i-1] in the string[0...j-1].

We complete the matrix line by line, from left to right. When we take in consideration
another char from string, we see the problem through 2 perspectives: number of
current subsequence in current string taking mandatory the last char from string
or not. From this results:
    apps[i][j] = apps[i][j - 1] + apps[i - 1][j - 1] * something

That something will take a value, depending on last char from current string
(string[0...j-1]):
    last char from curr string does not match with last char from current subseq
    => something = 0
    last char from curr string matches with last char from current subseq
    => something = 1
    last char from curr string is '?'
    => something = c ^ -1 = (the size of the alphabet) ^ -1
Last relation takes place because we replace the '?' with last char from curr
subseq. So a ramification won't take place. But apps[i - 1][j - 1] did not take
in consideration this and we must reverse a ramification now.

We can calculate the ith line from matrix, just using the previous one. To
make the algorithm more space efficient, we will keep simultaneously just 2
lines form table: the previous one and the current one.

The previous formula for matrix does not work in some cases.
If we are on first column from the matrix, we consider apps[i][j - 1] = 0.
If we are on first line from matrix, we use the next relation:
    apps[i][j] = number of worlds * something
    apps[i][j] = c ^ q * something (0, 1, or c ^ -1)
</pre>

<h3>&nbsp;&nbsp;&nbsp;Complexity</h3>

<pre style="font-family: inherit; font-size: inherit; line-height: inherit; color: inherit; background: transparent; border: none">
Space complexity is O(log max(c, 10 ^ 9 + 7) + n), where c = size of the
alphabe,  n = size of the string.

We have O(log max(c, 10 ^ 9 + 7)) from the extended Euclidian algorithm
which is stack recursive. We use this algorithm because we need an
inverse modular. The recursive formula is:
    T(a, b) = T(b % a, a) + Θ(1), where a <= b and T(1, b) = T(0, b) = Θ(1).
Let's say we have 2 numbers (a and b) for which we apply the algorithm.
Initial the problem is of size b. After the first recursive calls, the problem
is of size a. After the second recursive call, it is of size b % a.
    T(a, b) => T(b % a, a) => T(a % (b % a), b % a)
So at every 2 recursive calls the dimension of the problem becomes at
least 2 times smaller. We lose (b / a) * a from size and remain with just
b % a. Taking in consideration that a <= b, results that (b / a) * a  > b % a.

We have Θ(n) from Dynamic Programming approach in which we need to
save always just 2 lines from the matrix of dimension m x n, where m = size of
the subsequence

Time complexity is O(log max(c, 10 ^ 9 + 7) + m * n), where c = size of
the alphabet, m = size of the subsequence, n = size of the string. We have
the same time complexity as the space one. Every stack level takes Θ(1)
ans also every entry from matrix is computed in Θ(1).
</pre>

Chapter 8 - The king
====

<h3>&nbsp;&nbsp;&nbsp;Solution</h3>

<pre style="font-family: inherit; font-size: inherit; line-height: inherit; color: inherit; background: transparent; border: none">
We'll go through more worlds. In first world, we need to activate just 1 city.
In the second one, 2 cities. In the third one, 3 cities. We continue, until,
we need to activate all cities.

In every world we will add the cities one by one in their order. This leads to
a Dynamic Programming approach, when we will complete a matrix of n x n,
where n is the number of cities.
    maxMerchants[i][j] = max number of merchants to activate any i cities from the
                                     first j ones, without to take in consideration the right road
                                     of jth city

We fill the matrix from line by line from first to last and every line from left to right.
When we have just one city, the cost is 0. Let say that we have j cities. When we
add another city in story, we change 2 things from the previous configuration:
        -> the cost for ith city, because now wins a right road
        -> the cost for (i + 1)th city, which was being 0 because was non-existent
From this, we can deduce formula:
    maxMerchants[i][j]  = max(not take in consideration last 2 cities,
                                               activate mandatory the last city,
                                               activate mandatory the  penultimate city)
    maxMerchants[i][j]  = max(maxMerchants[i][j - 2],
                                               cost(j) + maxMerchants[i - 1][j - 1],
                                               cost(j - 1) + maxMerchants[i - 1][j - 2])
If we access an element out of matrix, that one is 0.

Value from position (i, j) can be calculated, using just ith world and the one previous
of it. To save space, we save just curr and prev worlds:
        line 1 from matrix => curr world
        line 0 from matrix => prev world
The problem is that we must always have the last entry from every line. We will save
them in a vector. We will go from this array when we are asked a question.

To answer at a question, we can use a Divide et Impera approach, similar with the
binary search. When we receive a number of merchants, we can see the vector as:
    [<=, <=, ...., <=, <=, >, >, >, ..., >, >]
in relation with that number. What we want is the position of last value <=. At every
step we decide if we go in left or right subarray, until we have an array of length 0.
To decide in which subarray we go, we take the middle value from the current subarray.
If the middle is <=, we go on right subarray and update the max number of any cities
which can activate. Else, we go in the left subarray.

</pre>

<h3>&nbsp;&nbsp;&nbsp;Complexity</h3>

<pre style="font-family: inherit; font-size: inherit; line-height: inherit; color: inherit; background: transparent; border: none">
Space complexity is O(n), where n is the number of cities. We use 3 vectors of dimension n:
    -> 2 to maintain previous and current line from matrix for Dynamic Programming approach
    -> 1 to save last entry from any matrix's line

Time complexity is O(n * n + k * n), where n = number of cities, k = number of questions. We
must fill a matrix n x n and every entry takes Θ(1) to be computed. After, we need to answer
at k questions. Every question takes O(log n) time because we use Divide et Impera which at
every step halves the search domain. Initial the search domain is {0, 1, 2, ..., n}.
</pre>
