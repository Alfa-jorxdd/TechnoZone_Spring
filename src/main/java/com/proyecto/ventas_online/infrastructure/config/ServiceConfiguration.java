package com.proyecto.ventas_online.infrastructure.config;

import com.proyecto.ventas_online.application.event.DomainEventListener;
import com.proyecto.ventas_online.application.ports.out.*;
import com.proyecto.ventas_online.application.ports.out.payment.PaymentConfirmationPort;
import com.proyecto.ventas_online.application.ports.out.payment.PaymentGatewayPort;
import com.proyecto.ventas_online.application.service.*;
import com.proyecto.ventas_online.application.service.payment.PaymentGatewayRegistry;
import com.proyecto.ventas_online.application.service.payment.state.context.PurchaseContextFactory;
import com.proyecto.ventas_online.infrastructure.adapter.out.event.EventBus;
import com.proyecto.ventas_online.infrastructure.adapter.out.session.inmemory.InMemorySessionContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.List;

@Configuration
public class ServiceConfiguration {

    @Bean
    public ProductService productService(ProductRepositoryPort productRepositoryPort,
                                         CategoryRepositoryPort categoryRepositoryPort,
                                         DomainEventPublisher publisher) {
        return new ProductService(productRepositoryPort, categoryRepositoryPort, publisher);
    }

    @Bean
    public CartProductUpdatedListener cartProductUpdatedListener(CartRepositoryPort carts){
        return new CartProductUpdatedListener(carts);
    }

    @Bean
    public CartProductDeletedListener cartProductDeletedListener(CartRepositoryPort cats){
        return new CartProductDeletedListener(cats);
    }

    @Bean
    public EventBus eventBus(List<DomainEventListener<?>> listeners){
        return new EventBus(listeners);
    }

    @Bean
    public UserService userService(UserRepositoryPort repositoryPort,
                                   PasswordHasher passwordHasher,
                                   SessionContext sessionContext){
        return new UserService(repositoryPort, passwordHasher, sessionContext);
    }

    @Bean
    public CartService cartService(CartRepositoryPort cartRepositoryPort,
                                   ProductRepositoryPort productRepositoryPort,
                                   UserRepositoryPort userRepositoryPort,
                                   SessionContext sessionContext){
        return new CartService(cartRepositoryPort, productRepositoryPort
                , userRepositoryPort, sessionContext);
    }

    @Bean
    public CategoryService categoryService(
            CategoryRepositoryPort categoryRepositoryPort,
            ProductRepositoryPort productRepositoryPort){
        return new CategoryService(
                categoryRepositoryPort,
                productRepositoryPort);
    }

    @Bean
    public AuthService authService(PasswordHasher passwordHasher,
                                   SessionContext sessionContext,
                                   UserRepositoryPort userRepositoryPort){
        return new AuthService(passwordHasher, sessionContext, userRepositoryPort);
    }

    @Bean
    public PurchaseService purchaseService(PurchaseRepositoryPort purchases,
                                           CartRepositoryPort carts,
                                           ProductRepositoryPort products,
                                           SessionContext sessionContext,
                                           PaymentGatewayRegistry gatewayRegistry,
                                           PurchaseContextFactory contextFactory) {
        return new PurchaseService(purchases, carts,sessionContext,
                gatewayRegistry,products, contextFactory);
    }

    @Bean
    public PurchaseContextFactory purchaseContextFactory(PurchaseRepositoryPort purchases,
                                                         ProductRepositoryPort products,
                                                         CartRepositoryPort carts) {
        return new PurchaseContextFactory(purchases, products, carts);
    }

    @Bean
    public PaymentGatewayRegistry paymentGatewayRegister(
            List<PaymentGatewayPort<?,?>> gateways,
            List<PaymentConfirmationPort<?>> confirms
    ){
        return new PaymentGatewayRegistry(gateways,confirms);
    }

    @Profile("memory")
    @Bean
    public SessionContext sessionContext() {
        return InMemorySessionContext.getInstance();
    }
}
