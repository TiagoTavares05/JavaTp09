package Pessoa;
import TPSemana11.*;
import tpsemana11.ALDAL;

public class PessoaBLL {
    
    public static String validaCampos(Pessoa umaPessoa){
        if (umaPessoa.getCpf() == null || umaPessoa.getCpf().isEmpty()) {
            return "Cpf é obrigatório";
        }
        
        if (umaPessoa.getNome() == null || umaPessoa.getNome().isEmpty()) {
            return "Nome é obrigatório";
        }   
        if (umaPessoa.getEmail() == null || umaPessoa.getEmail().isEmpty()) {
            return "Email é obrigatório";
        }
        
        if (umaPessoa.getMae() == null || umaPessoa.getMae().isEmpty()) {
            return "Mãe é obrigatório";
        }
        ALDAL.set(umaPessoa);
        return "Sucesso";
    }
    
    public static String validaCamposUpdates (Pessoa umaPessoa, Pessoa chave){
        
        if (chave.getCpf() == null || chave.getCpf().isEmpty()) {
            return "Cpf é obrigatório";
        }
        
        if (umaPessoa.getNome() == null || umaPessoa.getNome().isEmpty()) {
            return "Nome é obrigatório";
        }   
        if (umaPessoa.getEmail() == null || umaPessoa.getEmail().isEmpty()) {
            return "Email é obrigatório";
        }
        
        if (umaPessoa.getMae() == null || umaPessoa.getMae().isEmpty()) {
            return "Mãe é obrigatório";
        }

        ALDAL.update(umaPessoa, chave);
        return "Sucesso";
    }
    
    public static String validaWhere(Pessoa umaPessoa, char op){
        
        if (umaPessoa.getCpf() == null || umaPessoa.getCpf().isEmpty()) 
        {
            return "CPF é obrigatório";
        }
        if(op=='d'){
            ALDAL.delete(umaPessoa);
            return "Deletado com Sucesso";
        }else{
            ALDAL.get(umaPessoa);
            return "Sucesso";
        }
        
    }
}
