import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();

        Map<Integer, Integer> freq = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int topic = scanner.nextInt();
            freq.put(topic, freq.getOrDefault(topic, 0) + 1);
        }

        List<int[]> list = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            list.add(new int[]{entry.getKey(), entry.getValue()});
        }
        list.sort((a, b) -> b[1] - a[1]);

        List<Integer> result = new ArrayList<>();

        int different = Math.min(k, list.size());
        for (int i = 0; i < different; i++) {
            result.add(list.get(i)[0]);
            list.get(i)[1]--;
        }

        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> b[1] - a[1]);
        for (int[] item : list) {
            if (item[1] > 0) {
                heap.offer(item);
            }
        }

        while (result.size() < k && !heap.isEmpty()) {
            int[] item = heap.poll();
            result.add(item[0]);
            item[1]--;
            if (item[1] > 0) {
                heap.offer(item);
            }
        }

        Collections.sort(result);

        for (int i = 0; i < result.size(); i++) {
            System.out.print(result.get(i));
            if (i < result.size() - 1) System.out.print(" ");
        }
    }
}