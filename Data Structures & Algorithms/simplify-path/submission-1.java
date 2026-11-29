
class Solution {
    public String simplifyPath(String path) {

        Stack<String> s = new Stack<>();
        StringBuilder dir = new StringBuilder();

        for (int i = 0; i < path.length(); i++) {

            if (path.charAt(i) != '/') {
                dir.append(path.charAt(i));
            }
            else {
                // Process the completed directory

                if (dir.length() == 0 || dir.toString().equals(".")) {
                    // Ignore empty directories and "."
                }
                else if (dir.toString().equals("..")) {
                    if (!s.isEmpty()) {
                        s.pop();
                    }
                }
                else {
                    s.push(dir.toString());
                }

                dir.setLength(0);
            }
        }

        // Process the last directory if path doesn't end with '/'
        if (dir.length() > 0) {
            if (dir.toString().equals("..")) {
                if (!s.isEmpty()) {
                    s.pop();
                }
            }
            else if (!dir.toString().equals(".")) {
                s.push(dir.toString());
            }
        }

        // Construct the final path
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.size(); i++) {
            result.append("/");
            result.append(s.get(i));
        }

        if (result.length() == 0) {
            return "/";
        }

        return result.toString();
    }
}
