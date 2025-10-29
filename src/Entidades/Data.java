package Entidades;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Data {
	
	public Data() {}

	public Data(String data_Hora) {
		Data_Hora = data_Hora;
	}

	LocalDateTime hoje = LocalDateTime.now();
	DateTimeFormatter DataFormatada = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	String Data = hoje.format(DataFormatada);
	
	DateTimeFormatter HoraFormatada = DateTimeFormatter.ofPattern("HH:mm:ss");
	String Horario = hoje.format(HoraFormatada);
	
	DateTimeFormatter Formato_Data_Hora = DateTimeFormatter.ofPattern("dd/MM/yyyy  HH:mm:ss");
    public String Data_Hora = hoje.format(Formato_Data_Hora); 
    
    
}
