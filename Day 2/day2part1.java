int distanceBetweenStops(char start, char destination, HashMap<Character,Integer> stopsMap){
    
    int distance;
    int startIndex = stopsMap.get(start);
    int destinationIndex = stopsMap.get(destination);
       
    if(destinationIndex > startIndex){
        distance = (destinationIndex - startIndex); // the base case
    }
    else if (destinationIndex < startIndex){         // if we go around the edge.
        distance = (6 - (startIndex - destinationIndex));
    }
    else {
        distance = 6;                                 // TODO: count 6 dynamically
    }
    return distance;
}

void main() throws IOException  {

    HashMap<Character,Integer> stopsMap = new HashMap<Character,Integer>();

    stopsMap.put('r',0);
    stopsMap.put('o',1);
    stopsMap.put('y',2);
    stopsMap.put('g',3);
    stopsMap.put('b',4);
    stopsMap.put('v',5);

    String file ="input.txt";
    String ParsedDestinations;

    BufferedReader reader = new BufferedReader(new FileReader(file));
    ParsedDestinations = reader.readLine();
    reader.close();
    ParsedDestinations = 'r' + ParsedDestinations;

    int totalDistance = 0;
    
    // obbvb

    for(int i = 0; i < ParsedDestinations.length(); i++){

        char current = ParsedDestinations.charAt(i);

        if(i != (ParsedDestinations.length() - 1)){
            char next = ParsedDestinations.charAt(i+1);
            totalDistance += distanceBetweenStops(current, next, stopsMap);
        }
        else{
            System.out.println(totalDistance);
        }
    }
}