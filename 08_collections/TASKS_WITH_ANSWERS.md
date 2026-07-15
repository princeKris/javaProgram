# Java Collections Tasks With Answers

## 1. Route ArrayList

```java
import java.util.ArrayList;

public class RouteList {
    public static void main(String[] args) {
        ArrayList<String> routes = new ArrayList<>();
        routes.add("North");
        routes.add("South");
        routes.add("East");

        System.out.println(routes.get(1));
    }
}
```

## 2. Platform TreeSet

```java
import java.util.TreeSet;

public class PlatformSet {
    public static void main(String[] args) {
        TreeSet<Integer> platforms = new TreeSet<>();
        platforms.add(4);
        platforms.add(2);
        platforms.add(4);
        platforms.add(1);

        System.out.println(platforms);
    }
}
```

## 3. Station HashMap

```java
import java.util.HashMap;

public class StationMap {
    public static void main(String[] args) {
        HashMap<String, String> stations = new HashMap<>();
        stations.put("CMBT", "Bus Hub");
        stations.put("AIR", "Airport");

        System.out.println(stations.get("AIR"));
    }
}
```

## 4. Passenger Queue

```java
import java.util.LinkedList;
import java.util.Queue;

public class PassengerQueue {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();
        queue.offer("PassengerA");
        queue.offer("PassengerB");

        System.out.println("Serving " + queue.poll());
    }
}
```

