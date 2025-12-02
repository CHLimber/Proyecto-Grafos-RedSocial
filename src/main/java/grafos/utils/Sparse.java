package grafos.utils;
import java.util.List;
/**
 *
 * @author Limber
 */
public class Sparse {
    int cant;
    int cantBits;
    Bitwise C[];
    
    
    public Sparse(int nroDeVertices){
        int numeroBitwise= (nroDeVertices * nroDeVertices)/32;
        if ((nroDeVertices * nroDeVertices) % 32 != 0) {
            numeroBitwise++;
        }
        this.C=new Bitwise[numeroBitwise];
        cant = nroDeVertices;
        cantBits = numeroBitwise;
        for (int i = 0; i < numeroBitwise; i++) {
            C[i] = new Bitwise();
        }
    }
    
    public void insertar(int fila, List<Integer> aristas){
        int pos = fila * cant;
        for (Integer i : aristas) {
            setBit(pos + i + 1);
        }
    }
    
    public void insertar(List<List<Integer>> listaDeAdyacencias){
        for (int i = 0; i < listaDeAdyacencias.size(); i++) {
            insertar(i, listaDeAdyacencias.get(i));
        }
    }
    
    public void setBit(int ele) {
        C[calcNBW(ele)].SetBit1(calcNbit(ele));
    }
    
    private int calcNBW(int ele){
        return (ele - 1) / 32;
    }
    
    private int calcNbit(int ele){
        return((ele - 1) % 32) + 1;
    }
    
    public void eliminar(int ele) {
        C[calcNBW(ele)].SetBit0(calcNbit(ele));
    }
    
    public boolean pertenece(int ele){
        return(C[calcNBW(ele)].GetBit(calcNbit(ele)) == 1);
    }    
    
    public boolean todosSon1(){
        int totalBits = cant * cant;
        int bitsRestantes = totalBits % 32;

        for (int i = 0; i < cantBits - 1; i++) {
            if (C[i].getBit() != 0xFFFFFFFF)
                return false;
        }

        if (bitsRestantes == 0)
            return C[cantBits - 1].getBit() == 0xFFFFFFFF;

        return C[cantBits - 1].getBit() == (1 << bitsRestantes) - 1;
    }
    
    public boolean esSimetrica() {
        for (int fila = 1; fila <= cant; fila++) {
            for (int col = fila + 1; col <= cant; col++) {

                int pos1 = (fila - 1) * cant + col;
                int pos2 = (col - 1) * cant + fila;

                if (pertenece(pos1) != pertenece(pos2)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public void simetrica(){
        for (int fila = 1; fila <= cant; fila++) {
            for (int col = fila + 1; col <= cant; col++) {

                int pos1 = (fila - 1) * cant + col;
                int pos2 = (col - 1) * cant + fila;

                if (pertenece(pos1)) {
                    setBit(pos2);
                }
            }
        }
    }
    
    public boolean todosSon0(){
        for (Bitwise bit : C){
            if (bit.getBit() != 0) return false;
        }
        return true;
    }
    
    public void warshall(){
        for (int pivote = 0; pivote < cant; pivote++){
            warshall(pivote);
        }
    }
    
    public void warshall(int pivote) {
        for (int fila = 0; fila < cant; fila++) {
            if (fila != pivote) {
                for (int columna = 0; columna < cant; columna++) {
                    if (columna != pivote) {

                        int elemento = fila * cant + columna + 1;        
                        int eleFilaPivote = fila * cant + pivote + 1;    
                        int elePivoteCol  = pivote * cant + columna + 1; 

                        if (!pertenece(elemento)) {
                            if (pertenece(eleFilaPivote) && pertenece(elePivoteCol)) {
                                setBit(elemento);
                            }
                        }
                    }
                }
            }
        }
    }
    
    public boolean esConexo(){
        warshall();
        return todosSon1();
    }
    
    public boolean esDebilmenteConexo(){
        simetrica();
        warshall();
        return todosSon1();
    }
    
    public boolean esFuertementeConexo() {
        warshall();
        return todosSon1();
    }
    
    @Override
    public String toString(){
        StringBuilder s = new StringBuilder();
        for (int j = 0; j < cant; j++) {
            s.append("|");
            for (int i = j * cant; i < (j + 1) * cant; i++) {
                s.append(pertenece(i+1) ? "  1" : "  0");
            }
            s.append("  |\n");
        }
        return s.toString();
    }
}
