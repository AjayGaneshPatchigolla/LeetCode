class Solution:
    def isPrefixString(self, s: str, words: List[str]) -> bool:
        k=""
        for i in words:
            k+=i
            if k==s:
                return True
        return False