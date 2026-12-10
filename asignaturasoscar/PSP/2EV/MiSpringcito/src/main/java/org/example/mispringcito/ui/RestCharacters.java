package org.example.mispringcito.ui;

import org.example.mispringcito.data.model.Characters;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/characterslist")
public class RestCharacters {

    @GetMapping("/{name}/{country}")
    public Characters getPath(@PathVariable String name, @PathVariable String country) {
        return new Characters(name, country);
    }

    @GetMapping
    public List<Characters> getAll() {
        return List.of(new Characters("Jin", "Japan"),
                new Characters("Nina", "Ireland"),
                new Characters("Hwoarang", "Korea"),
                new Characters("Xiaoyu", "China"),
                new Characters("Christie", "Brazil"),
                new Characters("Leroy", "USA")
                );
    }

}
