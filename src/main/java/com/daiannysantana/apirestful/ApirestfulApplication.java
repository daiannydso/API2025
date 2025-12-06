package com.daiannysantana.apirestful;

import com.daiannysantana.apirestful.model.*;
import com.daiannysantana.apirestful.repository.*;
import com.daiannysantana.apirestful.auth.model.Usuario;
import com.daiannysantana.apirestful.auth.repository.UsuarioRepository;
import com.daiannysantana.apirestful.auth.util.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Year;

@RequiredArgsConstructor
@SpringBootApplication
public class ApirestfulApplication implements CommandLineRunner {

    private final AlunoRepository alunoRepository;
    private final InscricaoRepository inscricaoRepository;
    private final TurmaRepository turmaRepository;
    private final ProfessorRepository professorRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public static void main(String[] args) {
        SpringApplication.run(ApirestfulApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        Usuario admin = new Usuario("Admin", "admin@iduff.net", "desweb", Role.ADMIN);
        admin.setSenha(passwordEncoder.encode(admin.getSenha()));
        usuarioRepository.save(admin);

        Usuario user = new Usuario("User", "user@iduff.net", "desweb", Role.USER);
        user.setSenha(passwordEncoder.encode(user.getSenha()));
        usuarioRepository.save(user);

        Aluno aluno1 = new Aluno(
                "Lucas Lima",
                LocalDate.of(2000, 4, 26),
                LocalDate.of(2020, 3, 10),
                "Pedagogia",
                "Rua Passo da Pátria, 90",
                "(21) 90000-0000",
                "lucas_lima@teste.com",
                "111.111.111-11"
        );
        alunoRepository.save(aluno1);

        Aluno aluno2 = new Aluno(
                "Larissa Manoela",
                LocalDate.of(1995, 6, 16),
                LocalDate.of(2017, 2, 1),
                "Farmácia",
                "Avenida Amaral Peixoto, 20",
                "(21) 91111-1111",
                "larissa_manoela@teste.com",
                "222.222.222-22"
        );
        alunoRepository.save(aluno2);

        Aluno aluno3 = new Aluno(
                "Ana Carolina",
                LocalDate.of(2003, 5, 29),
                LocalDate.of(2023, 4, 6),
                "Ciência da Computação",
                "Rua Guarani, 2000",
                "(21) 92222-2222",
                "ana_carolina@teste.com",
                "333.333.333-33"
        );
        alunoRepository.save(aluno3);

        Aluno aluno4 = new Aluno(
                "Antônio Carlos",
                LocalDate.of(1959, 7, 19),
                LocalDate.of(2010, 5, 6),
                "Engenharia Civil",
                "Rua Jornalista Roberto Marinho, 56",
                "(21) 93333-3333",
                "antonio_carlos@teste.com",
                "444.444.444-44"
        );
        alunoRepository.save(aluno4);

        Aluno aluno5 = new Aluno(
                "Mariazinha",
                LocalDate.of(1959, 7, 19),
                LocalDate.of(2010, 5, 6),
                "Engenharia Civil",
                "Rua Jornalista Roberto Marinho, 56",
                "(21) 93333-3333",
                "mariazinha@teste.com",
                "555.555.555-55"
        );
        alunoRepository.save(aluno5);

        Aluno aluno6 = new Aluno(
                "Joaninha",
                LocalDate.of(1959, 7, 19),
                LocalDate.of(2010, 5, 6),
                "Engenharia Civil",
                "Rua Jornalista Roberto Marinho, 56",
                "(21) 93333-3333",
                "joaninha@teste.com",
                "666.666.666-66"
        );
        alunoRepository.save(aluno6);

        Aluno aluno7 = new Aluno(
                "Joãozinho",
                LocalDate.of(1959, 7, 19),
                LocalDate.of(2010, 5, 6),
                "Engenharia Civil",
                "Rua Jornalista Roberto Marinho, 56",
                "(21) 93333-3333",
                "joaozinho@teste.com",
                "777.777.777-77"
        );
        alunoRepository.save(aluno7);

        Aluno aluno8 = new Aluno(
                "Leonardinho",
                LocalDate.of(1959, 7, 19),
                LocalDate.of(2010, 5, 6),
                "Engenharia Civil",
                "Rua Jornalista Roberto Marinho, 56",
                "(21) 93333-3333",
                "leonardinho@teste.com",
                "888.888.888-88"
        );
        alunoRepository.save(aluno8);

        Aluno aluno9 = new Aluno(
                "Gabrielzinho",
                LocalDate.of(1959, 7, 19),
                LocalDate.of(2010, 5, 6),
                "Engenharia Civil",
                "Rua Jornalista Roberto Marinho, 56",
                "(21) 93333-3333",
                "gabrielzinho@teste.com",
                "999.999.999-99"
        );
        alunoRepository.save(aluno9);

        Aluno aluno10 = new Aluno(
                "Aninha",
                LocalDate.of(1959, 7, 19),
                LocalDate.of(2010, 5, 6),
                "Engenharia Civil",
                "Rua Jornalista Roberto Marinho, 56",
                "(21) 93333-3333",
                "aninha@teste.com",
                "101.010.101-01"
        );
        alunoRepository.save(aluno10);

        Aluno aluno11 = new Aluno(
                "Karina",
                LocalDate.of(1959, 7, 19),
                LocalDate.of(2010, 5, 6),
                "Engenharia Civil",
                "Rua Jornalista Roberto Marinho, 56",
                "(21) 93333-3333",
                "karina@teste.com",
                "011.011.011-01"
        );
        alunoRepository.save(aluno11);

        Aluno aluno12 = new Aluno(
                "Felícia",
                LocalDate.of(1959, 7, 19),
                LocalDate.of(2010, 5, 6),
                "Engenharia Civil",
                "Rua Jornalista Roberto Marinho, 56",
                "(21) 93333-3333",
                "felicia@teste.com",
                "121.212.121-21"
        );
        alunoRepository.save(aluno12);

        Aluno aluno13 = new Aluno(
                "Hortência",
                LocalDate.of(1959, 7, 19),
                LocalDate.of(2010, 5, 6),
                "Engenharia Civil",
                "Rua Jornalista Roberto Marinho, 56",
                "(21) 93333-3333",
                "hortencia@teste.com",
                "131.313.131-31"
        );
        alunoRepository.save(aluno13);

        Aluno aluno14 = new Aluno(
                "Sarah",
                LocalDate.of(1959, 7, 19),
                LocalDate.of(2010, 5, 6),
                "Engenharia Civil",
                "Rua Jornalista Roberto Marinho, 56",
                "(21) 93333-3333",
                "sarah@teste.com",
                "141.414.141-41"
        );
        alunoRepository.save(aluno14);

        Aluno aluno15 = new Aluno(
                "Martinha",
                LocalDate.of(1959, 7, 19),
                LocalDate.of(2010, 5, 6),
                "Engenharia Civil",
                "Rua Jornalista Roberto Marinho, 56",
                "(21) 93333-3333",
                "martinha@teste.com",
                "151.515.151-51"
        );
        alunoRepository.save(aluno15);

        Aluno aluno16 = new Aluno(
                "Gilberto Gil",
                LocalDate.of(1959, 7, 19),
                LocalDate.of(2010, 5, 6),
                "Engenharia Civil",
                "Rua Jornalista Roberto Marinho, 56",
                "(21) 93333-3333",
                "gilberto_gil@teste.com",
                "161.616.161-61"
        );
        alunoRepository.save(aluno16);

        Aluno aluno17 = new Aluno(
                "Fernandinha",
                LocalDate.of(1959, 7, 19),
                LocalDate.of(2010, 5, 6),
                "Engenharia Civil",
                "Rua Jornalista Roberto Marinho, 56",
                "(21) 93333-3333",
                "fernandinha@teste.com",
                "171.717.171-71"
        );
        alunoRepository.save(aluno17);

        Aluno aluno18 = new Aluno(
                "Clodovil",
                LocalDate.of(1959, 7, 19),
                LocalDate.of(2010, 5, 6),
                "Engenharia Civil",
                "Rua Jornalista Roberto Marinho, 56",
                "(21) 93333-3333",
                "clodovil@teste.com",
                "181.818.181-81"
        );
        alunoRepository.save(aluno18);

        Aluno aluno19 = new Aluno(
                "Hebe Camargo",
                LocalDate.of(1959, 7, 19),
                LocalDate.of(2010, 5, 6),
                "Engenharia Civil",
                "Rua Jornalista Roberto Marinho, 56",
                "(21) 93333-3333",
                "hebe_camargo@teste.com",
                "191.919.191-91"
        );
        alunoRepository.save(aluno19);

        Aluno aluno20 = new Aluno(
                "Penelope",
                LocalDate.of(1959, 7, 19),
                LocalDate.of(2010, 5, 6),
                "Engenharia Civil",
                "Rua Jornalista Roberto Marinho, 56",
                "(21) 93333-3333",
                "penelope@teste.com",
                "202.020.202-02"
        );
        alunoRepository.save(aluno20);

        Professor professor1 = new Professor(
                "Gustavo Borges",
                LocalDate.of(1975, 12, 25),
                LocalDate.of(2015, 1, 5),
                "Avenida Rio Branco, 40",
                "(21) 94444-4444",
                "gustavo_borges@teste.com"
        );
        professorRepository.save(professor1);

        Professor professor2 = new Professor(
                "Maria Clara",
                LocalDate.of(1980, 10, 12),
                LocalDate.of(2000, 8, 4),
                "Rua Presidente Backer, 4",
                "(21) 95555-5555",
                "maria_clara@teste.com"
        );
        professorRepository.save(professor2);

        Professor professor3 = new Professor(
                "Flávia Alessandra",
                LocalDate.of(1943, 7, 21),
                LocalDate.of(1999, 3, 3),
                "Rua Doutor Mario Vianna, 965",
                "(21) 96666-6666",
                "flavia_alessandra@teste.com"
        );
        professorRepository.save(professor3);

        Professor professor4 = new Professor(
                "Leandro Karnal",
                LocalDate.of(1987, 3, 27),
                LocalDate.of(2004, 8, 4),
                "Estrada Bento Pestana, 343",
                "(21) 97777-7777",
                "leandro_karnal@teste.com"
        );
        professorRepository.save(professor4);

        Disciplina disciplina1 = new Disciplina(
                "TCC-00226",
                "Desenvolvimento Web",
                60L
        );
        disciplinaRepository.save(disciplina1);

        Disciplina disciplina2 = new Disciplina(
                "TCC-00297",
                "Inteligência Artificial",
                60L
        );
        disciplinaRepository.save(disciplina2);

        Disciplina disciplina3 = new Disciplina(
                "TCC-00307",
                "Programação Científica",
                60L
        );
        disciplinaRepository.save(disciplina3);

        Turma turma1 = new Turma(
                "A001",
                Year.of(2025),
                2L,
                DayOfWeek.MONDAY,
                LocalTime.of(9, 0),
                LocalTime.of(11, 0),
                disciplina1,
                professor1
        );
        turmaRepository.save(turma1);

        Turma turma2 = new Turma(
                "A002",
                Year.of(2025),
                2L,
                DayOfWeek.WEDNESDAY,
                LocalTime.of(11, 0),
                LocalTime.of(13, 0),
                disciplina1,
                professor2
        );
        turmaRepository.save(turma2);

        Turma turma3 = new Turma(
                "A003",
                Year.of(2025),
                2L,
                DayOfWeek.TUESDAY,
                LocalTime.of(11, 0),
                LocalTime.of(13, 0),
                disciplina2,
                professor3
        );
        turmaRepository.save(turma3);

        Turma turma4 = new Turma(
                "B001",
                Year.of(2025),
                2L,
                DayOfWeek.THURSDAY,
                LocalTime.of(7, 0),
                LocalTime.of(9, 0),
                disciplina3,
                professor4
        );
        turmaRepository.save(turma4);

        Inscricao inscricao1 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno1,
                turma3
        );
        inscricaoRepository.save(inscricao1);

        Inscricao inscricao2 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno2,
                turma3
        );
        inscricaoRepository.save(inscricao2);

