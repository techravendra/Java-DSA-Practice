package arrays.strings;

public class shortest {
    public static int getShortestpath(String path){
        int x = 0,y =0;
        for(int i =0;i<path.length();i++){
            char dir = path.charAt(i);
            //south
            if(dir == 's'){
                y--;
            }
            //north
            else if(dir == 'n'){
                y++;
            }
            //west
            else if(dir=='w'){
                x--;
            }//east
            else{
                x++;
            }
        }
        int X2 = (x*x);
        int Y2 = (y*y);
        return (int)Math.sqrt(X2 + Y2);



    }
    public static void main(String args[]){
        String path = "wneenesennn";
        System.out.println(getShortestpath(path));
    }
    
}
