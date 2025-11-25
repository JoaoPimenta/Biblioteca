package com.github.joaopimenta.Biblioteca.repository;

import com.github.joaopimenta.Biblioteca.model.Autor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@SpringBootTest
class TestAutorRepository {

    @Autowired
    AutorRepository repository;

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

}
