package org.jyg.gameserver.example;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * create by jiayaoguang on 2026/2/12
 */
public class Test {

    public static void main(String[] args) {
        Deque<Integer> deque = new ArrayDeque<>(10);


        for(int i =0;i<10 ;i++){


            deque.push(i);

        }


        System.out.println(deque.pollLast());

    }

}
