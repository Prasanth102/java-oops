// public class mani{

//     String name ;
//     int rollnum;
//     public void display(){
//         System.out.println(name);
//         System.out.println(rollnum);
//     }

 
//  class main {
//     public static void main(String[]args)
//     {
//             mani prasanth=new mani();
//                 prasanth.name="prasanth";
//                 prasanth.rollnum=41;
//                 prasanth.display();

//         mani ajith =new mani();
//         ajith.name="kumaran";
//         ajith.rollnum=71;
//         ajith.display();
//     } 
//  }


//  class mani{

//     String name ;
//     int rollnum;
//     public void display(){
//         System.out.println(name);
//         System.out.println(rollnum);
//     }
//     public void setvalues(String deva,int num){
//         name =str;
//         rollnum=num;

//     }

//  }
 
//  class main {
//     public static void main(String[]args)
//     {
//                 mani prasanth=new mani();
//                 prasanth.setvalues("prasanth");
//                 prasanth.setvalues=41;
//                 prasanth.display();
//     }
//  }

// access modifiers

// class mani{

//     String name ;
//     int rollnum;
//     public void display(){
//         System.out.println(name);
//         System.out.println(rollnum);
//     }
//     public void setvalues(String deva,int num){
//         name =str;
//         rollnum=num;

//     }

//  }
 
//  class main {
//     public static void main(String[]args)
//     {
//                 mani prasanth=new mani();
//                 prasanth.setvalues("prasanth");
//                 prasanth.setvalues=41;
//                 prasanth.display();
//     }
//  }


// import java.util.*;
// class oops{
//     public static void main(String args[]){
//         oops2 obj=new oops2();
//         obj.hello();

//     }
// } class oops2{
//     void hello(){
//         System.out.println("hello world");
//     }
// }



// import java.util.*;
// class oops{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int arr[]=new int [n];
//         for (int i=0;i<n;i++){
//             arr[i]=sc.nextInt();
//         }dup(arr);
//     }
//     static void dup(int arr[]){
//         for(int i=0;i<n;i++){
//             int c=0;
//             for (int j=0;j<n;j++){
//                 if(arr[i]==arr[j]){
//                     c++;
//                 }
//             }
//             if(c>1){
//                 System.out.println("duplicate");
//                 f=1;
//                 break;
//             }
//         }
//     }if(f==0){
//         System.out.println("not duplicate");
//     }
// }
   

// constructor



// import java.util.*;
// class oops{
//     oops2(){//default contructor;
//             System.out.println("hello world ");
//     }
//     public static void main(String args[]){
//         oops2 obj=new oops2();

//     }
// }


// import java.util.*;
// class oops{
//     String name;
//     int n;
//     oops(){
//         name ="ktm";golbel variable
//         n=100;

//     }
//     void display(){
//         System.out.println("Name="+name );
//         System.out.println("price="+n);
//     }

//     public static void main(String args[]) 
//     {
//         oops obj=new oops();
//         obj.display();

//     }

// }


// // access MODIFIERS
// // public,producted,default,private;
// import java.util.*;
// class oops{
//     public String name="hlo java";
//     protected int num=100;
//     private int age=65;
//     int Sal=1000000;
//     public static void main(String args[]){
//         oops obj=new oops();
//         System.out.println("name="+obj.name);
//         System.out.println("num=="+obj.num);
//         System.out.println("age=="+obj.age);
//         System.out.println("sal=="+obj.Sal);

//     }
// }



// access MODIFIERS
// public,producted,default,private;
// import java.util.*;
// class oops{
//     public static void main(String args[]){
//         oops1 obj=new oops1();
//         System.out.println("name="+obj.name);
//         System.out.println("num=="+obj.num);
//         System.out.println("age=="+obj.age);
//         System.out.println("sal=="+obj.Sal);

//     }
// }class oops1{
//     public String name="hlo java";
//        protected int num=100;
//        private int age=65;
//        int Sal=1000000;
// }

// import java.util.*;
// class oops {
//     String name;
//     int n;
//     oops(String name,int n){
//         // this.name=name;diffrent b/w
//         // this.n=n;

//     }void dispaly(){
//         System.out.println("name ="+name+"age"+n);
//     }
// public static void main(String args[]){
//     oops obj=new oops("java",1000);
//     obj.dispaly();

// }

// }


//  5. Encapsulation\\he will hide the private date ;


// import java.util.*;
// class oops{
//     public static void main(String args[]){
//         oops2 obj=new oops2();
//         obj.setName("java");
//         System.out.println(obj.getName());
//         obj.setsal(000000000);
//         System.out.println(obj.getsal());


