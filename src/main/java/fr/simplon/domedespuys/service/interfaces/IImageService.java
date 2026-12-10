package fr.simplon.domedespuys.service.interfaces;

import fr.simplon.domedespuys.dto.ImageDTO;
import fr.simplon.domedespuys.entities.Image;
import fr.simplon.domedespuys.entities.Product;
import fr.simplon.domedespuys.exception.InvalidFileException;
import org.springframework.web.multipart.MultipartFile;

public interface IImageService extends IDelete
{
    Image upload(MultipartFile file, boolean isDefault, Product product) throws InvalidFileException;

    Image create(ImageDTO dto, Product product);
    void flush();

    Image updateCover(Long id, MultipartFile file);
}
