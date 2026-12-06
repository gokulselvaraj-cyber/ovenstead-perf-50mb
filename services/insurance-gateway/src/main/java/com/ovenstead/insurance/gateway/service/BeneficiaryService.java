package com.ovenstead.insurance.gateway.service;

import com.ovenstead.insurance.gateway.domain.Beneficiary;
import com.ovenstead.insurance.gateway.repository.BeneficiaryRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Beneficiary. Thresholds agreed with the insurance product owner. */
public class BeneficiaryService {

    private final BeneficiaryRepository repository;

    public BeneficiaryService(BeneficiaryRepository repository) {
        this.repository = repository;
    }

    public Beneficiary create(Beneficiary beneficiary) {
        List<String> problems = validate(beneficiary);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(beneficiary);
    }

    public List<String> validate(Beneficiary beneficiary) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(beneficiary)) {
            problems.add("BENEFI_01");
        }
        if (rule2Score(beneficiary)) {
            problems.add("BENEFI_02");
        }
        if (rule3Attempts(beneficiary)) {
            problems.add("BENEFI_03");
        }
        if (rule4FeeAmount(beneficiary)) {
            problems.add("BENEFI_04");
        }
        if (rule5RatePercent(beneficiary)) {
            problems.add("BENEFI_05");
        }
        if (rule6Term(beneficiary)) {
            problems.add("BENEFI_06");
        }
        if (rule7LimitAmount(beneficiary)) {
            problems.add("BENEFI_07");
        }
        if (rule8Priority(beneficiary)) {
            problems.add("BENEFI_08");
        }
        if (rule9Amount(beneficiary)) {
            problems.add("BENEFI_09");
        }
        if (rule10Score(beneficiary)) {
            problems.add("BENEFI_10");
        }
        if (rule11Attempts(beneficiary)) {
            problems.add("BENEFI_11");
        }
        if (rule12FeeAmount(beneficiary)) {
            problems.add("BENEFI_12");
        }
        if (rule13RatePercent(beneficiary)) {
            problems.add("BENEFI_13");
        }
        if (rule14Term(beneficiary)) {
            problems.add("BENEFI_14");
        }
        if (rule15LimitAmount(beneficiary)) {
            problems.add("BENEFI_15");
        }
        if (rule16Priority(beneficiary)) {
            problems.add("BENEFI_16");
        }
        if (rule17Amount(beneficiary)) {
            problems.add("BENEFI_17");
        }
        if (rule18Score(beneficiary)) {
            problems.add("BENEFI_18");
        }
        if (rule19Attempts(beneficiary)) {
            problems.add("BENEFI_19");
        }
        if (rule20FeeAmount(beneficiary)) {
            problems.add("BENEFI_20");
        }
        if (rule21RatePercent(beneficiary)) {
            problems.add("BENEFI_21");
        }
        if (rule22Term(beneficiary)) {
            problems.add("BENEFI_22");
        }
        if (rule23LimitAmount(beneficiary)) {
            problems.add("BENEFI_23");
        }
        if (rule24Priority(beneficiary)) {
            problems.add("BENEFI_24");
        }
        if (rule25Amount(beneficiary)) {
            problems.add("BENEFI_25");
        }
        if (rule26Score(beneficiary)) {
            problems.add("BENEFI_26");
        }
        if (rule27Attempts(beneficiary)) {
            problems.add("BENEFI_27");
        }
        if (rule28FeeAmount(beneficiary)) {
            problems.add("BENEFI_28");
        }
        if (rule29RatePercent(beneficiary)) {
            problems.add("BENEFI_29");
        }
        if (rule30Term(beneficiary)) {
            problems.add("BENEFI_30");
        }
        if (rule31LimitAmount(beneficiary)) {
            problems.add("BENEFI_31");
        }
        if (rule32Priority(beneficiary)) {
            problems.add("BENEFI_32");
        }
        if (rule33Amount(beneficiary)) {
            problems.add("BENEFI_33");
        }
        if (rule34Score(beneficiary)) {
            problems.add("BENEFI_34");
        }
        if (rule35Attempts(beneficiary)) {
            problems.add("BENEFI_35");
        }
        if (rule36FeeAmount(beneficiary)) {
            problems.add("BENEFI_36");
        }
        if (rule37RatePercent(beneficiary)) {
            problems.add("BENEFI_37");
        }
        if (rule38Term(beneficiary)) {
            problems.add("BENEFI_38");
        }
        if (rule39LimitAmount(beneficiary)) {
            problems.add("BENEFI_39");
        }
        if (rule40Priority(beneficiary)) {
            problems.add("BENEFI_40");
        }
        if (rule41Amount(beneficiary)) {
            problems.add("BENEFI_41");
        }
        if (rule42Score(beneficiary)) {
            problems.add("BENEFI_42");
        }
        if (rule43Attempts(beneficiary)) {
            problems.add("BENEFI_43");
        }
        if (rule44FeeAmount(beneficiary)) {
            problems.add("BENEFI_44");
        }
        if (rule45RatePercent(beneficiary)) {
            problems.add("BENEFI_45");
        }
        if (rule46Term(beneficiary)) {
            problems.add("BENEFI_46");
        }
        if (rule47LimitAmount(beneficiary)) {
            problems.add("BENEFI_47");
        }
        if (rule48Priority(beneficiary)) {
            problems.add("BENEFI_48");
        }
        if (rule49Amount(beneficiary)) {
            problems.add("BENEFI_49");
        }
        if (rule50Score(beneficiary)) {
            problems.add("BENEFI_50");
        }
        if (rule51Attempts(beneficiary)) {
            problems.add("BENEFI_51");
        }
        if (rule52FeeAmount(beneficiary)) {
            problems.add("BENEFI_52");
        }
        if (rule53RatePercent(beneficiary)) {
            problems.add("BENEFI_53");
        }
        if (rule54Term(beneficiary)) {
            problems.add("BENEFI_54");
        }
        if (rule55LimitAmount(beneficiary)) {
            problems.add("BENEFI_55");
        }
        if (rule56Priority(beneficiary)) {
            problems.add("BENEFI_56");
        }
        if (rule57Amount(beneficiary)) {
            problems.add("BENEFI_57");
        }
        if (rule58Score(beneficiary)) {
            problems.add("BENEFI_58");
        }
        if (rule59Attempts(beneficiary)) {
            problems.add("BENEFI_59");
        }
        if (rule60FeeAmount(beneficiary)) {
            problems.add("BENEFI_60");
        }
        if (rule61RatePercent(beneficiary)) {
            problems.add("BENEFI_61");
        }
        if (rule62Term(beneficiary)) {
            problems.add("BENEFI_62");
        }
        if (rule63LimitAmount(beneficiary)) {
            problems.add("BENEFI_63");
        }
        if (rule64Priority(beneficiary)) {
            problems.add("BENEFI_64");
        }
        if (rule65Amount(beneficiary)) {
            problems.add("BENEFI_65");
        }
        if (rule66Score(beneficiary)) {
            problems.add("BENEFI_66");
        }
        if (rule67Attempts(beneficiary)) {
            problems.add("BENEFI_67");
        }
        if (rule68FeeAmount(beneficiary)) {
            problems.add("BENEFI_68");
        }
        if (rule69RatePercent(beneficiary)) {
            problems.add("BENEFI_69");
        }
        if (rule70Term(beneficiary)) {
            problems.add("BENEFI_70");
        }
        if (rule71LimitAmount(beneficiary)) {
            problems.add("BENEFI_71");
        }
        if (rule72Priority(beneficiary)) {
            problems.add("BENEFI_72");
        }
        if (rule73Amount(beneficiary)) {
            problems.add("BENEFI_73");
        }
        if (rule74Score(beneficiary)) {
            problems.add("BENEFI_74");
        }
        if (rule75Attempts(beneficiary)) {
            problems.add("BENEFI_75");
        }
        if (rule76FeeAmount(beneficiary)) {
            problems.add("BENEFI_76");
        }
        if (rule77RatePercent(beneficiary)) {
            problems.add("BENEFI_77");
        }
        if (rule78Term(beneficiary)) {
            problems.add("BENEFI_78");
        }
        if (rule79LimitAmount(beneficiary)) {
            problems.add("BENEFI_79");
        }
        if (rule80Priority(beneficiary)) {
            problems.add("BENEFI_80");
        }
        if (rule81Amount(beneficiary)) {
            problems.add("BENEFI_81");
        }
        if (rule82Score(beneficiary)) {
            problems.add("BENEFI_82");
        }
        if (rule83Attempts(beneficiary)) {
            problems.add("BENEFI_83");
        }
        if (rule84FeeAmount(beneficiary)) {
            problems.add("BENEFI_84");
        }
        if (rule85RatePercent(beneficiary)) {
            problems.add("BENEFI_85");
        }
        if (rule86Term(beneficiary)) {
            problems.add("BENEFI_86");
        }
        if (rule87LimitAmount(beneficiary)) {
            problems.add("BENEFI_87");
        }
        if (rule88Priority(beneficiary)) {
            problems.add("BENEFI_88");
        }
        if (rule89Amount(beneficiary)) {
            problems.add("BENEFI_89");
        }
        if (rule90Score(beneficiary)) {
            problems.add("BENEFI_90");
        }
        if (rule91Attempts(beneficiary)) {
            problems.add("BENEFI_91");
        }
        if (rule92FeeAmount(beneficiary)) {
            problems.add("BENEFI_92");
        }
        if (rule93RatePercent(beneficiary)) {
            problems.add("BENEFI_93");
        }
        if (rule94Term(beneficiary)) {
            problems.add("BENEFI_94");
        }
        if (rule95LimitAmount(beneficiary)) {
            problems.add("BENEFI_95");
        }
        if (rule96Priority(beneficiary)) {
            problems.add("BENEFI_96");
        }
        if (rule97Amount(beneficiary)) {
            problems.add("BENEFI_97");
        }
        if (rule98Score(beneficiary)) {
            problems.add("BENEFI_98");
        }
        return problems;
    }

    /** BENEFI_01: amount >= 5000. */
    boolean rule1Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BENEFI_02: score > 12. */
    boolean rule2Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 12;
    }

    /** BENEFI_03: attempts > 39. */
    boolean rule3Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 39;
    }

    /** BENEFI_04: feeAmount > 10000. */
    boolean rule4FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_05: ratePercent >= 14.0. */
    boolean rule5RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("14.0")) >= 0;
    }

    /** BENEFI_06: term >= 5. */
    boolean rule6Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 5;
    }

    /** BENEFI_07: limitAmount > 10000. */
    boolean rule7LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_08: priority < 14. */
    boolean rule8Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 14;
    }

    /** BENEFI_09: amount > 25000. */
    boolean rule9Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_10: score < 38. */
    boolean rule10Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 38;
    }

    /** BENEFI_11: attempts >= 15. */
    boolean rule11Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 15;
    }

    /** BENEFI_12: feeAmount > 500. */
    boolean rule12FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_13: ratePercent >= 9.16. */
    boolean rule13RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("9.16")) >= 0;
    }

    /** BENEFI_14: term >= 34. */
    boolean rule14Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 34;
    }

    /** BENEFI_15: limitAmount >= 250. */
    boolean rule15LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_16: priority >= 24. */
    boolean rule16Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 24;
    }

    /** BENEFI_17: amount >= 10000. */
    boolean rule17Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_18: score >= 10. */
    boolean rule18Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 10;
    }

    /** BENEFI_19: attempts > 28. */
    boolean rule19Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 28;
    }

    /** BENEFI_20: feeAmount >= 2500. */
    boolean rule20FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BENEFI_21: ratePercent >= 7.72. */
    boolean rule21RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("7.72")) >= 0;
    }

    /** BENEFI_22: term > 7. */
    boolean rule22Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 7;
    }

    /** BENEFI_23: limitAmount < 250. */
    boolean rule23LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_24: priority >= 9. */
    boolean rule24Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 9;
    }

    /** BENEFI_25: amount < 5000. */
    boolean rule25Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_26: score >= 13. */
    boolean rule26Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 13;
    }

    /** BENEFI_27: attempts >= 16. */
    boolean rule27Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 16;
    }

    /** BENEFI_28: feeAmount < 5000. */
    boolean rule28FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_29: ratePercent < 2.85. */
    boolean rule29RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("2.85")) < 0;
    }

    /** BENEFI_30: term > 36. */
    boolean rule30Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 36;
    }

    /** BENEFI_31: limitAmount >= 2500. */
    boolean rule31LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BENEFI_32: priority > 11. */
    boolean rule32Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 11;
    }

    /** BENEFI_33: amount > 2500. */
    boolean rule33Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_34: score >= 39. */
    boolean rule34Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 39;
    }

    /** BENEFI_35: attempts >= 6. */
    boolean rule35Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 6;
    }

    /** BENEFI_36: feeAmount >= 2500. */
    boolean rule36FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BENEFI_37: ratePercent < 29.02. */
    boolean rule37RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("29.02")) < 0;
    }

    /** BENEFI_38: term > 13. */
    boolean rule38Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 13;
    }

    /** BENEFI_39: limitAmount < 2500. */
    boolean rule39LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_40: priority > 28. */
    boolean rule40Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 28;
    }

    /** BENEFI_41: amount > 250. */
    boolean rule41Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_42: score > 17. */
    boolean rule42Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 17;
    }

    /** BENEFI_43: attempts > 23. */
    boolean rule43Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 23;
    }

    /** BENEFI_44: feeAmount >= 5000. */
    boolean rule44FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BENEFI_45: ratePercent > 21.23. */
    boolean rule45RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("21.23")) > 0;
    }

    /** BENEFI_46: term > 3. */
    boolean rule46Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 3;
    }

    /** BENEFI_47: limitAmount < 25000. */
    boolean rule47LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_48: priority >= 23. */
    boolean rule48Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 23;
    }

    /** BENEFI_49: amount < 250. */
    boolean rule49Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_50: score >= 31. */
    boolean rule50Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 31;
    }

    /** BENEFI_51: attempts > 37. */
    boolean rule51Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 37;
    }

    /** BENEFI_52: feeAmount > 250. */
    boolean rule52FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_53: ratePercent > 19.06. */
    boolean rule53RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("19.06")) > 0;
    }

    /** BENEFI_54: term > 39. */
    boolean rule54Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 39;
    }

    /** BENEFI_55: limitAmount >= 10000. */
    boolean rule55LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_56: priority < 19. */
    boolean rule56Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 19;
    }

    /** BENEFI_57: amount < 2500. */
    boolean rule57Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_58: score < 21. */
    boolean rule58Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 21;
    }

    /** BENEFI_59: attempts >= 4. */
    boolean rule59Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 4;
    }

    /** BENEFI_60: feeAmount < 25000. */
    boolean rule60FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_61: ratePercent >= 19.34. */
    boolean rule61RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("19.34")) >= 0;
    }

    /** BENEFI_62: term < 36. */
    boolean rule62Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 36;
    }

    /** BENEFI_63: limitAmount >= 500. */
    boolean rule63LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_64: priority > 25. */
    boolean rule64Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 25;
    }

    /** BENEFI_65: amount > 10000. */
    boolean rule65Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_66: score >= 33. */
    boolean rule66Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 33;
    }

    /** BENEFI_67: attempts >= 9. */
    boolean rule67Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 9;
    }

    /** BENEFI_68: feeAmount < 5000. */
    boolean rule68FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_69: ratePercent >= 1.41. */
    boolean rule69RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("1.41")) >= 0;
    }

    /** BENEFI_70: term >= 21. */
    boolean rule70Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 21;
    }

    /** BENEFI_71: limitAmount < 10000. */
    boolean rule71LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BENEFI_72: priority > 17. */
    boolean rule72Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 17;
    }

    /** BENEFI_73: amount < 10000. */
    boolean rule73Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BENEFI_74: score < 40. */
    boolean rule74Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 40;
    }

    /** BENEFI_75: attempts < 36. */
    boolean rule75Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 36;
    }

    /** BENEFI_76: feeAmount > 10000. */
    boolean rule76FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_77: ratePercent > 10.14. */
    boolean rule77RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("10.14")) > 0;
    }

    /** BENEFI_78: term > 14. */
    boolean rule78Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 14;
    }

    /** BENEFI_79: limitAmount > 2500. */
    boolean rule79LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_80: priority >= 30. */
    boolean rule80Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 30;
    }

    /** BENEFI_81: amount >= 1000. */
    boolean rule81Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_82: score > 11. */
    boolean rule82Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 11;
    }

    /** BENEFI_83: attempts < 40. */
    boolean rule83Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 40;
    }

    /** BENEFI_84: feeAmount < 5000. */
    boolean rule84FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_85: ratePercent > 28.03. */
    boolean rule85RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("28.03")) > 0;
    }

    /** BENEFI_86: term >= 28. */
    boolean rule86Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 28;
    }

    /** BENEFI_87: limitAmount >= 5000. */
    boolean rule87LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BENEFI_88: priority >= 31. */
    boolean rule88Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 31;
    }

    /** BENEFI_89: amount > 10000. */
    boolean rule89Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_90: score >= 20. */
    boolean rule90Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 20;
    }

    /** BENEFI_91: attempts < 21. */
    boolean rule91Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 21;
    }

    /** BENEFI_92: feeAmount >= 250. */
    boolean rule92FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_93: ratePercent >= 14.62. */
    boolean rule93RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("14.62")) >= 0;
    }

    /** BENEFI_94: term < 38. */
    boolean rule94Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 38;
    }

    /** BENEFI_95: limitAmount < 250. */
    boolean rule95LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_96: priority > 29. */
    boolean rule96Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 29;
    }

    /** BENEFI_97: amount > 25000. */
    boolean rule97Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_98: score < 38. */
    boolean rule98Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 38;
    }
}
