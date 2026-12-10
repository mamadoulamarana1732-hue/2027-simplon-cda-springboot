package fr.simplon.domedespuys.Controllers;

import com.fasterxml.jackson.annotation.JsonView;
import fr.simplon.domedespuys.entities.Image;
import fr.simplon.domedespuys.entities.Product;
import fr.simplon.domedespuys.exception.InvalidFileException;
import fr.simplon.domedespuys.service.interfaces.IImageService;
import fr.simplon.domedespuys.service.interfaces.IProductService;
import fr.simplon.domedespuys.view.ImageView;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@RestController
@AllArgsConstructor
@RequestMapping("/api/admin/image")
public class ImageRestController {

    private IImageService imageService;
    private IProductService productService;

    @PostMapping(path = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @JsonView(ImageView.ImageDetailView.class)
    public Image uploadImage(
            @RequestParam String productId,
            @RequestParam("file") MultipartFile file,
            @RequestParam(defaultValue = "false") boolean isDefault
    ) throws InvalidFileException {
        Product product = productService.getById(productId);
        if (product == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit introuvable");
        }
        return imageService.upload(file, isDefault, product);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteImage(@PathVariable String id) throws InvalidFileException {
        if (!imageService.delete(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Image introuvable");
        }
    }

}