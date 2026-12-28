#include <bits/stdc++.h>
using namespace std;

int main() {
    int t;
    cin>>t;
    while(t--){
        int n;
        cin>>n;
        int a[n];
        for(int i=0;i<n;i++){
            cin>>a[i];
        }
        int firstMax = INT_MIN;
        int secondMax = INT_MIN;

        for (int i = 0; i < n; i++) {
            if (a[i] > firstMax) {
                secondMax = firstMax;
                firstMax = a[i];
            } else if (a[i] > secondMax && a[i] != firstMax) {
                secondMax = a[i];
            }
        }

        int maxSum = firstMax + secondMax;
        cout << maxSum << endl;
    }
}
2nd

class Solution {
    public:
        int countNonMinimum(vector<int>& nums) {
            if (nums.empty()) return 0;
    
            int minimum = nums[0];
            for (int num : nums) {
                minimum = min(minimum, num);
            }
    
            int countMin = 0;
            for (int num : nums) {
                if (num == minimum) countMin++;
            }
    
            return nums.size() - countMin;
        }
    };
    