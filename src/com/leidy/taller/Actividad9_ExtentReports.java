package com.leidy.taller;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;

public class Actividad9_ExtentReports {
    public static void main(String[] args) throws Exception {
        Files.createDirectories(Paths.get("reportes"));
        ExtentSparkReporter reporter = new ExtentSparkReporter("reportes/reporte_selenium.html");
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(reporter);

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            ExtentTest testNavegacion = extent.createTest("Navegación");
            driver.get("https://automationexercise.com/");
            boolean tituloCorrecto = driver.getTitle().contains("Automation Exercise");
            if(tituloCorrecto) {
                testNavegacion.log(Status.PASS, "Página principal cargada. Título: " + driver.getTitle());
            } else {
                testNavegacion.log(Status.FAIL, "Título inesperado");
            }

            ExtentTest testBusqueda = extent.createTest("Búsqueda de producto");
            driver.get("https://automationexercise.com/products");
            WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
            campo.sendKeys("shirt");
            driver.findElement(By.id("submit_search")).click();
            testBusqueda.log(Status.PASS, "Búsqueda ejecutada con 'shirt'");

            ExtentTest testValidacion = extent.createTest("Validación de resultado");
            WebElement encabezado = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".features_items h2")));
            boolean resultadosVisibles = encabezado.isDisplayed() && encabezado.getText().contains("Searched Products");
            if (resultadosVisibles) {
                testValidacion.log(Status.PASS, "Resultados visibles: " + encabezado.getText());
            } else {
                testValidacion.log(Status.FAIL, "No se encontraron resultados visibles");
            }
        } finally {
            driver.quit();
            extent.flush();
            System.out.println("Reporte generado en: reportes/reporte_selenium.html");
        }
    }
}