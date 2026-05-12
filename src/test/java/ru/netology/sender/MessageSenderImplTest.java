package ru.netology.sender;

import org.junit.jupiter.api.Test;
import ru.netology.entity.Country;
import ru.netology.entity.Location;
import ru.netology.geo.GeoService;
import ru.netology.i18n.LocalizationService;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class MessageSenderImplTest {

    @Test
    void shouldSendRussianMessageForRussianIp() {
        GeoService geoService = mock(GeoService.class);
        LocalizationService localizationService = mock(LocalizationService.class);
        MessageSenderImpl sender = new MessageSenderImpl(geoService, localizationService);

        when(geoService.byIp("172.123.12.19")).thenReturn(new Location("Moscow", Country.RUSSIA, "Lenina", 15));
        when(localizationService.locale(Country.RUSSIA)).thenReturn("Добро пожаловать");

        String actual = sender.send(Map.of(MessageSenderImpl.IP_ADDRESS_HEADER, "172.123.12.19"));

        assertEquals("Добро пожаловать", actual);
    }

    @Test
    void shouldSendEnglishMessageForAmericanIp() {
        GeoService geoService = mock(GeoService.class);
        LocalizationService localizationService = mock(LocalizationService.class);
        MessageSenderImpl sender = new MessageSenderImpl(geoService, localizationService);

        when(geoService.byIp("96.44.183.149")).thenReturn(new Location("New York", Country.USA, "10th Avenue", 32));
        when(localizationService.locale(Country.USA)).thenReturn("Welcome");

        String actual = sender.send(Map.of(MessageSenderImpl.IP_ADDRESS_HEADER, "96.44.183.149"));

        assertEquals("Welcome", actual);
    }
}
