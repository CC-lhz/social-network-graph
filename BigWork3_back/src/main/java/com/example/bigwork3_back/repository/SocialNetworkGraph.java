package com.example.bigwork3_back.repository;

import com.example.bigwork3_back.Service.util.CSVReader;
import com.example.bigwork3_back.entity.Person;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class SocialNetworkGraph {
    List<Person> people;
    private Double[][] intimacyMatrix;

    private List<Edge> edges = new ArrayList<>();
    private static final int EARTH_RADIUS = 6371 * 1000;

    public SocialNetworkGraph() {
        this.people = new ArrayList<>();
    }

    // 内部类表示边
    public static class Edge {
        private final Person person1;
        private final Person person2;
        private final double intimacy;

        public Edge(Person person1, Person person2, double intimacy) {
            this.person1 = person1;
            this.person2 = person2;
            this.intimacy = intimacy;
        }

        public Person getPerson1() {
            return person1;
        }

        public Person getPerson2() {
            return person2;
        }

        public double getIntimacy() {
            return intimacy;
        }
    }

    public int getIndex(Person person) {
        return people.indexOf(person);
    }

    public List<Edge> getEdgesForShortestPath(List<Person> shortestPath) {
        List<Edge> edgesForShortestPath = new ArrayList<>();

        for (int i = 0; i < shortestPath.size() - 1; i++) {
            Person currentPerson = shortestPath.get(i);
            Person nextPerson = shortestPath.get(i + 1);

            Edge edge = getEdgeBetweenPeople(currentPerson, nextPerson);
            if (edge != null) {
                edgesForShortestPath.add(edge);
            }
        }

        return edgesForShortestPath;
    }

    public Edge getEdgeBetweenPeople(Person person1, Person person2) {
        // 遍历边列表，查找连接指定两个人的边
        for (Edge edge : edges) {
            if ((edge.getPerson1().equals(person1) && edge.getPerson2().equals(person2)) ||
                    (edge.getPerson1().equals(person2) && edge.getPerson2().equals(person1))) {
                return edge;
            }
        }
        return null; // 如果没有找到连接两个人的边，返回 null
    }


    public List<Person> getPeople() {
        return people;
    }

    public Double[][] getIntimacyMatrix() {
        return intimacyMatrix;
    }

    // 添加人
    public void addPerson(Person person) {
        if (!people.contains(person)) {
            people.add(person);
            updateIntimacyMatrix();
        }
    }

    // 添加联系，并指定权重（亲密度）
    public void addConnection(Person person1, Person person2, double intimacy) {
        int index1 = people.indexOf(person1);
        int index2 = people.indexOf(person2);

        if (index1 != -1 && index2 != -1) {
            intimacyMatrix[index1][index2] = intimacy;
            intimacyMatrix[index2][index1] = intimacy;
        }
    }

    // 返回所有边的列表
    public List<Edge> getAllEdges() {
        List<Edge> edges = new ArrayList<>();

        for (int i = 0; i < people.size(); i++) {
            for (int j = i + 1; j < people.size(); j++) {
                if (intimacyMatrix[i][j] != null) {
                    edges.add(new Edge(people.get(i), people.get(j), intimacyMatrix[i][j]));
                }
            }
        }

        return edges;
    }

    // 获取某人的朋友列表及权重（亲密度）
    public List<Person> getFriends(Person person) {
        int index = people.indexOf(person);
        List<Person> friends = new ArrayList<>();

        if (index != -1) {
            for (int i = 0; i < people.size(); i++) {
                // 添加空值检查
                if (intimacyMatrix[index][i] != null && intimacyMatrix[index][i] > 0) {
                    Person friend = people.get(i);
                    friends.add(friend);
                }
            }
        }

        return friends;
    }


    // 获取节点的度
    public int getNodeDegree(Person person) {
        int index = people.indexOf(person);
        int degree = 0;
        if (index != -1) {
            for (int i = 0; i < people.size(); i++) {
                if (intimacyMatrix[index][i] != null && intimacyMatrix[index][i] > 0) {
                    degree++;
                }
            }
        }
        return degree;
    }


    public int getNodeDegree(String name) {
        Person person = findPersonByName(name);
        int index = people.indexOf(person);
        int degree = 0;
        if (index != -1) {
            for (int i = 0; i < people.size(); i++) {
                if (intimacyMatrix[index][i] > 0) {
                    degree++;
                }
            }
        }
        return degree;
    }

    // 获取在指定半径范围内的附近人
    public List<Person> getPeopleNearby(Person targetPerson, Double radius) {
        List<Person> nearbyPeople = new ArrayList<>();
        int targetIndex = people.indexOf(targetPerson);

        for (int i = 0; i < people.size(); i++) {
            if (i != targetIndex && isWithinRadius(targetIndex, i, radius)) {
                nearbyPeople.add(people.get(i));
            }
        }

        return nearbyPeople;
    }

    public List<Person> getPeopleNearby(String name, Double radius) {
        Person targetPersonperson = findPersonByName(name);
        List<Person> nearbyPeople = new ArrayList<>();
        int targetIndex = people.indexOf(targetPersonperson);

        for (int i = 0; i < people.size(); i++) {
            if (i != targetIndex && isWithinRadius(targetIndex, i, radius)) {
                nearbyPeople.add(people.get(i));
            }
        }

        return nearbyPeople;
    }

    // 检查一个人是否在指定半径范围内
    private boolean isWithinRadius(int targetIndex, int otherIndex, Double radius) {
        Double distance = calculateDistance(targetIndex, otherIndex);
        return distance <= radius;
    }

    // 计算两个人之间的距离
    private Double calculateDistance(int index1, int index2) {
        Person person1 = people.get(index1);
        Person person2 = people.get(index2);
        double distance = calculateDistance(person1.longitude, person1.latitude, person2.longitude, person2.latitude);
        System.out.println("Distance between " + person1.name + " and " + person2.name + ": " + distance);
        return calculateDistance(person1.longitude, person1.latitude, person2.longitude, person2.latitude);
    }

    //经纬距离公式
    private Double calculateDistance(Double longitude1, Double latitude1, Double longitude2, Double latitude2) {
        double radLat1 = rad(latitude1);
        double radLat2 = rad(latitude2);
        double a = radLat1 - radLat2;
        double b = rad(longitude1) - rad(longitude2);
        double s = 2 * Math.asin(Math.sqrt(Math.pow(Math.sin(a / 2), 2) + Math.cos(radLat1) * Math.cos(radLat2) * Math.pow(Math.sin(b / 2), 2)));
        s = s * EARTH_RADIUS;
        s = (double) Math.round(s * 10000) / 10000;
        return s;
    }

    private static Double rad(Double d) {
        return d * Math.PI / 180.0;
    }

    // 通过姓名查找人
    public Person findPersonByName(String name) {
        for (Person person : people) {
            if (person.name.equals(name)) {
                return person;
            }
        }
        return null; // 如果未找到对应姓名的人，返回null
    }

    // 更新邻接矩阵和权重矩阵
    private void updateIntimacyMatrix() {
        int size = people.size();
        Double[][] newIntimacyMatrix = new Double[size][size];

        if (intimacyMatrix != null) {
            for (int i = 0; i < size - 1; i++) {
                System.arraycopy(intimacyMatrix[i], 0, newIntimacyMatrix[i], 0, size - 1);
            }
        }

        intimacyMatrix = newIntimacyMatrix;
    }


    // 最短路径算法（BFS）
    public List<Person> getShortestPathByNumber(Person start, Person end) {
        int startIndex = people.indexOf(start);
        int endIndex = people.indexOf(end);

        if (startIndex == -1 || endIndex == -1) {
            return Collections.emptyList();
        }

        int[] parentArray = new int[people.size()];
        Arrays.fill(parentArray, -1); // 初始化父节点数组，-1 表示没有父节点
        boolean[] visited = new boolean[people.size()];

        Queue<Person> queue = new LinkedList<>();
        queue.add(start);
        visited[startIndex] = true;

        while (!queue.isEmpty()) {
            Person currentPerson = queue.poll();
            int currentIndex = people.indexOf(currentPerson);

            for (int i = 0; i < people.size(); i++) {
                if (!visited[i] && intimacyMatrix[currentIndex][i] > 0) {
                    queue.add(people.get(i));
                    visited[i] = true;
                    parentArray[i] = currentIndex;

                    if (people.get(i).equals(end)) {
                        // 找到最短路径，构建路径列表
                        List<Person> path = reconstructPathForBfs(startIndex, endIndex, parentArray);
                        return path;
                    }
                }
            }
        }

        // 如果没有找到路径，返回空列表
        return Collections.emptyList();
    }

    // helper：重构最短路径
    private List<Person> reconstructPathForBfs(int startIndex, int endIndex, int[] parentArray) {
        List<Person> path = new ArrayList<>();
        int current = endIndex;

        while (current != -1) {
            path.add(people.get(current));
            current = parentArray[current];
        }

        Collections.reverse(path);
        return path;
    }

    // 最短路径算法（Dijkstra）
    public List<Person> getShortestPathByIntimacy(Person start, Person end) {
        int startIndex = people.indexOf(start);
        int endIndex = people.indexOf(end);

        if (startIndex == -1 || endIndex == -1) {
            return Collections.emptyList();
        }

        int size = people.size();
        int[] parentArray = new int[size];
        Arrays.fill(parentArray, -1); // 初始化父节点数组，-1 表示没有父节点
        boolean[] visited = new boolean[size];
        double[] distances = new double[size];

        // 初始化距离数组
        Arrays.fill(distances, Double.MAX_VALUE);
        distances[startIndex] = 0;

        // 使用 TreeSet 代替 PriorityQueue，因为 TreeSet 不支持 null 元素
        TreeSet<Integer> queue = new TreeSet<>(Comparator.comparingDouble(index -> distances[index]));
        queue.add(startIndex);

        while (!queue.isEmpty()) {
            int current = queue.pollFirst();
            visited[current] = true;

            for (int i = 0; i < size; i++) {
                if (!visited[i] && intimacyMatrix[current][i] != null && intimacyMatrix[current][i] > 0) {
                    double newDistance = distances[current] + intimacyMatrix[current][i];

                    if (newDistance < distances[i]) {
                        queue.remove(i);  // 从队列中移除
                        distances[i] = newDistance;
                        parentArray[i] = current;
                        queue.add(i);  // 重新加入队列
                    }
                }
            }
        }

        // 找到最短路径，构建路径列表
        return reconstructPathForDijkstra(startIndex, endIndex, parentArray);
    }

    // helper：重构最短路径
    private List<Person> reconstructPathForDijkstra(int startIndex, int endIndex, int[] parentArray) {
        List<Person> path = new ArrayList<>();
        int current = endIndex;

        while (current != -1) {
            path.add(people.get(current));
            current = parentArray[current];
        }

        Collections.reverse(path);
        return path;
    }


    // 通过最少联系人的方法查找两人之间的联系
    public List<Person> getShortestPathByNames(String name1, String name2) {
        Person person1 = findPersonByName(name1);
        Person person2 = findPersonByName(name2);

        if (person1 != null && person2 != null) {
            return getShortestPathByNumber(person1, person2);
        }

        return Collections.emptyList(); // 如果有一个或两个人不存在，返回空列表表示未找到联系方式
    }

    // 通过结点的度判断此人的社交地位
    public void getPopularByDegree(String name) {
        Person person = findPersonByName(name);

        if (getNodeDegree(person) <= 2) {
            System.out.print("边缘人物");
        }

        if (getNodeDegree(person) > 2 && getNodeDegree(person) <= 5) {
            System.out.print("活跃人物");
        }

        if (getNodeDegree(person) > 5) {
            System.out.print("核心人物");
        }
    }


    public void printIntimacyMatrix() {
        for (Double[] row : intimacyMatrix) {
            for (Double value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }

    // 初始化社交网络
    public void initializeSocialNetwork() {
        CSVReader csvReader = new CSVReader();
        String[][] data = csvReader.getData();
        String[] names = csvReader.getName(data);

        // 添加人到社交网络
        for (String name : names) {
            Person person = new Person(name, generateRandomNumber(), generateRandomNumber()*2);
            addPerson(person);
        }

        // 初始化关系矩阵
        initializeIntimacyMatrix();

        // 添加联系到社交网络
        for (String[] connection : data) {
            String name1 = connection[0];
            String name2 = connection[1];
            double intimacy = Double.parseDouble(connection[2]);

            Person person1 = findPersonByName(name1);
            Person person2 = findPersonByName(name2);

            if (person1 != null && person2 != null) {
                addConnection(person1, person2, intimacy);
            }
        }
    }

    private void initializeIntimacyMatrix() {
        // 初始化 intimacyMatrix，假设 people 是社交网络中所有人的列表
        intimacyMatrix = new Double[people.size()][people.size()];
        for (int i = 0; i < people.size(); i++) {
            for (int j = 0; j < people.size(); j++) {
                intimacyMatrix[i][j] = null;  // 初始化为0
            }
        }
    }


    //查找交际圈
    public List<Person> getSocialCircle(String name) {
        Person targetPerson = findPersonByName(name); // 根据姓名查找目标人

        if (targetPerson != null) { // 如果目标人存在
            List<Person> socialCircle = new ArrayList<>(); // 创建一个空的交际圈列表
            int targetIndex = people.indexOf(targetPerson); // 获取目标人在人员列表中的索引

            for (int i = 0; i < people.size(); i++) { // 遍历人员列表
                if (i != targetIndex && intimacyMatrix[targetIndex][i] != null && intimacyMatrix[targetIndex][i] > 0) {
                    // 如果当前人员不是目标人且目标人与当前人员的亲密度不为空且大于0
                    socialCircle.add(people.get(i)); // 将当前人员添加到交际圈列表中
                }
            }

            return socialCircle; // 返回交际圈列表
        }

        return Collections.emptyList(); // 如果目标人不存在，返回空列表表示未找到交际圈
    }


    public static double generateRandomNumber() {
        Random random = new Random();
        return random.nextDouble() * (10.0 - (-10.0)) + (-10.0); // 修改为-10到10之间的随机浮点数
    }
}
