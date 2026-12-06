package com.ovenstead.pricing.portal.service;

import com.ovenstead.pricing.portal.domain.Tariff;
import com.ovenstead.pricing.portal.repository.TariffRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Tariff. Thresholds agreed with the pricing product owner. */
public class TariffService {

    private final TariffRepository repository;

    public TariffService(TariffRepository repository) {
        this.repository = repository;
    }

    public Tariff create(Tariff tariff) {
        List<String> problems = validate(tariff);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(tariff);
    }

    public List<String> validate(Tariff tariff) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(tariff)) {
            problems.add("TARIFF_01");
        }
        if (rule2LimitAmount(tariff)) {
            problems.add("TARIFF_02");
        }
        if (rule3Score(tariff)) {
            problems.add("TARIFF_03");
        }
        if (rule4Attempts(tariff)) {
            problems.add("TARIFF_04");
        }
        if (rule5RatePercent(tariff)) {
            problems.add("TARIFF_05");
        }
        if (rule6Amount(tariff)) {
            problems.add("TARIFF_06");
        }
        if (rule7FeeAmount(tariff)) {
            problems.add("TARIFF_07");
        }
        if (rule8Term(tariff)) {
            problems.add("TARIFF_08");
        }
        if (rule9Priority(tariff)) {
            problems.add("TARIFF_09");
        }
        if (rule10LimitAmount(tariff)) {
            problems.add("TARIFF_10");
        }
        if (rule11Score(tariff)) {
            problems.add("TARIFF_11");
        }
        if (rule12Attempts(tariff)) {
            problems.add("TARIFF_12");
        }
        if (rule13RatePercent(tariff)) {
            problems.add("TARIFF_13");
        }
        if (rule14Amount(tariff)) {
            problems.add("TARIFF_14");
        }
        if (rule15FeeAmount(tariff)) {
            problems.add("TARIFF_15");
        }
        if (rule16Term(tariff)) {
            problems.add("TARIFF_16");
        }
        if (rule17Priority(tariff)) {
            problems.add("TARIFF_17");
        }
        if (rule18LimitAmount(tariff)) {
            problems.add("TARIFF_18");
        }
        if (rule19Score(tariff)) {
            problems.add("TARIFF_19");
        }
        if (rule20Attempts(tariff)) {
            problems.add("TARIFF_20");
        }
        if (rule21RatePercent(tariff)) {
            problems.add("TARIFF_21");
        }
        if (rule22Amount(tariff)) {
            problems.add("TARIFF_22");
        }
        if (rule23FeeAmount(tariff)) {
            problems.add("TARIFF_23");
        }
        if (rule24Term(tariff)) {
            problems.add("TARIFF_24");
        }
        if (rule25Priority(tariff)) {
            problems.add("TARIFF_25");
        }
        if (rule26LimitAmount(tariff)) {
            problems.add("TARIFF_26");
        }
        if (rule27Score(tariff)) {
            problems.add("TARIFF_27");
        }
        if (rule28Attempts(tariff)) {
            problems.add("TARIFF_28");
        }
        if (rule29RatePercent(tariff)) {
            problems.add("TARIFF_29");
        }
        if (rule30Amount(tariff)) {
            problems.add("TARIFF_30");
        }
        if (rule31FeeAmount(tariff)) {
            problems.add("TARIFF_31");
        }
        if (rule32Term(tariff)) {
            problems.add("TARIFF_32");
        }
        if (rule33Priority(tariff)) {
            problems.add("TARIFF_33");
        }
        if (rule34LimitAmount(tariff)) {
            problems.add("TARIFF_34");
        }
        if (rule35Score(tariff)) {
            problems.add("TARIFF_35");
        }
        if (rule36Attempts(tariff)) {
            problems.add("TARIFF_36");
        }
        if (rule37RatePercent(tariff)) {
            problems.add("TARIFF_37");
        }
        if (rule38Amount(tariff)) {
            problems.add("TARIFF_38");
        }
        if (rule39FeeAmount(tariff)) {
            problems.add("TARIFF_39");
        }
        if (rule40Term(tariff)) {
            problems.add("TARIFF_40");
        }
        if (rule41Priority(tariff)) {
            problems.add("TARIFF_41");
        }
        if (rule42LimitAmount(tariff)) {
            problems.add("TARIFF_42");
        }
        if (rule43Score(tariff)) {
            problems.add("TARIFF_43");
        }
        if (rule44Attempts(tariff)) {
            problems.add("TARIFF_44");
        }
        if (rule45RatePercent(tariff)) {
            problems.add("TARIFF_45");
        }
        if (rule46Amount(tariff)) {
            problems.add("TARIFF_46");
        }
        if (rule47FeeAmount(tariff)) {
            problems.add("TARIFF_47");
        }
        if (rule48Term(tariff)) {
            problems.add("TARIFF_48");
        }
        if (rule49Priority(tariff)) {
            problems.add("TARIFF_49");
        }
        if (rule50LimitAmount(tariff)) {
            problems.add("TARIFF_50");
        }
        if (rule51Score(tariff)) {
            problems.add("TARIFF_51");
        }
        if (rule52Attempts(tariff)) {
            problems.add("TARIFF_52");
        }
        if (rule53RatePercent(tariff)) {
            problems.add("TARIFF_53");
        }
        if (rule54Amount(tariff)) {
            problems.add("TARIFF_54");
        }
        if (rule55FeeAmount(tariff)) {
            problems.add("TARIFF_55");
        }
        if (rule56Term(tariff)) {
            problems.add("TARIFF_56");
        }
        if (rule57Priority(tariff)) {
            problems.add("TARIFF_57");
        }
        if (rule58LimitAmount(tariff)) {
            problems.add("TARIFF_58");
        }
        if (rule59Score(tariff)) {
            problems.add("TARIFF_59");
        }
        if (rule60Attempts(tariff)) {
            problems.add("TARIFF_60");
        }
        if (rule61RatePercent(tariff)) {
            problems.add("TARIFF_61");
        }
        if (rule62Amount(tariff)) {
            problems.add("TARIFF_62");
        }
        if (rule63FeeAmount(tariff)) {
            problems.add("TARIFF_63");
        }
        if (rule64Term(tariff)) {
            problems.add("TARIFF_64");
        }
        if (rule65Priority(tariff)) {
            problems.add("TARIFF_65");
        }
        if (rule66LimitAmount(tariff)) {
            problems.add("TARIFF_66");
        }
        if (rule67Score(tariff)) {
            problems.add("TARIFF_67");
        }
        if (rule68Attempts(tariff)) {
            problems.add("TARIFF_68");
        }
        if (rule69RatePercent(tariff)) {
            problems.add("TARIFF_69");
        }
        if (rule70Amount(tariff)) {
            problems.add("TARIFF_70");
        }
        if (rule71FeeAmount(tariff)) {
            problems.add("TARIFF_71");
        }
        if (rule72Term(tariff)) {
            problems.add("TARIFF_72");
        }
        if (rule73Priority(tariff)) {
            problems.add("TARIFF_73");
        }
        if (rule74LimitAmount(tariff)) {
            problems.add("TARIFF_74");
        }
        if (rule75Score(tariff)) {
            problems.add("TARIFF_75");
        }
        if (rule76Attempts(tariff)) {
            problems.add("TARIFF_76");
        }
        if (rule77RatePercent(tariff)) {
            problems.add("TARIFF_77");
        }
        if (rule78Amount(tariff)) {
            problems.add("TARIFF_78");
        }
        if (rule79FeeAmount(tariff)) {
            problems.add("TARIFF_79");
        }
        if (rule80Term(tariff)) {
            problems.add("TARIFF_80");
        }
        if (rule81Priority(tariff)) {
            problems.add("TARIFF_81");
        }
        if (rule82LimitAmount(tariff)) {
            problems.add("TARIFF_82");
        }
        if (rule83Score(tariff)) {
            problems.add("TARIFF_83");
        }
        if (rule84Attempts(tariff)) {
            problems.add("TARIFF_84");
        }
        if (rule85RatePercent(tariff)) {
            problems.add("TARIFF_85");
        }
        if (rule86Amount(tariff)) {
            problems.add("TARIFF_86");
        }
        if (rule87FeeAmount(tariff)) {
            problems.add("TARIFF_87");
        }
        if (rule88Term(tariff)) {
            problems.add("TARIFF_88");
        }
        if (rule89Priority(tariff)) {
            problems.add("TARIFF_89");
        }
        if (rule90LimitAmount(tariff)) {
            problems.add("TARIFF_90");
        }
        if (rule91Score(tariff)) {
            problems.add("TARIFF_91");
        }
        if (rule92Attempts(tariff)) {
            problems.add("TARIFF_92");
        }
        if (rule93RatePercent(tariff)) {
            problems.add("TARIFF_93");
        }
        if (rule94Amount(tariff)) {
            problems.add("TARIFF_94");
        }
        if (rule95FeeAmount(tariff)) {
            problems.add("TARIFF_95");
        }
        if (rule96Term(tariff)) {
            problems.add("TARIFF_96");
        }
        if (rule97Priority(tariff)) {
            problems.add("TARIFF_97");
        }
        return problems;
    }

    /** TARIFF_01: priority < 39. */
    boolean rule1Priority(Tariff tariff) {
        return tariff.getPriority() < 39;
    }

    /** TARIFF_02: limitAmount >= 1000. */
    boolean rule2LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_03: score < 15. */
    boolean rule3Score(Tariff tariff) {
        return tariff.getScore() < 15;
    }

    /** TARIFF_04: attempts >= 7. */
    boolean rule4Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 7;
    }

    /** TARIFF_05: ratePercent > 12.93. */
    boolean rule5RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("12.93")) > 0;
    }

    /** TARIFF_06: amount >= 500. */
    boolean rule6Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TARIFF_07: feeAmount > 1000. */
    boolean rule7FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TARIFF_08: term < 19. */
    boolean rule8Term(Tariff tariff) {
        return tariff.getTerm() < 19;
    }

    /** TARIFF_09: priority > 25. */
    boolean rule9Priority(Tariff tariff) {
        return tariff.getPriority() > 25;
    }

    /** TARIFF_10: limitAmount >= 250. */
    boolean rule10LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TARIFF_11: score < 31. */
    boolean rule11Score(Tariff tariff) {
        return tariff.getScore() < 31;
    }

    /** TARIFF_12: attempts < 17. */
    boolean rule12Attempts(Tariff tariff) {
        return tariff.getAttempts() < 17;
    }

    /** TARIFF_13: ratePercent < 8.28. */
    boolean rule13RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("8.28")) < 0;
    }

    /** TARIFF_14: amount > 10000. */
    boolean rule14Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TARIFF_15: feeAmount >= 10000. */
    boolean rule15FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TARIFF_16: term >= 20. */
    boolean rule16Term(Tariff tariff) {
        return tariff.getTerm() >= 20;
    }

    /** TARIFF_17: priority > 10. */
    boolean rule17Priority(Tariff tariff) {
        return tariff.getPriority() > 10;
    }

    /** TARIFF_18: limitAmount >= 10000. */
    boolean rule18LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TARIFF_19: score < 32. */
    boolean rule19Score(Tariff tariff) {
        return tariff.getScore() < 32;
    }

    /** TARIFF_20: attempts >= 4. */
    boolean rule20Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 4;
    }

    /** TARIFF_21: ratePercent >= 9.06. */
    boolean rule21RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("9.06")) >= 0;
    }

    /** TARIFF_22: amount >= 500. */
    boolean rule22Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TARIFF_23: feeAmount < 1000. */
    boolean rule23FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_24: term > 13. */
    boolean rule24Term(Tariff tariff) {
        return tariff.getTerm() > 13;
    }

    /** TARIFF_25: priority > 6. */
    boolean rule25Priority(Tariff tariff) {
        return tariff.getPriority() > 6;
    }

    /** TARIFF_26: limitAmount < 10000. */
    boolean rule26LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_27: score > 8. */
    boolean rule27Score(Tariff tariff) {
        return tariff.getScore() > 8;
    }

    /** TARIFF_28: attempts < 33. */
    boolean rule28Attempts(Tariff tariff) {
        return tariff.getAttempts() < 33;
    }

    /** TARIFF_29: ratePercent < 25.64. */
    boolean rule29RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("25.64")) < 0;
    }

    /** TARIFF_30: amount > 25000. */
    boolean rule30Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TARIFF_31: feeAmount > 5000. */
    boolean rule31FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TARIFF_32: term < 33. */
    boolean rule32Term(Tariff tariff) {
        return tariff.getTerm() < 33;
    }

    /** TARIFF_33: priority >= 15. */
    boolean rule33Priority(Tariff tariff) {
        return tariff.getPriority() >= 15;
    }

    /** TARIFF_34: limitAmount >= 25000. */
    boolean rule34LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TARIFF_35: score < 12. */
    boolean rule35Score(Tariff tariff) {
        return tariff.getScore() < 12;
    }

    /** TARIFF_36: attempts < 37. */
    boolean rule36Attempts(Tariff tariff) {
        return tariff.getAttempts() < 37;
    }

    /** TARIFF_37: ratePercent > 6.58. */
    boolean rule37RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("6.58")) > 0;
    }

    /** TARIFF_38: amount < 2500. */
    boolean rule38Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TARIFF_39: feeAmount > 500. */
    boolean rule39FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_40: term >= 29. */
    boolean rule40Term(Tariff tariff) {
        return tariff.getTerm() >= 29;
    }

    /** TARIFF_41: priority >= 4. */
    boolean rule41Priority(Tariff tariff) {
        return tariff.getPriority() >= 4;
    }

    /** TARIFF_42: limitAmount < 10000. */
    boolean rule42LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_43: score > 35. */
    boolean rule43Score(Tariff tariff) {
        return tariff.getScore() > 35;
    }

    /** TARIFF_44: attempts > 7. */
    boolean rule44Attempts(Tariff tariff) {
        return tariff.getAttempts() > 7;
    }

    /** TARIFF_45: ratePercent < 28.19. */
    boolean rule45RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("28.19")) < 0;
    }

    /** TARIFF_46: amount > 2500. */
    boolean rule46Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TARIFF_47: feeAmount > 25000. */
    boolean rule47FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TARIFF_48: term < 23. */
    boolean rule48Term(Tariff tariff) {
        return tariff.getTerm() < 23;
    }

    /** TARIFF_49: priority < 12. */
    boolean rule49Priority(Tariff tariff) {
        return tariff.getPriority() < 12;
    }

    /** TARIFF_50: limitAmount >= 1000. */
    boolean rule50LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_51: score > 3. */
    boolean rule51Score(Tariff tariff) {
        return tariff.getScore() > 3;
    }

    /** TARIFF_52: attempts >= 25. */
    boolean rule52Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 25;
    }

    /** TARIFF_53: ratePercent >= 3.58. */
    boolean rule53RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("3.58")) >= 0;
    }

    /** TARIFF_54: amount >= 250. */
    boolean rule54Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TARIFF_55: feeAmount > 250. */
    boolean rule55FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TARIFF_56: term > 11. */
    boolean rule56Term(Tariff tariff) {
        return tariff.getTerm() > 11;
    }

    /** TARIFF_57: priority < 34. */
    boolean rule57Priority(Tariff tariff) {
        return tariff.getPriority() < 34;
    }

    /** TARIFF_58: limitAmount < 500. */
    boolean rule58LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TARIFF_59: score < 14. */
    boolean rule59Score(Tariff tariff) {
        return tariff.getScore() < 14;
    }

    /** TARIFF_60: attempts >= 17. */
    boolean rule60Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 17;
    }

    /** TARIFF_61: ratePercent > 25.87. */
    boolean rule61RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("25.87")) > 0;
    }

    /** TARIFF_62: amount < 25000. */
    boolean rule62Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TARIFF_63: feeAmount < 25000. */
    boolean rule63FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TARIFF_64: term < 33. */
    boolean rule64Term(Tariff tariff) {
        return tariff.getTerm() < 33;
    }

    /** TARIFF_65: priority < 22. */
    boolean rule65Priority(Tariff tariff) {
        return tariff.getPriority() < 22;
    }

    /** TARIFF_66: limitAmount > 250. */
    boolean rule66LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TARIFF_67: score > 9. */
    boolean rule67Score(Tariff tariff) {
        return tariff.getScore() > 9;
    }

    /** TARIFF_68: attempts >= 26. */
    boolean rule68Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 26;
    }

    /** TARIFF_69: ratePercent > 6.46. */
    boolean rule69RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("6.46")) > 0;
    }

    /** TARIFF_70: amount < 25000. */
    boolean rule70Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TARIFF_71: feeAmount >= 500. */
    boolean rule71FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TARIFF_72: term > 37. */
    boolean rule72Term(Tariff tariff) {
        return tariff.getTerm() > 37;
    }

    /** TARIFF_73: priority < 13. */
    boolean rule73Priority(Tariff tariff) {
        return tariff.getPriority() < 13;
    }

    /** TARIFF_74: limitAmount >= 500. */
    boolean rule74LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TARIFF_75: score < 4. */
    boolean rule75Score(Tariff tariff) {
        return tariff.getScore() < 4;
    }

    /** TARIFF_76: attempts > 15. */
    boolean rule76Attempts(Tariff tariff) {
        return tariff.getAttempts() > 15;
    }

    /** TARIFF_77: ratePercent >= 19.85. */
    boolean rule77RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("19.85")) >= 0;
    }

    /** TARIFF_78: amount > 25000. */
    boolean rule78Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TARIFF_79: feeAmount < 2500. */
    boolean rule79FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TARIFF_80: term < 5. */
    boolean rule80Term(Tariff tariff) {
        return tariff.getTerm() < 5;
    }

    /** TARIFF_81: priority >= 4. */
    boolean rule81Priority(Tariff tariff) {
        return tariff.getPriority() >= 4;
    }

    /** TARIFF_82: limitAmount >= 10000. */
    boolean rule82LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TARIFF_83: score > 24. */
    boolean rule83Score(Tariff tariff) {
        return tariff.getScore() > 24;
    }

    /** TARIFF_84: attempts >= 28. */
    boolean rule84Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 28;
    }

    /** TARIFF_85: ratePercent < 5.9. */
    boolean rule85RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("5.9")) < 0;
    }

    /** TARIFF_86: amount < 1000. */
    boolean rule86Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_87: feeAmount > 250. */
    boolean rule87FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TARIFF_88: term >= 20. */
    boolean rule88Term(Tariff tariff) {
        return tariff.getTerm() >= 20;
    }

    /** TARIFF_89: priority < 6. */
    boolean rule89Priority(Tariff tariff) {
        return tariff.getPriority() < 6;
    }

    /** TARIFF_90: limitAmount >= 25000. */
    boolean rule90LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TARIFF_91: score < 14. */
    boolean rule91Score(Tariff tariff) {
        return tariff.getScore() < 14;
    }

    /** TARIFF_92: attempts >= 3. */
    boolean rule92Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 3;
    }

    /** TARIFF_93: ratePercent >= 26.97. */
    boolean rule93RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("26.97")) >= 0;
    }

    /** TARIFF_94: amount >= 250. */
    boolean rule94Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TARIFF_95: feeAmount > 10000. */
    boolean rule95FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TARIFF_96: term < 2. */
    boolean rule96Term(Tariff tariff) {
        return tariff.getTerm() < 2;
    }

    /** TARIFF_97: priority >= 13. */
    boolean rule97Priority(Tariff tariff) {
        return tariff.getPriority() >= 13;
    }
}
