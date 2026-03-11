import java.util.*;

/*
 Hash Table Based System Design Problems
 Demonstrates 10 real-world applications of Hash Tables
*/

public class HashProblemsDemo {

    public static void main(String[] args) {

        System.out.println("---- Problem 1: Username Checker ----");
        UsernameChecker p1 = new UsernameChecker();
        p1.demo();

        System.out.println("\n---- Problem 2: Flash Sale Inventory ----");
        FlashSaleInventory p2 = new FlashSaleInventory();
        p2.demo();

        System.out.println("\n---- Problem 3: DNS Cache ----");
        DNSCache p3 = new DNSCache();
        p3.demo();

        System.out.println("\n---- Problem 4: Plagiarism Detector ----");
        PlagiarismDetector p4 = new PlagiarismDetector();
        p4.demo();

        System.out.println("\n---- Problem 5: Website Analytics ----");
        WebsiteAnalytics p5 = new WebsiteAnalytics();
        p5.demo();

        System.out.println("\n---- Problem 6: API Rate Limiter ----");
        RateLimiter p6 = new RateLimiter();
        p6.demo();

        System.out.println("\n---- Problem 7: Autocomplete System ----");
        AutocompleteSystem p7 = new AutocompleteSystem();
        p7.demo();

        System.out.println("\n---- Problem 8: Parking Lot System ----");
        ParkingLotSystem p8 = new ParkingLotSystem();
        p8.demo();

        System.out.println("\n---- Problem 9: Two Sum Fraud Detection ----");
        TwoSumFraudDetector p9 = new TwoSumFraudDetector();
        p9.demo();

        System.out.println("\n---- Problem 10: Multi Level Cache ----");
        MultiLevelCache p10 = new MultiLevelCache();
        p10.demo();
    }
}

class UsernameChecker {

    HashMap<String,Integer> users = new HashMap<>();
    HashMap<String,Integer> attempts = new HashMap<>();

    void demo() {

        users.put("john_doe",1);
        users.put("admin",2);

        check("john_doe");
        check("jane_smith");

        System.out.println("Most attempted: " + getMostAttempted());
    }

    void check(String username){

        attempts.put(username, attempts.getOrDefault(username,0)+1);

        if(users.containsKey(username))
            System.out.println(username + " → taken");
        else
            System.out.println(username + " → available");
    }

    String getMostAttempted(){

        int max=0;
        String res="";

        for(String u: attempts.keySet()){
            if(attempts.get(u)>max){
                max=attempts.get(u);
                res=u;
            }
        }

        return res;
    }
}

class FlashSaleInventory {

    HashMap<String,Integer> stock = new HashMap<>();

    void demo(){

        stock.put("IPHONE15",3);

        purchase("IPHONE15",101);
        purchase("IPHONE15",102);
        purchase("IPHONE15",103);
        purchase("IPHONE15",104);
    }

    void purchase(String product,int user){

        int s = stock.getOrDefault(product,0);

        if(s>0){
            stock.put(product,s-1);
            System.out.println("User "+user+" purchased. Remaining "+(s-1));
        }
        else
            System.out.println("User "+user+" added to waiting list");
    }
}

class DNSCache {

    HashMap<String,String> cache = new HashMap<>();

    void demo(){

        resolve("google.com");
        resolve("google.com");
    }

    void resolve(String domain){

        if(cache.containsKey(domain))
            System.out.println("Cache HIT → "+cache.get(domain));
        else{
            String ip="172.217.14.206";
            cache.put(domain,ip);
            System.out.println("Cache MISS → "+ip);
        }
    }
}

class PlagiarismDetector {

    HashMap<String,Integer> ngrams = new HashMap<>();

    void demo(){

        String doc="this is a sample document for plagiarism detection";

        String[] words = doc.split(" ");

        for(int i=0;i<words.length-2;i++){

            String gram = words[i]+" "+words[i+1]+" "+words[i+2];

            ngrams.put(gram, ngrams.getOrDefault(gram,0)+1);
        }

        System.out.println("Extracted "+ngrams.size()+" n-grams");
    }
}

class WebsiteAnalytics {

    HashMap<String,Integer> pageViews = new HashMap<>();

    void demo(){

        visit("/home");
        visit("/news");
        visit("/home");

        System.out.println(pageViews);
    }

    void visit(String page){

        pageViews.put(page,pageViews.getOrDefault(page,0)+1);
    }
}

class RateLimiter {

    HashMap<String,Integer> requests = new HashMap<>();

    int LIMIT=3;

    void demo(){

        check("client1");
        check("client1");
        check("client1");
        check("client1");
    }

    void check(String client){

        int used = requests.getOrDefault(client,0);

        if(used<LIMIT){
            requests.put(client,used+1);
            System.out.println("Allowed ("+(LIMIT-used-1)+" remaining)");
        }
        else
            System.out.println("Denied - limit exceeded");
    }
}

class AutocompleteSystem {

    HashMap<String,Integer> queries = new HashMap<>();

    void demo(){

        queries.put("java tutorial",100);
        queries.put("javascript",90);
        queries.put("java download",50);

        search("jav");
    }

    void search(String prefix){

        for(String q:queries.keySet())
            if(q.startsWith(prefix))
                System.out.println(q);
    }
}

class ParkingLotSystem {

    String[] parking = new String[10];

    void demo(){

        park("ABC123");
        park("XYZ999");
    }

    void park(String plate){

        int index = Math.abs(plate.hashCode())%parking.length;

        while(parking[index]!=null)
            index=(index+1)%parking.length;

        parking[index]=plate;

        System.out.println(plate+" parked at "+index);
    }
}

class TwoSumFraudDetector {

    void demo(){

        int[] arr={500,300,200};
        int target=500;

        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<arr.length;i++){

            int comp=target-arr[i];

            if(map.containsKey(comp))
                System.out.println("Pair found "+arr[i]+" + "+comp);

            map.put(arr[i],i);
        }
    }
}

class MultiLevelCache {

    HashMap<String,String> L1=new HashMap<>();
    HashMap<String,String> L2=new HashMap<>();

    void demo(){

        getVideo("video1");
        getVideo("video1");
    }

    void getVideo(String id){

        if(L1.containsKey(id))
            System.out.println("L1 HIT");
        else if(L2.containsKey(id)){
            System.out.println("L2 HIT → promoted to L1");
            L1.put(id,L2.get(id));
        }
        else{
            System.out.println("DB HIT → added to L2");
            L2.put(id,"data");
        }
    }
}
