class Solution(object):
    def maxProduct(self, n):
        digits = []

        while n > 0:
            digit = n % 10
            digits.append(digit)
            n = n// 10

            digits.sort(reverse = True)
        return digits[0] * digits[1]