class Solution {
public:
    void letterCase(string s, int i, vector<string>& ans) {
        if (i == s.length()) {
            ans.push_back(s);
            return;
        }

        if (isdigit(s[i])) {
            letterCase(s, i + 1, ans);
        } 
        else {
            s[i]=tolower(s[i]);
            letterCase(s, i + 1, ans);

            s[i]=toupper(s[i]);
            letterCase(s, i + 1, ans);
        }
    }

    vector<string> letterCasePermutation(string s) {
        vector<string> ans;
        letterCase(s, 0, ans);
        return ans;
    }
};