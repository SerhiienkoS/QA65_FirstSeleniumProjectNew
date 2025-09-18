package com.ait.qa65;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;                       // Импорт класса Duration для задания временных интервалов ожидания
import java.util.List;

public class TableTests {                        // Объявление публичного класса TableTests
    WebDriver driver;                            // Объявление переменной driver для управления браузером

    @BeforeMethod                                // Аннотация TestNG: метод выполнится перед каждым тестовым методом
    public void setUp(){                         // Метод настройки окружения
        driver = new ChromeDriver();             // Создание экземпляра ChromeDriver (открытие окна браузера Chrome)
        driver.get("https://www.w3schools.com/css/css_table.asp"); // Переход по указанному URL
        driver.manage().window().maximize();     // Максимизация окна браузера
        driver.manage().timeouts()               // Управление настройками ожидания
                .implicitlyWait(Duration.ofSeconds(10)); // Установка неявного ожидания: 10 секунд
    }

    @Test                                       // Аннотация TestNG: этот метод — тест
    public void findElementTableWithCssTest(){   // Тестовый метод для работы с таблицей
        List<WebElement> rows = driver.findElements(By.cssSelector("tr"));
        System.out.println(rows.size());
        for(WebElement element: rows){
            System.out.println(element.getText());
            System.out.println("*************************************************");
            //get row
            WebElement row4 = driver.findElement(By.cssSelector("tr:nth-child(4)"));//    //tr[4]-> xpath
            System.out.println(row4.getText());
            System.out.println("*************************************************");
            //get first item in row
            WebElement item1 = driver.findElement(By.cssSelector("tr:nth-child(7) td:nth-child(1)"));
            System.out.println(item1);
            System.out.println("**************************************************");
            //get last element
            WebElement italy = driver.findElement(By.cssSelector("tr:nth-child(7) td:nth-child(1)"));
            System.out.println(italy.getText());
        }
    }

    @AfterMethod                                // Аннотация TestNG: метод выполнится после каждого тестового метода
    public void tearDown(){                      // Метод завершения работы теста
        driver.quit();                           // Закрытие браузера и завершение сессии WebDriver
    }
}