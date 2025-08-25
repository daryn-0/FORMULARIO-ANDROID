package com.example.semana01_formulario

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.textfield.TextInputEditText

class ProductoFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_producto, container, false)
        val nombre = view.findViewById<TextInputEditText>(R.id.edtNombreProducto)
        val precio = view.findViewById<TextInputEditText>(R.id.edtPrecio)
        val spinner: Spinner = view.findViewById(R.id.spinnerCategoria)
        val chkDisponibilidad = view.findViewById<CheckBox>(R.id.chkDisponible)
        val btnGuardar = view.findViewById<Button>(R.id.btnGuardar)

        val adapter = ArrayAdapter.createFromResource(
            requireContext(),
            R.array.categorias_array,
            android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        btnGuardar.setOnClickListener {
            val nombretxt = nombre.text.toString().trim()
            val preciotxt = precio.text.toString().trim()
            val categoriatxt = spinner.selectedItem.toString()
            val categoriaPos = spinner.selectedItemPosition

            if (nombretxt.isNotBlank()) {
                if (preciotxt.isNotBlank()) {
                    if (categoriaPos != 0) {
                        if (chkDisponibilidad.isChecked) {
                            Toast.makeText(
                                requireContext(),
                                "Producto registrado: $nombretxt, $preciotxt, $categoriatxt",
                                Toast.LENGTH_LONG
                            ).show()
                            nombre.text?.clear()
                            precio.text?.clear()
                            spinner.setSelection(0)
                            chkDisponibilidad.isChecked = false
                        } else {
                            Toast.makeText(
                                requireContext(),
                                "Debe marcar disponibilidad",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    } else {
                        Toast.makeText(
                            requireContext(),
                            "Debe seleccionar una categoria",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                } else {
                    Toast.makeText(
                        requireContext(),
                        "Debe ingresar un precio",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } else {
                Toast.makeText(
                    requireContext(),
                    "Debe ingresar nombre del producto",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        return view
    }
}