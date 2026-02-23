package br.ueg.exitus.sincronizacao.controle;

import br.ueg.exitus.modelo.AnoSemestre;
import br.ueg.exitus.modelo.Campus;
import br.ueg.exitus.modelo.Matriz;
import br.ueg.exitus.modelo.Professor;
import br.ueg.exitus.plugin.PluginFactory;
import br.ueg.exitus.plugin.PluginInitException;
import br.ueg.exitus.utils.Retorno;

public class MatrizPluginControle extends PluginControle{
	
	private AnoSemestre anoSemestre;

	public MatrizPluginControle (Professor p, AnoSemestre anoSemestre) throws PluginInitException {
		super(p);
		this.anoSemestre = anoSemestre;
	}

	public Retorno<Matriz> buscarMatrizes(){
		Retorno<Matriz> ret = plugin.getMatrizes(anoSemestre);
		PluginFactory.getInstancia().returnPlugin(plugin);
		return ret;
	}

}
