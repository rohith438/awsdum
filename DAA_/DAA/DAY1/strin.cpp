#include<iostream>
#include<string>
using namespace std;
int main(){

    string str= "123456789";
    for(int i=0; i<str.length(); i++){
        cout<<str.substr(i)<<endl;
    }
    return 0;
}