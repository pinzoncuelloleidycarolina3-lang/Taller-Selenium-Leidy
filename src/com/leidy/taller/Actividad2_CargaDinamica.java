package com.leidy.taller;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Actividad2_CargaDinamica {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        boolean exito1 = false, exito2 = false;
        try {
            driver.get("https://the-internet.herokuapp.com/dynamic_loading");
            driver.findElement(By.linkText("Example 1: Element on page that is hidden")).click();
            driver.findElement(By.cssSelector("#start button")).click();
            WebElement finish1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
            String texto1 = finish1.getText();
            exito1 = texto1.equals("Hello World!");
            System.out.println("Example 1 – Texto: " + texto1 + " | Éxito: " + exito1);

            driver.navigate().back();
            driver.findElement(By.linkText("Example 2: Element rendered after the fact")).click();
            driver.findElement(By.cssSelector("#start button")).click();
            WebElement finish2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
            String texto2 = finish2.getText();
            exito2 = texto2.equals("Hello World!");
            System.out.println("Example 2 – Texto: " + texto2 + " | Éxito: " + exito2);

            System.out.println("¿Ambas pruebas exitosas? " + (exito1 && exito2));
        } finally {
            driver.quit();
        }
    }
}