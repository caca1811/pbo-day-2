public class tipe {
    public static void main(String[] args) throws Exception {
        motor motor1 = new motor ();
        motor motor2 = new motor();

        motor1.color="black";
        motor1.tipe="ninja";
        motor2.color="green";
        motor2.tipe="beat";


       motor1.nyala();
       motor1.mati();
       motor1.klakson();

        motor2.nyala();
        motor2.mati();
        motor2.klakson();
    }
}

    
