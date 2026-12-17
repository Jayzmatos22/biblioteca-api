package biblioteca_api.biblioteca.autor;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

import java.util.UUID;


@Entity
@Table(name = "author")
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name", nullable = false)
    @Size(min = 2, max = 100, message = "Mínimo de 2 e máximo de 100 caracteres")
    private String name;

    protected Autor() { }

}
