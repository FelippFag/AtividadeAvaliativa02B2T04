package fag.objetos;

public class Carro {

	private String nomeCarro;
	private String modeloCarro;
	private String corCarro;
	private int vaga;
	
	public Carro() {}
	
	public Carro(String nomeCarro, String modeloCarro, String corCarro, int vaga) {
		setNomeCarro(nomeCarro);
		setModeloCarro(modeloCarro);
		setCorCarro(corCarro);
		setVaga(vaga);
	}
	
	public void setNomeCarro(String nomeCarro) {
		if(nomeCarro != null && !nomeCarro.isBlank()) {
			this.nomeCarro = nomeCarro;
		}
	}
	
	public void setModeloCarro(String modeloCarro) {
		if(modeloCarro != null && !modeloCarro.isBlank()) {
			this.modeloCarro = modeloCarro;
		}
	}
	
	public void setCorCarro(String corCarro) {
		if(corCarro != null && !corCarro.isBlank()) {
			this.corCarro = corCarro;
		}
	}
	
	public void setVaga(int vaga) {
		if(vaga >= 0) {
			this.vaga = vaga;
		}
	}

	public String getNomeCarro() {
		return nomeCarro;
	}

	public String getModeloCarro() {
		return modeloCarro;
	}

	public String getCorCarro() {
		return corCarro;
	}

	public int getVaga() {
		return vaga;
	}
	
	public void mostrarCarroEstacionado() {
		System.out.printf("Nome carro: %s. Modelo do carro: %s. Cor do carro: %s. Vaga estacionada: %d", nomeCarro, modeloCarro, corCarro, vaga);
	}
	

}
