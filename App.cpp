#include <iostream>
#include <vector>
#include <queue>
#include <climits>
#include <algorithm>

using namespace std;

void dijkstra(int source, int destination,
              vector<vector<pair<int,int>>>& graph,
              vector<string>& cities)
{
    int n = graph.size();

    vector<int> dist(n, INT_MAX);
    vector<int> parent(n, -1);

    priority_queue<
        pair<int,int>,
        vector<pair<int,int>>,
        greater<pair<int,int>>
    > pq;

    dist[source] = 0;
    pq.push({0, source});

    while(!pq.empty())
    {
        int currDist = pq.top().first;
        int node = pq.top().second;
        pq.pop();

        if(currDist > dist[node])
            continue;

        for(auto &edge : graph[node])
        {
            int neighbour = edge.first;
            int weight = edge.second;

            if(dist[node] + weight < dist[neighbour])
            {
                dist[neighbour] = dist[node] + weight;
                parent[neighbour] = node;
                pq.push({dist[neighbour], neighbour});
            }
        }
    }

    if(dist[destination] == INT_MAX)
    {
        cout << "\nNo route exists.\n";
        return;
    }

    cout << "\nShortest Distance: "
         << dist[destination]
         << " km\n";

    vector<int> path;

    int curr = destination;

    while(curr != -1)
    {
        path.push_back(curr);
        curr = parent[curr];
    }

    reverse(path.begin(), path.end());

    cout << "Route:\n";

    for(int i = 0; i < path.size(); i++)
    {
        cout << cities[path[i]];

        if(i != path.size() - 1)
            cout << " -> ";
    }

    cout << endl;
}

int main()
{
    int n;

    cout << "Enter number of cities: ";
    cin >> n;

    vector<string> cities(n);

    cout << "Enter city names:\n";

    for(int i = 0; i < n; i++)
    {
        cin >> cities[i];
    }

    vector<vector<pair<int,int>>> graph(n);

    int roads;

    cout << "Enter number of roads: ";
    cin >> roads;

    cout << "\nEnter roads:\n";
    cout << "Format: city1_index city2_index distance\n\n";

    for(int i = 0; i < roads; i++)
    {
        int u, v, w;

        cin >> u >> v >> w;

        graph[u].push_back({v, w});
        graph[v].push_back({u, w}); 
    }

    cout << "\nCity List:\n";

    for(int i = 0; i < n; i++)
    {
        cout << i << " -> " << cities[i] << endl;
    }

    int source, destination;

    cout << "\nEnter source city index: ";
    cin >> source;

    cout << "Enter destination city index: ";
    cin >> destination;

    dijkstra(source, destination, graph, cities);

    return 0;
}
