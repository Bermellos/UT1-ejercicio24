
import java.util.Comparator;
import java.util.function.Predicate;

import ucu.edu.aed.tda.ListaEnlazada;
import ucu.edu.aed.tda.TDAConjunto;
import ucu.edu.aed.tda.TDALista;

public class Conjunto<T extends Comparable<T>> implements TDAConjunto<T> {

    private final ListaEnlazada<T> lista;
    private final Comparator<T> comparador;

    public Conjunto(Comparator<T> comparador) {
        this.lista = new ListaEnlazada<>();
        this.comparador = comparador;
    }

    public Conjunto(Comparator<T> comparador, ListaEnlazada lista) {
        this.comparador = comparador;
        this.lista = lista;
    }

    //Métodos propios del conjunto

    /**
     * Agrega sin duplicados y manteniendo el orden
     * Sobreescribe el agregar(T) de TDALista para aplicar la restricción de conjunto.
     */
    public void agregar(T elem) {
        for (int i = 0; i < lista.tamaño(); i++) {
            int cmp = comparador.compare(elem, lista.obtener(i));
            if (cmp == 0) return;           // duplicado, no agregar
            if (cmp < 0) { lista.agregar(i, elem); return; }
        }
        lista.agregar(elem);
    }

    public TDAConjunto<T> union(TDAConjunto<T> otro) {
        Conjunto<T> resultado = new Conjunto<>(comparador);
        int i = 0, j = 0;
        while (i < this.tamaño() && j < otro.tamaño()) {
            T a = this.obtener(i);
            T b = otro.obtener(j);
            int cmp = comparador.compare(a, b);
            if (cmp < 0)      { resultado.lista.agregar(a); i++; }
            else if (cmp > 0) { resultado.lista.agregar(b); j++; }
            else              { resultado.lista.agregar(a); i++; j++; }
        }
        while (i < this.tamaño())  resultado.lista.agregar(this.obtener(i++));
        while (j < otro.tamaño())  resultado.lista.agregar(otro.obtener(j++));
        return resultado;
    }

    @Override
    public TDAConjunto<T> interseccion(TDAConjunto<T> otro) {
        Conjunto<T> resultado = new Conjunto<>(comparador);
        int i = 0, j = 0;
        while (i < this.tamaño() && j < otro.tamaño()) {
            T a = this.obtener(i);
            T b = otro.obtener(j);
            int cmp = comparador.compare(a, b);
            if (cmp < 0)      i++;
            else if (cmp > 0) j++;
            else              { resultado.lista.agregar(a); i++; j++; }
        }
        return resultado;
    }

    @Override
    public TDAConjunto<T> diferencia(TDAConjunto<T> otro) {
        Conjunto<T> resultado = new Conjunto<>(comparador);
        int i = 0, j = 0;
        while (i < this.tamaño() && j < otro.tamaño()) {
            T a = this.obtener(i);
            T b = otro.obtener(j);
            int cmp = comparador.compare(a, b);
            if (cmp < 0)      { resultado.lista.agregar(a); i++; } // a no está en otro
            else if (cmp > 0) j++;                                  // b no interesa
            else              { i++; j++; }                         // está en ambos, se omite
        }
        // lo que queda en this y no se procesó tampoco está en otro
        while (i < this.tamaño()) resultado.lista.agregar(this.obtener(i++));
        return resultado;
    }

    @Override
    public boolean esSubconjuntoDe(TDAConjunto<T> otro) {
        // Cada elemento de this debe estar en otro
        for (int i = 0; i < this.tamaño(); i++) {
            if (!otro.contiene(this.obtener(i))) return false;
        }
        return true;
    }

    // ── Delegación a la lista interna (métodos de TDALista) ───────────────────

    @Override
    public void agregar(int index, T elem)  { lista.agregar(index, elem); }

    @Override
    public T obtener(int index)             { return lista.obtener(index); }

    @Override
    public T remover(int index)             { return lista.remover(index); }

    @Override
    public boolean remover(T elem)          { return lista.remover(elem); }

    @Override
    public boolean contiene(T elem)         { return lista.contiene(elem); }

    @Override
    public int indiceDe(T elem)             { return lista.indiceDe(elem); }

    @Override
    public T buscar(Predicate<T> criterio)  { return lista.buscar(criterio); }

    @Override
    public TDALista<T> ordenar(Comparator<T> comp) { return lista.ordenar(comp); }

    @Override
    public int tamaño()                     { return lista.tamaño(); }

    @Override
    public boolean esVacio()                { return lista.esVacio(); }

    @Override
    public void vaciar()                    { lista.vaciar(); }

    @Override
    public String toString()                { return lista.toString(); }
}