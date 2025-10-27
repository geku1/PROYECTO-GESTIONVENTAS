package clases;

public class CVenta {

    int id_venta;
    double sub_total;
    double igv;
    double total;
    String fecha;
    int id_cliente;
    int id_metodo_pago;
    //int id_usuario;

    public CVenta() {
    }

    public CVenta(int id_venta, double sub_total, double igv, double total, String fecha, int id_cliente, int id_metodo_pago) {
        this.id_venta = id_venta;
        this.sub_total = sub_total;
        this.igv = igv;
        this.total = total;
        this.fecha = fecha;
        this.id_cliente = id_cliente;
        this.id_metodo_pago = id_metodo_pago;
        //this.id_usuario = id_usuario;
    }

    public int getId_venta() {
        return id_venta;
    }

    public void setId_venta(int id_venta) {
        this.id_venta = id_venta;
    }

    public double getSub_total() {
        return sub_total;
    }

    public void setSub_total(double sub_total) {
        this.sub_total = sub_total;
    }

    public double getIgv() {
        return igv;
    }

    public void setIgv(double igv) {
        this.igv = igv;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public int getId_metodo_pago() {
        return id_metodo_pago;
    }

    public void setId_metodo_pago(int id_metodo_pago) {
        this.id_metodo_pago = id_metodo_pago;
    }

//    public int getId_usuario() {
//        return id_usuario;
//    }
//
//    public void setId_usuario(int id_usuario) {
//        this.id_usuario = id_usuario;
//    }

}
