     for (String email : map.keySet()) {
            int root = find(map.get(email));
            list.get(root).add(email);
        }

        List<List<String>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (!list.get(i).isEmpty()) {
                List<String> temp = new ArrayList<>();
                temp.add(accounts.get(i).get(0));
                temp.addAll(list.get(i));
                ans.add(temp);
            }
        }

        return ans;
    }
}
