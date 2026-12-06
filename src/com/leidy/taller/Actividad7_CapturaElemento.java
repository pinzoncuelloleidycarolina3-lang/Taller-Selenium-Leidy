package com.leidy.taller;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Actividad7_CapturaElemento {
    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Path carpeta = Paths.get("evidencias_elementos");
        if (!Files.exists(carpeta)) Files.createDirectories(carpeta);
        try {
            driver.get("https://automationexercise.com/");

            WebElement tarjeta = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".product-image-wrapper")));

            File screenshot = tarjeta.getScreenshotAs(OutputType.FILE);
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            Path destino = carpeta.resolve("producto_" + timestamp + ".png");
            Files.copy(screenshot.toPath(), destino, StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Captura guardada en: " + destino.toAbsolutePath());
            System.out.println("¿Archivo existe? " + Files.exists(destino));
        } finally {
            driver.quit();
        }
    }
}