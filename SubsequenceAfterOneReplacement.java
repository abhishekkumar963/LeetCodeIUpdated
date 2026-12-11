class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n == 0) {
            return true;
        }
        int noRep = 0;
        int oneRep = 0;

        for (int i = 0; i < m; i++) {
            char c = t.charAt(i);
            boolean matched = false;

            if (oneRep < n && s.charAt(oneRep) == c) {
                oneRep++;
                matched = true;
            }
            if (noRep < n && s.charAt(noRep) == c) {
                noRep++;
                if (noRep > oneRep) {
                    oneRep = noRep;
                }
                matched = true;
            }
            if (!matched && noRep == oneRep && noRep < n) {
                oneRep = noRep + 1;
            }

            if (noRep == n || oneRep == n) {
                return true;
            }
        }

        return false;
    }
}
