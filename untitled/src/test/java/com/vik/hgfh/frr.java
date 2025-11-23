package com.vik.hgfh;
import java.util.Arrays;


public class frr {

public static void main(String args[]){
    int A[] = {-1,-3};
    int count=0;
            Arrays.sort(A);
            for(int i=0 ; i<A.length; i++){
                if(A[i] <0){
                    count++;
                }else
                {
                    break;
                }
            }

            int res=0;
            int ns=1;
            for(int j= count ; j<A.length; j++ ){
                if(A[j] == ns){
                    ns=ns+1;
                }
                else{
                    res= j;
                    break;
                }
            }

            System.out.println(ns);
        }

    }

