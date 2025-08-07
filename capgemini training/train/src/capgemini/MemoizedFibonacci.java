package capgemini;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class MemoizedFibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
	        System.out.print("Enter n: ");
	        int n = sc.nextInt();

	        Map<Integer, Long> cache = new ConcurrentHashMap<>();
	        
	        Function<Integer, Long> fib = new Function<>() {
	            @Override
	            public Long apply(Integer num) {
	                if (num <= 1) return (long) num;
	                return cache.computeIfAbsent(num, k -> this.apply(k - 1) + this.apply(k - 2));
	            }
	        };

	        System.out.println("Fib(" + n + "): " + fib.apply(n));
	}

}
