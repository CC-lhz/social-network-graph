package com.example.bigwork3_back.controller;



import com.example.bigwork3_back.Service.GraphServiceImpl;
import com.example.bigwork3_back.Service.IGraphService;
import com.example.bigwork3_back.entity.Result;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/graph")
public class GraphController {

    @Resource
    private GraphServiceImpl graphService;

    @RequestMapping("/data")
    public Result getGraphData() {
        return graphService.getGraphData();
    }

    @RequestMapping("/shortest-path")
    public String getShortestPath(@RequestParam("node1") String name1, @RequestParam("node2") String name2) {
        return graphService.getShortestPath(name1,name2);
    }

    @RequestMapping("/nearbyPeople")
    public String getPeopleNearby(@RequestParam("name") String name,@RequestParam("radius") String radius){
        return graphService.getPeopleNearby(name,radius);
    }
}