//     }
// }
// class oops2{
//     private String name ;
//     private int sal ;
//     // private int  age ;
//     void setName(String Name ){
//         this.name=name;
//     }String getName (){
//     return name;
// }
// void setsal(int sal){
//     this.sal=sal;
// }int getsal(){
//     return sal;
// }
// }


// import java.util.*;
// class oops{
//     public static void main(String args[]){
//         ac obj=new ac();
//         System.out.println("Name="+obj.a);
//         System.out.println("Account=="+obj.n);
//         obj.setacbalance(1000000);
//         System.out.println(obj.getacbalance());

//     }
// }
// class ac{
//     String a="sbi";
//     int n=123;
//     private int acbalance;
//     void setacbalance(int acbalance){
//         this.acbalance=acbalance;
//     }
//   int getacbalance(){
//     return acbalance;
//   }
// }

// inheritance fivetype(single,multi,multipl,hyrarcy,hybrid)


// import java.util.*;
// class oops{
//     public static void main(String args[]){
//         ac2 obj=new ac2();
//         obj.fire();
//         obj.run();
//         // System.out.println(obj.ac2());
//     }
// }
// class ac1{
//     void fire(){
//         System.out.println("firing");
//     }
// }
// class ac2 extends ac1{
//     void run(){
//     System.out.println("shooting");
//     }

// }


// import java.util.*;
// class oops{
//     public static void main(String args[]){
//         ac4 obj=new ac4();
//         obj.fire();
//         obj.run();
//         obj.jump();
//         obj.globel();
//         // System.out.println(obj.ac2());
//     }
// }
// class ac1{
//     void fire(){
//         System.out.println("firing");
//     }
// }
// class ac2 extends ac1{
//     void run(){
//     System.out.println("shooting");
//     }
// }
// class ac3 extends ac2{
//     void jump(){
//         System.out.println("jumping");
//     }

// }class ac4 extends ac3{
//     void globel(){
//         System.out.println("tdm");
//     }
// }


// import java.util.*;
// class oops{
//     public static void main(String args[]){
//         manager obj=new manager();
//         obj.fire();
//         obj.run(); 
//         obj.hello();
//         // System.out.println(obj.ac2());
//     }
// }
// class company{
//     String name ="Zoho";
//     void fire(){
//         System.out.println("Company name : "+name);
//     }
// }
// class founder extends company{
//     String mname ="sridhar vembu";
//     void run(){
//     System.out.println("Founder name : "+mname);
//     }
// }class manager extends founder{
//     String smanager ="M.Saravanan";
//     void hello(){
//         System.out.println("senior manager : "+smanager);

//     }
// }







// import java.util.*;
// class oops{
//     public static void main(String args[]){
//        cofounder obj1=new cofounder();
//         obj1.fire();
//         obj1.apple();
//         manager obj2=new manager();
//         obj2.apple();
//         obj2.hello();
//         obj2.fire();
//         // System.out.println(obj.ac2());
//     }
// }
// class company{
//     String name ="Zoho";
//     void fire(){
//         System.out.println("Company name : "+name);
//     }
// }
// class founder extends company{
//     String mname ="sridhar vembu";
//     void run(){
//     System.out.println("Founder name : "+mname);
//     }
// }
//     class cofounder extends company{
//     String mname ="Tony thomas";
//     void apple(){
//     System.out.println("coFounder name : "+mname);
//     }
// }class manager extends cofounder{
//     String smanager ="M.Saravanan";
//     void hello(){
//         System.out.println("senior manager : "+smanager);

//     }
// }

// import java.util.*;
// class oops{
//     public static void main(String args[]){
//         oops obj=new oops();
//         obj.hello("java ",12345678);
//         obj.hello('h');
//         obj.hello(134343.45);
//     }
//     void hello(String s,int n){
//         System.out.println("name is==="+s+"number is"+n);
//     }
//     void hello(double h){
//         System.out.println("double value="+h);

//     }void hello(char t){
//         System.out.println("character=="+t);
//     }
// }



// import java.util.*;
// class oops{
//     public static void main(String args[]){
//         oops obj=new oops();
//         obj.add(10,20);
//         obj.mul(20.1,21.1);
//         obj.mul(10,20);
//         obj.add(20.1,21.1);
        
//     }
//     void add(int h,int n){
//         System.out.println("addition of two numbers = "+(h+n) );
//     }
//     void add(double h,double n){
//         System.out.println("double the value = "+(h+n) );
//     }
//     void mul(int h,int n){
//         System.out.println("addition of two numbers = "+(h*n) );
//     }
//     void mul(double h,double n){
//         System.out.println("double the value = "+(h*n) );
//     }
// }



