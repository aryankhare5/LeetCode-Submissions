class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int[][] dist= new int[n][n];

        for(int i=0; i<n; i++){
            Arrays.fill(dist[i], 100000000);
            dist[i][i] = 0;
        }

        for(int[] e : edges){
            int u = e[0];
            int v = e[1];
            int w = e[2];

            dist[u][v] = w;
            dist[v][u] = w;
        }

        floydWarshall(dist);
        int city = -1;
        int minCount = Integer.MAX_VALUE;

        for(int i=0; i<n; i++){
            int count =0;

            for(int j=0; j<n; j++){
                if(i!=j && dist[i][j] <= distanceThreshold){       // i != j → Don't count the same city.
                    count++;
                }
            }

            if(count <= minCount){                  //- minCount = Smallest reachable-city count found so far.
                minCount = count;                  //- city = Index of the city having that count.
                city = i;                          // baadme bhi agr same num ki city mili toh vo lelenge 
            }                                     // thats why we also take (count = minCount) condition  
        }

        return city;
    }

    public void floydWarshall(int[][] dist) {
        // Code here
        int v = dist.length;
        
        for(int k=0; k<v; k++){             // intermidiate
            for(int i=0; i<v; i++){         // source
                for(int j =0; j<v; j++){    // destination
                
                    if(dist[i][k] != 100000000 && dist[k][j] != 100000000){
                        dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                        
                    }
                }
            }
        }
   
    }
}