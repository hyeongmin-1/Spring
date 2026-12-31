package com.example.blue;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
//import lombok.Setter;

@RequiredArgsConstructor
@Getter
//@Setter

//@REquiredArgsConstructor 필수 매개변수 생성자 사용시
public class HelloLombok {
    private final String hello;
    private final int lombok;

    public static void main(String[] args){
        HelloLombok helloLombok = new HelloLombok("헬로", 5);
        System.out.println(helloLombok.getHello());
        System.out.println(helloLombok.getLombok());
    }
    
    //@Getter @Setter 사용시
    /*public static void main(String[] args){
        HelloLombok helloLombok = new HelloLombok();
        helloLombok.setHello("헬로");
        helloLombok.setLombok(5);

        System.out.println(helloLombok.getHello());
        System.out.println(helloLombok.getLombok());
    }*/

    /* 만약 lombok의 @Getter @Setter를 사용하지 않는다면
    이런식으로 필드 값을 하드코딩 해주어야함
    public String getHello(){
        return hello;
    }    
    public String getLombok(){
        return lombok;
    }
    public void setHello(String hello){
        this.hello = hello;
    }
    public void setLombok(int lombok){
        this.lombok = lombok;
    }*/
}
