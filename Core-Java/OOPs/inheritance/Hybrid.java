// // hybrid inheritance = a combination of multiple inheritance,hierarchical inheritance and single inheritance
// // In Java, hybrid inheritance is achieved through interfaces and classes
// class father{
//     char gender='M';
//     void showGender(){
//         System.out.println(gender);
//     }
// }
// class son extends father{
//     String name="Son";
//     void showGender(){
//         System.out.println(gender);
//     }
// }
// class daughter extends father{
//     String name="Daughter";
//     char gender='F';
//     void showGender(){
//         System.out.println(gender);
//     }
// }
// class grandSon extends son{
//     String name="GrandSon";
//     void showGender(){
//         System.out.println(gender);
//     }
// }
// public class Main {
//     public static void main(String[] args) {
//         father f=new father();
//         f.showGender(); // M

//         son s=new son();
//         s.showGender(); // M

//         daughter d=new daughter();
//         d.showGender(); // F

//         grandSon g=new grandSon();
//         g.showGender(); // M
//     }
// }

// // father                /
// //   |                   /
// //   |-- son             / /
// //   |     |             / /  single inheritance
// //   |     |-- grandSon  / /
// //   |                   /
// //   |-- daughter        /  hierarchical inheritance