package org.example.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.example.pojo.LostFound;

import java.util.List;

@Mapper
public interface LostFoundMapper {
    //获取整个数据表、
    //按更新时间排序
    @Select("select * from lost_found.lost_found order by update_time desc")
    List<LostFound> findAll();

    @Update("update lost_found.lost_found set name=#{name},category_code=#{categoryCode},description=#{description},contact=#{contact},location=#{location},lost_time=#{lostTime},update_time=#{updateTime} where id=#{id} ")
    void update(LostFound lostfound);

    @Select(
            "select * from lost_found.lost_found " +
                    "where (#{name} is null or #{name} = '' or name like concat('%',#{name},'%')) " +
                    "and (#{categoryCode} is null or category_code = #{categoryCode}) " +
                    "order by update_time desc"
    )
    List<LostFound> search(
            @Param("name") String name,
            @Param("categoryCode") Integer categoryCode
    );


    @Update("insert into lost_found.lost_found(name,type,category_code,description,contact,location,lost_time,update_time,user_id) values(#{name},#{type},#{categoryCode},#{description},#{contact},#{location},#{lostTime},#{updateTime},#{userId})")
    void add(LostFound lostfound);

    @Update("delete from lost_found.lost_found where id=#{id}")
    void delete(Integer id);
    //多表查询
//    @Select("""
//    SELECT g.*,
//           sg.binary_val AS shang_gua_binary,
//           xg.binary_val AS xia_gua_binary
//    FROM bagua.guaxiang g
//    LEFT JOIN bagua.bagua_base sg
//           ON g.shang_gua_name = sg.gua_name
//          AND sg.pos = 'upper'
//    LEFT JOIN bagua.bagua_base xg
//           ON g.xia_gua_name = xg.gua_name
//          AND xg.pos = 'lower'
//    """)
//    List<Guaxiang> findAll();
//

//
//    @Select(
//            "select * from bagua.guaxiang " +
//                    "where (#{id} is null or id = #{id}) " +
//                    "and (#{guaName} is null or gua_name like concat('%', #{guaName}, '%')) " +
//                    "and (#{shortName} is null or short_name like concat('%', #{shortName}, '%')) " +
//                    "and (#{status} is null or status = #{status}) " +
//                    "order by update_time desc"
//    )
//    List<Guaxiang> search(
//            @Param("id") String id,
//            @Param("guaName") String guaName,
//            @Param("shortName") String shortName,
//            @Param("status") Integer status
//    );
}