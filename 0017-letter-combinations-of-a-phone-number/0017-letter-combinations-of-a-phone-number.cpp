class Solution {
public:
    void dialing(string digits ,int idx, vector<string>& ans,string curr){
        string mp[10]={
            "","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"
        };
        if(idx==digits.length()){
            ans.push_back(curr);
            return;
        }
        string code=mp[digits[idx]-'0'];
        for(int i=0;i<code.length();i++){
            curr.push_back(code[i]);
            dialing(digits,idx+1,ans,curr);
            curr.pop_back();
        }


    }
    vector<string> letterCombinations(string digits) {
        vector<string> ans;
        dialing(digits,0,ans,"");
        return ans;
    }
};