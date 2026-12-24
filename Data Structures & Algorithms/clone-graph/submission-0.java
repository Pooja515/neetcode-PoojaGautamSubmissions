/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    HashMap<Node,Node> map = new HashMap<>();

    public Node cloneGraph(Node node) {

        //step 1 : handle null
        if(node == null) return null;

        //check duplicate clone
        if(map.containsKey(node)){
            return map.get(node);
        }
        // create clone
        Node clone = new Node(node.val);
        map.put(node,clone);

        // explore neighbors of node
        for(Node neigh : node.neighbors){
            Node cloneneigh = cloneGraph(neigh);
            clone.neighbors.add(cloneneigh);

        }
return clone;
    }
}