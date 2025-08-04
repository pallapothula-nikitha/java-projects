package runnables;

public class DataWithFlag extends Data {
    private int msg;
    private volatile boolean isDataAvailable = false;

    public synchronized void setData(int l) {
    	if(this.isAvailable()) {
    		try {
    			wait();
    		}catch(InterruptedException e) {
    			System.out.println("Writing Interuupted");
    		}
    	}
//        while (isDataAvailable) {
//            try {
//                wait();
//            } catch (InterruptedException e) {
//                Thread.currentThread().interrupt();
//            }
//        }
//        msg = l;
//        isDataAvailable = true;
    	msg = l;
    	this.setAvailable(true);
        super.setData(msg);
        this.notifyAll();
    }

    public synchronized int getData() {
//        while (!isDataAvailable) {
//            try {
//                wait();
//            } catch (InterruptedException e) {
//                Thread.currentThread().interrupt();
//            }
//        }
//        isDataAvailable = false;
//       msg = super.getData();
//       this.notifyAll();
//        return msg;
        int msg =-1;
        if(!isAvailable()) {
        	try {
        		this.wait();
        	}catch(InterruptedException e) {
        		System.out.println("Interuppted");
        	}
        }
        this.setAvailable(false);
        msg= super.getData();
        this.notifyAll();
        return msg;
    }
    public void setAvailable(boolean a) {
    	isDataAvailable = a;
    }
    public boolean isAvailable() {
    	return isDataAvailable;
    }
}
