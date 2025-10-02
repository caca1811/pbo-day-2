class mahasiswa{
    String Npm;
    String nama;
    String jurusan;
    double ipk;

    mahasiswa(String paramnama,String paramjurusan,String paramnpm,double paramipk){
        nama=paramnama;
        jurusan=paramjurusan;
        Npm=paramnpm;                                                                                                                                               
        ipk=paramipk;                           
    }

    void tampildata(){
        System.out.println("Nama : "+nama);
        System.out.println("Jurusan : "+jurusan);
        System.out.println("Npm : "+Npm);
        System.out.println("Ipk : "+ipk);                   
    }    
    
    

}