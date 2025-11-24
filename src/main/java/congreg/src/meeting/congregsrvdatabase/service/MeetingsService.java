package congreg.src.meeting.congregsrvdatabase.service;

import java.sql.Date;
import java.time.LocalDate;
import java.time.temporal.ChronoField;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.IntStream;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import congreg.src.meeting.congregsrvdatabase.models.Meetings;
import congreg.src.meeting.congregsrvdatabase.repository.MeetingsRepository;

@Service
public class MeetingsService {

    @Autowired
    MeetingsRepository repository;

    private ChromeDriver driver;

    private String invalidOne;
    private String invalidTwo;
    private String invalidThree;
    private String invalidFour;
    private String invalidFive;
    private String invalidSix;
    private String invalidSeven;
    private String invalidEight;
    private String invalid9;
    private String invalid10;
    private String invalid11;
    private String invalid12;

    /**
     * Saves a list of meetings in the repository for a given date and returns the
     * updated date.
     * 
     * @param date The date to start saving meetings from.
     * @return The updated date after saving all meetings.
     */
    public String saveMeetings(LocalDate date) {
        AtomicBoolean condition = new AtomicBoolean(true);
        repository.deleteAll();
        while (condition.get()) {
            Meetings meetings = new Meetings();
            meetings.setDatareuniao(Date.valueOf(date));
            List<String> list = recoverJW(date, condition);
            meetings.setJsonlista(list.toString().replace("]", ""));
            if (condition.get()) {
                repository.save(meetings);
                date = date.plusDays(7);
            } else {
                date = date.minusDays(7);
                condition.set(false);
            }
        }
        return date.toString();
    }

    public List<String> recoverJW(LocalDate date, AtomicBoolean condition) {
        List<String> list = new ArrayList<>();
        condition.set(true);
        inicializeBrowser();
        try {
            driver.get(String.format("https://wol.jw.org/pt/wol/meetings/r5/lp-t/%d/%d",
                    date.get(ChronoField.YEAR), date.get(ChronoField.ALIGNED_WEEK_OF_YEAR)));
            invalidOne = driver.findElement(By.id("p1")).getText().replaceAll(",", "");
            invalidTwo = driver.findElement(By.id("p2")).getText().replaceAll(",", "");
            invalidThree = driver.findElement(By.id("p3")).getText().replaceAll(",", "");
            invalidFour = driver.findElement(By.id("p5")).getText().replaceAll(",", "");
            invalidFive = driver.findElement(By.id("p17")).getText().replaceAll(",", "");
            invalidSix = driver.findElement(By.id("p19")).getText().replaceAll(",", "");
            invalidSeven = driver.findElement(By.id("p21")).getText().replaceAll(",", "");
            invalidEight = driver.findElement(By.id("p23")).getText().replaceAll(",", "");
            invalid9 = driver.findElement(By.id("p26")).getText().replaceAll(",", "");
            invalid10 = driver.findElement(By.id("p27")).getText().replaceAll(",", "");
            invalid11 = driver.findElement(By.id("p41")).getText().replaceAll(",", "");
            invalid12 = driver.findElement(By.id("p42")).getText().replaceAll(",", "");



            IntStream.rangeClosed(1, 23)
                    .mapToObj(i -> driver.findElement(By.id("p" + i)).getText().replaceAll(",", ""))
                    .filter(temp -> !invalidOne.equals(temp))
                    .filter(temp -> !invalidTwo.equals(temp))
                    .filter(temp -> !invalidThree.equals(temp))
                    .filter(temp -> !invalidFour.equals(temp))
                    .filter(temp -> !invalidFive.equals(temp))
                    .filter(temp -> !invalidSix.equals(temp))
                    .filter(temp -> !invalidSeven.equals(temp))
                    .filter(temp -> !invalidEight.equals(temp))
                    .filter(temp -> !invalid9.equals(temp))
                    .filter(temp -> !invalid10.equals(temp))
                    .filter(temp -> !invalid11.equals(temp))
                    .filter(temp -> !invalid12.equals(temp))

                    .forEach(list::add);

            if (list.isEmpty()) {
                condition.set(false);
            }
        } catch (Exception e) {
            if (list.isEmpty()) {
                condition.set(false);
            }
        } finally {
            driver.quit();
        }
        return list;
    }

    private void inicializeBrowser() {
        DesiredCapabilities capabilities = null;
        System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-infobars");
        options.addArguments("--remote-allow-origins=*");
        Map<String, Object> prefs = new HashMap<String, Object>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("excludeSwitches", "enable-automation");
        options.setExperimentalOption("prefs", prefs);
        capabilities = new DesiredCapabilities();
        capabilities.setCapability("version", "latest");
        capabilities.setCapability("browserName", "chrome");
        capabilities.setCapability(ChromeOptions.CAPABILITY, options);
        driver = new ChromeDriver(options);
    }
}
