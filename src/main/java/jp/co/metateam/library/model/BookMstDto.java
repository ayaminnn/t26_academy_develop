package jp.co.metateam.library.model;

import java.sql.Timestamp;

import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;

/**
 * 書籍マスタDTO
 */
@Getter
@Setter
public class BookMstDto {
    private Long id;

    private String title;

    private String isbn;

}