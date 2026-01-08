package Object_Und_Class;

public class Counter {
    int count = 0;

    public Counter(int count){
        this.count = count;
    }

    public int click(){
        count ++;
        return count;
    }
    
    public int getCount(){
        return count;
    }

    public int reset(){
        count = 0;
        return count;
    }
}
