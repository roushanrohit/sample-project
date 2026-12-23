package binarysearch;

public class KokoEatingBananas {

    public static void main(String[] args) {

        int[] piles = {3, 6, 7, 11};
        int h = 16;
        System.out.println("Minimum rate at which koko cn " +
                "finish all bananas within " + h + " hours: " + kokoEatingBananas(piles, h));
    }

    // O(nlogm)
    private static int kokoEatingBananas(int[] piles, int h) {

        int low = 1;
        int high = 1;
        for(int x : piles){
            high = Math.max(high, x);
        }

        /*
            Min rate = 1 banana/hr, time taken = 27 hrs
            Max rate = 11 bananas/hr, time taken = 4 hrs

            Minimum rate to finish in h hours -- will be between 1 and 11
            we'll do a binary search on it.
         */

        // O(m) where m is the maximum bananas in a pile
        while(low < high){
            int mid = (low + high)/2;
            int hours = 0;

            // O(n)
            for(int x : piles){
                hours += (x + (mid - 1))/mid;
            }

            if(hours <= h){
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
}
