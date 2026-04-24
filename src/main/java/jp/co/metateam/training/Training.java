package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 問1
        int N = 30;
        int  lastyear = 10;
        System.out.println(N-lastyear);

        // 問2
        int n = 50;
        int m = 3;
        int p = 10;
        int q = n-m*p;
        System.out.println(q);

        // 問3
        String [] Word = {"book", "pen", "car", "computer"};//ただの文字
        int max = Word[0].length();//勝手に決めてる
        int min = Word[0].length();//勝手に決めてる
        int answer = 0;//数値を出すというゴールを最初に明確にしてる
        for(int i = 1; i < Word.length; i++){//全部比べてくりかえす
            int X = Word[i].length();//文字の長さをXに置き換え
            if(X > max){max = X};//Xがmaxより多きければ
            if(X < min){min = X};//Xがminより小さければ
        };
        answer =  max - min;//ばらつき = 最も長い文字列の長さ − 最も短い文字列の長さ
        System.out.println(answer);
}
