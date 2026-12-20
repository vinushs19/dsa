package dsa;

class Solution {
    String[] ro0={"I","II","III","IV","V","VI","VII","VIII","IX","X"};
       String[] ro1={"X","XX","XXX","XL","L","LX","LXX","LXXX","XC","C"};
       String[] ro2={"C","CC","CCC","CD","D","DC","DCC","DCCC","CM","M"};

     private String gr(int val,int ind){
        if(ind==0){return ro0[val-1];}
        if(ind==1){return ro1[val-1];}
        if(ind==2){return ro0[val-1];}
        else{return "";}
       }
    public String intToRoman(int num) {
       String roman="";
       int new_num=0;
       int in;
       
       
      
       
       for(int i=0;num!=0;i++){
         new_num=num%10;
        num/=10;
        if(new_num !=0){
        roman=gr(new_num,i)+roman;
        }
        
        }
 return roman;
       }
        
       
    }
