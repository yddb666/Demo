package com.demo.test03;

/**
 * @author yindadaibiao
 * @date 2019-11-21
 */
public class Referee {
    public void judgment(Player a , Player b){
        int punch1 = a.punch();
        int punch2 = b.punch();
        switch (punch1+"--"+punch2){
            case "3--1":
            case "1--2":
            case "2--3":
                System.out.println(a.name+"出拳 "+punch1+" "+b.name+"出拳 "+ punch2+"  "+a.name+"胜出");
                break;
            case "2--1":
            case "1--3":
            case "3--2":
                System.out.println(a.name+"出拳 "+punch1+" "+b.name+"出拳 "+ punch2+"  "+b.name+"胜出");
                break;
            default:
                System.out.println(a.name+"出拳 "+punch1+" "+b.name+"出拳 "+ punch2+"  打平");
                break;
        }
    }
}
