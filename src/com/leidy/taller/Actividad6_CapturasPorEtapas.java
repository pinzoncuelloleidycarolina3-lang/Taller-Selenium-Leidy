package com.leidy.taller;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class Actividad6_CapturasPorEtapas {
    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Path carpeta = Paths.get("evidencias");
        if (!Files.exists(carpeta)) Files.createDirectories(carpeta);
        try {
            driver.get("https://www.demoblaze.com/");

            File srcInicio = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(srcInicio.toPath(), carpeta.resolve("01_inicio.png"), StandardCopyOption.REPLACE_EXISTING);

            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Nokia lumia 1520"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".product-deatil")));

            File srcDetalle = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(srcDetalle.toPath(), carpeta.resolve("02_detalle_producto.png"), StandardCopyOption.REPLACE_EXISTING);

            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add to cart"))).click();
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();

            File srcAgregado = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(srcAgregado.toPath(), carpeta.resolve("03_producto_agregado.png"), StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Archivos creados en la carpeta 'evidencias': " +
                    Files.exists(carpeta.resolve("01_inicio.png")) + ", " +
                    Files.exists(carpeta.resolve("02_detalle_producto.png")) + ", " +
                    Files.exists(carpeta.resolve("03_producto_agregado.png")));
        } finally {
            driver.quit();
        }
    }
}