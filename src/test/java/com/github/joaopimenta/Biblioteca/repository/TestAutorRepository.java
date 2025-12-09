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
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@SpringBootTest
class TestAutorRepository {

    @Autowired
    AutorRepository repository;

    @Autowired
    LivroRepository livroRepository;

    @Test
    void salvarTest(){

        Autor autor = new Autor();
        autor.setNome("Machado de Assis");
        autor.setNacionalidade("Brasileiro");
        autor.setDataNascimento(LocalDate.of(1839, 6, 21));

        var autorSalvo = repository.save(autor);
        System.out.println("Autor Salvo: " + autorSalvo);

    }

    @Test
    void atualizarTest(){
        var id = UUID.fromString("353d9ad3-1c7f-44dd-918d-322fcfcd294d");
        Optional<Autor> provavelAutor = repository.findById(id);
        if(provavelAutor.isPresent()){
            Autor autorEncontrado = provavelAutor.get();
            System.out.println("Dados do autor: ");
            System.out.println(autorEncontrado);

            autorEncontrado.setDataNascimento(LocalDate.of(1877, 4, 12));

            repository.save(autorEncontrado);
        }


    }

    @Test
    void listarTest(){
        List<Autor> lista = repository.findAll();
        lista.forEach(System.out::println);
    }

    @Test
    void contarTest(){
        System.out.println("Contagem de autores: " + repository.count());
    }

    @Test
    void excluirPorIdTest(){
        var id = UUID.fromString("d13af42f-62a8-45a9-80b8-a11d063e5c09");
        var machadoDeAssis = repository.findById(id);
        repository.deleteById(id);
    }

    @Test
    void salvarAutorComLivrosTeste(){
        Autor autor = new Autor();
        autor.setNome("Dostoiévski");
        autor.setNacionalidade("Russo");
        autor.setDataNascimento(LocalDate.of(1821, 11, 11));

        Livro livro = new Livro();
        livro.setIsbn("8582852479");
        livro.setPreco(BigDecimal.valueOf(150));
        livro.setGenero(GeneroLivro.ROMANCE);
        livro.setTitulo("Memórias do subsolo");
        livro.setDataPublicacao(LocalDate.of(1864,01,01));
        livro.setAutor(autor);

        Livro livro2 = new Livro();
        livro2.setIsbn("321854326");
        livro2.setPreco(BigDecimal.valueOf(99));
        livro2.setGenero(GeneroLivro.ROMANCE);
        livro2.setTitulo("Crime e castigo");
        livro2.setDataPublicacao(LocalDate.of(1866,05,12));
        livro2.setAutor(autor);

        autor.setLivros(new ArrayList<>());
        autor.getLivros().add(livro);
        autor.getLivros().add(livro2);

        repository.save(autor);
        livroRepository.saveAll(autor.getLivros());
    }

    @Test
    void listarLivrosAutor(){
        var id = UUID.fromString("9fffbce8-fa1a-4e38-8842-dbb741b8f1ce");
        var autor = repository.findById(id).get();
        List<Livro> livrosLista = livroRepository.findByAutor(autor);
        autor.setLivros(livrosLista);
        autor.getLivros().forEach(System.out::println);
    }

}
