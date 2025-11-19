package com.getafe.tienda.negocio;

import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;

import com.getafe.tienda.modelo.Fabricante;
import com.getafe.tienda.modelo.Producto;
import com.getafe.tienda.persistencia.FabricanteDao;
import com.getafe.tienda.persistencia.FabricanteDaoImpl;
import com.getafe.tienda.persistencia.ProductoDao;
import com.getafe.tienda.persistencia.ProductoDaoImpl;

public class TiendaImpl implements Tienda {

	private ProductoDao pDao;
	private FabricanteDao fDao;
	
	public TiendaImpl()
	{
		pDao= new ProductoDaoImpl();
		fDao= new FabricanteDaoImpl();
	}
	@Override
	public Set<Producto> getProductos() {
		Set<Producto> resu = new TreeSet<Producto>(getComparatorProductos());
		resu.addAll(pDao.findAll());
		return resu;
	}

	
	
	@Override
	public Set<Producto> getProductos(String descripcion) {
		Set<Producto> resu = new TreeSet<Producto>(getComparatorProductos());
		resu.addAll(pDao.findByDescripcion(descripcion));
		return resu;
	}

	private Comparator<Producto> getComparatorProductos()
	{
		return (p1,p2) ->{
		Collator col = Collator.getInstance(new Locale("es"));
		return col.compare(p1.getProducto(),p2.getProducto());
		};
		
	}
	@Override
	public Set<Fabricante> getFabricantes() {
		Set<Fabricante> resu = new TreeSet<Fabricante>(getComparatorFabricantes());
		resu.addAll(fDao.findAll());
		return resu;
	}
	
	private Comparator<Fabricante> getComparatorFabricantes()
	{
		return (f1,f2)->{
			Collator col = Collator.getInstance(new Locale("es"));
			return col.compare(f1.getFabricante(), f2.getFabricante());
			
		};
		
	}

}
