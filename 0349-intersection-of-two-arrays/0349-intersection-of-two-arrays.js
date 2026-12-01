/**
 * @param {number[]} nums1
 * @param {number[]} nums2
 * @return {number[]}
 */
var intersection = function(nums1, nums2) {
    const st = new Set(nums1);
    const result = [];
    
    for (const e of nums2) {
        if (st.has(e)) {
            result.push(e);
            st.delete(e); 
        }
    }
    
    return result;
};
