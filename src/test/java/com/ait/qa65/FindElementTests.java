package com.ait.qa65;                           // Объявление пакета, в котором находится класс

import org.openqa.selenium.By;                  // Импорт класса By — локаторы для поиска элементов
import org.openqa.selenium.WebDriver;           // Импорт интерфейса WebDriver — основной интерфейс управления браузером
import org.openqa.selenium.WebElement;          // Импорт класса WebElement — представление найденного элемента на странице
import org.openqa.selenium.chrome.ChromeDriver; // Импорт драйвера Chrome — реализация WebDriver для браузера Chrome
import org.testng.annotations.AfterMethod;      // Импорт аннотации TestNG для метода, выполняемого после каждого теста
import org.testng.annotations.BeforeMethod;     // Импорт аннотации TestNG для метода, выполняемого перед каждым тестом
import org.testng.annotations.Test;             // Импорт аннотации TestNG, помечающей метод как тест

import java.time.Duration;                      // Импорт класса Duration — удобная работа с длительностями
import java.util.List;                          // Импорт списка — коллекция для хранения множества элементов

public class FindElementTests {                 // Объявление публичного класса с тестами
    WebDriver driver;                           // Поле класса: ссылка на WebDriver для управления браузером

    @BeforeMethod                               // Аннотация: этот метод выполнится перед КАЖДЫМ тестовым методом
    public void setUp(){                        // Метод подготовки окружения
        driver = new ChromeDriver();            // Создание экземпляра драйвера Chrome (запуск браузера)
        driver.get("https://icarro-v1.netlify.app"); // Переход по URL к тестируемому приложению
        driver.manage().window().maximize();    // Максимизация окна браузера
        driver.manage().timeouts()              // Доступ к настройкам таймаутов
                .implicitlyWait(Duration.ofSeconds(10)); // Установка неявного ожидания на 10 секунд для findElement(s)
    }                                           // Конец метода setUp

    @AfterMethod                                   // Аннотация: этот метод выполнится после КАЖДОГО тестового метода
    public void tearDown(){                     // Метод завершающий тест: освобождение ресурсов
        driver.quit();                          // Закрытие браузера и завершение сессии WebDriver
        // (освобождает все связанные процессы)
    }                                              // Конец метода tearDown

    @Test                                          // Аннотация: ниже — тестовый метод
    public void findElementByTagName(){        // Тест: поиск элементов по тегу
        //find element by tag name              // Комментарий: демонстрация одиночного поиска по тегу
        WebElement element = driver.findElement(By.tagName("h1")); // Поиск первого элемента с тегом <h1>
        System.out.println(element.getText());     // Вывод текста найденного заголовка в консоль

        WebElement element1 = driver.findElement(By.tagName("a")); // Поиск первого <a> (ссылки) на странице
        System.out.println(element1.getText());    // Печать текста первой найденной ссылки

        //find list of elements by tag name        // Комментарий: демонстрация множественного поиска по тегу
        List<WebElement> elements = driver.findElements(By.tagName("a")); // Поиск всех ссылок <a>
        System.out.println(elements.size());       // Вывод количества найденных ссылок

        // На заметку: findElements никогда не бросает исключение,
        // а возвращает пустой список, если ничего не найдено
    }                                              // Конец теста findElementByTagName

    @Test                                  // Аннотация: тестовый метод
    public void sampleElementBySimpleLocators(){ // Тест: примеры простых локаторов
        //find by id                        // Комментарий: поиск по атрибуту id
        driver.findElement(By.id("root"));  // Находит элемент с id="root" (корневой контейнер приложения)
        //by className                      // Комментарий: поиск по имени CSS-класса
        driver.findElement(By.className("header")); // Находит элемент с классом "header"
        //by linkText                       // Комментарий: поиск ссылки по точному тексту
        driver.findElement(By.linkText("Let car work")); // Находит <a> c точным текстом "Let car work"
        //by partial link text              // Комментарий: поиск ссылки по части текста
        driver.findElement(By.partialLinkText("Let"));   // Находит <a>, содержащую "Let" в тексте
    }                                       // Конец теста sampleElementBySimpleLocators

