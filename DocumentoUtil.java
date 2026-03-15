public class DocumentoUtil {


	public static String gerarCPF() {  
		String iniciais = "";  
		Integer numero;  
		for (int i = 0; i < 9; i++) {  
			numero = (int) (Math.random() * 10);  
			iniciais += numero.toString();  
		}  
		return iniciais + calcularDigitoVerificador(iniciais);  
	}  

	public static boolean validarCPF(String cpf) {  
		if (cpf.length() != 11)  
			return false;  

		String numDig = cpf.substring(0, 9);  
		return calcularDigitoVerificador(numDig).equals(cpf.substring(9, 11));  
	} 

	public static void main (String args[]){
		System.out.println(gerarCPF());
		System.out.println(validarCPF(gerarCPF()));
	}


	private static String calcularDigitoVerificador(String num) {
		Integer primDig, segDig;
		int soma = 0, peso = 10;
		for (int i = 0; i < num.length(); i++)
			soma += Integer.parseInt(num.substring(i, i + 1)) * peso;

		if (soma % 11 == 0 | soma % 11 == 1)  
			primDig = 0;  
		else  
			primDig = 11 - (soma % 11);  

		soma = 0;  
		peso = 11;  
		for (int i = 0; i < num.length(); i++)  
			soma += Integer.parseInt(num.substring(i, i + 1)) * peso--;  

		soma += primDig.intValue() * 2;  
		if (soma % 11 == 0 | soma % 11 == 1)  
			segDig = 0;  
		else  
			segDig = 11 - (soma % 11);  

		return primDig.toString() + segDig.toString();  
	}  

}
