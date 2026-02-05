package org.example.test.program.karat;

public class RowColumnContainsAllNumbers {


    public static void main(String[] args){

        int[][] matrix = {{1,2,3},{3,1,2},{2,3,1}};

        boolean answer = checkNumbesrs(matrix);
        System.out.println("<:::  "+answer);
    }

    public static boolean checkNumbesrs(int[][] matrix){

        int row=0, col = 0;

        for(int i=0;i<matrix.length;i++){

            if(matrix[i].length== matrix.length){
                for(int j=0;j<matrix[i].length;j++){
                    row ^= matrix[i][j] ^ (i+1);
                    col ^= matrix[j][i] ^ (j+1);
                }
            }else{
                return false;
            }

            System.out.println();
        }

        if(row!=0 || col!=0){
            return false;
        }

        return true;
    }


}
