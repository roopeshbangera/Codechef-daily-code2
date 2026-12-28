#include <bits/stdc++.h>
using namespace std;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);
    int t;
    cin >> t;
    while (t--) {
        long long n, m;
        string a;
        cin >> n >> m >> a;
        vector<long long> pos;
        for (int i = 0; i < n; i++)
            if (a[i] == '1') pos.push_back(i);
        long long k = pos.size();
        long long total = k * m;
        if (total == 0) {
            cout << n * m << "\n";
        } else if (total % 2 == 1) {
            cout << 0 << "\n";
        } else {
            long long target = total / 2;
            long long r = (target - 1) % k;
            long long gap;
            if (r + 1 < k) gap = pos[r + 1] - pos[r];
            else gap = n - pos[r] + pos[0];
            cout << gap << "\n";
        }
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
        int d[n];
        for(int i=0;i<n;i++){
            cin>>d[i];
        }
        bool isNonDecreasing = true;
        for (int i = 1; i < n; i++) {
            if (d[i] < d[i - 1]) {
                isNonDecreasing = false;
                break;
            }
        }

        cout << (isNonDecreasing ? "Yes" : "No") << endl;
    }

}