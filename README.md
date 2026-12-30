# Video Game Store API

A Spring Boot REST API for an online video game store. Shoppers can browse and search products, manage a saved cart, update their profile, and check out. Admins can manage products and categories.

I took over an existing Version 1 API as the backend developer, fixed its bugs, and added new features.

## Built With

Java, Spring Boot, Spring Security (JWT), Spring Data JPA, MySQL, JUnit, Mockito, and Insomnia

## What I Did

**Bugs fixed**
- **Product search:** products that weren't featured never showed up in results
- **Product update:** changes to stock were never saved

**Features added**
- Browse categories, with admin-only create, update, and delete
- Shopping cart that is still there after logging out
- View and update a user profile
- Checkout that turns a cart into an order

## Screenshots

### Home Page
![Home page](images/home.png)

### Shopping Cart
![Shopping cart](images/cart.png)

### Checkout in Insomnia
![Checkout](images/checkout.png)

## Endpoints

| Method | URL | Access |
|---|---|---|
| POST | `/register`, `/login` | Everyone |
| GET | `/products`, `/products/{id}` | Everyone |
| POST, PUT, DELETE | `/products` | Admin |
| GET | `/categories`, `/categories/{id}`, `/categories/{id}/products` | Everyone |
| POST, PUT, DELETE | `/categories` | Admin |
| GET, DELETE | `/cart` | Logged in |
| POST, PUT | `/cart/products/{id}` | Logged in |
| GET, PUT | `/profile` | Logged in |
| POST | `/orders` | Logged in |

## Database Design

```mermaid
erDiagram
    USERS ||--|| PROFILES : has
    USERS ||--o{ SHOPPING_CART : adds
    USERS ||--o{ ORDERS : places
    CATEGORIES ||--o{ PRODUCTS : contains
    PRODUCTS ||--o{ SHOPPING_CART : "is in"
    ORDERS ||--|{ ORDER_LINE_ITEMS : contains
    PRODUCTS ||--o{ ORDER_LINE_ITEMS : "is in"
```

## Interesting Code: Checkout

```java
@Transactional
public Order checkout(int userId)
{
    ShoppingCart cart = shoppingCartService.getByUserId(userId);
    if (cart.getItems().isEmpty())
    {
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Your cart is empty");
    }

    // ...build the order using the address from the user's profile...
    Order savedOrder = orderRepository.save(order);

    for (ShoppingCartItem item : cart.getItems().values())
    {
        OrderLineItem lineItem = new OrderLineItem();
        lineItem.setOrderId(savedOrder.getOrderId());
        lineItem.setProductId(item.getProduct().getProductId());
        lineItem.setSalesPrice(item.getProduct().getPrice());
        lineItem.setQuantity(item.getQuantity());
        lineItem.setDiscount(item.getDiscountPercent());
        orderLineItemRepository.save(lineItem);
    }

    shoppingCartService.clearCart(userId);
    return savedOrder;
}
```

The order is saved first because each line item needs its ID. The price is copied so the order keeps what the customer paid, even if the price changes later. `@Transactional` makes it all-or-nothing: if any step fails, everything is undone.

## How to Run

1. Run the video game store script from the `database` folder in MySQL Workbench.
2. Set your MySQL username and password in `application.properties`.
3. Run the application. It starts at `http://localhost:8080`.
4. Log in with a sample user, such as `user` or `admin`. The password is `password`.

## Future Features

1. Order history
2. Remove a single item from the cart
3. Reduce stock after checkout
4. Product reviews and ratings
5. Online payments
