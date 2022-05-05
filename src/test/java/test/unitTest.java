package test;

import com.shangc.project.dao.UserMapper;
import com.shangc.project.entity.User;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@SpringBootTest(classes = unitTest.class)
public class unitTest {

    //@Test
    public void testMybatis() throws IOException {
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(Resources.getResourceAsStream("mybatis/mybatis-config.xml"));
        UserMapper userMapper = sqlSessionFactory.openSession().getMapper(UserMapper.class);
        List<User> list = userMapper.getUserList();
        for (User user:list){
            System.out.println(user.getUserId());
        }
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CompletableFuture<String> stringFuture = CompletableFuture.supplyAsync(()-> test());
        System.out.println(stringFuture.get());
        System.out.println(stringFuture.get());
    }


    public static String test(){
       return "ssssss";
    }
}
