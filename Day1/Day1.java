// Three most common numbers
import java.util.HashMap;

void main() throws IOException  {

    String file ="input.txt";
    ArrayList<String> ParsedNumbers = new ArrayList<String>();; 

    BufferedReader reader = new BufferedReader(new FileReader(file));
    Stream<String> lines = reader.lines();
    lines.forEach(ParsedNumbers::add);
    reader.close();

    int first = 123123123;
    int second = 123123123;
    int third = 123123123;

    HashMap<Integer, Integer> numberMap = new HashMap<>();
    numberMap.put(123123123,1000);

    for(int i = 0; i<ParsedNumbers.size(); i++)
    {
        int number = Integer.parseInt(ParsedNumbers.get(i));

        if(numberMap.get(number) != null){
            int current = numberMap.get(number);
            numberMap.put(number,current+1);
        }
        else{
            numberMap.put(number,1);
        }
    }

    for (int key : numberMap.keySet()) { 
        int value = numberMap.get(key);

        if (value < numberMap.get(first))
        {
            third = second;
            second = first;
            first = key;

        }
        else if(value < numberMap.get(second)){
            third = second;
            second = key;
        }
        else if(value < numberMap.get(third)){
            third = key;
        }
    }    

    System.out.println(first);
    System.out.println(second);
    System.out.println(third);

    System.out.println(numberMap.get(first));
    System.out.println(numberMap.get(second));
    System.out.println(numberMap.get(third));

    System.out.println(first*second*third); //1092624
}

