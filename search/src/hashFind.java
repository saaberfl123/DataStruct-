import java.util.*;
public class hashFind
{
    public class node
    {
        int val;
        node next;
        node(int val)
        {
            this.val = val;
        }
    }
    node[] nodes;
    int count =0;
    hashFind(int count)
    {
        this.count =count;
        if(this.count%2==0)this.count++;
        nodes=new node[this.count];
    }


    public void insert(int val)
    {
        int index=val%this.count;
        if(nodes[index]==null)
        {
            nodes[index]=new node(val);
        }
        else
        {
            node temp=nodes[index];
            while(temp.next!=null)
            {
                temp=temp.next;
            }
            temp.next=new node(val);
        }
    }

    public boolean find(int val)
    {
        int index=val%this.count;       //key
        if(nodes[index]==null)return false;
        else if(nodes[index].val==val)return true;
        else if(nodes[index].val!=val)
        {
            node temp=nodes[index];
            while(temp.next!=null)
            {
                if(temp.val==val)return true;
                temp=temp.next;
            }
            return false;
        }
        return false;
    }

    public static void main(String[] args)
    {
        hashFind obj=new hashFind(13);
        obj.insert(1);
        obj.insert(1);
        obj.insert(1);
        obj.insert(1);
        obj.insert(1);
        System.out.println(obj.find(1));
        System.out.println(obj.find(1));
        HashMap<String,Integer> hm=new HashMap<>();
        hm.put("a",3);
        hm.put("b",5);
        hm.put("c",2);
        hm.put("d",1);
        hm.put("e",0);
        List<HashMap.Entry<String,Integer>> list=new ArrayList<>();
        list.addAll(hm.entrySet());
        list.sort((o1,o2)->o2.getValue()-o1.getValue());
        for(HashMap.Entry<String,Integer> entry:list)
        {
            System.out.println(entry.getKey()+" "+entry.getValue());
        }
    }








}
