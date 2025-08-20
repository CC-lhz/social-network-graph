package com.example.bigwork3_back.Service;

import java.util.*;

import com.example.bigwork3_back.Service.util.CSVReader;
import com.example.bigwork3_back.Service.util.PersonFunctions;
import com.example.bigwork3_back.entity.Person;
import com.example.bigwork3_back.entity.Result;
import com.example.bigwork3_back.repository.SocialNetworkGraph;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

@Service
public class GraphServiceImpl {

    SocialNetworkGraph socialNetworkGraph = new SocialNetworkGraph();

    List<Person> people = socialNetworkGraph.getPeople();
    Double[][] intimacyMatrix = socialNetworkGraph.getIntimacyMatrix();

    public Result getGraphData() {
        // 定义返回的数据格式
        @AllArgsConstructor//全参构造函数
        @Data//给所有成员变量创造get set函数
        class Node {
            int id;
            Person person;
            double size;
            int category;
        }

        @AllArgsConstructor
        @Data
        class Link {
            int source;
            int target;
        }

        @AllArgsConstructor
        @Data
        class Category {
            String name;
        }

        @AllArgsConstructor
        @Data
        class TransformationData {
            List<Node> nodes;
            List<Link> links;
            List<Category> categories;
        }

        socialNetworkGraph.initializeSocialNetwork();

        // 获取所有的结点列表
        CSVReader csvReader = new CSVReader();
        PersonFunctions personFunctions = new PersonFunctions();
        String[][] data = csvReader.getData();
        Person[] persons = personFunctions.initPersonList(csvReader.getName(data));
//        AdjGraph<Person> graph = new AdjGraph<>(persons);
        for (String[] link : data) {
            socialNetworkGraph.addConnection(new Person(link[0]), new Person(link[1]), Double.parseDouble(link[2]));
        }
//        Person[] mappingNames = socialNetworkGraph.getNodes();
        Person[] mappingNames = socialNetworkGraph.getPeople().toArray(new Person[0]);
        List<Node> nodes = new ArrayList<>();
        for (int i = 0; i < mappingNames.length; i++) {
            // 获取结点的大小（结点的度）放入下方构造函数第三个参数中
//            int size=socialNetworkGraph.getNodeDegree(Arrays.toString(mappingNames));
            int size = socialNetworkGraph.getNodeDegree(mappingNames[i]);

            nodes.add(new Node(i, mappingNames[i], size*2, 0));

        }
        // 获取所有的边列表
        List<SocialNetworkGraph.Edge> edges = socialNetworkGraph.getAllEdges();

// 创建一个新的ArrayList来存储Link对象
        List<Link> links = new ArrayList<>();

// 遍历Edge列表，并将其转换为Link对象
        for (SocialNetworkGraph.Edge edge : edges) {
            int source = socialNetworkGraph.getIndex(edge.getPerson1());
            int target = socialNetworkGraph.getIndex(edge.getPerson2());
            links.add(new Link(source, target));
        }

        // 种类
        List<Category> categories = new ArrayList<>();

        categories.add(new Category("A"));
        return Result.ok(new TransformationData(nodes, links, categories));
    }


    public String getShortestPath(String name1, String name2) {
        // 创建一个 SocialNetworkGraph 实例
        SocialNetworkGraph socialNetworkGraph = new SocialNetworkGraph();

        // 初始化社交网络（可以根据你的需求调整，例如提供自定义的测试数据）
        socialNetworkGraph.initializeSocialNetwork();
        // 选择两个已知的人
        Person startPerson = socialNetworkGraph.findPersonByName(name1);
        Person endPerson = socialNetworkGraph.findPersonByName(name2);

        // 调用 getShortestPathByIntimacy 方法
        List<Person> shortestPath = socialNetworkGraph.getShortestPathByIntimacy(startPerson, endPerson);
        if(shortestPath!=null) {
            return "Shortest Path: " + shortestPath;
        }
        return "路径不存在";
    }

    public String getPeopleNearby(String name,String radius){
        SocialNetworkGraph socialNetworkGraph=new SocialNetworkGraph();

        socialNetworkGraph.initializeSocialNetwork();

        List<Person> nearbyPeople=socialNetworkGraph.getPeopleNearby(name,Double.parseDouble(radius));

        return "附近的可联系人："+nearbyPeople;
    }
}
