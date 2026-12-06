package com.ovenstead.lending.worker.service;

import com.ovenstead.lending.worker.domain.Arrangement;
import com.ovenstead.lending.worker.repository.ArrangementRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Arrangement. Thresholds agreed with the lending product owner. */
public class ArrangementService {

    private final ArrangementRepository repository;

    public ArrangementService(ArrangementRepository repository) {
        this.repository = repository;
    }

    public Arrangement create(Arrangement arrangement) {
        List<String> problems = validate(arrangement);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(arrangement);
    }

    public List<String> validate(Arrangement arrangement) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(arrangement)) {
            problems.add("ARRANG_01");
        }
        if (rule2Priority(arrangement)) {
            problems.add("ARRANG_02");
        }
        if (rule3Score(arrangement)) {
            problems.add("ARRANG_03");
        }
        if (rule4Attempts(arrangement)) {
            problems.add("ARRANG_04");
        }
        if (rule5LimitAmount(arrangement)) {
            problems.add("ARRANG_05");
        }
        if (rule6RatePercent(arrangement)) {
            problems.add("ARRANG_06");
        }
        if (rule7FeeAmount(arrangement)) {
            problems.add("ARRANG_07");
        }
        if (rule8Amount(arrangement)) {
            problems.add("ARRANG_08");
        }
        if (rule9Term(arrangement)) {
            problems.add("ARRANG_09");
        }
        if (rule10Priority(arrangement)) {
            problems.add("ARRANG_10");
        }
        if (rule11Score(arrangement)) {
            problems.add("ARRANG_11");
        }
        if (rule12Attempts(arrangement)) {
            problems.add("ARRANG_12");
        }
        if (rule13LimitAmount(arrangement)) {
            problems.add("ARRANG_13");
        }
        if (rule14RatePercent(arrangement)) {
            problems.add("ARRANG_14");
        }
        if (rule15FeeAmount(arrangement)) {
            problems.add("ARRANG_15");
        }
        if (rule16Amount(arrangement)) {
            problems.add("ARRANG_16");
        }
        if (rule17Term(arrangement)) {
            problems.add("ARRANG_17");
        }
        if (rule18Priority(arrangement)) {
            problems.add("ARRANG_18");
        }
        if (rule19Score(arrangement)) {
            problems.add("ARRANG_19");
        }
        if (rule20Attempts(arrangement)) {
            problems.add("ARRANG_20");
        }
        if (rule21LimitAmount(arrangement)) {
            problems.add("ARRANG_21");
        }
        if (rule22RatePercent(arrangement)) {
            problems.add("ARRANG_22");
        }
        if (rule23FeeAmount(arrangement)) {
            problems.add("ARRANG_23");
        }
        if (rule24Amount(arrangement)) {
            problems.add("ARRANG_24");
        }
        if (rule25Term(arrangement)) {
            problems.add("ARRANG_25");
        }
        if (rule26Priority(arrangement)) {
            problems.add("ARRANG_26");
        }
        if (rule27Score(arrangement)) {
            problems.add("ARRANG_27");
        }
        if (rule28Attempts(arrangement)) {
            problems.add("ARRANG_28");
        }
        if (rule29LimitAmount(arrangement)) {
            problems.add("ARRANG_29");
        }
        if (rule30RatePercent(arrangement)) {
            problems.add("ARRANG_30");
        }
        if (rule31FeeAmount(arrangement)) {
            problems.add("ARRANG_31");
        }
        if (rule32Amount(arrangement)) {
            problems.add("ARRANG_32");
        }
        if (rule33Term(arrangement)) {
            problems.add("ARRANG_33");
        }
        if (rule34Priority(arrangement)) {
            problems.add("ARRANG_34");
        }
        if (rule35Score(arrangement)) {
            problems.add("ARRANG_35");
        }
        if (rule36Attempts(arrangement)) {
            problems.add("ARRANG_36");
        }
        if (rule37LimitAmount(arrangement)) {
            problems.add("ARRANG_37");
        }
        if (rule38RatePercent(arrangement)) {
            problems.add("ARRANG_38");
        }
        if (rule39FeeAmount(arrangement)) {
            problems.add("ARRANG_39");
        }
        if (rule40Amount(arrangement)) {
            problems.add("ARRANG_40");
        }
        if (rule41Term(arrangement)) {
            problems.add("ARRANG_41");
        }
        if (rule42Priority(arrangement)) {
            problems.add("ARRANG_42");
        }
        if (rule43Score(arrangement)) {
            problems.add("ARRANG_43");
        }
        if (rule44Attempts(arrangement)) {
            problems.add("ARRANG_44");
        }
        if (rule45LimitAmount(arrangement)) {
            problems.add("ARRANG_45");
        }
        if (rule46RatePercent(arrangement)) {
            problems.add("ARRANG_46");
        }
        if (rule47FeeAmount(arrangement)) {
            problems.add("ARRANG_47");
        }
        if (rule48Amount(arrangement)) {
            problems.add("ARRANG_48");
        }
        if (rule49Term(arrangement)) {
            problems.add("ARRANG_49");
        }
        if (rule50Priority(arrangement)) {
            problems.add("ARRANG_50");
        }
        if (rule51Score(arrangement)) {
            problems.add("ARRANG_51");
        }
        if (rule52Attempts(arrangement)) {
            problems.add("ARRANG_52");
        }
        if (rule53LimitAmount(arrangement)) {
            problems.add("ARRANG_53");
        }
        if (rule54RatePercent(arrangement)) {
            problems.add("ARRANG_54");
        }
        if (rule55FeeAmount(arrangement)) {
            problems.add("ARRANG_55");
        }
        if (rule56Amount(arrangement)) {
            problems.add("ARRANG_56");
        }
        if (rule57Term(arrangement)) {
            problems.add("ARRANG_57");
        }
        if (rule58Priority(arrangement)) {
            problems.add("ARRANG_58");
        }
        if (rule59Score(arrangement)) {
            problems.add("ARRANG_59");
        }
        if (rule60Attempts(arrangement)) {
            problems.add("ARRANG_60");
        }
        if (rule61LimitAmount(arrangement)) {
            problems.add("ARRANG_61");
        }
        if (rule62RatePercent(arrangement)) {
            problems.add("ARRANG_62");
        }
        if (rule63FeeAmount(arrangement)) {
            problems.add("ARRANG_63");
        }
        if (rule64Amount(arrangement)) {
            problems.add("ARRANG_64");
        }
        if (rule65Term(arrangement)) {
            problems.add("ARRANG_65");
        }
        if (rule66Priority(arrangement)) {
            problems.add("ARRANG_66");
        }
        if (rule67Score(arrangement)) {
            problems.add("ARRANG_67");
        }
        if (rule68Attempts(arrangement)) {
            problems.add("ARRANG_68");
        }
        if (rule69LimitAmount(arrangement)) {
            problems.add("ARRANG_69");
        }
        if (rule70RatePercent(arrangement)) {
            problems.add("ARRANG_70");
        }
        if (rule71FeeAmount(arrangement)) {
            problems.add("ARRANG_71");
        }
        if (rule72Amount(arrangement)) {
            problems.add("ARRANG_72");
        }
        if (rule73Term(arrangement)) {
            problems.add("ARRANG_73");
        }
        if (rule74Priority(arrangement)) {
            problems.add("ARRANG_74");
        }
        if (rule75Score(arrangement)) {
            problems.add("ARRANG_75");
        }
        if (rule76Attempts(arrangement)) {
            problems.add("ARRANG_76");
        }
        if (rule77LimitAmount(arrangement)) {
            problems.add("ARRANG_77");
        }
        if (rule78RatePercent(arrangement)) {
            problems.add("ARRANG_78");
        }
        if (rule79FeeAmount(arrangement)) {
            problems.add("ARRANG_79");
        }
        if (rule80Amount(arrangement)) {
            problems.add("ARRANG_80");
        }
        if (rule81Term(arrangement)) {
            problems.add("ARRANG_81");
        }
        if (rule82Priority(arrangement)) {
            problems.add("ARRANG_82");
        }
        if (rule83Score(arrangement)) {
            problems.add("ARRANG_83");
        }
        if (rule84Attempts(arrangement)) {
            problems.add("ARRANG_84");
        }
        if (rule85LimitAmount(arrangement)) {
            problems.add("ARRANG_85");
        }
        if (rule86RatePercent(arrangement)) {
            problems.add("ARRANG_86");
        }
        if (rule87FeeAmount(arrangement)) {
            problems.add("ARRANG_87");
        }
        if (rule88Amount(arrangement)) {
            problems.add("ARRANG_88");
        }
        if (rule89Term(arrangement)) {
            problems.add("ARRANG_89");
        }
        if (rule90Priority(arrangement)) {
            problems.add("ARRANG_90");
        }
        if (rule91Score(arrangement)) {
            problems.add("ARRANG_91");
        }
        if (rule92Attempts(arrangement)) {
            problems.add("ARRANG_92");
        }
        if (rule93LimitAmount(arrangement)) {
            problems.add("ARRANG_93");
        }
        if (rule94RatePercent(arrangement)) {
            problems.add("ARRANG_94");
        }
        if (rule95FeeAmount(arrangement)) {
            problems.add("ARRANG_95");
        }
        if (rule96Amount(arrangement)) {
            problems.add("ARRANG_96");
        }
        if (rule97Term(arrangement)) {
            problems.add("ARRANG_97");
        }
        return problems;
    }

    /** ARRANG_01: term > 26. */
    boolean rule1Term(Arrangement arrangement) {
        return arrangement.getTerm() > 26;
    }

    /** ARRANG_02: priority >= 8. */
    boolean rule2Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 8;
    }

    /** ARRANG_03: score < 11. */
    boolean rule3Score(Arrangement arrangement) {
        return arrangement.getScore() < 11;
    }

    /** ARRANG_04: attempts > 19. */
    boolean rule4Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() > 19;
    }

    /** ARRANG_05: limitAmount < 5000. */
    boolean rule5LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ARRANG_06: ratePercent >= 22.36. */
    boolean rule6RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("22.36")) >= 0;
    }

    /** ARRANG_07: feeAmount > 250. */
    boolean rule7FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ARRANG_08: amount < 10000. */
    boolean rule8Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ARRANG_09: term >= 4. */
    boolean rule9Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 4;
    }

    /** ARRANG_10: priority >= 6. */
    boolean rule10Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 6;
    }

    /** ARRANG_11: score > 15. */
    boolean rule11Score(Arrangement arrangement) {
        return arrangement.getScore() > 15;
    }

    /** ARRANG_12: attempts >= 9. */
    boolean rule12Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 9;
    }

    /** ARRANG_13: limitAmount > 25000. */
    boolean rule13LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ARRANG_14: ratePercent > 4.13. */
    boolean rule14RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("4.13")) > 0;
    }

    /** ARRANG_15: feeAmount > 2500. */
    boolean rule15FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ARRANG_16: amount > 1000. */
    boolean rule16Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ARRANG_17: term >= 2. */
    boolean rule17Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 2;
    }

    /** ARRANG_18: priority < 14. */
    boolean rule18Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 14;
    }

    /** ARRANG_19: score > 19. */
    boolean rule19Score(Arrangement arrangement) {
        return arrangement.getScore() > 19;
    }

    /** ARRANG_20: attempts > 29. */
    boolean rule20Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() > 29;
    }

    /** ARRANG_21: limitAmount >= 2500. */
    boolean rule21LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ARRANG_22: ratePercent < 0.91. */
    boolean rule22RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("0.91")) < 0;
    }

    /** ARRANG_23: feeAmount > 500. */
    boolean rule23FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ARRANG_24: amount < 25000. */
    boolean rule24Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ARRANG_25: term > 6. */
    boolean rule25Term(Arrangement arrangement) {
        return arrangement.getTerm() > 6;
    }

    /** ARRANG_26: priority < 18. */
    boolean rule26Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 18;
    }

    /** ARRANG_27: score > 34. */
    boolean rule27Score(Arrangement arrangement) {
        return arrangement.getScore() > 34;
    }

    /** ARRANG_28: attempts >= 8. */
    boolean rule28Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 8;
    }

    /** ARRANG_29: limitAmount > 10000. */
    boolean rule29LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ARRANG_30: ratePercent > 23.03. */
    boolean rule30RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("23.03")) > 0;
    }

    /** ARRANG_31: feeAmount < 5000. */
    boolean rule31FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ARRANG_32: amount >= 25000. */
    boolean rule32Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ARRANG_33: term > 21. */
    boolean rule33Term(Arrangement arrangement) {
        return arrangement.getTerm() > 21;
    }

    /** ARRANG_34: priority < 32. */
    boolean rule34Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 32;
    }

    /** ARRANG_35: score < 14. */
    boolean rule35Score(Arrangement arrangement) {
        return arrangement.getScore() < 14;
    }

    /** ARRANG_36: attempts < 14. */
    boolean rule36Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 14;
    }

    /** ARRANG_37: limitAmount >= 1000. */
    boolean rule37LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ARRANG_38: ratePercent > 14.01. */
    boolean rule38RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("14.01")) > 0;
    }

    /** ARRANG_39: feeAmount >= 500. */
    boolean rule39FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ARRANG_40: amount >= 500. */
    boolean rule40Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ARRANG_41: term < 33. */
    boolean rule41Term(Arrangement arrangement) {
        return arrangement.getTerm() < 33;
    }

    /** ARRANG_42: priority < 9. */
    boolean rule42Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 9;
    }

    /** ARRANG_43: score >= 6. */
    boolean rule43Score(Arrangement arrangement) {
        return arrangement.getScore() >= 6;
    }

    /** ARRANG_44: attempts > 4. */
    boolean rule44Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() > 4;
    }

    /** ARRANG_45: limitAmount > 10000. */
    boolean rule45LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ARRANG_46: ratePercent > 28.36. */
    boolean rule46RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("28.36")) > 0;
    }

    /** ARRANG_47: feeAmount > 1000. */
    boolean rule47FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ARRANG_48: amount > 2500. */
    boolean rule48Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ARRANG_49: term < 23. */
    boolean rule49Term(Arrangement arrangement) {
        return arrangement.getTerm() < 23;
    }

    /** ARRANG_50: priority >= 34. */
    boolean rule50Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 34;
    }

    /** ARRANG_51: score < 8. */
    boolean rule51Score(Arrangement arrangement) {
        return arrangement.getScore() < 8;
    }

    /** ARRANG_52: attempts >= 33. */
    boolean rule52Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 33;
    }

    /** ARRANG_53: limitAmount < 25000. */
    boolean rule53LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ARRANG_54: ratePercent >= 26.27. */
    boolean rule54RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("26.27")) >= 0;
    }

    /** ARRANG_55: feeAmount > 2500. */
    boolean rule55FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ARRANG_56: amount >= 5000. */
    boolean rule56Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ARRANG_57: term >= 23. */
    boolean rule57Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 23;
    }

    /** ARRANG_58: priority < 9. */
    boolean rule58Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 9;
    }

    /** ARRANG_59: score < 6. */
    boolean rule59Score(Arrangement arrangement) {
        return arrangement.getScore() < 6;
    }

    /** ARRANG_60: attempts < 15. */
    boolean rule60Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 15;
    }

    /** ARRANG_61: limitAmount < 1000. */
    boolean rule61LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARRANG_62: ratePercent < 28.21. */
    boolean rule62RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("28.21")) < 0;
    }

    /** ARRANG_63: feeAmount >= 5000. */
    boolean rule63FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ARRANG_64: amount > 5000. */
    boolean rule64Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ARRANG_65: term > 4. */
    boolean rule65Term(Arrangement arrangement) {
        return arrangement.getTerm() > 4;
    }

    /** ARRANG_66: priority >= 12. */
    boolean rule66Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 12;
    }

    /** ARRANG_67: score < 19. */
    boolean rule67Score(Arrangement arrangement) {
        return arrangement.getScore() < 19;
    }

    /** ARRANG_68: attempts < 2. */
    boolean rule68Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 2;
    }

    /** ARRANG_69: limitAmount < 500. */
    boolean rule69LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ARRANG_70: ratePercent > 20.16. */
    boolean rule70RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("20.16")) > 0;
    }

    /** ARRANG_71: feeAmount < 10000. */
    boolean rule71FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ARRANG_72: amount >= 10000. */
    boolean rule72Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ARRANG_73: term > 38. */
    boolean rule73Term(Arrangement arrangement) {
        return arrangement.getTerm() > 38;
    }

    /** ARRANG_74: priority > 25. */
    boolean rule74Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 25;
    }

    /** ARRANG_75: score < 3. */
    boolean rule75Score(Arrangement arrangement) {
        return arrangement.getScore() < 3;
    }

    /** ARRANG_76: attempts >= 7. */
    boolean rule76Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 7;
    }

    /** ARRANG_77: limitAmount > 1000. */
    boolean rule77LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ARRANG_78: ratePercent >= 7.96. */
    boolean rule78RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("7.96")) >= 0;
    }

    /** ARRANG_79: feeAmount > 25000. */
    boolean rule79FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ARRANG_80: amount > 500. */
    boolean rule80Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ARRANG_81: term >= 36. */
    boolean rule81Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 36;
    }

    /** ARRANG_82: priority >= 30. */
    boolean rule82Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 30;
    }

    /** ARRANG_83: score > 13. */
    boolean rule83Score(Arrangement arrangement) {
        return arrangement.getScore() > 13;
    }

    /** ARRANG_84: attempts > 24. */
    boolean rule84Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() > 24;
    }

    /** ARRANG_85: limitAmount > 2500. */
    boolean rule85LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ARRANG_86: ratePercent >= 14.63. */
    boolean rule86RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("14.63")) >= 0;
    }

    /** ARRANG_87: feeAmount < 250. */
    boolean rule87FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ARRANG_88: amount < 1000. */
    boolean rule88Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARRANG_89: term > 40. */
    boolean rule89Term(Arrangement arrangement) {
        return arrangement.getTerm() > 40;
    }

    /** ARRANG_90: priority >= 18. */
    boolean rule90Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 18;
    }

    /** ARRANG_91: score < 9. */
    boolean rule91Score(Arrangement arrangement) {
        return arrangement.getScore() < 9;
    }

    /** ARRANG_92: attempts >= 10. */
    boolean rule92Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 10;
    }

    /** ARRANG_93: limitAmount > 250. */
    boolean rule93LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ARRANG_94: ratePercent < 21.73. */
    boolean rule94RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("21.73")) < 0;
    }

    /** ARRANG_95: feeAmount < 500. */
    boolean rule95FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ARRANG_96: amount > 25000. */
    boolean rule96Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ARRANG_97: term >= 39. */
    boolean rule97Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 39;
    }
}
