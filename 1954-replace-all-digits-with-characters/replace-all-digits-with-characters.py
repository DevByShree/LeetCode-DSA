class Solution(object):
    def replaceDigits(self, s):
        
        s =list(s)
        for i in range(1,len(s),2):
            st =ord(s[i-1])+ int(s[i])
            ans =chr(st)
            s[i] = ans
            # s=str(s)
        return "".join(s)

            








        