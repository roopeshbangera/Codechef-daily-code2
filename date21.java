int findMaxConsecutiveOnes(vector<int>& nums) {
    int count = 0;
    int maxCount = 0;

    for (int num : nums) {
        if (num == 1) {
            count++;
            maxCount = max(maxCount, count);
        } else {
            count = 0;
        }
    }
    return maxCount;
}
2nd
#include <bits/stdc++.h>
using namespace std;

int calculateStreak(int arr[], int n) {
    int streak = 0, maxStreak = 0;
    for (int i = 0; i < n; i++) {
        if (arr[i] > 0) {
            streak++;
            maxStreak = max(maxStreak, streak);
        } else {
            streak = 0;
        }
    }
    return maxStreak;
}

int main() {
    int t;
    cin>>t;
    while(t--){
        int n;
        cin>>n;
        int a[n],b[n];
        for(int i=0;i<n;i++){
            cin>>a[i];
        }
        for(int i=0;i<n;i++){
            cin>>b[i];
        }

        int om = calculateStreak(a, n);
        int addy = calculateStreak(b, n);

        if (om > addy) {
            cout << "OM" << endl;
        } else if (om< addy) {
            cout << "ADDY" << endl;
        } else {
            cout << "DRAW" << endl;
        }
    }
    return 0;
}

