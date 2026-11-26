Algoritmo DeterminaciónParidadYSignoNúmero
	
Definir  numer Como Entero
	
Escribir "Digite el numero"
Leer numer

si numer>=0 Entonces
	 Escribir "el numero es positivo"
    SiNo
	si numer<0 Entonces
		Escribir "el numero es negativo"
	SiNo
		si numer=0 Entonces
			Escribir "el numero es cero"
		FinSi
	FinSi

   FinSi

si numer%2=0 Entonces
	 Escribir numer, " es un numero par"
     
    SiNo
	 Escribir numer, " es un numero impar"
	 
	 
   FinSi
FinAlgoritmo