// Last updated: 17/12/2026, 09:28:01
1class Solution {
2    public double[] convertTemperature(double celsius) {
3        double fahrenheit=(celsius*(9.0/5)) + 32;
4        double kelvin=celsius+273.15;
5        double[] res=new double[2];
6        res[0]=kelvin;
7        res[1]=fahrenheit;
8        return res;
9    }
10}