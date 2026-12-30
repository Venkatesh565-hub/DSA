from collections import Counter
class Solution:
    def uniqueOccurrences(self, arr: List[int]) -> bool:   
        x = Counter(arr).values()
        y = set(x)
        return len(x) == len(y)