class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();

        for (String str : strs) {
            sb.append(str.length());
            sb.append("#");
            sb.append(str);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        if (str.isEmpty()) return new ArrayList<>();

        List<String> list = new ArrayList<>();

        int i = 0;

        while (i < str.length()) {
            int j = i;

            // Find the # separator
            while (str.charAt(j) != '#') {
                j++;
            }

            // Extract length
            int length = Integer.parseInt(str.substring(i, j));

            // Extract original string
            list.add(str.substring(j + 1, j + length + 1));

            // Move to next encoded string
            i = j + length + 1;
        }

        return list;
    }
}