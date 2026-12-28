package org.yearup.repository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;
import org.yearup.service.ProductService;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest
{
    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void search_withNoFilters_returnsAllProducts()
    {
        // arrange
        Product featured = new Product();
        featured.setFeatured(true);

        Product notFeatured = new Product();
        notFeatured.setFeatured(false);

        when(productRepository.findAll()).thenReturn(List.of(featured, notFeatured));

        // act
        List<Product> results = productService.search(null, null, null, null);

        // assert
        assertEquals(2, results.size());
    }

    @Test
    void update_changesStock()
    {
        // arrange
        Product existing = new Product();
        existing.setStock(10);

        Product changes = new Product();
        changes.setStock(75);

        when(productRepository.findById(1)).thenReturn(Optional.of(existing));
        when(productRepository.save(existing)).thenReturn(existing);

        // act
        Product result = productService.update(1, changes);

        // assert
        assertEquals(75, result.getStock());
    }
}