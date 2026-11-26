Algoritmo TablaMultiplicarConteoPares
	
	Definir num Como Entero
	Definir pares,resultado Como entero
	
	
	Escribir "Digite el numero"
	Leer num
	
	Para i<-1 Hasta 10 Con Paso 1 Hacer
		
		resultado=num*i
		Escribir num," * " , i, " = ", resultado
		si(resultado mod  2==0) Entonces
			pares=pares+1
			
		FinSi
		escribir "los numero de pares son : ", pares
	FinPara

	

	
FinAlgoritmo
