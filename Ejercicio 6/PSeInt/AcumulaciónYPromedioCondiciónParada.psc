Algoritmo AcumulaciónYPromedioCondiciónParada
	
    Definir num, suma, contador, promedio Como Real
    suma<-0
    contador<-0
    
    Escribir "Digite  un número mayor o igual a cero "
    Leer num
	
    Mientras num >= 0 Hacer
        suma<-suma+num          
        contador<-contador+1   
        
        Escribir "Ingrese otro número "
        Leer num                    
    FinMientras
    
    Si contador>0 Entonces
        promedio<-suma/contador
        Escribir "Cantidad de números válidos: ", contador
        Escribir "Suma total: ", suma
        Escribir "Promedio: ", promedio
    Sino
        Escribir "No se ingresaron números válidos "
    FinSi
FinAlgoritmo
