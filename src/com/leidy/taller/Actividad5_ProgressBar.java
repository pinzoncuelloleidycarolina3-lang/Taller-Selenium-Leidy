package com.leidy.taller;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Actividad5_ProgressBar {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            driver.get("https://demoqa.com/progress-bar");

            WebElement barra = driver.findElement(By.id("progressBar"));
            WebElement btnStartStop = driver.findElement(By.id("startStopButton"));
            WebElement btnReset = driver.findElement(By.id("resetButton"));

            System.out.println("Progreso inicial: " + barra.getText());

            btnStartStop.click();
            wait.until(d -> Integer.parseInt(d.findElement(By.id("progressBar")).getText().replace("%", "")) >= 40);

            btnStartStop.click(); // Detener
            System.out.println("Detenido en: " + barra.getText());

            btnStartStop.click(); // Reanudar
            wait.until(d -> d.findElement(By.id("progressBar")).getText().equals("100%"));
            System.out.println("Progreso final: " + barra.getText());

            wait.until(ExpectedConditions.elementToBeClickable(btnReset));
            btnReset.click();
            wait.until(d -> d.findElement(By.id("progressBar")).getText().equals("0%"));
            System.out.println("Progreso después de reset: " + barra.getText());

        } finally {
            driver.quit();
        }
    }
}