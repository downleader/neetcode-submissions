class Twitter {

    private int counter = 0;

    private final Map<Integer, List<int[]>> tweets;
    private final Map<Integer, Set<Integer>> following;

    public Twitter() {
        this.tweets = new HashMap<>();
        this.following = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        List<int[]> userTweets = tweets.get(userId);
        if (userTweets == null) {
            userTweets = new ArrayList<>();
            tweets.put(userId, userTweets);
        }
        userTweets.add(0, new int[] { tweetId, counter++ });
        if (userTweets.size() > 10) {
            userTweets.remove(userTweets.size() - 1);
        }
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Integer> result = new ArrayList<>();

        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        for (int followeeId : following.getOrDefault(userId, new HashSet<>())) {
            List<int[]> followeeTweets = tweets.getOrDefault(followeeId, new ArrayList<>());
            if (!followeeTweets.isEmpty()) {
                int[] tweet = followeeTweets.get(0);
                minHeap.add(new int[] { tweet[0], tweet[1], followeeId, 0 });
                if (minHeap.size() > 10) {
                    minHeap.remove();
                }
            }
        }
        List<int[]> userTweets = tweets.getOrDefault(userId, new ArrayList<>());
        if (!userTweets.isEmpty()) {
            int[] tweet = userTweets.get(0);
            minHeap.add(new int[] { tweet[0], tweet[1], userId, 0 });
        }
        if (minHeap.size() > 10) {
            minHeap.remove();
        }

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[1] - a[1]);
        while (!minHeap.isEmpty()) {
            maxHeap.add(minHeap.remove());
        }

        while (!maxHeap.isEmpty() && result.size() < 10) {
            int[] data = maxHeap.remove();
            result.add(data[0]);
            List<int[]> followeeTweets = tweets.getOrDefault(data[2], new ArrayList<>());
            if (data[3] + 1 < followeeTweets.size()) {
                int[] newTweet = followeeTweets.get(data[3] + 1);
                maxHeap.add(new int[] { newTweet[0], newTweet[1], data[2], data[3] + 1 });
            }
        }

        return result;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) {
            return;
        }
        Set<Integer> followees = following.get(followerId);
        if (followees == null) {
            followees = new HashSet<>();
            following.put(followerId, followees);
        }
        followees.add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> followees = following.get(followerId);
        if (followees == null) {
            followees = new HashSet<>();
            following.put(followerId, followees);
        }
        followees.remove(followeeId);
    }
}
