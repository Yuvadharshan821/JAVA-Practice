import java.util.*;
public class Graph1{
    private Map<Integer,List<Integer>>adjList=new HashMap<>();
    public void addNode(int data){
        adjList.putIfAbsent(data,new ArrayList<>());
    }
    public void Edges(int v,int u){
        adjList.get(v).add(u);
        adjList.get(u).add(v);

    }
    public void BFS(int data){
        Queue<Integer>queue=new LinkedList<>();
        Set<Integer>visited=new HashSet<>();
        queue.add(data);
        visited.add(data);
        System.out.print("BFS Traversal: ");
        while(!queue.isEmpty()){
            int current=queue.poll();
            System.out.print(current+" ");
            for(int neighbor:adjList.get(current)){
                if(!visited.contains(neighbor)){
                    queue.add(neighbor);
                    visited.add(neighbor);
                }
            }
        }
    }
    public void DFS(int data){
        Stack<Integer>stack=new Stack<>();
        Set<Integer>visited=new HashSet<>();
        stack.push(data);
        visited.add(data);
        System.out.print("DFS Traversal: ");
        while(!stack.isEmpty()){
            int current=stack.pop();
            System.out.print(current+" ");
            for(int neighbor:adjList.get(current)){
                if(!visited.contains(neighbor)){
                    stack.push(neighbor);
                    visited.add(neighbor);
                }
            }
        }
    }

}