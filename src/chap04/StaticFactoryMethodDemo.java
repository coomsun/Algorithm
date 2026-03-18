package chap04;

public class StaticFactoryMethodDemo {
    public static void main(String[] args) {

    }
    public static Result queryStudentByID(int id){
        if(id<0){
            return new Result(1,"id不能小于0",null);
        }
        Student student = new Student("小帅","男");
        return new Result(0,"查询成功",student);

    }
    public static Result deleteByID(int id){
        if(id<0){
            return new Result(1,"id不能小于0",null);
        }
        return new Result(0,"删除成功",null);
    }


}
