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

## How to run it

1. Clone the repository and open it in IntelliJ.
2. In MySQL Workbench, run the script for your store from the database folder.
3. Check the database username and password in application.properties.
4. Run the main application class. The API starts at http://localhost:8080.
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

## Screenshots
![CheckOutCart.png](images/CheckOutCart.png)
![MinAndMaxPrice.png](images/MinAndMaxPrice.png)