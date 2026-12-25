1
string solve(int N, int X, const vector<int>& A) {
    for (int i = 0; i < N; i++) {
        if (A[i] == X) {
            return "YES";
        }
    }
    return "NO";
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
        int arr[n];
        for(int i=0; i<n; i++){
            cin>>arr[i];
        }
        int maximum = arr[0];
        for(int i=0; i<n; i++){
            if(arr[i]>maximum) maximum = arr[i];
        }
        cout<<maximum<<endl;
    }
}