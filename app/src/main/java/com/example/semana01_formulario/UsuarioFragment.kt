package com.example.semana01_formulario

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.textfield.TextInputEditText

class UsuarioFragment : Fragment(R.layout.fragment_usuario) {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_usuario, container, false)
        val nombre = view.findViewById<TextInputEditText>(R.id.txtNombre)
        val correo = view.findViewById<TextInputEditText>(R.id.txtCorreo)
        val genero = view.findViewById<RadioGroup>(R.id.rgGenero)
        val chkTerminos = view.findViewById<CheckBox>(R.id.chkTerminos)
        val btnRegistrar = view.findViewById<Button>(R.id.btnRegistrar)

        btnRegistrar.setOnClickListener {
            val nombretxt = nombre.text.toString().trim()
            val correotxt = correo.text.toString().trim()
            val generoSeleccionado = genero.checkedRadioButtonId

            if (nombretxt.isNotBlank()) {
                if (correotxt.isNotBlank()) {
                    if (generoSeleccionado != -1) {
                        if (chkTerminos.isChecked) {
                            val generotxt =
                                view.findViewById<RadioButton>(generoSeleccionado).text.toString()
                                Toast.makeText(
                                requireContext(),
                                    "Registro exitoso: $nombretxt, $correotxt, $generotxt",
                                Toast.LENGTH_LONG
                            ).show()
                            nombre.text?.clear()
                            correo.text?.clear()
                            chkTerminos.isChecked = false

                            parentFragmentManager.beginTransaction()
                                .replace(R.id.fragment_container, ProductoFragment())
                                .addToBackStack(null)
                                .commit()
                        } else {
                            Toast.makeText(
                                requireContext(),
                                "Debe aceptar los terminos y condiciones",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    } else {
                        Toast.makeText(requireContext(), "Debe seleccionar un genero", Toast.LENGTH_LONG).show()
                    }
                } else {
                    Toast.makeText(requireContext(), "Debe ingresar un correo", Toast.LENGTH_LONG).show()
                }
            } else {
                Toast.makeText(requireContext(), "Debe ingresar nombre", Toast.LENGTH_LONG).show()
            }
        }
        return view
    }
}