// // complie time polymizm,runtime ploymizm

// import java.util.*;
// class oops{
//     public static void main(String args[]){
//         oops2 obj=new oops2();
//         obj.add(12,12);
//         obj.add(12.3,12.7);
        
        
//     }
// }class oops1{
//     void add(int h,int n){
//         System.out.println("addition of two numbers = "+(h+n) );
//     }

// }
// class oops2 extends oops1{
//     void add(double h,double n){
//         System.out.println("double the value = "+(h+n) );
//     }
// }


// // method over riding 
// import java.util.*;
// class oops{
// public static void main(String args[]){
// gpay obj=new gpay();
// // obj.cb();//over riding 
// phonepay obj2=obj;//other method for over riding chooos any one method parent classs or child classs===upcasting
//    obj2.cb();
//     }
// }
// class phonepay{
//     void cb(){
//         System.out.println("your phone pay balance in 10000000");
//     }
// }class gpay extends phonepay{
//     void cb(){
//         System.out.println("your google pay balance in 10000000");
//     }
// }    



// import java.util.*;
// class oops{
//     public static void main(String args []){
//         hii obj=new hii();
//         obj.so();
//         obj.hello();
        

//     }
// }class hello{
//     void hii(){
//         System.out.println("hello java ");
//     }
// }class hii extends hello{
//     void so(){
//         System.out.println("hii java ");
//     }
// }


// import java.util.*;
// class oops{
//     public static void main(String args []){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int arr[]=new int[n];
//         for (int i=0;i<n;i++){
//             arr[i]=sc.nextInt();
//         }
//         int arr1[]=new int[n];
//         for (int i=0;i<n;i++){
//             arr1[i]=0;

//         }for(int i=0;i<n;i++){
//            int c=0;
//            if (arr1[i]==1){
//             continue;
//            }for(int j=0;j<n;j++){
//             if(arr[i]==arr[j]){
//                 arr1[j]=1;
//                 c++;

//             }
//            }System.out.println("count of"+arr[i]+"="+c);
//         }
//     }
// }



// // import java.util.*;
// class oops{
//     public static void main(String args []){
//         hello obj=new hello();
//         obj.hii(123);
//         // obj.hello();
        

//     }
// }class hello{
//     void hii(int n){
//         int sum=0;
//         while(n>0){
//             int rem=n%10;
//             sum+=rem;
//             n/=10;
//         }
//         System.out.println("Sum = " + sum);
//     }
// }
// // class hii extends hello{
// //     void so(){
// //         System.out.println("hii java ");
// //     }
// // }



// Abstraction is a key concept in object-oriented programming (OOP) that focuses on hiding the implementation details of a class and exposing only the essential features to the user. It allows developers to focus on what an object does rather than how it does it.
// crating the obj from child class to access to  parent class ;

// public class oops {
//     public static void main(String[] args) {
//         animal obj=new car();
//         obj.eat();
//         obj.sound();
//         obj.eat();
//         animal obj1=new bike();
//         obj1.eat();

//     }
// }
// abstract class animal {
//      void sound(){
//         System.out.println("Animal makes a sound");
//      }
//      abstract void eat(); 
// }
// class car extends animal  {
//     void eat(){
//         System.out.println("hello dog");
//     }

// }
// class bike extends animal {
//      void eat(){
//         System.out.println("hello cat");
//     }

// }


// // Abstraction====================================

// abstract class bank1{
//     void insertCard(){
//         System.out.println("Card inseerted");
//     }
//     abstract void checkbalance();
//     abstract void withdrew();

// }
// class canara extends bank1{
//     void withdrew(){
//         System.out.println("Withdrew the canara bank");
//     }void checkbalance(){
//         System.out.println("balance in canara bank");
//     }
// }
// class sbi extends bank1{
//      void withdrew(){
//         System.out.println("Withdrew the sbi bank");
//     }void checkbalance(){
//         System.out.println("balance in sbi bank");
//     }
    
// }

// class oops{
//     public static void main(String args[]){
//         bank1 obj = new canara();
//         obj.insertCard();
//         obj.checkbalance();
//         obj.withdrew();
//     }
// }

// give interface not using classs word in the parent classs give directly for interface
// using interface class put on implements;

// public class oops{
// public static void main(String args[]){
//     mani obj=new car1();
//     obj.start();
//     obj.wheels();
//     }

// }
// interface mani{
//     abstract void start();
//     void wheels();

// }class car1 implements mani{
//     public void start (){
//         System.out.println("car started ");
//     }
//     public void wheels(){
//         System.out.println("car have a 4 wheeels ");
//     }
// }




