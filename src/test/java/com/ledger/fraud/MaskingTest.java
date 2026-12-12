package com.ledger.fraud;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class MaskingTest {

    @Test
    void keepsOnlyTheFirstLetterOfEachWord() {
        assertThat(Masking.name("Rojan Francis")).isEqualTo("R**** F******");
    }

    @Test
    void collapsesExtraWhitespaceBetweenWords() {
        assertThat(Masking.name("  Asha   Rani  Devi ")).isEqualTo("A*** R*** D***");
    }

    @Test
    void leavesSingleLetterWordsAsTheyAre() {
        assertThat(Masking.name("K Kaushik")).isEqualTo("K K******");
    }

    @Test
    void leavesAllDigitWordsUnmasked() {
        assertThat(Masking.name("Shop 42")).isEqualTo("S*** 42");
    }

    @Test
    void masksWordsThatMixLettersAndDigits() {
        assertThat(Masking.name("Bay4")).isEqualTo("B***");
    }

    @Test
    void missingOrBlankNamesBecomeUnknown() {
        assertThat(Masking.name(null)).isEqualTo("unknown");
        assertThat(Masking.name("")).isEqualTo("unknown");
        assertThat(Masking.name("   ")).isEqualTo("unknown");
    }

    @Test
    void accountShowsOnlyTheLastSixCharacters() {
        UUID id = UUID.fromString("3f2b8c1e-7a4d-4e9b-b0c2-1d5e6f7a8b9c");
        assertThat(Masking.account(id)).isEqualTo("…7a8b9c");
    }

    @Test
    void missingAccountIsOutsideTheBank() {
        assertThat(Masking.account(null)).isEqualTo("outside the bank");
    }
}
