package com.leidy.taller;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Actividad1_CampoHabilitado {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            driver.get("https://playwrightlab.github.io/index.html");

            WebElement input = driver.findElement(By.id("input"));
            WebElement btnEnable = driver.findElement(By.id("enable"));
            WebElement btnDisable = driver.findElement(By.id("disable"));

            System.out.println("Estado inicial habilitado: " + input.isEnabled());

            if (input.isEnabled()) {
                input.sendKeys("Taller integrador ADSO");
            }

            String valor = input.getAttribute("value");
            System.out.println("Valor leído: " + valor);
            System.out.println("¿Coincide? " + valor.equals("Taller integrador ADSO"));

            btnDisable.click();
            wait.until(ExpectedConditions.not(ExpectedConditions.elementToBeClickable(input)));
            System.out.println("Campo deshabilitado: " + !input.isEnabled());

            btnEnable.click();
            wait.until(ExpectedConditions.elementToBeClickable(input));
            input.clear();
            input.sendKeys("Prueba automatizada final");

            String valorFinal = input.getAttribute("value");
            System.out.println("Valor final: " + valorFinal);
            System.out.println("Validación final: " + valorFinal.equals("Prueba automatizada final"));

        } finally {
            driver.quit();
        }
    }
}