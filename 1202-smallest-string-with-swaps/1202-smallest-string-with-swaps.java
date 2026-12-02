class  DisjointSets{

    List<Integer> rank= new ArrayList<>();
    List<Integer> parent= new ArrayList<>();

    DisjointSets(int n){
        for (int i = 0; i <=n ; i++) {
            rank.add(0);
            parent.add(i);
        }

    }



    public  int findPath(int u){

        if (u== parent.get(u)){
            return u;
        }

        int c= findPath(parent.get(u));
        parent.set(u,c);
        return parent.get(u);
    }


    public void unionByRank(int u, int v) {
        int pu = findPath(u);
        int pv = findPath(v);

        if (pv == pu) return;

        if (rank.get(pu) == rank.get(pv)) {
            parent.set(pv, pu);
            rank.set(pu, rank.get(pu) + 1);
        }
        else if (rank.get(pu) < rank.get(pv)) {
            parent.set(pu, pv);
        }
        else {
            parent.set(pv, pu);
        }
    }
}
class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        
         int n=s.length();
            DisjointSets sets= new DisjointSets(n);

           for (List<Integer> pair : pairs) {
            sets.unionByRank(pair.get(0), pair.get(1));
        }


            // just store howmany component or element has the particular parent


        Map<Integer, List<Integer>> component= new HashMap<>();

            for (int i=0;i<n;i++) {
                int parent = sets.findPath(i);

                component.putIfAbsent(parent, new ArrayList<>());
                component.get(parent).add(i);
            }// store it like  0- >  [3]
                                                                // 1- > [2]

            //for first component sort it or swap it;

         char [] res = s.toCharArray();
        for (List<Integer> index : component.values()) {

            List<Character> characters= new ArrayList<>();
            for (Integer it : index) {  //  the will be  3...
                /// means  0-> 2,3,1  suppose..  and index= 2->0 , 3->1, 1->2;
               characters.add(res[it]);  // in char-> it store -> d,b,a
            }
            Collections.sort(characters); // a,b,d


            for (int j = 0; j < index.size(); j++) {
                res[index.get(j)]=characters.get(j);

            }

            }



      return new String(res);
    }
}