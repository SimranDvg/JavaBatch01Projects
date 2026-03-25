package CollectionFramwork.Map;


import java.math.BigInteger;
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDemo
{
    public static void main(String[] args) {

        Map<String, Long> cdet = new LinkedHashMap();
        cdet.put("Joy",8755567890l);
        cdet.put("Jane",8755567790l);
        cdet.put("Emily",87455567790l);
        cdet.put("Mary",8755567790l);

        System.out.println(cdet);
    }
}
