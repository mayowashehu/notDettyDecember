public class FindArrayIndexValue {
    static int [] collections = {1, 2, 33, 5, 6, 89};

    static int FindArrayIndex(int value) {
        int result =0;
        for(int index = 0; index < collections.length; index++){
            if(value == collections[index]){
                result = index;
                break;
            }else if(collections[index] != value && index == collections.length -1){
                result = -1;
            }
        }
        return result;
    }

    public static void main(String[] args){
        System.out.println(FindArrayIndex(33));
    }
}
