class disjointSet{
    public List<Integer> parent=new ArrayList<>();
    public List<Integer> size=new ArrayList<>();
    public disjointSet(int n)
    {
        for(int i=0;i<n;i++)
        {
            parent.add(i);
            size.add(1);
        }
    }
    public int find(int node)
    {
        if(node==parent.get(node))
        {
            return node;
        }
        int ultparent=find(parent.get(node));
        parent.set(node,ultparent);
        return parent.get(node);
    }
    public void unionbysize(int u,int v)
    {
        int ultofu=find(u);
        int ultofv=find(v);
        if(ultofu==ultofv)
        {
            return;
        }
        if(size.get(ultofu)<size.get(ultofv))
        {
            parent.set(ultofu,ultofv);
            size.set(ultofv,size.get(ultofv)+size.get(ultofu));
        }
        else
        {
            parent.set(ultofv,ultofu);
            size.set(ultofu,size.get(ultofu)+size.get(ultofv));
        }
    }
}
class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        disjointSet ds=new disjointSet(s.length());
        for(List<Integer> p:pairs){
            ds.unionbysize(p.get(0),p.get(1));
        }
        HashMap<Integer,List<Integer>> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            int ulp=ds.find(i);
            map.putIfAbsent(ulp,new ArrayList<>());
            map.get(ulp).add(i);
        }
        char res[]=s.toCharArray();
        for(int p:map.keySet()){
            List<Integer> l=map.get(p);
            char[] c=new char[l.size()];
            int idx=0;
            for(int i:l){
                c[idx++]=s.charAt(i);
            }
            Arrays.sort(c);
            idx=0;
            for(int i:l){
                res[i]=c[idx++];
            }
        }
        return new String(res);
    }
}