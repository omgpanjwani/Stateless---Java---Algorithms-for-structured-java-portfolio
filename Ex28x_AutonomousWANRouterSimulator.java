import java.nio.file.Paths;
import java.util.Scanner;
import java.util.Arrays;
import java.io.IOException;

public class Ex28x_AutonomousWANRouterSimulator
{
    // User-Defined Method 1: Parses METADATA to discover matrix dimensions first
    public int discoverNetworkSize(String fileName)
    {
        int detectedSize = 0;
        try (Scanner fileScanner = new Scanner(Paths.get(fileName)))
        {
            while (fileScanner.hasNextLine())
            {
                String line = fileScanner.nextLine().trim();
                if (line.startsWith("\uFEFF")) line = line.substring(1).trim(); // Clear hidden UTF-8 BOM tokens
                if (line.isEmpty() || line.startsWith("#")) continue;

                if (line.equalsIgnoreCase("[TOPOLOGY_MATRIX]")) break; // Dimensions must be found before matrix block

                String[] tokens = line.split(",");
                if (tokens.length >= 2)
                {
                    String key = tokens[0].trim();
                    if (key.equalsIgnoreCase("TotalRouters"))
                    {
                        detectedSize = Integer.parseInt(tokens[1].trim());
                        break;
                    }
                }
            }
        }
        catch (IOException | NumberFormatException e)
        {
            System.err.println("CRITICAL METADATA FAULT: Failed reading size attributes.");
            System.exit(1);
        }
        return detectedSize;
    }

    // User-Defined Method 2: Chapter 15 & 14 dynamic file parser using strict local parameter returns
    public int[][] loadNetworkConfigurationFile(String fileName, int size)
    {
        int[][] topologyMatrix = new int[size][size];
        
        try (Scanner fileScanner = new Scanner(Paths.get(fileName)))
        {
            boolean readingMatrix = false;
            int matrixRow = 0;

            while (fileScanner.hasNextLine())
            {
                String line = fileScanner.nextLine().trim();
                if (line.startsWith("\uFEFF")) line = line.substring(1).trim();
                if (line.isEmpty() || line.startsWith("#")) continue;

                if (line.equalsIgnoreCase("[TOPOLOGY_MATRIX]"))
                {
                    readingMatrix = true;
                    continue;
                }
                if (line.equalsIgnoreCase("[METADATA]"))
                {
                    readingMatrix = false;
                    continue;
                }

                if (readingMatrix)
                {
                    String[] rowTokens = line.split(",");
                    if (matrixRow < size)
                    {
                        for (int col = 0; col < size; col++)
                        {
                            topologyMatrix[matrixRow][col] = Integer.parseInt(rowTokens[col].trim());
                        }
                        matrixRow++;
                    }
                }
            }
            System.out.println("=".repeat(80));
            System.out.printf("💾 CONFIGURATION SUCCESS: Dynamically Allocated %dx%d Router WAN Matrix.%n", size, size);
            System.out.println("=".repeat(80));
        }
        catch (IOException | NumberFormatException | ArrayIndexOutOfBoundsException e)
        {
            System.err.println("CRITICAL ERROR: Network configuration matrix parsing failed.");
            e.printStackTrace();
            System.exit(1);
        }
        return topologyMatrix;
    }

    // User-Defined Method 3: Stream processes batch text items through local parameters
    public void processBatchPacketQueue(String packetsFileName, int[][] networkTopology, int totalRouters)
    {
        System.out.println("\nOPENING BATCH BUFFER: Processing Stream From " + packetsFileName);
        System.out.println("=".repeat(80));

        try (Scanner fileScanner = new Scanner(Paths.get(packetsFileName)))
        {
            int processedCount = 0;

            while (fileScanner.hasNextLine())
            {
                String line = fileScanner.nextLine().trim();
                if (line.isEmpty() || line.startsWith("#")) continue;

                String[] tokens = line.split(",");
                if (tokens.length < 4) continue;

                String packetID = tokens[0].trim();
                int src = Integer.parseInt(tokens[1].trim());
                int dest = Integer.parseInt(tokens[2].trim());
                
                StringBuilder payloadBuilder = new StringBuilder();
                for (int i = 3; i < tokens.length; i++)
                {
                    payloadBuilder.append(tokens[i]);
                    if (i < tokens.length - 1) payloadBuilder.append(",");
                }
                String payload = payloadBuilder.toString().trim();

                processedCount++;
                System.out.printf("[%03d] DISPATCHING: %s | Message: \"%s\"%n", processedCount, packetID, payload);
                
                // Pure Structured Core: Parameters passed down straight to calculation stacks
                autonomousDijkstraSolver(src, dest, networkTopology, totalRouters);
            }
            System.out.printf("BATCH PROCESS COMPLETE: Successfully routed %d data packets.%n", processedCount);
            System.out.println("=".repeat(80));
        }
        catch (IOException | NumberFormatException e)
        {
            System.err.println("CRITICAL ERROR: Processing batch data stream interrupted.");
        }
    }

