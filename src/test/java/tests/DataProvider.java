package tests;

import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AmazonPage;
import utilities.ConfigReader;
import utilities.Driver;

public class DataProvider {

    @Test
    public void test01() {
        AmazonPage amazonPage=new AmazonPage();
        //amazon anasayfaya gidelim
        //sonucların nutella icerdigini test edelim
        Driver.getDriver().get(ConfigReader.getProperty("amazonUrl"));
        //nutella icin arama yapalım
        amazonPage.aramaKutusu.sendKeys("Nutella"+ Keys.ENTER);
        String expectedKelime="Nutella";
        String actualSonucYazisi=amazonPage.aramaSonucElementi.getText();

        Assert.assertTrue(actualSonucYazisi.contains(expectedKelime));
        Driver.closeDriver();
    }
    @org.testng.annotations.DataProvider
    public static Object[][] AranacakKelimeler() {
        Object[][] arananKelimeArray={{"Nutella"}, {"java"}, {"cigdem"}, {"Netherlands"}};
        return arananKelimeArray;
    }
    @Test(dataProvider = "AranacakKelimeler")
    //arayacagimiz kelimeleri bir liste gibi tutup
    //bana yolalyacak bir veri saglayicisi olusturacagiz
    public void dataProviderTesti(String arananKelime) {
        AmazonPage amazonPage=new AmazonPage();
        Driver.getDriver().get(ConfigReader.getProperty("amazonUrl"));
//Nutella,java,cigdem ve Netherlands için arama yapalım
        amazonPage.aramaKutusu.sendKeys(arananKelime+ Keys.ENTER);
//sonuclarin aradigimiz kelimeyi icerdigini test edelim
        String expectedKelime=arananKelime;
        Assert.assertTrue(arananKelime.contains(expectedKelime));

        //sayfayi kapatalim
        Driver.closeDriver();


    }
}
