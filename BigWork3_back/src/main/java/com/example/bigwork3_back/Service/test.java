package com.example.bigwork3_back.Service;

import com.example.bigwork3_back.entity.Person;
import com.example.bigwork3_back.repository.SocialNetworkGraph;

import java.util.List;

public class test {
    public static void main(String[] args) {
        // 创建一个 SocialNetworkGraph 实例
        SocialNetworkGraph socialNetworkGraph = new SocialNetworkGraph();

        // 初始化社交网络（可以根据你的需求调整，例如提供自定义的测试数据）
        socialNetworkGraph.initializeSocialNetwork();

        // 输出初始化的亲密度矩阵
        System.out.println("Initial Intimacy Matrix:");
        socialNetworkGraph.printIntimacyMatrix();

        // 选择两个已知的人
        Person startPerson = socialNetworkGraph.findPersonByName("c");
        Person endPerson = socialNetworkGraph.findPersonByName("css");

        // 调用 getShortestPathByIntimacy 方法
        List<Person> shortestPath = socialNetworkGraph.getShortestPathByIntimacy(startPerson, endPerson);

        // 打印最短路径
        System.out.println("Shortest Path: " + shortestPath);
    }
}
