package ru.netology.patient.service.medical;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import ru.netology.patient.entity.BloodPressure;
import ru.netology.patient.entity.HealthInfo;
import ru.netology.patient.entity.PatientInfo;
import ru.netology.patient.repository.PatientInfoRepository;
import ru.netology.patient.service.alert.SendAlertService;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class MedicalServiceImplTest {

    @Test
    void shouldSendAlertWhenBloodPressureIsDifferent() {
        PatientInfoRepository repository = mock(PatientInfoRepository.class);
        SendAlertService alertService = mock(SendAlertService.class);
        MedicalServiceImpl medicalService = new MedicalServiceImpl(repository, alertService);
        PatientInfo patient = new PatientInfo(
                "1",
                "Ivan",
                "Ivanov",
                LocalDate.of(1990, 1, 1),
                new HealthInfo(new BigDecimal("36.6"), new BloodPressure(120, 80))
        );
        when(repository.getById("1")).thenReturn(patient);

        medicalService.checkBloodPressure("1", new BloodPressure(140, 90));

        ArgumentCaptor<String> captor = ArgumentCaptor.forClass(String.class);
        verify(alertService).send(captor.capture());
        assertEquals("Warning, patient with id: 1, need help", captor.getValue());
    }

    @Test
    void shouldSendAlertWhenTemperatureIsTooLow() {
        PatientInfoRepository repository = mock(PatientInfoRepository.class);
        SendAlertService alertService = mock(SendAlertService.class);
        MedicalServiceImpl medicalService = new MedicalServiceImpl(repository, alertService);
        PatientInfo patient = new PatientInfo(
                "2",
                "Petr",
                "Petrov",
                LocalDate.of(1988, 5, 10),
                new HealthInfo(new BigDecimal("36.6"), new BloodPressure(120, 80))
        );
        when(repository.getById("2")).thenReturn(patient);

        medicalService.checkTemperature("2", new BigDecimal("34.9"));

        ArgumentCaptor<String> captor = ArgumentCaptor.forClass(String.class);
        verify(alertService).send(captor.capture());
        assertEquals("Warning, patient with id: 2, need help", captor.getValue());
    }

    @Test
    void shouldNotSendAlertWhenTemperatureIsNormal() {
        PatientInfoRepository repository = mock(PatientInfoRepository.class);
        SendAlertService alertService = mock(SendAlertService.class);
        MedicalServiceImpl medicalService = new MedicalServiceImpl(repository, alertService);
        PatientInfo patient = new PatientInfo(
                "3",
                "Anna",
                "Sidorova",
                LocalDate.of(1995, 3, 15),
                new HealthInfo(new BigDecimal("36.6"), new BloodPressure(120, 80))
        );
        when(repository.getById("3")).thenReturn(patient);

        medicalService.checkTemperature("3", new BigDecimal("36.0"));

        verify(alertService, never()).send(org.mockito.ArgumentMatchers.anyString());
    }
}
