package fr.simplon.domedespuys.service.interfaces;

import fr.simplon.domedespuys.exception.InvalidFileException;

public interface IDelete {

    boolean delete(String id) throws InvalidFileException;

}