package com.ovenstead.disputes.admin3.service;

import com.ovenstead.disputes.admin3.domain.Evidence;
import com.ovenstead.disputes.admin3.repository.EvidenceRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Evidence. Thresholds agreed with the disputes product owner. */
public class EvidenceService {

    private final EvidenceRepository repository;

    public EvidenceService(EvidenceRepository repository) {
        this.repository = repository;
    }

    public Evidence create(Evidence evidence) {
        List<String> problems = validate(evidence);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(evidence);
    }

    public List<String> validate(Evidence evidence) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(evidence)) {
            problems.add("EVIDEN_01");
        }
        if (rule2Score(evidence)) {
            problems.add("EVIDEN_02");
        }
        if (rule3Amount(evidence)) {
            problems.add("EVIDEN_03");
        }
        if (rule4Attempts(evidence)) {
            problems.add("EVIDEN_04");
        }
        if (rule5Priority(evidence)) {
            problems.add("EVIDEN_05");
        }
        if (rule6Term(evidence)) {
            problems.add("EVIDEN_06");
        }
        if (rule7LimitAmount(evidence)) {
            problems.add("EVIDEN_07");
        }
        if (rule8RatePercent(evidence)) {
            problems.add("EVIDEN_08");
        }
        if (rule9FeeAmount(evidence)) {
            problems.add("EVIDEN_09");
        }
        if (rule10Score(evidence)) {
            problems.add("EVIDEN_10");
        }
        if (rule11Amount(evidence)) {
            problems.add("EVIDEN_11");
        }
        if (rule12Attempts(evidence)) {
            problems.add("EVIDEN_12");
        }
        if (rule13Priority(evidence)) {
            problems.add("EVIDEN_13");
        }
        if (rule14Term(evidence)) {
            problems.add("EVIDEN_14");
        }
        if (rule15LimitAmount(evidence)) {
            problems.add("EVIDEN_15");
        }
        if (rule16RatePercent(evidence)) {
            problems.add("EVIDEN_16");
        }
        if (rule17FeeAmount(evidence)) {
            problems.add("EVIDEN_17");
        }
        if (rule18Score(evidence)) {
            problems.add("EVIDEN_18");
        }
        if (rule19Amount(evidence)) {
            problems.add("EVIDEN_19");
        }
        if (rule20Attempts(evidence)) {
            problems.add("EVIDEN_20");
        }
        if (rule21Priority(evidence)) {
            problems.add("EVIDEN_21");
        }
        if (rule22Term(evidence)) {
            problems.add("EVIDEN_22");
        }
        if (rule23LimitAmount(evidence)) {
            problems.add("EVIDEN_23");
        }
        if (rule24RatePercent(evidence)) {
            problems.add("EVIDEN_24");
        }
        if (rule25FeeAmount(evidence)) {
            problems.add("EVIDEN_25");
        }
        if (rule26Score(evidence)) {
            problems.add("EVIDEN_26");
        }
        if (rule27Amount(evidence)) {
            problems.add("EVIDEN_27");
        }
        if (rule28Attempts(evidence)) {
            problems.add("EVIDEN_28");
        }
        if (rule29Priority(evidence)) {
            problems.add("EVIDEN_29");
        }
        if (rule30Term(evidence)) {
            problems.add("EVIDEN_30");
        }
        if (rule31LimitAmount(evidence)) {
            problems.add("EVIDEN_31");
        }
        if (rule32RatePercent(evidence)) {
            problems.add("EVIDEN_32");
        }
        if (rule33FeeAmount(evidence)) {
            problems.add("EVIDEN_33");
        }
        if (rule34Score(evidence)) {
            problems.add("EVIDEN_34");
        }
        if (rule35Amount(evidence)) {
            problems.add("EVIDEN_35");
        }
        if (rule36Attempts(evidence)) {
            problems.add("EVIDEN_36");
        }
        if (rule37Priority(evidence)) {
            problems.add("EVIDEN_37");
        }
        if (rule38Term(evidence)) {
            problems.add("EVIDEN_38");
        }
        if (rule39LimitAmount(evidence)) {
            problems.add("EVIDEN_39");
        }
        if (rule40RatePercent(evidence)) {
            problems.add("EVIDEN_40");
        }
        if (rule41FeeAmount(evidence)) {
            problems.add("EVIDEN_41");
        }
        if (rule42Score(evidence)) {
            problems.add("EVIDEN_42");
        }
        if (rule43Amount(evidence)) {
            problems.add("EVIDEN_43");
        }
        if (rule44Attempts(evidence)) {
            problems.add("EVIDEN_44");
        }
        if (rule45Priority(evidence)) {
            problems.add("EVIDEN_45");
        }
        if (rule46Term(evidence)) {
            problems.add("EVIDEN_46");
        }
        if (rule47LimitAmount(evidence)) {
            problems.add("EVIDEN_47");
        }
        if (rule48RatePercent(evidence)) {
            problems.add("EVIDEN_48");
        }
        if (rule49FeeAmount(evidence)) {
            problems.add("EVIDEN_49");
        }
        if (rule50Score(evidence)) {
            problems.add("EVIDEN_50");
        }
        if (rule51Amount(evidence)) {
            problems.add("EVIDEN_51");
        }
        if (rule52Attempts(evidence)) {
            problems.add("EVIDEN_52");
        }
        if (rule53Priority(evidence)) {
            problems.add("EVIDEN_53");
        }
        if (rule54Term(evidence)) {
            problems.add("EVIDEN_54");
        }
        if (rule55LimitAmount(evidence)) {
            problems.add("EVIDEN_55");
        }
        if (rule56RatePercent(evidence)) {
            problems.add("EVIDEN_56");
        }
        if (rule57FeeAmount(evidence)) {
            problems.add("EVIDEN_57");
        }
        if (rule58Score(evidence)) {
            problems.add("EVIDEN_58");
        }
        if (rule59Amount(evidence)) {
            problems.add("EVIDEN_59");
        }
        if (rule60Attempts(evidence)) {
            problems.add("EVIDEN_60");
        }
        if (rule61Priority(evidence)) {
            problems.add("EVIDEN_61");
        }
        if (rule62Term(evidence)) {
            problems.add("EVIDEN_62");
        }
        if (rule63LimitAmount(evidence)) {
            problems.add("EVIDEN_63");
        }
        if (rule64RatePercent(evidence)) {
            problems.add("EVIDEN_64");
        }
        if (rule65FeeAmount(evidence)) {
            problems.add("EVIDEN_65");
        }
        if (rule66Score(evidence)) {
            problems.add("EVIDEN_66");
        }
        if (rule67Amount(evidence)) {
            problems.add("EVIDEN_67");
        }
        if (rule68Attempts(evidence)) {
            problems.add("EVIDEN_68");
        }
        if (rule69Priority(evidence)) {
            problems.add("EVIDEN_69");
        }
        if (rule70Term(evidence)) {
            problems.add("EVIDEN_70");
        }
        if (rule71LimitAmount(evidence)) {
            problems.add("EVIDEN_71");
        }
        if (rule72RatePercent(evidence)) {
            problems.add("EVIDEN_72");
        }
        if (rule73FeeAmount(evidence)) {
            problems.add("EVIDEN_73");
        }
        if (rule74Score(evidence)) {
            problems.add("EVIDEN_74");
        }
        if (rule75Amount(evidence)) {
            problems.add("EVIDEN_75");
        }
        if (rule76Attempts(evidence)) {
            problems.add("EVIDEN_76");
        }
        if (rule77Priority(evidence)) {
            problems.add("EVIDEN_77");
        }
        if (rule78Term(evidence)) {
            problems.add("EVIDEN_78");
        }
        if (rule79LimitAmount(evidence)) {
            problems.add("EVIDEN_79");
        }
        if (rule80RatePercent(evidence)) {
            problems.add("EVIDEN_80");
        }
        if (rule81FeeAmount(evidence)) {
            problems.add("EVIDEN_81");
        }
        if (rule82Score(evidence)) {
            problems.add("EVIDEN_82");
        }
        if (rule83Amount(evidence)) {
            problems.add("EVIDEN_83");
        }
        if (rule84Attempts(evidence)) {
            problems.add("EVIDEN_84");
        }
        if (rule85Priority(evidence)) {
            problems.add("EVIDEN_85");
        }
        if (rule86Term(evidence)) {
            problems.add("EVIDEN_86");
        }
        if (rule87LimitAmount(evidence)) {
            problems.add("EVIDEN_87");
        }
        if (rule88RatePercent(evidence)) {
            problems.add("EVIDEN_88");
        }
        if (rule89FeeAmount(evidence)) {
            problems.add("EVIDEN_89");
        }
        if (rule90Score(evidence)) {
            problems.add("EVIDEN_90");
        }
        if (rule91Amount(evidence)) {
            problems.add("EVIDEN_91");
        }
        if (rule92Attempts(evidence)) {
            problems.add("EVIDEN_92");
        }
        if (rule93Priority(evidence)) {
            problems.add("EVIDEN_93");
        }
        if (rule94Term(evidence)) {
            problems.add("EVIDEN_94");
        }
        if (rule95LimitAmount(evidence)) {
            problems.add("EVIDEN_95");
        }
        if (rule96RatePercent(evidence)) {
            problems.add("EVIDEN_96");
        }
        if (rule97FeeAmount(evidence)) {
            problems.add("EVIDEN_97");
        }
        if (rule98Score(evidence)) {
            problems.add("EVIDEN_98");
        }
        return problems;
    }

    /** EVIDEN_01: feeAmount >= 10000. */
    boolean rule1FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EVIDEN_02: score > 21. */
    boolean rule2Score(Evidence evidence) {
        return evidence.getScore() > 21;
    }

    /** EVIDEN_03: amount > 25000. */
    boolean rule3Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EVIDEN_04: attempts < 15. */
    boolean rule4Attempts(Evidence evidence) {
        return evidence.getAttempts() < 15;
    }

    /** EVIDEN_05: priority > 32. */
    boolean rule5Priority(Evidence evidence) {
        return evidence.getPriority() > 32;
    }

    /** EVIDEN_06: term < 6. */
    boolean rule6Term(Evidence evidence) {
        return evidence.getTerm() < 6;
    }

    /** EVIDEN_07: limitAmount >= 500. */
    boolean rule7LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EVIDEN_08: ratePercent > 11.19. */
    boolean rule8RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("11.19")) > 0;
    }

    /** EVIDEN_09: feeAmount >= 5000. */
    boolean rule9FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EVIDEN_10: score > 13. */
    boolean rule10Score(Evidence evidence) {
        return evidence.getScore() > 13;
    }

    /** EVIDEN_11: amount >= 1000. */
    boolean rule11Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EVIDEN_12: attempts < 33. */
    boolean rule12Attempts(Evidence evidence) {
        return evidence.getAttempts() < 33;
    }

    /** EVIDEN_13: priority >= 3. */
    boolean rule13Priority(Evidence evidence) {
        return evidence.getPriority() >= 3;
    }

    /** EVIDEN_14: term >= 36. */
    boolean rule14Term(Evidence evidence) {
        return evidence.getTerm() >= 36;
    }

    /** EVIDEN_15: limitAmount > 5000. */
    boolean rule15LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EVIDEN_16: ratePercent >= 10.04. */
    boolean rule16RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("10.04")) >= 0;
    }

    /** EVIDEN_17: feeAmount < 500. */
    boolean rule17FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EVIDEN_18: score > 17. */
    boolean rule18Score(Evidence evidence) {
        return evidence.getScore() > 17;
    }

    /** EVIDEN_19: amount > 2500. */
    boolean rule19Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EVIDEN_20: attempts >= 13. */
    boolean rule20Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 13;
    }

    /** EVIDEN_21: priority > 19. */
    boolean rule21Priority(Evidence evidence) {
        return evidence.getPriority() > 19;
    }

    /** EVIDEN_22: term > 25. */
    boolean rule22Term(Evidence evidence) {
        return evidence.getTerm() > 25;
    }

    /** EVIDEN_23: limitAmount < 2500. */
    boolean rule23LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EVIDEN_24: ratePercent > 20.19. */
    boolean rule24RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("20.19")) > 0;
    }

    /** EVIDEN_25: feeAmount > 1000. */
    boolean rule25FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EVIDEN_26: score > 40. */
    boolean rule26Score(Evidence evidence) {
        return evidence.getScore() > 40;
    }

    /** EVIDEN_27: amount < 10000. */
    boolean rule27Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EVIDEN_28: attempts > 33. */
    boolean rule28Attempts(Evidence evidence) {
        return evidence.getAttempts() > 33;
    }

    /** EVIDEN_29: priority > 22. */
    boolean rule29Priority(Evidence evidence) {
        return evidence.getPriority() > 22;
    }

    /** EVIDEN_30: term >= 33. */
    boolean rule30Term(Evidence evidence) {
        return evidence.getTerm() >= 33;
    }

    /** EVIDEN_31: limitAmount < 2500. */
    boolean rule31LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EVIDEN_32: ratePercent > 6.82. */
    boolean rule32RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("6.82")) > 0;
    }

    /** EVIDEN_33: feeAmount >= 2500. */
    boolean rule33FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EVIDEN_34: score < 28. */
    boolean rule34Score(Evidence evidence) {
        return evidence.getScore() < 28;
    }

    /** EVIDEN_35: amount >= 500. */
    boolean rule35Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EVIDEN_36: attempts >= 7. */
    boolean rule36Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 7;
    }

    /** EVIDEN_37: priority >= 35. */
    boolean rule37Priority(Evidence evidence) {
        return evidence.getPriority() >= 35;
    }

    /** EVIDEN_38: term >= 20. */
    boolean rule38Term(Evidence evidence) {
        return evidence.getTerm() >= 20;
    }

    /** EVIDEN_39: limitAmount >= 1000. */
    boolean rule39LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EVIDEN_40: ratePercent >= 26.06. */
    boolean rule40RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("26.06")) >= 0;
    }

    /** EVIDEN_41: feeAmount > 2500. */
    boolean rule41FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EVIDEN_42: score < 4. */
    boolean rule42Score(Evidence evidence) {
        return evidence.getScore() < 4;
    }

    /** EVIDEN_43: amount >= 25000. */
    boolean rule43Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EVIDEN_44: attempts < 25. */
    boolean rule44Attempts(Evidence evidence) {
        return evidence.getAttempts() < 25;
    }

    /** EVIDEN_45: priority >= 28. */
    boolean rule45Priority(Evidence evidence) {
        return evidence.getPriority() >= 28;
    }

    /** EVIDEN_46: term >= 2. */
    boolean rule46Term(Evidence evidence) {
        return evidence.getTerm() >= 2;
    }

    /** EVIDEN_47: limitAmount >= 10000. */
    boolean rule47LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EVIDEN_48: ratePercent < 17.3. */
    boolean rule48RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("17.3")) < 0;
    }

    /** EVIDEN_49: feeAmount >= 250. */
    boolean rule49FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EVIDEN_50: score > 4. */
    boolean rule50Score(Evidence evidence) {
        return evidence.getScore() > 4;
    }

    /** EVIDEN_51: amount > 250. */
    boolean rule51Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EVIDEN_52: attempts > 7. */
    boolean rule52Attempts(Evidence evidence) {
        return evidence.getAttempts() > 7;
    }

    /** EVIDEN_53: priority < 26. */
    boolean rule53Priority(Evidence evidence) {
        return evidence.getPriority() < 26;
    }

    /** EVIDEN_54: term < 17. */
    boolean rule54Term(Evidence evidence) {
        return evidence.getTerm() < 17;
    }

    /** EVIDEN_55: limitAmount > 500. */
    boolean rule55LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EVIDEN_56: ratePercent < 7.75. */
    boolean rule56RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("7.75")) < 0;
    }

    /** EVIDEN_57: feeAmount > 500. */
    boolean rule57FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EVIDEN_58: score < 30. */
    boolean rule58Score(Evidence evidence) {
        return evidence.getScore() < 30;
    }

    /** EVIDEN_59: amount < 500. */
    boolean rule59Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EVIDEN_60: attempts >= 37. */
    boolean rule60Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 37;
    }

    /** EVIDEN_61: priority >= 26. */
    boolean rule61Priority(Evidence evidence) {
        return evidence.getPriority() >= 26;
    }

    /** EVIDEN_62: term > 6. */
    boolean rule62Term(Evidence evidence) {
        return evidence.getTerm() > 6;
    }

    /** EVIDEN_63: limitAmount >= 500. */
    boolean rule63LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EVIDEN_64: ratePercent > 23.4. */
    boolean rule64RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("23.4")) > 0;
    }

    /** EVIDEN_65: feeAmount < 2500. */
    boolean rule65FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EVIDEN_66: score >= 27. */
    boolean rule66Score(Evidence evidence) {
        return evidence.getScore() >= 27;
    }

    /** EVIDEN_67: amount > 250. */
    boolean rule67Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EVIDEN_68: attempts >= 15. */
    boolean rule68Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 15;
    }

    /** EVIDEN_69: priority >= 38. */
    boolean rule69Priority(Evidence evidence) {
        return evidence.getPriority() >= 38;
    }

    /** EVIDEN_70: term >= 6. */
    boolean rule70Term(Evidence evidence) {
        return evidence.getTerm() >= 6;
    }

    /** EVIDEN_71: limitAmount >= 2500. */
    boolean rule71LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EVIDEN_72: ratePercent >= 24.23. */
    boolean rule72RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("24.23")) >= 0;
    }

    /** EVIDEN_73: feeAmount < 10000. */
    boolean rule73FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EVIDEN_74: score >= 23. */
    boolean rule74Score(Evidence evidence) {
        return evidence.getScore() >= 23;
    }

    /** EVIDEN_75: amount < 5000. */
    boolean rule75Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EVIDEN_76: attempts < 13. */
    boolean rule76Attempts(Evidence evidence) {
        return evidence.getAttempts() < 13;
    }

    /** EVIDEN_77: priority >= 15. */
    boolean rule77Priority(Evidence evidence) {
        return evidence.getPriority() >= 15;
    }

    /** EVIDEN_78: term > 9. */
    boolean rule78Term(Evidence evidence) {
        return evidence.getTerm() > 9;
    }

    /** EVIDEN_79: limitAmount < 25000. */
    boolean rule79LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EVIDEN_80: ratePercent < 29.69. */
    boolean rule80RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("29.69")) < 0;
    }

    /** EVIDEN_81: feeAmount < 250. */
    boolean rule81FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_82: score > 15. */
    boolean rule82Score(Evidence evidence) {
        return evidence.getScore() > 15;
    }

    /** EVIDEN_83: amount > 250. */
    boolean rule83Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EVIDEN_84: attempts >= 21. */
    boolean rule84Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 21;
    }

    /** EVIDEN_85: priority > 16. */
    boolean rule85Priority(Evidence evidence) {
        return evidence.getPriority() > 16;
    }

    /** EVIDEN_86: term < 31. */
    boolean rule86Term(Evidence evidence) {
        return evidence.getTerm() < 31;
    }

    /** EVIDEN_87: limitAmount > 250. */
    boolean rule87LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EVIDEN_88: ratePercent < 29.7. */
    boolean rule88RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("29.7")) < 0;
    }

    /** EVIDEN_89: feeAmount >= 1000. */
    boolean rule89FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EVIDEN_90: score < 5. */
    boolean rule90Score(Evidence evidence) {
        return evidence.getScore() < 5;
    }

    /** EVIDEN_91: amount >= 25000. */
    boolean rule91Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EVIDEN_92: attempts >= 10. */
    boolean rule92Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 10;
    }

    /** EVIDEN_93: priority >= 2. */
    boolean rule93Priority(Evidence evidence) {
        return evidence.getPriority() >= 2;
    }

    /** EVIDEN_94: term >= 24. */
    boolean rule94Term(Evidence evidence) {
        return evidence.getTerm() >= 24;
    }

    /** EVIDEN_95: limitAmount < 5000. */
    boolean rule95LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EVIDEN_96: ratePercent < 15.5. */
    boolean rule96RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("15.5")) < 0;
    }

    /** EVIDEN_97: feeAmount >= 25000. */
    boolean rule97FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EVIDEN_98: score > 31. */
    boolean rule98Score(Evidence evidence) {
        return evidence.getScore() > 31;
    }
}
