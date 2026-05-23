package entidades;

import java.util.ArrayList;
import java.util.List;

public class Produtos {
	
public Produtos(){}
	
	public String []Nomes = {"Vazio","FEIJÃO","ARROZ","CAFÉ","AÇÚCAR","LEITE LIQUIDO","LEITE EM PÓ"};
	public String []Descricoes= {"Vazio","Feijão 1kg marca Manolinho","Arroz 1kg marca Tio João","Café 400G marca Maratá","Açúcar 1kg marca Bright","Leite Liquido 1L marca Damare","Leite em pó 400G marca Itambé"};
    public Integer []Quantidades = {0,10,20,30,40,50,60};
    public Double []PrecoUnitario = {0.0,6.30,5.10,15.25,5.0,6.10,7.44};
   
    public Double Subtotal = 0.0;
    public Double Total =0.0;
   
    public double []Valor=new double[7];
    public List<Double> subtotal = new ArrayList<>();
    
    
    
    
   

    
}
