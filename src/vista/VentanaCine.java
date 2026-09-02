package vista;

import modelo.FuncionPelicula;
import modelo.ProductoDulceria;
import modelo.TipoFormato;
import modelo.TipoProducto;
import servicio.CineServicio;


import javax.swing.*;
import java.util.Optional;

public class VentanaCine extends JFrame {
    private JPanel panelRaiz;
    private JPanel panelEncabezado;
    private JTabbedPane tabPrincipal;
    private JPanel tabCartelera;
    private JPanel tabDulceria;
    private JPanel pnlFormPelicula;
    private JTextField txtCodigo;
    private JTextField txtTitulo;
    private JTextField txtDuracion;
    private JTextField txtSala;
    private JTextField txtCapacidad;
    private JTextField txtPrecioBase;
    private JComboBox cbxFormato;
    private JTextArea txaCartelera;
    private JScrollPane pnlTablaCartelera;
    private JPanel pnlBotones;
    private JButton btnRegistrarPeli;
    private JButton btnMostrarFunciones;
    private JButton btnVenderBoleto;
    private JButton btnAplicarPromocionCartelera;
    private JLabel txtCodDulceria;
    private JTextField txtNomDulceria;
    private JComboBox cbxTipoDulceria;
    private JTextField txtPrecioDulceria;
    private JTextArea txaDulceria;
    private JButton btnRegistarDulceria;
    private JButton btnMostrarCatalogoDulceria;
    private JButton btnVenderDulceria;
    private JButton btnAplicarPromocionDulceria;

   private final CineServicio cineServicio = new CineServicio();

   public VentanaCine(){

       setTitle("NovaCinema - Gestión de Cine");
       setContentPane(panelRaiz);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       setSize(900,650);
       setLocationRelativeTo(null);

       cbxFormato.setModel(new DefaultComboBoxModel<>(TipoFormato.values()));

       cbxTipoDulceria.setModel(new DefaultComboBoxModel<>(TipoProducto.values()));

       configurarEventos();

   }

