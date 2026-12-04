// find squares
// read all coordinates once
// store them with their value
// check all coordinates for #

void main() throws IOException {
    String file ="input.txt";
    ArrayList<String> parsedRows = new ArrayList<String>();;

    BufferedReader reader = new BufferedReader(new FileReader(file));
    Stream<String> lines = reader.lines();
    lines.forEach(parsedRows::add);
    reader.close();

    int width = parsedRows.size();

    int squares = 0;

    for(int i = 0; i < width-1; i++){ // row by row
        String currentRow = parsedRows.get(i);

        for(int j = 0; j < width-1; j++){ // each character in that row
            char position = currentRow.charAt(j);

            if (position == '#') { //if one tree

                int col = j+1;

                for (int k = j + 1; k < width; k++){ // check the rest of the row


                    if(currentRow.charAt(k) == '#') { // if tree, and mirrored coordinates are trees

                        if(i+k-j < width){
                            if (parsedRows.get(i+k-j).charAt(k) == '#' && parsedRows.get(i+k-j).charAt(j) == '#')
                            {
                                squares +=1;
                            }
                        }

                    }
                }

            }

        }
    }
    System.out.println("total # of squares are:" + squares);
}

