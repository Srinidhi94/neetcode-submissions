class Twitter {
    private static class Tweet {
        private int id;
        private int timestamp;
        private final Tweet older;

        Tweet(int id, int timestamp, Tweet older) {
            this.id = id;
            this.timestamp = timestamp;
            this.older = older;
        }
    }

    HashMap<Integer, Tweet> latestTweet;
    HashMap<Integer, Set<Integer>> followees;
    private int clock = 0;

    public Twitter() {
        latestTweet = new HashMap<>();
        followees = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        latestTweet.put(userId, new Tweet(tweetId, clock++, latestTweet.get(userId)));
    }

    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Tweet> newest =
            new PriorityQueue<>((a, b) -> Integer.compare(b.timestamp, a.timestamp));
        addLatest(newest, userId);
        for (int followee : followees.getOrDefault(userId, Set.of())) {
            addLatest(newest, followee);
        }

        List<Integer> feed = new ArrayList<>();
        while (feed.size() < 10 && !newest.isEmpty()) {
            Tweet tweet = newest.poll();
            feed.add(tweet.id);
            if (tweet.older != null)
                newest.offer(tweet.older);
        }

        return feed;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId != followeeId) {
            followees.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
        }
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> users = followees.get(followerId);
        if (users != null)
            users.remove(followeeId);
    }

    private void addLatest(PriorityQueue<Tweet> queue, int userId) {
        Tweet latest = latestTweet.get(userId);
        if (latest != null)
            queue.add(latest);
    }
}