    // User-Defined Method 4: High-Performance Pure Algorithmic Core via local arrays
    public void autonomousDijkstraSolver(int src, int dest, int[][] networkTopology, int n)
    {
        if (src >= n || dest >= n || src < 0 || dest < 0)
        {
            System.out.printf("ROUTING FAULT: Invalid gateway terminal assignment (Src: R%d, Dest: R%d)%n", src, dest);
            System.out.println("-".repeat(80));
            return;
        }

        int[] shortestDistances = new int[n];
        boolean[] visitedRouters = new boolean[n];
        int[] routingHops = new int[n];

        Arrays.fill(shortestDistances, 9999);
        Arrays.fill(routingHops, -1);
        shortestDistances[src] = 0;

        for (int count = 0; count < n - 1; count++)
        {
            int minDistance = 9999;
            int currentRouter = -1;

            for (int r = 0; r < n; r++)
            {
                if (!visitedRouters[r] && shortestDistances[r] < minDistance)
                {
                    minDistance = shortestDistances[r];
                    currentRouter = r;
                }
            }

            if (currentRouter == -1) break;
            visitedRouters[currentRouter] = true;

            for (int neighbor = 0; neighbor < n; neighbor++)
            {
                if (!visitedRouters[neighbor] && networkTopology[currentRouter][neighbor] != 9999)
                {
                    int combinedCost = shortestDistances[currentRouter] + networkTopology[currentRouter][neighbor];
                    if (combinedCost < shortestDistances[neighbor])
                    {
                        shortestDistances[neighbor] = combinedCost;
                        routingHops[neighbor] = currentRouter;
                    }
                }
            }
        }

        if (shortestDistances[dest] == 9999)
        {
            System.out.printf("ROUTING FAILURE: Destination node R%d is completely isolated.%n", dest);
        }
        else
        {
            int[] displayPath = new int[n];
            int hopCount = 0;
            int traceNode = dest;

            while (traceNode != -1)
            {
                displayPath[hopCount++] = traceNode;
                traceNode = routingHops[traceNode];
            }

            System.out.print("ACTIVE JOURNEY: ");
            for (int i = hopCount - 1; i >= 0; i--)
            {
                System.out.printf("Router %d", displayPath[i]);
                if (i > 0) System.out.print(" ➔ ");
            }
            System.out.printf(" | Total Weight: %d ms%n", shortestDistances[dest]);
        }
        System.out.println("-".repeat(80));
    }


    public void actionProcessBatchPacketQueueAndFindShortestPaths()
	{
		
        String configFile = "network_config.txt";
        String packetsFile = "packets.txt";

        // Step 1: Query file locally to discover required bounds before initial allocation
        int totalRouters = discoverNetworkSize(configFile);
        
        if (totalRouters <= 0)
        {
            System.err.println("ERROR: TotalRouters must be greater than zero. Check network_config.txt");
            System.exit(1);
        }

        // Step 2: Build topology dynamic structure using zero class status variables
        int[][] networkTopology = loadNetworkConfigurationFile(configFile, totalRouters);
        
        // Step 3: Stream and route execution variables purely via parameter passing boundaries
        processBatchPacketQueue(packetsFile, networkTopology, totalRouters);

    }
	

    public static void main(String[] args)
    {
		
		Ex28x_AutonomousWANRouterSimulator routerSimulator = new Ex28x_AutonomousWANRouterSimulator();
		routerSimulator.actionProcessBatchPacketQueueAndFindShortestPaths();
		
    }
}
