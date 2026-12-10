/*
    Save the last index of each char

    iterate the string,
    update the group len at each iteration 
    
    when group Len reached

*/
class Solution {
    public List<Integer> partitionLabels(String s) {
        final var lastIdx = new int[26];

        for (var i = 0; i < s.length(); i++) {
            lastIdx[s.charAt(i) - 'a'] = i;
        }

        final var result = new ArrayList<Integer>();

        var groupLen = 0;
        var groupEndIdx = 0;
        for (var i = 0; i < s.length(); i++) {

            groupLen += 1;

            final var currChar = s.charAt(i);
            groupEndIdx = Math.max(lastIdx[currChar - 'a'], groupEndIdx);

            if (i == groupEndIdx) {
                result.add(groupLen);
                groupLen = 0;
            }
        }


        return result;
    }
}
