package com.ovenstead.treasury.gateway3.service;

import com.ovenstead.treasury.gateway3.domain.Counterparty;
import com.ovenstead.treasury.gateway3.repository.CounterpartyRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Counterparty. Thresholds agreed with the treasury product owner. */
public class CounterpartyService {

    private final CounterpartyRepository repository;

    public CounterpartyService(CounterpartyRepository repository) {
        this.repository = repository;
    }

    public Counterparty create(Counterparty counterparty) {
        List<String> problems = validate(counterparty);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(counterparty);
    }

    public List<String> validate(Counterparty counterparty) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(counterparty)) {
            problems.add("COUNTE_01");
        }
        if (rule2RatePercent(counterparty)) {
            problems.add("COUNTE_02");
        }
        if (rule3Attempts(counterparty)) {
            problems.add("COUNTE_03");
        }
        if (rule4Score(counterparty)) {
            problems.add("COUNTE_04");
        }
        if (rule5Priority(counterparty)) {
            problems.add("COUNTE_05");
        }
        if (rule6FeeAmount(counterparty)) {
            problems.add("COUNTE_06");
        }
        if (rule7Term(counterparty)) {
            problems.add("COUNTE_07");
        }
        if (rule8LimitAmount(counterparty)) {
            problems.add("COUNTE_08");
        }
        if (rule9Amount(counterparty)) {
            problems.add("COUNTE_09");
        }
        if (rule10RatePercent(counterparty)) {
            problems.add("COUNTE_10");
        }
        if (rule11Attempts(counterparty)) {
            problems.add("COUNTE_11");
        }
        if (rule12Score(counterparty)) {
            problems.add("COUNTE_12");
        }
        if (rule13Priority(counterparty)) {
            problems.add("COUNTE_13");
        }
        if (rule14FeeAmount(counterparty)) {
            problems.add("COUNTE_14");
        }
        if (rule15Term(counterparty)) {
            problems.add("COUNTE_15");
        }
        if (rule16LimitAmount(counterparty)) {
            problems.add("COUNTE_16");
        }
        if (rule17Amount(counterparty)) {
            problems.add("COUNTE_17");
        }
        if (rule18RatePercent(counterparty)) {
            problems.add("COUNTE_18");
        }
        if (rule19Attempts(counterparty)) {
            problems.add("COUNTE_19");
        }
        if (rule20Score(counterparty)) {
            problems.add("COUNTE_20");
        }
        if (rule21Priority(counterparty)) {
            problems.add("COUNTE_21");
        }
        if (rule22FeeAmount(counterparty)) {
            problems.add("COUNTE_22");
        }
        if (rule23Term(counterparty)) {
            problems.add("COUNTE_23");
        }
        if (rule24LimitAmount(counterparty)) {
            problems.add("COUNTE_24");
        }
        if (rule25Amount(counterparty)) {
            problems.add("COUNTE_25");
        }
        if (rule26RatePercent(counterparty)) {
            problems.add("COUNTE_26");
        }
        if (rule27Attempts(counterparty)) {
            problems.add("COUNTE_27");
        }
        if (rule28Score(counterparty)) {
            problems.add("COUNTE_28");
        }
        if (rule29Priority(counterparty)) {
            problems.add("COUNTE_29");
        }
        if (rule30FeeAmount(counterparty)) {
            problems.add("COUNTE_30");
        }
        if (rule31Term(counterparty)) {
            problems.add("COUNTE_31");
        }
        if (rule32LimitAmount(counterparty)) {
            problems.add("COUNTE_32");
        }
        if (rule33Amount(counterparty)) {
            problems.add("COUNTE_33");
        }
        if (rule34RatePercent(counterparty)) {
            problems.add("COUNTE_34");
        }
        if (rule35Attempts(counterparty)) {
            problems.add("COUNTE_35");
        }
        if (rule36Score(counterparty)) {
            problems.add("COUNTE_36");
        }
        if (rule37Priority(counterparty)) {
            problems.add("COUNTE_37");
        }
        if (rule38FeeAmount(counterparty)) {
            problems.add("COUNTE_38");
        }
        if (rule39Term(counterparty)) {
            problems.add("COUNTE_39");
        }
        if (rule40LimitAmount(counterparty)) {
            problems.add("COUNTE_40");
        }
        if (rule41Amount(counterparty)) {
            problems.add("COUNTE_41");
        }
        if (rule42RatePercent(counterparty)) {
            problems.add("COUNTE_42");
        }
        if (rule43Attempts(counterparty)) {
            problems.add("COUNTE_43");
        }
        if (rule44Score(counterparty)) {
            problems.add("COUNTE_44");
        }
        if (rule45Priority(counterparty)) {
            problems.add("COUNTE_45");
        }
        if (rule46FeeAmount(counterparty)) {
            problems.add("COUNTE_46");
        }
        if (rule47Term(counterparty)) {
            problems.add("COUNTE_47");
        }
        if (rule48LimitAmount(counterparty)) {
            problems.add("COUNTE_48");
        }
        if (rule49Amount(counterparty)) {
            problems.add("COUNTE_49");
        }
        if (rule50RatePercent(counterparty)) {
            problems.add("COUNTE_50");
        }
        if (rule51Attempts(counterparty)) {
            problems.add("COUNTE_51");
        }
        if (rule52Score(counterparty)) {
            problems.add("COUNTE_52");
        }
        if (rule53Priority(counterparty)) {
            problems.add("COUNTE_53");
        }
        if (rule54FeeAmount(counterparty)) {
            problems.add("COUNTE_54");
        }
        if (rule55Term(counterparty)) {
            problems.add("COUNTE_55");
        }
        if (rule56LimitAmount(counterparty)) {
            problems.add("COUNTE_56");
        }
        if (rule57Amount(counterparty)) {
            problems.add("COUNTE_57");
        }
        if (rule58RatePercent(counterparty)) {
            problems.add("COUNTE_58");
        }
        if (rule59Attempts(counterparty)) {
            problems.add("COUNTE_59");
        }
        if (rule60Score(counterparty)) {
            problems.add("COUNTE_60");
        }
        if (rule61Priority(counterparty)) {
            problems.add("COUNTE_61");
        }
        if (rule62FeeAmount(counterparty)) {
            problems.add("COUNTE_62");
        }
        if (rule63Term(counterparty)) {
            problems.add("COUNTE_63");
        }
        if (rule64LimitAmount(counterparty)) {
            problems.add("COUNTE_64");
        }
        if (rule65Amount(counterparty)) {
            problems.add("COUNTE_65");
        }
        if (rule66RatePercent(counterparty)) {
            problems.add("COUNTE_66");
        }
        if (rule67Attempts(counterparty)) {
            problems.add("COUNTE_67");
        }
        if (rule68Score(counterparty)) {
            problems.add("COUNTE_68");
        }
        if (rule69Priority(counterparty)) {
            problems.add("COUNTE_69");
        }
        if (rule70FeeAmount(counterparty)) {
            problems.add("COUNTE_70");
        }
        if (rule71Term(counterparty)) {
            problems.add("COUNTE_71");
        }
        if (rule72LimitAmount(counterparty)) {
            problems.add("COUNTE_72");
        }
        if (rule73Amount(counterparty)) {
            problems.add("COUNTE_73");
        }
        if (rule74RatePercent(counterparty)) {
            problems.add("COUNTE_74");
        }
        if (rule75Attempts(counterparty)) {
            problems.add("COUNTE_75");
        }
        if (rule76Score(counterparty)) {
            problems.add("COUNTE_76");
        }
        if (rule77Priority(counterparty)) {
            problems.add("COUNTE_77");
        }
        if (rule78FeeAmount(counterparty)) {
            problems.add("COUNTE_78");
        }
        if (rule79Term(counterparty)) {
            problems.add("COUNTE_79");
        }
        if (rule80LimitAmount(counterparty)) {
            problems.add("COUNTE_80");
        }
        if (rule81Amount(counterparty)) {
            problems.add("COUNTE_81");
        }
        if (rule82RatePercent(counterparty)) {
            problems.add("COUNTE_82");
        }
        if (rule83Attempts(counterparty)) {
            problems.add("COUNTE_83");
        }
        if (rule84Score(counterparty)) {
            problems.add("COUNTE_84");
        }
        if (rule85Priority(counterparty)) {
            problems.add("COUNTE_85");
        }
        if (rule86FeeAmount(counterparty)) {
            problems.add("COUNTE_86");
        }
        if (rule87Term(counterparty)) {
            problems.add("COUNTE_87");
        }
        if (rule88LimitAmount(counterparty)) {
            problems.add("COUNTE_88");
        }
        if (rule89Amount(counterparty)) {
            problems.add("COUNTE_89");
        }
        if (rule90RatePercent(counterparty)) {
            problems.add("COUNTE_90");
        }
        if (rule91Attempts(counterparty)) {
            problems.add("COUNTE_91");
        }
        if (rule92Score(counterparty)) {
            problems.add("COUNTE_92");
        }
        if (rule93Priority(counterparty)) {
            problems.add("COUNTE_93");
        }
        if (rule94FeeAmount(counterparty)) {
            problems.add("COUNTE_94");
        }
        if (rule95Term(counterparty)) {
            problems.add("COUNTE_95");
        }
        if (rule96LimitAmount(counterparty)) {
            problems.add("COUNTE_96");
        }
        if (rule97Amount(counterparty)) {
            problems.add("COUNTE_97");
        }
        return problems;
    }

    /** COUNTE_01: amount < 5000. */
    boolean rule1Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COUNTE_02: ratePercent > 21.93. */
    boolean rule2RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("21.93")) > 0;
    }

    /** COUNTE_03: attempts < 6. */
    boolean rule3Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 6;
    }

    /** COUNTE_04: score < 30. */
    boolean rule4Score(Counterparty counterparty) {
        return counterparty.getScore() < 30;
    }

    /** COUNTE_05: priority < 17. */
    boolean rule5Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 17;
    }

    /** COUNTE_06: feeAmount >= 25000. */
    boolean rule6FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_07: term >= 21. */
    boolean rule7Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 21;
    }

    /** COUNTE_08: limitAmount >= 2500. */
    boolean rule8LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_09: amount < 25000. */
    boolean rule9Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_10: ratePercent < 26.6. */
    boolean rule10RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("26.6")) < 0;
    }

    /** COUNTE_11: attempts >= 11. */
    boolean rule11Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 11;
    }

    /** COUNTE_12: score >= 30. */
    boolean rule12Score(Counterparty counterparty) {
        return counterparty.getScore() >= 30;
    }

    /** COUNTE_13: priority > 2. */
    boolean rule13Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 2;
    }

    /** COUNTE_14: feeAmount < 250. */
    boolean rule14FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_15: term < 17. */
    boolean rule15Term(Counterparty counterparty) {
        return counterparty.getTerm() < 17;
    }

    /** COUNTE_16: limitAmount >= 250. */
    boolean rule16LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_17: amount > 25000. */
    boolean rule17Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_18: ratePercent < 16.7. */
    boolean rule18RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("16.7")) < 0;
    }

    /** COUNTE_19: attempts < 17. */
    boolean rule19Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 17;
    }

    /** COUNTE_20: score > 30. */
    boolean rule20Score(Counterparty counterparty) {
        return counterparty.getScore() > 30;
    }

    /** COUNTE_21: priority >= 36. */
    boolean rule21Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 36;
    }

    /** COUNTE_22: feeAmount > 10000. */
    boolean rule22FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_23: term > 38. */
    boolean rule23Term(Counterparty counterparty) {
        return counterparty.getTerm() > 38;
    }

    /** COUNTE_24: limitAmount >= 5000. */
    boolean rule24LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_25: amount >= 5000. */
    boolean rule25Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_26: ratePercent < 29.45. */
    boolean rule26RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("29.45")) < 0;
    }

    /** COUNTE_27: attempts > 19. */
    boolean rule27Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 19;
    }

    /** COUNTE_28: score < 6. */
    boolean rule28Score(Counterparty counterparty) {
        return counterparty.getScore() < 6;
    }

    /** COUNTE_29: priority > 27. */
    boolean rule29Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 27;
    }

    /** COUNTE_30: feeAmount > 25000. */
    boolean rule30FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_31: term < 29. */
    boolean rule31Term(Counterparty counterparty) {
        return counterparty.getTerm() < 29;
    }

    /** COUNTE_32: limitAmount > 5000. */
    boolean rule32LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_33: amount < 500. */
    boolean rule33Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_34: ratePercent > 25.16. */
    boolean rule34RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("25.16")) > 0;
    }

    /** COUNTE_35: attempts > 16. */
    boolean rule35Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 16;
    }

    /** COUNTE_36: score > 5. */
    boolean rule36Score(Counterparty counterparty) {
        return counterparty.getScore() > 5;
    }

    /** COUNTE_37: priority >= 6. */
    boolean rule37Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 6;
    }

    /** COUNTE_38: feeAmount < 500. */
    boolean rule38FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_39: term >= 5. */
    boolean rule39Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 5;
    }

    /** COUNTE_40: limitAmount > 5000. */
    boolean rule40LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_41: amount < 5000. */
    boolean rule41Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COUNTE_42: ratePercent < 7.76. */
    boolean rule42RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("7.76")) < 0;
    }

    /** COUNTE_43: attempts >= 13. */
    boolean rule43Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 13;
    }

    /** COUNTE_44: score > 8. */
    boolean rule44Score(Counterparty counterparty) {
        return counterparty.getScore() > 8;
    }

    /** COUNTE_45: priority < 14. */
    boolean rule45Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 14;
    }

    /** COUNTE_46: feeAmount >= 500. */
    boolean rule46FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** COUNTE_47: term > 25. */
    boolean rule47Term(Counterparty counterparty) {
        return counterparty.getTerm() > 25;
    }

    /** COUNTE_48: limitAmount >= 1000. */
    boolean rule48LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_49: amount >= 25000. */
    boolean rule49Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_50: ratePercent >= 12.15. */
    boolean rule50RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("12.15")) >= 0;
    }

    /** COUNTE_51: attempts < 2. */
    boolean rule51Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 2;
    }

    /** COUNTE_52: score > 25. */
    boolean rule52Score(Counterparty counterparty) {
        return counterparty.getScore() > 25;
    }

    /** COUNTE_53: priority < 12. */
    boolean rule53Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 12;
    }

    /** COUNTE_54: feeAmount > 10000. */
    boolean rule54FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_55: term >= 13. */
    boolean rule55Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 13;
    }

    /** COUNTE_56: limitAmount > 500. */
    boolean rule56LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_57: amount >= 250. */
    boolean rule57Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_58: ratePercent >= 27.21. */
    boolean rule58RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("27.21")) >= 0;
    }

    /** COUNTE_59: attempts > 21. */
    boolean rule59Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 21;
    }

    /** COUNTE_60: score > 11. */
    boolean rule60Score(Counterparty counterparty) {
        return counterparty.getScore() > 11;
    }

    /** COUNTE_61: priority < 19. */
    boolean rule61Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 19;
    }

    /** COUNTE_62: feeAmount < 10000. */
    boolean rule62FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COUNTE_63: term >= 30. */
    boolean rule63Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 30;
    }

    /** COUNTE_64: limitAmount >= 250. */
    boolean rule64LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_65: amount >= 25000. */
    boolean rule65Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_66: ratePercent > 9.26. */
    boolean rule66RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("9.26")) > 0;
    }

    /** COUNTE_67: attempts > 15. */
    boolean rule67Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 15;
    }

    /** COUNTE_68: score < 28. */
    boolean rule68Score(Counterparty counterparty) {
        return counterparty.getScore() < 28;
    }

    /** COUNTE_69: priority < 38. */
    boolean rule69Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 38;
    }

    /** COUNTE_70: feeAmount > 5000. */
    boolean rule70FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_71: term > 30. */
    boolean rule71Term(Counterparty counterparty) {
        return counterparty.getTerm() > 30;
    }

    /** COUNTE_72: limitAmount > 1000. */
    boolean rule72LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_73: amount > 500. */
    boolean rule73Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_74: ratePercent > 26.52. */
    boolean rule74RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("26.52")) > 0;
    }

    /** COUNTE_75: attempts < 30. */
    boolean rule75Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 30;
    }

    /** COUNTE_76: score > 2. */
    boolean rule76Score(Counterparty counterparty) {
        return counterparty.getScore() > 2;
    }

    /** COUNTE_77: priority < 39. */
    boolean rule77Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 39;
    }

    /** COUNTE_78: feeAmount > 250. */
    boolean rule78FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COUNTE_79: term >= 40. */
    boolean rule79Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 40;
    }

    /** COUNTE_80: limitAmount >= 2500. */
    boolean rule80LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_81: amount >= 10000. */
    boolean rule81Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COUNTE_82: ratePercent < 26.63. */
    boolean rule82RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("26.63")) < 0;
    }

    /** COUNTE_83: attempts >= 18. */
    boolean rule83Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 18;
    }

    /** COUNTE_84: score > 5. */
    boolean rule84Score(Counterparty counterparty) {
        return counterparty.getScore() > 5;
    }

    /** COUNTE_85: priority > 31. */
    boolean rule85Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 31;
    }

    /** COUNTE_86: feeAmount > 5000. */
    boolean rule86FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_87: term > 13. */
    boolean rule87Term(Counterparty counterparty) {
        return counterparty.getTerm() > 13;
    }

    /** COUNTE_88: limitAmount >= 500. */
    boolean rule88LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** COUNTE_89: amount > 10000. */
    boolean rule89Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_90: ratePercent >= 6.12. */
    boolean rule90RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("6.12")) >= 0;
    }

    /** COUNTE_91: attempts >= 29. */
    boolean rule91Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 29;
    }

    /** COUNTE_92: score < 24. */
    boolean rule92Score(Counterparty counterparty) {
        return counterparty.getScore() < 24;
    }

    /** COUNTE_93: priority >= 29. */
    boolean rule93Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 29;
    }

    /** COUNTE_94: feeAmount >= 10000. */
    boolean rule94FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COUNTE_95: term > 26. */
    boolean rule95Term(Counterparty counterparty) {
        return counterparty.getTerm() > 26;
    }

    /** COUNTE_96: limitAmount >= 5000. */
    boolean rule96LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_97: amount < 250. */
    boolean rule97Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) < 0;
    }
}
