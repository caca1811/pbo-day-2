 class pegawai {
       public String nama;
       private int npwp;
       protected String matakuliah;
    
         pegawai(String paramnama, int paramnpwp, String parammatakuliah){
              nama=paramnama;
              matakuliah=parammatakuliah;
              matakuliah=parammatakuliah;
            }

            void tampildata(){
                System.out.println("Nama : "+nama);
                System.out.println("Npwp : "+ npwp);
                System.out.println("Matakuliah: "+matakuliah   );                   
            }

            private void mengajar(){
                System.out.println("Dosen" + nama + "sedang mengajar" + matakuliah);
            }

            protected void istirahat(){
                System.out.println("dosen" + nama + "sedang istirahat");
            }
        }
