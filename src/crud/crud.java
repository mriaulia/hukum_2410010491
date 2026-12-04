/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package crud;
import java.sql.*;
import javax.swing.JOptionPane;
/**
 * Kelas koneksi dan perintah SQL (CRUD) untuk database hukum_2410010491
 */
public class crud {

    private String username ="root";
    private String password ="";
    private String urlDatabase ="jdbc:mysql://localhost:3306/hukum_2410010491";
    public Connection koneksidb;
    public String VAR_MEREK,VAR_STATUS_BARANG,VAR_KETERANGAN,VAR_TGL_MASUK,VAR_PASSWORD=null;
    public boolean DUPLIKASIDATA=false;
    public boolean BERHASIL=false;

    public crud(){
        try {
            //Driver driverku = new com.mysql.jdbc.Driver();
            Driver driverku = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, this.username, this.password);
            System.out.print("database terkoneksi");
        } catch (SQLException e) {
            String msg = (e.getMessage() != null) ? e.getMessage() : e.toString();
            JOptionPane.showMessageDialog(null, msg);
        }
    }

    public crud(String username, String password){
        try {
            //Driver driverku = new com.mysql.jdbc.Driver();
            Driver driverku = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, username, password);
            System.out.print("database terkoneksi");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void tutup(){
        try {
            if (this.koneksidb != null) {
                this.koneksidb.close();
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    // Menghilangkan ".0" di belakang waktu dan mengubah null menjadi teks kosong
    public static String rapikan(String nilai){
        if (nilai == null) {
            return "";
        }
        if (nilai.endsWith(".0")) {
            return nilai.substring(0, nilai.length() - 2);
        }
        return nilai;
    }

    // Format waktu: yyyy-MM-dd HH:mm:ss (atau cukup yyyy-MM-dd)
    public static Timestamp tanggal(String nilai){
        String waktu = nilai.trim();
        if (waktu.length() == 10) {
            waktu = waktu + " 00:00:00";
        }
        return Timestamp.valueOf(waktu);
    }

    public void simpanLokasi(String namaLokasi){
        this.BERHASIL = false;
        try {
            String sqlSimpan ="insert into lokasi (nama_lokasi) "
                    + "value(?)";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
            perintah.setString(1, namaLokasi);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            this.BERHASIL = true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusLokasi(int id){
        this.BERHASIL = false;
        try {
            String sqlHapus ="delete from lokasi where id = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, id);

            int baris = perintah.executeUpdate();
            if (baris > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
                this.BERHASIL = true;
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahLokasi(int id, String namaLokasi){
        this.BERHASIL = false;
        try {
            String sqlUbah ="UPDATE lokasi SET nama_lokasi=? WHERE id=?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(1, namaLokasi);
            perintah.setInt(2, id);
            int baris = perintah.executeUpdate();
            if (baris > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil diubah");
                this.BERHASIL = true;
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void simpanDivisi(String namaDivisi){
        this.BERHASIL = false;
        try {
            String sqlSimpan ="insert into divisi (nama_divisi) "
                    + "value(?)";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
            perintah.setString(1, namaDivisi);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            this.BERHASIL = true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusDivisi(int id){
        this.BERHASIL = false;
        try {
            String sqlHapus ="delete from divisi where id = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, id);

            int baris = perintah.executeUpdate();
            if (baris > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
                this.BERHASIL = true;
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahDivisi(int id, String namaDivisi){
        this.BERHASIL = false;
        try {
            String sqlUbah ="UPDATE divisi SET nama_divisi=? WHERE id=?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(1, namaDivisi);
            perintah.setInt(2, id);
            int baris = perintah.executeUpdate();
            if (baris > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil diubah");
                this.BERHASIL = true;
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void simpanKaryawan(int divisiId, int lokasiId, String namaKrywn, String jabatan){
        this.BERHASIL = false;
        try {
            String sqlSimpan ="insert into karyawan (divisi_id,lokasi_id,nama_krywn,jabatan) "
                    + "value(?,?,?,?)";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
            perintah.setInt(1, divisiId);
            perintah.setInt(2, lokasiId);
            perintah.setString(3, namaKrywn);
            perintah.setString(4, jabatan);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            this.BERHASIL = true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusKaryawan(int id){
        this.BERHASIL = false;
        try {
            String sqlHapus ="delete from karyawan where id = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, id);

            int baris = perintah.executeUpdate();
            if (baris > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
                this.BERHASIL = true;
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahKaryawan(int id, int divisiId, int lokasiId, String namaKrywn, String jabatan){
        this.BERHASIL = false;
        try {
            String sqlUbah ="UPDATE karyawan SET divisi_id=?, lokasi_id=?, nama_krywn=?, jabatan=? WHERE id=?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(1, divisiId);
            perintah.setInt(2, lokasiId);
            perintah.setString(3, namaKrywn);
            perintah.setString(4, jabatan);
            perintah.setInt(5, id);
            int baris = perintah.executeUpdate();
            if (baris > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil diubah");
                this.BERHASIL = true;
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void simpanBarang(String kodeBarang, String merek, String statusBarang, String keterangan, String tglMasuk){
        this.BERHASIL = false;
        try {
            String sqlSimpan ="insert into barang (kode_barang,merek,status_barang,keterangan,tgl_masuk) "
                    + "value(?,?,?,?,?)";

            String duplikasi="SELECT*FROM barang WHERE kode_barang=?";

            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, kodeBarang);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_MEREK = rapikan(data.getString("merek"));
                this.VAR_STATUS_BARANG = rapikan(data.getString("status_barang"));
                this.VAR_KETERANGAN = rapikan(data.getString("keterangan"));
                this.VAR_TGL_MASUK = rapikan(data.getString("tgl_masuk"));
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, kodeBarang);
                perintah.setString(2, merek);
                perintah.setString(3, statusBarang);
                if (keterangan == null || keterangan.trim().isEmpty()) { perintah.setNull(4, Types.VARCHAR); } else { perintah.setString(4, keterangan); }
                if (tglMasuk == null || tglMasuk.trim().isEmpty()) { perintah.setTimestamp(5, new Timestamp(System.currentTimeMillis())); } else { perintah.setTimestamp(5, tanggal(tglMasuk)); }
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
                this.DUPLIKASIDATA=false;
                this.BERHASIL = true;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusBarang(String kodeBarang){
        this.BERHASIL = false;
        try {
            String sqlHapus ="delete from barang where kode_barang = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, kodeBarang);

            int baris = perintah.executeUpdate();
            if (baris > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
                this.BERHASIL = true;
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahBarang(String kodeBarang, String merek, String statusBarang, String keterangan, String tglMasuk){
        this.BERHASIL = false;
        try {
            String sqlUbah ="UPDATE barang SET merek=?, status_barang=?, keterangan=?, tgl_masuk=COALESCE(?, tgl_masuk) WHERE kode_barang=?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(1, merek);
            perintah.setString(2, statusBarang);
            if (keterangan == null || keterangan.trim().isEmpty()) { perintah.setNull(3, Types.VARCHAR); } else { perintah.setString(3, keterangan); }
            if (tglMasuk == null || tglMasuk.trim().isEmpty()) { perintah.setNull(4, Types.TIMESTAMP); } else { perintah.setTimestamp(4, tanggal(tglMasuk)); }
            perintah.setString(5, kodeBarang);
            int baris = perintah.executeUpdate();
            if (baris > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil diubah");
                this.BERHASIL = true;
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void simpanInventaris(int barangId, int karyawanId, String statusInventaris, String waktuPenyerahan, String keterangan, String tanggalKeluar){
        this.BERHASIL = false;
        try {
            String sqlSimpan ="insert into inventaris (barang_id,karyawan_id,status_inventaris,waktu_penyerahan,keterangan,tanggal_keluar) "
                    + "value(?,?,?,?,?,?)";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
            perintah.setInt(1, barangId);
            perintah.setInt(2, karyawanId);
            perintah.setString(3, statusInventaris);
            if (waktuPenyerahan == null || waktuPenyerahan.trim().isEmpty()) { perintah.setTimestamp(4, new Timestamp(System.currentTimeMillis())); } else { perintah.setTimestamp(4, tanggal(waktuPenyerahan)); }
            if (keterangan == null || keterangan.trim().isEmpty()) { perintah.setNull(5, Types.VARCHAR); } else { perintah.setString(5, keterangan); }
            if (tanggalKeluar == null || tanggalKeluar.trim().isEmpty()) { perintah.setNull(6, Types.TIMESTAMP); } else { perintah.setTimestamp(6, tanggal(tanggalKeluar)); }
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            this.BERHASIL = true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusInventaris(int id){
        this.BERHASIL = false;
        try {
            String sqlHapus ="delete from inventaris where id = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, id);

            int baris = perintah.executeUpdate();
            if (baris > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
                this.BERHASIL = true;
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahInventaris(int id, int barangId, int karyawanId, String statusInventaris, String waktuPenyerahan, String keterangan, String tanggalKeluar){
        this.BERHASIL = false;
        try {
            String sqlUbah ="UPDATE inventaris SET barang_id=?, karyawan_id=?, status_inventaris=?, waktu_penyerahan=COALESCE(?, waktu_penyerahan), keterangan=?, tanggal_keluar=? WHERE id=?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(1, barangId);
            perintah.setInt(2, karyawanId);
            perintah.setString(3, statusInventaris);
            if (waktuPenyerahan == null || waktuPenyerahan.trim().isEmpty()) { perintah.setNull(4, Types.TIMESTAMP); } else { perintah.setTimestamp(4, tanggal(waktuPenyerahan)); }
            if (keterangan == null || keterangan.trim().isEmpty()) { perintah.setNull(5, Types.VARCHAR); } else { perintah.setString(5, keterangan); }
            if (tanggalKeluar == null || tanggalKeluar.trim().isEmpty()) { perintah.setNull(6, Types.TIMESTAMP); } else { perintah.setTimestamp(6, tanggal(tanggalKeluar)); }
            perintah.setInt(7, id);
            int baris = perintah.executeUpdate();
            if (baris > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil diubah");
                this.BERHASIL = true;
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void simpanMutasi(int karyawan1Id, int karyawan2Id, int barangId, String tanggalMutasi){
        this.BERHASIL = false;
        try {
            String sqlSimpan ="insert into mutasi (karyawan_1_id,karyawan_2_id,barang_id,tanggal_mutasi) "
                    + "value(?,?,?,?)";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
            perintah.setInt(1, karyawan1Id);
            perintah.setInt(2, karyawan2Id);
            perintah.setInt(3, barangId);
            if (tanggalMutasi == null || tanggalMutasi.trim().isEmpty()) { perintah.setTimestamp(4, new Timestamp(System.currentTimeMillis())); } else { perintah.setTimestamp(4, tanggal(tanggalMutasi)); }
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            this.BERHASIL = true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusMutasi(int id){
        this.BERHASIL = false;
        try {
            String sqlHapus ="delete from mutasi where id = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, id);

            int baris = perintah.executeUpdate();
            if (baris > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
                this.BERHASIL = true;
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahMutasi(int id, int karyawan1Id, int karyawan2Id, int barangId, String tanggalMutasi){
        this.BERHASIL = false;
        try {
            String sqlUbah ="UPDATE mutasi SET karyawan_1_id=?, karyawan_2_id=?, barang_id=?, tanggal_mutasi=COALESCE(?, tanggal_mutasi) WHERE id=?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(1, karyawan1Id);
            perintah.setInt(2, karyawan2Id);
            perintah.setInt(3, barangId);
            if (tanggalMutasi == null || tanggalMutasi.trim().isEmpty()) { perintah.setNull(4, Types.TIMESTAMP); } else { perintah.setTimestamp(4, tanggal(tanggalMutasi)); }
            perintah.setInt(5, id);
            int baris = perintah.executeUpdate();
            if (baris > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil diubah");
                this.BERHASIL = true;
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void simpanUser(String email, String password){
        this.BERHASIL = false;
        try {
            String sqlSimpan ="insert into `user` (email,password) "
                    + "value(?,?)";

            String duplikasi="SELECT*FROM `user` WHERE email=?";

            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, email);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_PASSWORD = rapikan(data.getString("password"));
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, email);
                perintah.setString(2, password);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
                this.DUPLIKASIDATA=false;
                this.BERHASIL = true;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusUser(String email){
        this.BERHASIL = false;
        try {
            String sqlHapus ="delete from `user` where email = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, email);

            int baris = perintah.executeUpdate();
            if (baris > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
                this.BERHASIL = true;
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahUser(String email, String password){
        this.BERHASIL = false;
        try {
            String sqlUbah ="UPDATE `user` SET password=? WHERE email=?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(1, password);
            perintah.setString(2, email);
            int baris = perintah.executeUpdate();
            if (baris > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil diubah");
                this.BERHASIL = true;
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

}