        Inscricao inscricao3 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno3,
                turma3
        );
        inscricaoRepository.save(inscricao3);

        Inscricao inscricao4 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno4,
                turma3
        );
        inscricaoRepository.save(inscricao4);

        Inscricao inscricao5 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno5,
                turma3
        );
        inscricaoRepository.save(inscricao5);

        Inscricao inscricao6 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno6,
                turma3
        );
        inscricaoRepository.save(inscricao6);

        Inscricao inscricao7 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno7,
                turma3
        );
        inscricaoRepository.save(inscricao7);

        Inscricao inscricao8 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno8,
                turma3
        );
        inscricaoRepository.save(inscricao8);

        Inscricao inscricao9 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno9,
                turma3
        );
        inscricaoRepository.save(inscricao9);

        Inscricao inscricao10 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno10,
                turma3
        );
        inscricaoRepository.save(inscricao10);

        Inscricao inscricao11 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno11,
                turma3
        );
        inscricaoRepository.save(inscricao11);

        Inscricao inscricao12 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno12,
                turma3
        );
        inscricaoRepository.save(inscricao12);

        Inscricao inscricao13 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno13,
                turma3
        );
        inscricaoRepository.save(inscricao13);

        Inscricao inscricao14 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno14,
                turma3
        );
        inscricaoRepository.save(inscricao14);

        Inscricao inscricao15 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno15,
                turma3
        );
        inscricaoRepository.save(inscricao15);

        Inscricao inscricao16 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno16,
                turma3
        );
        inscricaoRepository.save(inscricao16);

        Inscricao inscricao17 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno1,
                turma2
        );
        inscricaoRepository.save(inscricao17);

        Inscricao inscricao18 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno4,
                turma2
        );
        inscricaoRepository.save(inscricao18);

        Inscricao inscricao19 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno10,
                turma2
        );
        inscricaoRepository.save(inscricao19);

        Inscricao inscricao20 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno12,
                turma2
        );
        inscricaoRepository.save(inscricao20);

        Inscricao inscricao21 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno14,
                turma2
        );
        inscricaoRepository.save(inscricao21);

        Inscricao inscricao22 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno16,
                turma2
        );
        inscricaoRepository.save(inscricao22);

        Inscricao inscricao23 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno18,
                turma2
        );
        inscricaoRepository.save(inscricao23);

        Inscricao inscricao24 = new Inscricao(
                LocalDate.of(2025, 8, 1),
                aluno1,
                turma4
        );
        inscricaoRepository.save(inscricao24);
    }
}
