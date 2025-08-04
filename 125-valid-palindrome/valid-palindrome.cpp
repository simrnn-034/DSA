class Solution {
public:
    bool isPalindrome(string s) {
        vector<char> temp;

        for (char ch : s) {
            if (ch >= 'A' && ch <= 'Z') {
                ch += 32;
            }
            if ((ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9')) {
                temp.push_back(ch);
            }
        } 
        int left = 0, right = temp.size() - 1;
        while (left < right) {
            if (temp[left] != temp[right]) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
};
