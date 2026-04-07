package com.example.projeto

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val btn0 = findViewById<Button>(R.id.numero0)
        val btn1 = findViewById<Button>(R.id.numero1)
        val btn2 = findViewById<Button>(R.id.numero2)
        val btn3 = findViewById<Button>(R.id.numero3)
        val btn4 = findViewById<Button>(R.id.numero4)
        val btn5 = findViewById<Button>(R.id.numero5)
        val btn6 = findViewById<Button>(R.id.numero6)
        val btn7 = findViewById<Button>(R.id.numero7)
        val btn8 = findViewById<Button>(R.id.numero8)
        val btn9 = findViewById<Button>(R.id.numero9)
        val soma = findViewById<Button>(R.id.soma)
        val subtracao = findViewById<Button>(R.id.subtração)
        val multiplicacao = findViewById<Button>(R.id.multiplicação)
        val divisao = findViewById<Button>(R.id.divisão)
        val igual = findViewById<Button>(R.id.igual)
        val limpar = findViewById<Button>(R.id.limpar)
        val visor = findViewById<TextView>(R.id.visor)
        var resultado = ""
        var operacao = ""
        var n1 = ""
        var n2 = ""
            soma.setOnClickListener {
                operacao = "+"
                visor.text = "$n1 $operacao"
            }
            multiplicacao.setOnClickListener {
                operacao = "x"
                visor.text = "$n1 $operacao"
            }
            divisao.setOnClickListener {
                operacao = "/"
                visor.text = "$n1 $operacao"
            }
            subtracao.setOnClickListener {
                operacao = "-"
                visor.text = "$n1 $operacao"
            }
            limpar.setOnClickListener {
                visor.text = ""
                n1 = ""
                n2 = ""
                operacao = ""
                resultado = ""
            }


            btn0.setOnClickListener {
                if (operacao == "") {
                    n1 += "0"
                    visor.text = n1
                } else {
                    n2 += "0"
                    visor.text = "$n1 $operacao $n2"

                }
            }

            btn1.setOnClickListener {
                if (operacao == "") {
                    n1 += "1"
                    visor.text = n1
                } else {
                    n2 += "1"
                    visor.text = "$n1 $operacao $n2"
                }
            }

            btn2.setOnClickListener {
                if (operacao == "") {
                    n1 += "2"
                    visor.text = n1
                } else {
                    n2 += "2"
                    visor.text = "$n1 $operacao $n2"
                }
            }
            btn3.setOnClickListener {
                if (operacao == "") {
                    n1 += "3"
                    visor.text = n1
                } else {
                    n2 += "3"
                    visor.text = "$n1 $operacao $n2"
                }
            }
            btn4.setOnClickListener {
                if (operacao == "") {
                    n1 += "4"
                    visor.text = n1
                } else {
                    n2 += "4"
                    visor.text = "$n1 $operacao $n2"
                }
            }
            btn5.setOnClickListener {
                if (operacao == "") {
                    n1 += "5"
                    visor.text = n1
                } else {
                    n2 += "5"
                    visor.text = "$n1 $operacao $n2"
                }
            }
            btn6.setOnClickListener {
                if (operacao == "") {
                    n1 += "6"
                    visor.text = n1
                } else {
                    n2 += "6"
                    visor.text = "$n1 $operacao $n2"
                }
            }
            btn7.setOnClickListener {
                if (operacao == "") {
                    n1 += "7"
                    visor.text = n1
                } else {
                    n2 += "7"
                    visor.text = "$n1 $operacao $n2"
                }
            }
            btn8.setOnClickListener {
                if (operacao == "") {
                    n1 += "8"
                    visor.text = n1
                } else {
                    n2 += "8"
                    visor.text = "$n1 $operacao $n2"
                }
            }
            btn9.setOnClickListener {
                if (operacao == "") {
                    n1 += "9"
                    visor.text = n1
                } else {
                    n2 += "9"
                    visor.text = "$n1 $operacao $n2"
                }
            }

        igual.setOnClickListener {
            if (n1 != "" && n2 != "") {
                val int1 = n1.toFloat()
                val int2 = n2.toFloat()

                val valor = when (operacao) {
                    "+" -> int1 + int2
                    "-" -> int1 - int2
                    "x" -> int1 * int2
                    "/" ->{
                        if (int2==0f){
                            resultado="erro"
                            n1 =""
                            0f

                        }else {
                            int1 / int2
                        }
                    }
                    else -> 0f
                }
                if (resultado != "erro") {
                    if (valor % 1f == 0f) {
                        resultado = valor.toInt().toString()
                    } else {
                        resultado = valor.toString()
                    }
                    n1 = resultado
                }
                visor.text = resultado
                resultado = ""
                n2 = ""
                operacao = ""
            }
        }




    }
}
