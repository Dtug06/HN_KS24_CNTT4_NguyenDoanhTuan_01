package org.example.hn_ks24_cntt4_nguyendoanhtuan.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class BookDTO {

    private Long id;
    @NotBlank(message = "Khong duoc de trong")
    @Size(min=3,max=100,message = "Do dai cho phep tu 3 den 100")
    private String title;
    @NotBlank(message = "Khong duoc de trong")
    @Pattern(regexp = "//S+",message = "Khong duoc co khoang trang")
    private String author;
    @Min(value = 0,message ="Phai la so nguyen va lon hon 0")
    private String quantity;

    private String coverImage;

    public BookDTO() {
    }

    public BookDTO(Long id, String title, String author, String quantity, String coverImage) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.quantity = quantity;
        this.coverImage = coverImage;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }
}
