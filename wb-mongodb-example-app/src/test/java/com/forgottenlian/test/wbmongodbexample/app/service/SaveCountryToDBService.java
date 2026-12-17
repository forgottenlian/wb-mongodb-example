package com.forgottenlian.test.wbmongodbexample.app.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.forgottenlian.test.wbmongodbexample.app.model.CountryDocument;
import com.forgottenlian.test.wbmongodbexample.app.model.WBCountryRecord;
import com.forgottenlian.test.wbmongodbexample.app.repository.CountriesRepository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SaveCountryToDBServiceTest {

    @Mock
    private CountriesRepository countriesRepository;

    @InjectMocks
    private SaveCountryToDBService underTest;

    @Captor
    private ArgumentCaptor<CountryDocument> documentCaptor;

    @Test
    void accept_whenCountryDoesNotExist_savesNewDocumentWithNullId() {
        // Given
        WBCountryRecord input = new WBCountryRecord("AG", "Antigua and Barbuda");
        when(countriesRepository.findByCountryCode("AG")).thenReturn(Optional.empty());

        // When
        underTest.accept(input);

        // Then
        verify(countriesRepository).save(documentCaptor.capture());
        CountryDocument saved = documentCaptor.getValue();

        assertThat(saved.id()).isNull();
        assertThat(saved.countryCode()).isEqualTo("AG");
        assertThat(saved.countryName()).isEqualTo("Antigua and Barbuda");
    }

    @Test
    void accept_whenCountryExists_updatesDocumentPreservingExistingId() {
        // Given
        WBCountryRecord input = new WBCountryRecord("AG", "Antigua and Barbuda (Updated)");
        CountryDocument existing = new CountryDocument("existing-id-123", "AG", "Antigua and Barbuda");
        when(countriesRepository.findByCountryCode("AG")).thenReturn(Optional.of(existing));

        // When
        underTest.accept(input);

        // Then
        verify(countriesRepository).save(documentCaptor.capture());
        CountryDocument saved = documentCaptor.getValue();

        assertThat(saved.id()).isEqualTo("existing-id-123");
        assertThat(saved.countryCode()).isEqualTo("AG");
        assertThat(saved.countryName()).isEqualTo("Antigua and Barbuda (Updated)");
    }
}
