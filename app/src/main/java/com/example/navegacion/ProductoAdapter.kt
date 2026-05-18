package com.example.navegacion

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProductoAdapter(private val productos: List<Producto>) :
    RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder>() {

    class ProductoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNombre: TextView = view.findViewById(R.id.tvNombre)
        val tvCodigo: TextView = view.findViewById(R.id.tvCodigo)
        val tvPrecio: TextView = view.findViewById(R.id.tvPrecio)
        val tvStock: TextView = view.findViewById(R.id.tvStock)
        val tvLinea: TextView = view.findViewById(R.id.tvLinea)
        val tvUnidad: TextView = view.findViewById(R.id.tvUnidad)
        val tvUnidEmpaque: TextView = view.findViewById(R.id.tvUnidEmpaque)
        val tvCosto: TextView = view.findViewById(R.id.tvCosto)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_producto, parent, false)
        return ProductoViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductoViewHolder, position: Int) {
        val producto = productos[position]
        holder.tvNombre.text = producto.des
        holder.tvCodigo.text = "Código: ${producto.codpro}"
        holder.tvPrecio.text = "Precio: Bs${producto.preciov}"
        holder.tvStock.text = "Stock: ${producto.existencia}"
        holder.tvLinea.text = "Línea: ${producto.linea}"
        holder.tvUnidad.text = "Unid. Venta: ${producto.univen}"
        holder.tvUnidEmpaque.text = "Empaque: ${producto.uniem}"
        holder.tvCosto.text = "Costo: Bs${producto.costop}"
    }

    override fun getItemCount() = productos.size
}
