#include <iostream>
#include <vector>
#include <unordered_set>
#include <algorithm>

using namespace std;

int main() {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);

    int N;
    if (cin >> N) {
        vector<long long> A(N);
        unordered_set<long long> values;

        for (int i = 0; i < N; i++) {
            cin >> A[i];
            values.insert(A[i]);
        }

        sort(A.begin(), A.end());

        bool found = false;

        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j < N; j++) {
                if (A[j] % A[i] != 0) continue;

                long long ratio = A[j] / A[i];
                long long third = A[j] * ratio;

                if (third > A[N - 1]) break;

                if (values.count(third)) {
                    cout << A[i] << " " << A[j] << " " << third << "\n";
                    found = true;
                }
            }
        }

        if (!found) {
            cout << -1 << "\n";
        }
    }
    return 0;
}
2nd
#include <bits/stdc++.h>
using namespace std;

int main() {
    int N, K;
    cin >> N >> K;

    int start = (N - K) / 2;
    int end = start + K - 1;

    long long sum = 0;

    for (int i = 0; i < N; i++) {
        for (int j = 0; j < N; j++) {
            int x;
            cin >> x;

            bool border =
                (i == 0 || i == N - 1 || j == 0 || j == N - 1);

            bool diagonal =
                abs(i - j) <= 1;

            bool central =
                (i >= start && i <= end &&
                 j >= start && j <= end);

            if (border || diagonal || central) {
                sum += x;
            }
        }
    }

    cout << sum << '\n';

    return 0;
}