   private void configurarEventos(){

       btnRegistrarPeli.addActionListener(e->{


           try{

               String codigo=txtCodigo.getText().trim();
               String titulo=txtTitulo.getText().trim();
               int duracion=Integer.parseInt(txtDuracion.getText().trim());
               int sala=Integer.parseInt(txtSala.getText().trim());
               int capacidad=Integer.parseInt(txtCapacidad.getText().trim());
               double precio=Double.parseDouble(txtPrecioBase.getText().trim());
               TipoFormato formato = (TipoFormato) cbxFormato.getSelectedItem();
               FuncionPelicula pelicula = new FuncionPelicula(codigo, titulo, precio, formato, sala, duracion, capacidad);

               cineServicio.registrarPelicula(pelicula);

               actualizarCartelera();
               limpiarCamposCartelera();



           }catch(NumberFormatException ex){

               JOptionPane.showMessageDialog(this, "Revise los campos numéricos", "Error", JOptionPane.ERROR_MESSAGE);
           }

       });

       btnVenderBoleto.addActionListener( e -> {

           String codigo= JOptionPane.showInputDialog(this, "Ingrese el código de la función");

       if(codigo==null || codigo.isBlank()){
           return;
       }

           Optional<FuncionPelicula> resultado = cineServicio.buscarPelicula(codigo.trim());

            if(resultado.isEmpty()) {

           JOptionPane.showMessageDialog(this, "No se encontró una función con el código" + codigo, "Sin resultado", JOptionPane.WARNING_MESSAGE);

           return;
           }

         FuncionPelicula pelicula=resultado.get();

         String textoCantidad=JOptionPane.showInputDialog(this, "Pelicula" + pelicula.getNombre() + "\nButacas Disponibles: " + pelicula.getAsientosDisponibles() + "\n\nCantidad de Boletos: "
         );

         if(textoCantidad==null || textoCantidad.isBlank()){

             return;
         }

         try{

             int cantidad=Integer.parseInt(textoCantidad.trim());

             Double total=cineServicio.venderBoletos(codigo.trim(), cantidad);

             if(total==null){
                 JOptionPane.showMessageDialog(this, "No se pudo realizar la venta \n" + "Verifique la cantidad y las butacas disponibles.", "Venta no realizada", JOptionPane.WARNING_MESSAGE);

                 return;

             }

             JOptionPane.showMessageDialog(this, String.format( "Venta realizada correctamente." + "\n\n Película: %S" +"\n\n Boletos: %d" + "\nTotal: $%.2f", pelicula.getNombre(), cantidad, total), "Taquilla", JOptionPane.INFORMATION_MESSAGE);

             actualizarCartelera();

         }catch(NumberFormatException ex){

             JOptionPane.showMessageDialog(this, "Debe ingresar una cantidad valida",  "Error ", JOptionPane.ERROR_MESSAGE);


         };


       });

       btnRegistarDulceria.addActionListener(e -> {

           try {
               String codigo= txtCodDulceria.getText().trim();
               String nombre= txtNomDulceria.getText().trim();
               double precio=Double.parseDouble(txtPrecioDulceria.getText().trim());
               TipoProducto tipo = (TipoProducto) cbxTipoDulceria.getSelectedItem();

               ProductoDulceria producto=new ProductoDulceria(codigo, nombre, precio, tipo);

               cineServicio.registrarProducto(producto);

               actualizarDulceria();
               limparCamposDulceria();


           }catch (NumberFormatException ex){

               JOptionPane.showMessageDialog(this, "Ingrese un precio valido.", "Error", JOptionPane.ERROR_MESSAGE);

           }

       });

       btnVenderDulceria.addActionListener(e -> {

           String codigo=JOptionPane.showInputDialog(this,"Ingrese el código del producto o combo");

           if(codigo==null || codigo.isBlank()){
               return;
           }

           Optional<ProductoDulceria> resultado=cineServicio.buscarProducto(codigo.trim());

           if(resultado.isEmpty()){

               JOptionPane.showMessageDialog(this, "No se encontró un producto con el código: " + codigo, "Sin Resultados", JOptionPane.WARNING_MESSAGE);



               return;
           }

           ProductoDulceria producto=resultado.get();
           String textoCantidad=JOptionPane.showInputDialog(this, "Producto: " + producto.getNombre() + "\nTipo: " + producto.getCategoria(),"\nPrecio: " + String.format("%2.f", producto.calcularPrecio()) + "Cantidad: ");

           if(textoCantidad==null || textoCantidad.isBlank()){

               return;

           }

           try{

               int cantidad = Integer.parseInt(textoCantidad.trim());
               Double total=cineServicio.venderProducto(codigo.trim(), cantidad);

               if(total==null){

                   JOptionPane.showMessageDialog(this, "No se encontró un producto con el código: " + codigo, "Sin Resultados", JOptionPane.INFORMATION_MESSAGE);


               }

           }catch (NumberFormatException ex){

               JOptionPane.showMessageDialog(this, "Ingrese una cantidad valida.", "Error", JOptionPane.ERROR_MESSAGE);


           }

       });


       btnMostrarFunciones.addActionListener(e -> actualizarCartelera());
       btnMostrarCatalogoDulceria.addActionListener(e -> actualizarDulceria());

       btnAplicarPromocionCartelera.addActionListener(e -> {

           txaCartelera.setText("----- Promoción Estudiante -----");

           for(FuncionPelicula pelicula : cineServicio.obtenerCartelera()){

               double precioNormal = pelicula.calcularPrecio();
               double precioPromocional= cineServicio.aplicarDescuentoPelicula(pelicula);
               txaCartelera.append(String.format("%s\n Precio normal: $%.2f\n Precio Estudiante: $%.2f\n Ahorro :$%.2f\n Ahorro: $%.2f \n ---------------------\n\n", pelicula.getNombre(), precioNormal, precioPromocional, precioNormal- precioPromocional));

           }

       });

       btnAplicarPromocionDulceria.addActionListener(e->{

           txaDulceria.setText("----- Promoción Dulcería -----\n\n");

           for (ProductoDulceria producto : cineServicio.obtenerDulceria()){
               double precioNormal=producto.calcularPrecio();
               double precioPromocional=cineServicio.aplicarDescuentoDulceria(producto);

               txaDulceria.append(String.format("%s\n Tipo: $%.2f\n Precio Normal: $%.2f\n Precio Estudiante:$%.2f\n Ahorro: $%.2f \n ---------------------\n\n", producto.getNombre(), precioNormal, precioPromocional, precioNormal- precioPromocional));

           }

       });


   }

   private void actualizarCartelera(){
       txaCartelera.setText("----- Cartelera -----\n\n");
       for(FuncionPelicula pelicula : cineServicio.obtenerCartelera()){
           txaCartelera.append(pelicula.getDetalle() + "\n\n");
       }
   }

   private void actualizarDulceria(){
       txaDulceria.setText("----- Dulceria -----\n\n");
       for(ProductoDulceria producto : cineServicio.obtenerDulceria()){
           txaDulceria.append(producto.getDetalle() + "\n\n");
       }

   }

   private void limpiarCamposCartelera(){

       txtCodigo.setText("");
       txtTitulo.setText("");
       txtDuracion.setText("");
       txtSala.setText("");
       txtCapacidad.setText("");
       txtPrecioBase.setText("");
       cbxFormato.setSelectedIndex(0);
       txtPrecioBase.requestFocus();


   }

   private void limparCamposDulceria(){

       txtCodDulceria.setText("");
       txtNomDulceria.setText("");
       txtPrecioDulceria.setText("");
       cbxTipoDulceria.setSelectedIndex(0);
       txtCodDulceria.requestFocus();

   }


}
