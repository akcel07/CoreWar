package tp1;
public class Demo{
    public static void main (String[] args){
        /*Point p1 =new Point();
        Point p2 =new Point(5,2);
        Point p3 =new Point(2,2);
        */Point p4 =new Point(1,1);/*
        Point p5 = p1;
        //jusqu'à ici il y a 4 instances de l'objet Point 
        p2.translation(1,1);
        p3.homothetie(p4,3);
        //p3.homothetie(1,1,3);
        //System.out.println(p2.toString());
        //System.out.println(p3.toString());*/

        Cercle c1 = new Cercle(p4,3);
        System.out.println(c1.toString());
        //System.out.println(p1.getnInstances());//Ce message affiche le nombres d'instances d'objet Point créer 
        //Remarque :  on a crée une autre instance Point pour le cercle 
        c1.translation(1,1);
        System.out.println(c1.toString());
        c1.homothetie(p4,3);
        System.out.println(c1.toString());
    }
}