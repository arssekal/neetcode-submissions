class Solution:
    def isPalindrome(self, s: str) -> bool:
        s = ''.join([i for i in s.lower() if  i.isalnum()])
        i, e = 0, len(s)-1
        while i < e:
            if s[i] != s[e]:
                return False
            i += 1
            e-=1
        return True