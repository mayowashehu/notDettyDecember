

class removeDuplicateIn {

    static int [] removeDuplicate(int[] collections){
        int [] uniqueCollection = new int[collections.length];
        int count = 0;
        for(int index =0; index < collections.length -1; index ++){
            int collection = collections[index];

            for(int uniqueIndex =0; uniqueIndex <= count; uniqueIndex++){
                int unique = uniqueCollection[uniqueIndex];
                System.out.println(unique);
                if(unique == collection){
                    continue;
                }else{
                    uniqueCollection[count] = collection;
                    if(count >= collections.length){
                        break;
                    }
                    count++;
                }   
            }
        
        }
        return uniqueCollection;
    }
    
    public static void main(String[] args){
        int [] collections = {1, 1, 2, 3, 5, 2, 6};
        int [] result = removeDuplicate(collections);
        System.out.print(result);

    }
}