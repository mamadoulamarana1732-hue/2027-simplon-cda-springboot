package fr.simplon.domedespuys.Controllers;

import com.fasterxml.jackson.annotation.JsonView;
import fr.simplon.domedespuys.dto.BrandDTO;
import fr.simplon.domedespuys.dto.PageResponse;
import fr.simplon.domedespuys.entities.Brand;
import fr.simplon.domedespuys.exception.InvalidFileException;
import fr.simplon.domedespuys.service.interfaces.IBrandService;
import fr.simplon.domedespuys.view.BrandView;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api/brand")
public class BrandRestController {

    private final IBrandService brandService;

    @GetMapping
    @JsonView(BrandView.BrandListView.class)
    public PageResponse<Brand> getBrandList(@PageableDefault(size = 20, sort = "title") Pageable pageable) {
        return PageResponse.of(brandService.getCollection(pageable));
    }
   /* @GetMapping
    @JsonView(BrandView.BrandListView.class)
    public List<Brand> getBrands() {
        return brandService.getCollection();
    }
*/
    @GetMapping("/{id}")
    @JsonView(BrandView.BrandDetailView.class)
    public Brand getBrandById(@PathVariable String id) {
        return brandService.getById(id);
    }

    @PostMapping
    @JsonView(BrandView.BrandDetailView.class)
    @ResponseStatus(HttpStatus.CREATED)

    public Brand createBrand(@Valid @RequestBody BrandDTO dto) {
        return brandService.create(dto);
    }

    @PutMapping("/{id}")
    @JsonView(BrandView.BrandDetailView.class)
    public Brand updateBrand(@PathVariable String id, @RequestBody BrandDTO dto) {
        return brandService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @JsonView(BrandView.BrandDetailView.class)
    public boolean delete(@PathVariable String id) throws InvalidFileException {
        return brandService.delete(id);
    }

}