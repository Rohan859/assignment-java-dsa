import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Node
{
    int data;
    Node left;
    Node right;

    public Node(int data)
    {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class Main {

    public static void printAllNodeAtKDistance(Node root, int k)
    {
        //if root is null then return
        if(root == null)
        {
            return;
        }

        //we have finished the k distance
        //so we will print the data of the node
        if(k == 0)
        {
            System.out.print(root.data + " ");
            return;
        }

        //check the left subtree
        printAllNodeAtKDistance(root.left,k-1);
        //check the right subtree
        printAllNodeAtKDistance(root.right,k-1);
    }


    public static int getBitcoinPriceInINR()
    {
        try {
            String urlStr = "https://api.coingecko.com/api/v3/simple/price?ids=bitcoin&vs_currencies=usd,inr,eur";

            HttpURLConnection con = (HttpURLConnection) new URL(urlStr).openConnection();
            con.setRequestMethod("GET");

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(con.getInputStream())
            );

            String response = br.readLine(); // API returns single line JSON
            br.close();

            // Extract INR value
            String key = "\"inr\":";
            int start = response.indexOf(key) + key.length();
            int end = response.indexOf(",", start);


            if (end == -1) {
                end = response.indexOf("}", start);
            }

            return Integer.parseInt(response.substring(start, end));

        } catch (Exception e) {
            return -1;
        }
    }

    // Convert number to words
    public static String convertToWords(int num) {
        if (num == 0) return "Zero";
        return convert(num).trim();
    }

    private static String convert(int num)
    {

        if (num < 20)
            return units[num];

        else if (num < 100)
            return tens[num / 10] + " " + units[num % 10];

        else if (num < 1000)
            return units[num / 100] + " Hundred " + convert(num % 100);

        else if (num < 100000)
            return convert(num / 1000) + " Thousand " + convert(num % 1000);

        else if (num < 10000000)
            return convert(num / 100000) + " Lakh " + convert(num % 100000);

        else
            return convert(num / 10000000) + " Crore " + convert(num % 10000000);
    }

    static String[] units = {
            "", "One", "Two", "Three", "Four", "Five", "Six",
            "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve",
            "Thirteen", "Fourteen", "Fifteen", "Sixteen",
            "Seventeen", "Eighteen", "Nineteen"
    };

    static String[] tens = {
            "", "", "Twenty", "Thirty", "Forty", "Fifty",
            "Sixty", "Seventy", "Eighty", "Ninety"
    };


    public static int dfs(char mat[][],boolean vis[][],int i,int j)
    {
        int m = mat.length;
        int n = mat[0].length;

        if(i < 0 || j < 0 || i >= m || j >= n || vis[i][j] || mat[i][j] == 'O')
        {
            return 0;
        }

        vis[i][j] = true;

        int dir[][] = {{-1,0},{1,0},{0,-1},{0,1},{-1,1},{1,0},{-1,-1},{1,1}};

        int count = 1;

        for(int k=0;k<8;k++)
        {
            int x = i + dir[k][0];
            int y = j + dir[k][1];

           count += dfs(mat,vis,x,y);
        }

        return count;
    }



    public static void main(String[] args)
    {
        //Question 1: Print all nodes at distance k from the root
        //creating a binary tree
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        int k = 2;
        System.out.println("Nodes at distance " + k + " from the root:");
        printAllNodeAtKDistance(root, k);


        //Question 2: Convert a number to words
        int number = getBitcoinPriceInINR();

        if (number != -1) {
            String words = convertToWords(number);
            System.out.println("\nBitcoin price in INR: " + number);
            System.out.println("In words: " + words);
        } else {
            System.out.println("\nFailed to fetch Bitcoin price in INR.");
        }


        //Question 3
        char mat[][] = {
                {'O', 'T', 'O', 'O'},
                {'O', 'T', 'O', 'T'},
                {'T', 'T', 'O', 'T'},
                {'O', 'T', 'O', 'T'}
        };

        boolean vis[][] = new boolean[mat.length][mat[0].length];

        for(int i=0;i<mat.length;i++)
        {
            for(int j=0;j<mat[0].length;j++)
            {
                if(mat[i][j] == 'T')
                {
                    int count = dfs(mat,vis,i,j);

                    if(count > 0)
                    {
                        System.out.print(count + ", ");
                    }
                }
            }
        }
    }
}