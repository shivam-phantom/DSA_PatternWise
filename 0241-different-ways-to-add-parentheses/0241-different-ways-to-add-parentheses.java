class Solution {
    public List<Integer> diffWaysToCompute(String exp) {
        List<Integer> res = new ArrayList<>();
        for(int i=0;i<exp.length();i++){
            char ch = exp.charAt(i);
            if(!Character.isDigit(ch)){
                List<Integer> left = diffWaysToCompute(exp.substring(0,i));
                List<Integer> right = diffWaysToCompute(exp.substring(i+1));
                for(int l : left){
                    for(int r:right){
                        if(ch=='+')
                            res.add(l+r);
                        else if(ch=='-')
                            res.add(l-r);
                        else if(ch=='*')
                            res.add(l*r);
                    }
                }
            }
        }
        if(res.isEmpty())
            res.add(Integer.parseInt(exp));
        return res;
    }
}