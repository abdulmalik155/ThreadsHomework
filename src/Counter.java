public class Counter {

    private int counter = 0;
    private boolean status = true;
    public void incrementAndPrint(){
        counter++;
        System.out.println(Thread.currentThread().getName() + " -> "+counter);
    }

    public boolean getStatus(){
        return status;
    }

    public void setStatus(boolean status){
        this.status = status;
    }


}
