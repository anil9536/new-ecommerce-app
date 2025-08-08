    package com.anil.new_ecommerce_app.entity;

    import jakarta.persistence.*;
    import lombok.*;

    import java.util.List;

    @Entity
    @NoArgsConstructor
    @AllArgsConstructor
    @Getter
    @Setter
    public class Category
    {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long categoryId;
        private String categoryName;

        @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
        private List<Product> products;
    }
