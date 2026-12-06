package com.leidy.taller;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Actividad3_DropdownDinamico {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            // Entramos directo a la sección de Dropdowns si la URL lo permite, sino a la raíz
            driver.get("https://qaplayground.vercel.app/dropdowns");

            WebElement dropdown = wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("select")));
            Select select = new Select(dropdown);

            int cantidadInicial = select.getOptions().size();
            System.out.println("Opciones iniciales: " + cantidadInicial);

            WebElement btnLoad = driver.findElement(By.xpath("//button[contains(text(),'Load Options')]"));
            btnLoad.click();

            wait.until(d -> new Select(d.findElement(By.tagName("select"))).getOptions().size() > cantidadInicial);

            Select selectActualizado = new Select(driver.findElement(By.tagName("select")));
            int cantidadFinal = selectActualizado.getOptions().size();
            System.out.println("Opciones finales: " + cantidadFinal);

            selectActualizado.selectByIndex(1);
            String texto1 = selectActualizado.getFirstSelectedOption().getText();
            System.out.println("Primera opción seleccionada: " + texto1);

            selectActualizado.selectByIndex(2);
            String texto2 = selectActualizado.getFirstSelectedOption().getText();
            System.out.println("Segunda opción seleccionada: " + texto2);
            System.out.println("¿El valor cambió? " + !texto1.equals(texto2));

        } finally {
            driver.quit();
        }
    }
}