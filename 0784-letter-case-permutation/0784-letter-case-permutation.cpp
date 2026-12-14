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
            string lower = s;
            lower[i] = tolower(s[i]);

            letterCase(lower, i + 1, ans);

            string upper = s;
            upper[i] = toupper(s[i]);

            letterCase(upper, i + 1, ans);
        }
    }

    vector<string> letterCasePermutation(string s) {
        vector<string> ans;
        letterCase(s, 0, ans);
        return ans;
    }
};