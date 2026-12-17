package biblioteca_api.biblioteca.autor;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/autor")
@RequiredArgsConstructor
public class AutorController {

    private final AutorService autorService;
}
