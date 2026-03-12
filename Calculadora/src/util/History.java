package util;

import model.Operation;

import java.util.ArrayList;
import java.util.List;

public class History {
    private List<Operation> historico = new ArrayList<>();

    public void add(Operation op){
        historico.add(op);
    }
    public void mostrar(){
        int contador = 1;
        for(Operation op : historico){
            System.out.println(contador + ") " + op);
            contador++;
        }
    }
    public void clear(){
        System.out.println("Historico apagado");
        historico.clear();
    }

}
