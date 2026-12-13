
/*class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        if (!wordSet.contains(endWord)) {
            return 0;
        }

        Queue<String> queue = new LinkedList<>();
        queue.add(beginWord);
        int level = 1;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                String currentWord = queue.poll();
                if (currentWord.equals(endWord)) {
                    //use .equals for string comparison
                    return level;
                }

                // Mutate character array in-place to avoid excessive string allocations
                char[] chars = currentWord.toCharArray();
                for (int j = 0; j < chars.length; j++) {
                    char originalChar = chars[j];

                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == originalChar) continue;
                        chars[j] = c;
                        String nextWord = new String(chars);

                        if (wordSet.contains(nextWord)) {
                            wordSet.remove(nextWord); // Mark as visited
                            queue.add(nextWord);
                        }
                    }
                    chars[j] = originalChar; // Reset character back
                }
            }
            level++;
        }

        return 0;
    }
}*/

class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordset=new HashSet<>(wordList);

        if(!wordset.contains(endWord)){
            return 0;
        }

        Queue<String> q=new ArrayDeque<>();

        q.offer(beginWord);
        int level=1;

        while(!q.isEmpty()){
            int qsize=q.size();

            for(int i=0;i<qsize;i++){
                String word=q.poll();

                if(word.equals(endWord)){
                    return level;
                }

                char []wordarr=word.toCharArray();
                for(int j=0;j<wordarr.length;j++){
                    char originalChar=wordarr[j];
                    for(char c='a';c<='z';c++){
                        if(c==originalChar) continue;
                        wordarr[j]=c;
                        String newWord=new String(wordarr);
                        if(wordset.contains(newWord)){
                            wordset.remove(newWord);
                            q.offer(newWord);
                        }
                    }
                    wordarr[j]=originalChar;
                }
            }
            level++;
        }
        return 0;
    }
}