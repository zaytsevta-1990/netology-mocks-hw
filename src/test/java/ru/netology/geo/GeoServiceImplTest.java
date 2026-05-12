package ru.netology.geo;

import org.junit.jupiter.api.Test;
import ru.netology.entity.Country;
import ru.netology.entity.Location;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class GeoServiceImplTest {

    private final GeoServiceImpl service = new GeoServiceImpl();

    @Test
    void shouldReturnRussianLocationForRussianIp() {
        Location actual = service.byIp("172.16.0.1");

        assertEquals("Moscow", actual.getCity());
        assertEquals(Country.RUSSIA, actual.getCountry());
    }

    @Test
    void shouldReturnUsaLocationForAmericanIp() {
        Location actual = service.byIp("96.44.183.149");

        assertEquals("New York", actual.getCity());
        assertEquals(Country.USA, actual.getCountry());
    }

    @Test
    void shouldReturnNullForUnknownIp() {
        assertNull(service.byIp("10.0.0.1"));
    }
}
