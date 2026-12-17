# Last updated: 17/12/2026, 09:25:16
1class Solution(object):
2    def convertTemperature(self, celsius):
3        fahrenheit=(celsius*(9.0/5)) + 32;
4        kelvin=celsius+273.15
5        return [kelvin, fahrenheit]
6        