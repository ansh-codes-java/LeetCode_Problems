class Solution {
    public int compress(char[] chars) {
        int readIndex = 0; 
        int writeIndex = 0;
        while(readIndex < chars.length){
            int cnt = 0;
            int currIndex = readIndex;
            while(currIndex < chars.length && chars[readIndex] == chars[currIndex]){
                currIndex++;
                cnt++;
            }
            chars[writeIndex] = chars[readIndex];
            writeIndex++;
            if(cnt >1){
                String countStr = String.valueOf(cnt);
                for(char digit : countStr.toCharArray()){
                    chars[writeIndex] = digit;
                    writeIndex++;
                }
            }
            
            readIndex=currIndex;
        }
        return writeIndex;
    }
}  