// Three most common numbers
import java.util.HashMap;

void main() throws IOException  {

    String file ="input.txt";
    ArrayList<String> ParsedNumbers = new ArrayList<String>();; 

    BufferedReader reader = new BufferedReader(new FileReader(file));
    Stream<String> lines = reader.lines();
    lines.forEach(ParsedNumbers::add);
    reader.close();

    HashMap<Integer, Integer> numberMap = new HashMap<>();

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

    int first = 0, second = 0, third = 0; 
    int firstCount = Integer.MIN_VALUE;            
    int secondCount = Integer.MIN_VALUE;
    int thirdCount = Integer.MIN_VALUE;


    for (int key : numberMap.keySet()) { 
        int count = numberMap.get(key);

        if (count > firstCount)
        {
            third = second; thirdCount = secondCount;
            second = first; secondCount = firstCount;
            first = key; firstCount = count;

        }
        else if(count > secondCount){
            third = second; thirdCount = secondCount;
            second = key; secondCount = count;
        }
        else if(count > thirdCount){
            third = key; thirdCount = count;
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

