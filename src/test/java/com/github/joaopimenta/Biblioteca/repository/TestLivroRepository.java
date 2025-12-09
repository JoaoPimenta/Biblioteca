package com.github.joaopimenta.Biblioteca.repository;

import com.github.joaopimenta.Biblioteca.model.Autor;
import com.github.joaopimenta.Biblioteca.model.GeneroLivro;
import com.github.joaopimenta.Biblioteca.model.Livro;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@SpringBootTest
class TestLivroRepository {

    @Autowired
    LivroRepository repository;

    @Autowired
    AutorRepository autorRepository;

    @Test
    void salvarTest(){
        Livro livro = new Livro();
        livro.setIsbn("4002-8922");
        livro.setPreco(BigDecimal.valueOf(150));
        livro.setGenero(GeneroLivro.BIOGRAFIA);
        livro.setTitulo("Nada pode me ferir");
        livro.setDataPublicacao(LocalDate.of(2018,12,4));

        Autor autor = autorRepository
                .findById(UUID.fromString("c0ef98fb-51c4-413f-a4da-60a0a3ab21e7"))
                .orElse(null);

        livro.setAutor(autor);
        repository.save(livro);

    }

    @Test
    void salvarAutoreLivroTest(){
        Livro livro = new Livro();
        livro.setIsbn("6546534");
        livro.setPreco(BigDecimal.valueOf(150));
        livro.setGenero(GeneroLivro.BIOGRAFIA);
        livro.setTitulo("O alquimista");
        livro.setDataPublicacao(LocalDate.of(2018,12,4));

        Autor autor = new Autor();
        autor.setNome("Paulo Coelho");
        autor.setNacionalidade("Brasileiro");
        autor.setDataNascimento(LocalDate.of(1849, 8, 22));

        autorRepository.save(autor);
        livro.setAutor(autor);
        repository.save(livro);

    }

    @Test
    void atualizarAutorLivro(){
        UUID id = UUID.fromString("10be11ed-3e54-432d-bf06-dafae15880f9");
        var livroAtualizar = repository.findById(id)
                .orElse(null);

        UUID idAutor = UUID.fromString("c0ef98fb-51c4-413f-a4da-60a0a3ab21e7");
        Autor JorgeBemJor = autorRepository.findById(idAutor).orElse(null);

        livroAtualizar.setAutor(JorgeBemJor);

        repository.save(livroAtualizar);


    }

    @Test
    void deletar(){
        UUID id = UUID.fromString("10be11ed-3e54-432d-bf06-dafae15880f9");
        repository.deleteById(id);
    }

    @Test
    @Transactional
    void buscarLivroTest(){
        UUID id = UUID.fromString("93ae4d84-b2c2-4054-bdbf-df6df16267f2");
        Livro livro = repository.findById(id).orElse(null);
        System.out.println("Livro: ");
        System.out.println(livro.getTitulo());
        System.out.println("Autor: ");
        System.out.println(livro.getAutor().getNome());
    }

    @Test
    void buscarPorTituloTest(){
        List<Livro> lista = repository.findByTitulo("Memórias do subsolo");
        lista.forEach(System.out::println);
    }

    @Test
    void buscarPorIsbnTest(){
        List<Livro> lista = repository.findByIsbn("8582852479");
        lista.forEach(System.out::println);
    }

    @Test
    void buscarPorTituloEPrecoTest(){
        var preco = BigDecimal.valueOf(99);
        List<Livro> lista = repository.findByTituloAndPreco("Crime e castigo", preco);
        lista.forEach(System.out::println);
    }

}