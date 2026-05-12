package ru.netology.i18n;

import org.junit.jupiter.api.Test;
import ru.netology.entity.Country;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LocalizationServiceImplTest {

    private final LocalizationServiceImpl service = new LocalizationServiceImpl();

    @Test
    void shouldReturnRussianTextForRussia() {
        assertEquals("Добро пожаловать", service.locale(Country.RUSSIA));
    }

    @Test
    void shouldReturnEnglishTextForUsa() {
        assertEquals("Welcome", service.locale(Country.USA));
    }
}
