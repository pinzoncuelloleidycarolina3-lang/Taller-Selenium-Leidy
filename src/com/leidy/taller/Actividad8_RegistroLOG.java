package com.leidy.taller;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.LocalDateTime;

public class Actividad8_RegistroLOG {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Path carpetaLogs = Paths.get("logs");
        try {
            if (!Files.exists(carpetaLogs)) Files.createDirectories(carpetaLogs);
            FileWriter log = new FileWriter("logs/busqueda_productos.log", true);

            log.write("=== INICIO " + LocalDateTime.now() + " ===\n");

            driver.get("https://automationexercise.com/products");
            log.write("Página abierta: " + driver.getCurrentUrl() + "\n");

            WebElement campoBusqueda = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
            log.write("Campo de búsqueda localizado.\n");

            campoBusqueda.sendKeys("shirt");
            log.write("Texto ingresado: shirt\n");

            WebElement btnBuscar = driver.findElement(By.id("submit_search"));
            btnBuscar.click();
            log.write("Botón de búsqueda presionado.\n");

            WebElement encabezado = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".features_items h2")));
            log.write("Resultados visibles. Encabezado: " + encabezado.getText() + "\n");
            System.out.println("Encabezado encontrado: " + encabezado.getText());

            log.write("=== FIN " + LocalDateTime.now() + " ===\n");
            log.close();
            System.out.println("Log generado en logs/busqueda_productos.log");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}