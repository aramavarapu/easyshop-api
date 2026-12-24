package org.yearup.controllers;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;
import java.security.Principal;

@RestController
@RequestMapping("cart")
@CrossOrigin
@PreAuthorize("isAuthenticated()")
public class ShoppingCartController
{

    private ShoppingCartService shoppingCartService;
    private UserService userService;

    public ShoppingCartController(ShoppingCartService shoppingCartService, UserService userService)
    {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
    }

    private int getUserId(Principal principal)
    {
        return userService.getByUserName(principal.getName()).getId();
    }

    @GetMapping
    public ShoppingCart getCart(Principal principal)
    {
        return shoppingCartService.getByUserId(getUserId(principal));
    }

    @PostMapping("products/{productId}")
    public ResponseEntity<ShoppingCart> addProduct(@PathVariable int productId, Principal principal)
    {
        ShoppingCart cart = shoppingCartService.addProduct(getUserId(principal), productId);
        return ResponseEntity.status(HttpStatus.CREATED).body(cart);
    }

    @PutMapping("products/{productId}")
    public ShoppingCart updateProduct(@PathVariable int productId, @RequestBody ShoppingCartItem item, Principal principal)
    {
        return shoppingCartService.updateQuantity(getUserId(principal), productId, item.getQuantity());
    }

    @DeleteMapping
    public ShoppingCart clearCart(Principal principal)
    {
        int userId = getUserId(principal);
        shoppingCartService.clearCart(userId);
        return shoppingCartService.getByUserId(userId);
    }

}
