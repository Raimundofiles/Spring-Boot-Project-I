package github.com.Raimundofiles.Spring_Boot_Project_I.git.produtosapi.repository;

import github.com.Raimundofiles.Spring_Boot_Project_I.git.produtosapi.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, String> {

    List<Produto> findByNome(String nome);



}
