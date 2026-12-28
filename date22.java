#include <iostream>
#include <vector>

using namespace std;

int main() {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);

    int N;
    long long K;
    if (cin >> N >> K) {
        long long threshold = 2 * K;
        long long totalSum = 0;

        for (int i = 0; i < N; i++) {
            long long val;
            cin >> val;
            if (i % 2 == 0 && val > threshold) {
                totalSum += val;
            }
        }

        cout << totalSum << "\n";
    }
    return 0;
}

2nd
#include <bits/stdc++.h>
using namespace std;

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
        int ans = 0, cur = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] > 0 && b[i] > 0) cur++;
            else cur = 0;
            ans = max(ans, cur);
        }
        cout << ans << "\n";
    }
    return 0;
}
