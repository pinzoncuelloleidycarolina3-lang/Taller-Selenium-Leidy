package com.leidy.taller;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Actividad4_PropiedadesDinamicas {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            driver.get("https://demoqa.com/dynamic-properties");

            WebElement btnEnable = driver.findElement(By.id("enableAfter"));
            System.out.println("¿Habilitado inicialmente? " + btnEnable.isEnabled());
            wait.until(ExpectedConditions.elementToBeClickable(btnEnable));
            btnEnable.click();
            System.out.println("Botón habilitado y clicado.");

            WebElement btnColor = driver.findElement(By.id("colorChange"));
            String claseInicial = btnColor.getAttribute("class");
            System.out.println("Clase CSS inicial: " + claseInicial);
            wait.until(ExpectedConditions.not(ExpectedConditions.attributeToBe(btnColor, "class", claseInicial)));
            System.out.println("Clase CSS final: " + btnColor.getAttribute("class"));

            WebElement btnVisible = driver.findElement(By.id("visibleAfter"));
            wait.until(ExpectedConditions.visibilityOf(btnVisible));
            btnVisible.click();
            System.out.println("Botón visible y clicado.");

        } finally {
            driver.quit();
        }
    }
}