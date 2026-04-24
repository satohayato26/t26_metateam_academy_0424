package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 問1
          int pastWeight = 10; //過去の体重
          int N = 30;  //今の仮体重
          int carrentWeight = N;  //今の体重
          int increase = carrentWeight - pastWeight;
          System.out.println(increase);
          
    
        // 問2
          int n = 50; //カードの枚数
          int m = 3;  //カードを配る人数
          int p = 10; //配るカードの枚数
          int result = n - m*p;
          System.out.println(result);
          

        // 問3
            String[] words = {"book", "pen", "car", "computer"};

            int max = words[0].length();
            int min = words[0].length();

            for(int i = 0; i< words.length; i++){
                int len = words[i].length();

                if(len>max){
                    max = len;
                }

                if(len<min){
                    min = len;
                }
            }
            int diff = max-min;
            System.out.println(diff);
        }

    }

