# E-Commerce API

The backend for an online store. Shoppers can browse and search products and keep a shopping cart, and admins can manage what the store sells. Everything is saved in a MySQL database, so it is still there the next time you run the app.

## Features

- Register and log in. Logging in gives you a token that the app uses to know who you are.
- View all categories, one category, or the products in a category.
- Search products and combine filters such as category, price range, and subcategory.
- Admins can add, change, and delete categories and products.
- Logged-in users can see their cart, add products, change quantities, and empty it.
- The cart is saved, so it is still there the next time you log in.
- Status codes for requests that are not allowed or ask for something that does not exist.
- Logged-in users can view and update their own profile.
- Checkout with POST /orders turns the cart into an order, with one line item per product, then empties the cart.

## How to run it

1. Clone the repository and open it in IntelliJ.
2. In MySQL Workbench, run database/create_database_easyshop.sql.
3. Set the DB_PASSWORD environment variable to your MySQL password. In IntelliJ, open Run > Edit Configurations, select ECommerceApplication, and add DB_PASSWORD=your_password under Environment variables.
4. Run ECommerceApplication. The API starts at http://localhost:8080.
5. Open the store website, or send requests with Insomnia.

## Interesting code

The database only stores a user ID, product ID, and quantity for each cart row. To show a full cart, the service looks up the product for each row and adds it to the cart.

```java
public ShoppingCart getByUserId(int userId)
    {
        ShoppingCart cart = new ShoppingCart();

        for (CartItem row : shoppingCartRepository.findByUserId(userId))
        {
            ShoppingCartItem item = new ShoppingCartItem();
            item.setProduct(productService.getById(row.getProductId()));
            item.setQuantity(row.getQuantity());
            cart.add(item);
        }
        return cart;
    }
```

## Future versions

| Priority | Feature | What would change |
|---|---|---|
| 1 | Checkout button on the website | Have the website send POST /orders |
| 2 | Order history | Add GET /orders for the logged-in user in the order controller and service |
| 3 | Stock checks at checkout | Have OrderService check and lower each product's stock |
| 4 | Product reviews | Add a reviews table with its own model, repository, service, and controller |

## Screenshots
![CheckOutCart.png](images/check-out-cart.png)
![MinAndMaxPrice.png](images/min-and-max-price.png)
![set-up-tests.png](images/set-up-tests.png)
![categories-tests.png](images/categories-tests.png)
![bug-fixes-tests.png](images/bug-fixes-tests.png)
![shopping-cart-tests.png](images/shopping-cart-tests.png)
![user-profile-tests.png](images/user-profile-tests.png)
![checkout-tests.png](images/checkout-tests.png)