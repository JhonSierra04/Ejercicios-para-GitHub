Algoritmo CalculadoraBásicaSelecciónMúltiple
	
	Definir nr1,nr2,r como real
    Definir ocp Como Entero
	definir operacion Como Caracter

	
	Escribir " BIENVENIDO INGRESE SU OPCION "
	
	Escribir " 1: SUMAR, 2: RESTAR, 3: MULTIPLICAR, 4: DIVIDIR "
	Leer ocp
	
	Escribir "Ingrese el primer numero"
	Leer nr1
	Escribir "Ingrese el segundo numero"
	Leer nr2
	
	si (ocp==1) Entonces
		r<-nr1+nr2
		operacion<-"suma"
	SiNo
		si(ocp==2)
			r<-nr1-nr2
			operacion<-"resta"
		SiNo
			si(ocp==3)
				r<-nr1*nr2
				operacion<-"multiplicacion"
			SiNo
				si(ocp==4)
					r<-nr1/nr2
					operacion<-"division"
				SiNo
					Escribir "la opcion selecionadad no es valida"
					
				FinSi
			FinSi
			
		FinSi
		
	FinSi
	
	Escribir "el resultado de la operacion ",operacion," es:",r
	

	
FinAlgoritmo
