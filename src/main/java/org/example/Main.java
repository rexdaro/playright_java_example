package org.example;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {


            String userName = "standard_user";
            String password = "secret_sauce";

//            String userName2 = "standard_user";
//            String password2 = "secret_sauce";



            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                    .setHeadless(false).setSlowMo(500));

            BrowserContext context = browser.newContext();
            Page page = context.newPage();


            // grabamos el test
            context.tracing().start(new Tracing.StartOptions()
                    .setScreenshots(true)
                    .setSnapshots(true)
                    .setSources(true)


            );







            // navegamos a la pagina
            page.navigate("https://www.saucedemo.com/");

            // hacemos click en el campo de usuario
            page.locator("[data-test=\"username\"]").click();

            // escribimos el userName
            page.locator("[data-test=\"username\"]").fill(userName);

            //hacemos click en el campo password
            page.locator("[data-test=\"password\"]").click();

            // escribimos la pasword
            page.locator("[data-test=\"password\"]").fill(password);

            // hacemos click en el login button
            page.locator("#login-button").click();






//            BrowserContext context2 = browser.newContext();
//            Page page2 = context2.newPage();
//            // navegamos a la pagina
//            page2.navigate("https://www.saucedemo.com/");
//
//            // hacemos click en el campo de usuario
//            page2.locator("[data-test=\"username\"]").click();
//
//            // escribimos el userName
//            page2.locator("[data-test=\"username\"]").fill(userName2);
//
//            //hacemos click en el campo password
//            page2.locator("[data-test=\"password\"]").click();
//
//            // escribimos la pasword
//            page2.locator("[data-test=\"password\"]").fill(password2);
//
//            // hacemos click en el login button
//            page2.locator("#login-button").click();
//













            // hacemos una assert (una validacion que dice que estamos en el home de la pagina)
            assertThat(page.locator((".title"))).isVisible();

            System.out.println("El login funciona!");


            // Verificacion de producto agregado parte 1
            String firstProduct = page.textContent(".inventory_item_name");





            // damos click en el boton de agregar al carrito el producto  sauce labs backpack
            page.locator("[data-test=\"add-to-cart-sauce-labs-backpack\"]").click();

            // hacemos click en el carrito
            page.locator("[data-test=\"shopping-cart-link\"]").click();




            // Verificacion de producto agregado parte 2
            Locator cartItem = page.locator(".cart_list .inventory_item_name").first();
            assertThat(cartItem).hasText(firstProduct);
            System.out.println("el producto es el mismo!");


            // vamos a hacer una captura al carrito
            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("cart_screenshot.png")));


            //  hacemos click en el boton de menu
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Open Menu")).click();


            assertThat(page.locator(("#logout_sidebar_link"))).isVisible();
            System.out.println("El boton de logout es visible!");


            // hacemos click en el boton de logout que esta en el menu
            page.locator("#logout_sidebar_link").click();


            // validamos si hizo el logout!
            assertThat(page).hasURL("https://www.saucedemo.com/");
            assertThat(page.locator("#login-button")).isVisible();
            System.out.println("El logout se hizo correctamente y el boton de login es visible");




            // finalizando la grabacion
            context.tracing().stop(new Tracing.StopOptions()
                    .setPath(Paths.get("trace.zip"))
            );




        }
    }
}