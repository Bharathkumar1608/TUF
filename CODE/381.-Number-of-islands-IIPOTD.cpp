[p1];
                        } else {
                            parent[p2] = p1;
                            size[p1] += size[p2];
                        }

                        count--;
                    }
                }
            }

            ans.add(count);
        }

        return ans;
    }

    public int find(int[] parent, int node) {
        if (parent[node] != node) {
            parent[node] = find(parent, parent[node]);
        }

        return parent[node];
    }
}
