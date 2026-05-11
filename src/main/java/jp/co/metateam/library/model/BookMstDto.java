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

    @NotBlank(message = "書籍名は必須です")
    @Size(max = 255, message = "書籍名は255文字以下で入力してください")
    private String title;

    @NotBlank(message = "ISBNは必須です")
    @Pattern(regexp = "\\d{13}", message = "ISBNは13文字の半角数字で入力してください")
    private String isbn;

    private Long id;
}
