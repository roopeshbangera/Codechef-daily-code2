#include <bits/stdc++.h>
using namespace std;

int main() {
int t;
    cin >> t;
    while (t--) {
        int n;
        cin >> n;
        vector<int> v(n);
        long long sum = 0;
        int smallest_element = 1e9;

        for (int i = 0; i < n; i++) {
            cin >> v[i];
            sum += v[i];
            smallest_element = min(smallest_element, v[i]);
        }

        cout << sum - smallest_element << "\n";
    }
    return 0;

}

// 2nd code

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