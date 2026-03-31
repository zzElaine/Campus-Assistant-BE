package org.example.controller;

import org.example.pojo.LostFound;
import org.example.pojo.Result;
import org.example.service.LostFoundService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//java.util.List;

@CrossOrigin(origins = "http://localhost:8080")
@RequestMapping("/lost-found")//将路径抽取到这里
@RestController//当前是一个请求处理类
public class LostFoundController {
    @Autowired
    private LostFoundService lostfoundService;
    @GetMapping()
    public Result list()
    {
        System.out.println("查询失物招领列表");
        List<LostFound> lostfoundList =lostfoundService.findAll();
        return  Result.success(lostfoundList);
    }

    @PatchMapping()
    public Result update(@RequestBody LostFound lostfound){
        System.out.println("修改失物招领信息: " + lostfound);
        lostfoundService.update(lostfound);
        return Result.success();
    }

    @GetMapping("/search")
    public Result searchGuaxiang(
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "categoryCode", required = false) Integer categoryCode)
            {
                List<LostFound> lostfound = lostfoundService.search(name, categoryCode);
                return Result.success(lostfound);
            }

    @PostMapping()
    public Result add(@RequestBody LostFound lostfound){
        System.out.println("添加失物招领信息: " + lostfound);
        lostfoundService.add(lostfound);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    //@PathVariable 注解会将 URL 中的 id 提取出来并赋值给参数 id
    public Result delete(@PathVariable Integer id){
        System.out.println("删除失物招领信息: " + id);
        lostfoundService.delete(id);
        return Result.success();
    }


}