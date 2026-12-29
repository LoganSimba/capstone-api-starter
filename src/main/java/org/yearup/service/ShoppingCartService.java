package org.yearup.service;

import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

import java.util.List;

@Service
public class ShoppingCartService {
    // a shopping cart is built from cart rows plus a product lookup for each row
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService) {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getByUserId(int userId) {
        ShoppingCart cart = new ShoppingCart();

        //get this user's rows from the shopping_cart table
        List<CartItem> cartItems = shoppingCartRepository.findByUserId(userId);

        for (CartItem cartItem : cartItems) {
            // look up the full product for this row
            Product product = productService.getById(cartItem.getProductId());

            // build the item for the response
            ShoppingCartItem item = new ShoppingCartItem();
            item.setProduct(product);
            item.setQuantity(cartItem.getQuantity());

            cart.add(item);
        }

        // load the user's cart rows, look up each product, and build the ShoppingCart
        return cart;
    }

    // add additional methods here
    //method to add a product in the cart
    public ShoppingCart addProduct(int userId, int productId) {
        CartItem cartItem = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        if (cartItem == null) {
            //not in the cart yet, so add it with quantity 1
            cartItem = new CartItem();
            cartItem.setUserId(userId);
            cartItem.setProductId(productId);
            cartItem.setQuantity(1);
        } else {
            //already in the cart, so add 1 more
            cartItem.setQuantity(cartItem.getQuantity() + 1);
        }

        shoppingCartRepository.save(cartItem);
        return getByUserId(userId);
    }

    @Transactional
    public ShoppingCart clearCart(int userId)
    {   //delete anc clear the whole cart
        shoppingCartRepository.deleteByUserId(userId);
        return getByUserId(userId);//return the cart of that user id, a empty one
    }

    //method to update cart, pass it the userid, productid and quantity
    public ShoppingCart updateQuantity(int userId, int productId, int quantity){
        CartItem cartItem = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        if(cartItem == null){//check if the cartItem is empty, if so print a message
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product is not in the cart");
        }
        //edge case scenario where a quantity would be less than 1, print a message
        if (quantity < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantity must be at least 1");
        }

        cartItem.setQuantity(quantity);//set the quantity to the desired                                                         // 3. use it
        shoppingCartRepository.save(cartItem);//save
        return getByUserId(userId);//return the updated cart of the userId
    }

}