    @Test                                   // Аннотация: тестовый метод
    public void findElementByCssSelectorTest(){ // Тест: поиск по CSS-селекторам
        //tagName==css                      // Комментарий: эквивалент поиска по тегу — через CSS
        //driver.findElement(By.tagName("h1")); // Альтернативный вариант (закомментирован)
        driver.findElement(By.cssSelector("h1")); // Поиск первого <h1> через CSS

        //id ->css(#)                       // Комментарий: id в CSS начинается с #
        //driver.findElement(By.id("root")); // Альтернативный вариант (закомментирован)
        driver.findElement(By.cssSelector("#root")); // Поиск элемента с id="root"

        //className ->css(.)                // Комментарий: класс в CSS начинается с .
        //driver.findElement(By.className("header")); // Альтернативный вариант (закомментирован)
        driver.findElement(By.cssSelector(".header")); // Поиск элемента с классом "header"

        //[attr='value']                    // Комментарий: точное совпадение атрибута
        driver.findElement(By.cssSelector("[href='/let-car-work']")); // <a href="/let-car-work">
        //contains-> *                      // Комментарий: содержит подстроку в значении атрибута
        driver.findElement(By.cssSelector("[href*='car']")); // Любой элемент с href, содержащим "car"
        // start->^                         // Комментарий: значение атрибута начинается с подстроки
        driver.findElement(By.cssSelector("[href^='/le']")); // href начинается с "/le"
        //end on ->$                        // Комментарий: значение атрибута оканчивается на подстроку
        driver.findElement(By.cssSelector("[href$='work']")); // href оканчивается на "work"
        //tag + id                          // Комментарий: комбинирование тега и id
        driver.findElement(By.cssSelector("input#city")); // <input id="city">
        //tag + class                       // Комментарий: комбинирование тега и класса
        driver.findElement(By.cssSelector("div.search-card")); // <div class="search-card">
    }                                       // Конец теста findElementByCssSelectorTest

    @Test                                      // Аннотация: тестовый метод
    public void findElementByXpath(){          // Тест: поиск по XPath
        //tag->//tag                           // Комментарий: поиск по имени тега в XPath (любой уровень)
        //driver.findElement(By.cssSelector("h1")); // Альтернатива через CSS (закомментировано)
        driver.findElement(By.xpath("//h1"));  // Поиск первого <h1> на странице

        //id->xpath //*[@attr='value']         // Комментарий: поиск по атрибуту (универсальный селектор *)
        //driver.findElement(By.cssSelector("#root")); // Альтернатива через CSS (закомментировано)
        driver.findElement(By.xpath("//*[@id='root']")); // Элемент с id="root"

        //className->//*[@class='value']       // Комментарий: поиск по точному значению class
        //driver.findElement(By.cssSelector(".header")); // Альтернатива через CSS (закомментировано)
        driver.findElement(By.xpath("//div[@class='search-container']")); // <div class="search-container">

        //contains-> //*[contains(.,'Text')]   // Комментарий: содержит текст (.) — текстовый контент узла
        driver.findElement(By.xpath("//h2[contains(.,'Yalla')]")); // <h2>, содержащий "Yalla"

        //eql-> //*[text()='FullText']         // Комментарий: точное совпадение текста узла
        driver.findElement(By.xpath("//h2[text()='Type your data and hit Yalla!']")); // Полный текст
        driver.findElement(By.xpath("//h2[.='Type your data and hit Yalla!']"));      // Эквивалент с точкой

        //start->//*[starts-with(@attr.'Text')] // Комментарий: значение атрибута начинается с подстроки
        driver.findElement(By.xpath("//label[starts-with(@for,'ci')]")); // <label for="ci...">

        //move up                               // Комментарий: переход к родителю с помощью /..
        driver.findElement(By.xpath("//a[@class='navigation-link active']/..")); // Родитель <a>

        //parent                                // Комментарий: явная ось parent::
        driver.findElement(By.xpath("//h1/parent::*")); // Родитель узла <h1> (любой тег)
        driver.findElement(By.xpath("//h1/parent::div")); // Родитель <h1> именно <div>
        driver.findElement(By.xpath("//h1/.."));          // Сокращение — то же, что parent::*

        //ancestor                              // Комментарий: ось ancestor:: (все предки до корня)
        driver.findElement(By.xpath("//h1/ancestor::*"));       // Все предки <h1>
        driver.findElement(By.xpath("//h1/ancestor::div"));     // Все предки <h1>, которые <div>
        driver.findElement(By.xpath("//h1/ancestor::div[3]"));  // Третий такой <div> по порядку в оси

        //following-sibling                     // Комментарий: следующий(ие) сосед(и) на одном уровне
        driver.findElement(By.xpath("//h1/following-sibling::form")); // Соседняя <form> после <h1>

        //preciding-sibling                     // Комментарий: предшествующие соседи (правильнее preceding-sibling)
        driver.findElement(By.xpath("//h2/preceding-sibling::*")); // Все узлы-соседи до <h2>
    }                                          // Конец теста findElementByXpath
}                                              // Конец класса FindElementTests
