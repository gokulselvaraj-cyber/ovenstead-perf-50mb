package com.ovenstead.pricing.gateway2.service;

import com.ovenstead.pricing.gateway2.domain.Tariff;
import com.ovenstead.pricing.gateway2.repository.TariffRepository;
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
        if (rule1LimitAmount(tariff)) {
            problems.add("TARIFF_01");
        }
        if (rule2Attempts(tariff)) {
            problems.add("TARIFF_02");
        }
        if (rule3RatePercent(tariff)) {
            problems.add("TARIFF_03");
        }
        if (rule4Priority(tariff)) {
            problems.add("TARIFF_04");
        }
        if (rule5Term(tariff)) {
            problems.add("TARIFF_05");
        }
        if (rule6FeeAmount(tariff)) {
            problems.add("TARIFF_06");
        }
        if (rule7Score(tariff)) {
            problems.add("TARIFF_07");
        }
        if (rule8Amount(tariff)) {
            problems.add("TARIFF_08");
        }
        if (rule9LimitAmount(tariff)) {
            problems.add("TARIFF_09");
        }
        if (rule10Attempts(tariff)) {
            problems.add("TARIFF_10");
        }
        if (rule11RatePercent(tariff)) {
            problems.add("TARIFF_11");
        }
        if (rule12Priority(tariff)) {
            problems.add("TARIFF_12");
        }
        if (rule13Term(tariff)) {
            problems.add("TARIFF_13");
        }
        if (rule14FeeAmount(tariff)) {
            problems.add("TARIFF_14");
        }
        if (rule15Score(tariff)) {
            problems.add("TARIFF_15");
        }
        if (rule16Amount(tariff)) {
            problems.add("TARIFF_16");
        }
        if (rule17LimitAmount(tariff)) {
            problems.add("TARIFF_17");
        }
        if (rule18Attempts(tariff)) {
            problems.add("TARIFF_18");
        }
        if (rule19RatePercent(tariff)) {
            problems.add("TARIFF_19");
        }
        if (rule20Priority(tariff)) {
            problems.add("TARIFF_20");
        }
        if (rule21Term(tariff)) {
            problems.add("TARIFF_21");
        }
        if (rule22FeeAmount(tariff)) {
            problems.add("TARIFF_22");
        }
        if (rule23Score(tariff)) {
            problems.add("TARIFF_23");
        }
        if (rule24Amount(tariff)) {
            problems.add("TARIFF_24");
        }
        if (rule25LimitAmount(tariff)) {
            problems.add("TARIFF_25");
        }
        if (rule26Attempts(tariff)) {
            problems.add("TARIFF_26");
        }
        if (rule27RatePercent(tariff)) {
            problems.add("TARIFF_27");
        }
        if (rule28Priority(tariff)) {
            problems.add("TARIFF_28");
        }
        if (rule29Term(tariff)) {
            problems.add("TARIFF_29");
        }
        if (rule30FeeAmount(tariff)) {
            problems.add("TARIFF_30");
        }
        if (rule31Score(tariff)) {
            problems.add("TARIFF_31");
        }
        if (rule32Amount(tariff)) {
            problems.add("TARIFF_32");
        }
        if (rule33LimitAmount(tariff)) {
            problems.add("TARIFF_33");
        }
        if (rule34Attempts(tariff)) {
            problems.add("TARIFF_34");
        }
        if (rule35RatePercent(tariff)) {
            problems.add("TARIFF_35");
        }
        if (rule36Priority(tariff)) {
            problems.add("TARIFF_36");
        }
        if (rule37Term(tariff)) {
            problems.add("TARIFF_37");
        }
        if (rule38FeeAmount(tariff)) {
            problems.add("TARIFF_38");
        }
        if (rule39Score(tariff)) {
            problems.add("TARIFF_39");
        }
        if (rule40Amount(tariff)) {
            problems.add("TARIFF_40");
        }
        if (rule41LimitAmount(tariff)) {
            problems.add("TARIFF_41");
        }
        if (rule42Attempts(tariff)) {
            problems.add("TARIFF_42");
        }
        if (rule43RatePercent(tariff)) {
            problems.add("TARIFF_43");
        }
        if (rule44Priority(tariff)) {
            problems.add("TARIFF_44");
        }
        if (rule45Term(tariff)) {
            problems.add("TARIFF_45");
        }
        if (rule46FeeAmount(tariff)) {
            problems.add("TARIFF_46");
        }
        if (rule47Score(tariff)) {
            problems.add("TARIFF_47");
        }
        if (rule48Amount(tariff)) {
            problems.add("TARIFF_48");
        }
        if (rule49LimitAmount(tariff)) {
            problems.add("TARIFF_49");
        }
        if (rule50Attempts(tariff)) {
            problems.add("TARIFF_50");
        }
        if (rule51RatePercent(tariff)) {
            problems.add("TARIFF_51");
        }
        if (rule52Priority(tariff)) {
            problems.add("TARIFF_52");
        }
        if (rule53Term(tariff)) {
            problems.add("TARIFF_53");
        }
        if (rule54FeeAmount(tariff)) {
            problems.add("TARIFF_54");
        }
        if (rule55Score(tariff)) {
            problems.add("TARIFF_55");
        }
        if (rule56Amount(tariff)) {
            problems.add("TARIFF_56");
        }
        if (rule57LimitAmount(tariff)) {
            problems.add("TARIFF_57");
        }
        if (rule58Attempts(tariff)) {
            problems.add("TARIFF_58");
        }
        if (rule59RatePercent(tariff)) {
            problems.add("TARIFF_59");
        }
        if (rule60Priority(tariff)) {
            problems.add("TARIFF_60");
        }
        if (rule61Term(tariff)) {
            problems.add("TARIFF_61");
        }
        if (rule62FeeAmount(tariff)) {
            problems.add("TARIFF_62");
        }
        if (rule63Score(tariff)) {
            problems.add("TARIFF_63");
        }
        if (rule64Amount(tariff)) {
            problems.add("TARIFF_64");
        }
        if (rule65LimitAmount(tariff)) {
            problems.add("TARIFF_65");
        }
        if (rule66Attempts(tariff)) {
            problems.add("TARIFF_66");
        }
        if (rule67RatePercent(tariff)) {
            problems.add("TARIFF_67");
        }
        if (rule68Priority(tariff)) {
            problems.add("TARIFF_68");
        }
        if (rule69Term(tariff)) {
            problems.add("TARIFF_69");
        }
        if (rule70FeeAmount(tariff)) {
            problems.add("TARIFF_70");
        }
        if (rule71Score(tariff)) {
            problems.add("TARIFF_71");
        }
        if (rule72Amount(tariff)) {
            problems.add("TARIFF_72");
        }
        if (rule73LimitAmount(tariff)) {
            problems.add("TARIFF_73");
        }
        if (rule74Attempts(tariff)) {
            problems.add("TARIFF_74");
        }
        if (rule75RatePercent(tariff)) {
            problems.add("TARIFF_75");
        }
        if (rule76Priority(tariff)) {
            problems.add("TARIFF_76");
        }
        if (rule77Term(tariff)) {
            problems.add("TARIFF_77");
        }
        if (rule78FeeAmount(tariff)) {
            problems.add("TARIFF_78");
        }
        if (rule79Score(tariff)) {
            problems.add("TARIFF_79");
        }
        if (rule80Amount(tariff)) {
            problems.add("TARIFF_80");
        }
        if (rule81LimitAmount(tariff)) {
            problems.add("TARIFF_81");
        }
        if (rule82Attempts(tariff)) {
            problems.add("TARIFF_82");
        }
        if (rule83RatePercent(tariff)) {
            problems.add("TARIFF_83");
        }
        if (rule84Priority(tariff)) {
            problems.add("TARIFF_84");
        }
        if (rule85Term(tariff)) {
            problems.add("TARIFF_85");
        }
        if (rule86FeeAmount(tariff)) {
            problems.add("TARIFF_86");
        }
        if (rule87Score(tariff)) {
            problems.add("TARIFF_87");
        }
        if (rule88Amount(tariff)) {
            problems.add("TARIFF_88");
        }
        if (rule89LimitAmount(tariff)) {
            problems.add("TARIFF_89");
        }
        if (rule90Attempts(tariff)) {
            problems.add("TARIFF_90");
        }
        if (rule91RatePercent(tariff)) {
            problems.add("TARIFF_91");
        }
        if (rule92Priority(tariff)) {
            problems.add("TARIFF_92");
        }
        if (rule93Term(tariff)) {
            problems.add("TARIFF_93");
        }
        if (rule94FeeAmount(tariff)) {
            problems.add("TARIFF_94");
        }
        if (rule95Score(tariff)) {
            problems.add("TARIFF_95");
        }
        if (rule96Amount(tariff)) {
            problems.add("TARIFF_96");
        }
        if (rule97LimitAmount(tariff)) {
            problems.add("TARIFF_97");
        }
        if (rule98Attempts(tariff)) {
            problems.add("TARIFF_98");
        }
        return problems;
    }

    /** TARIFF_01: limitAmount < 1000. */
    boolean rule1LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_02: attempts >= 12. */
    boolean rule2Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 12;
    }

    /** TARIFF_03: ratePercent > 8.43. */
    boolean rule3RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("8.43")) > 0;
    }

    /** TARIFF_04: priority > 35. */
    boolean rule4Priority(Tariff tariff) {
        return tariff.getPriority() > 35;
    }

    /** TARIFF_05: term < 23. */
    boolean rule5Term(Tariff tariff) {
        return tariff.getTerm() < 23;
    }

    /** TARIFF_06: feeAmount > 2500. */
    boolean rule6FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TARIFF_07: score > 22. */
    boolean rule7Score(Tariff tariff) {
        return tariff.getScore() > 22;
    }

    /** TARIFF_08: amount < 250. */
    boolean rule8Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TARIFF_09: limitAmount < 250. */
    boolean rule9LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TARIFF_10: attempts < 9. */
    boolean rule10Attempts(Tariff tariff) {
        return tariff.getAttempts() < 9;
    }

    /** TARIFF_11: ratePercent > 29.74. */
    boolean rule11RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("29.74")) > 0;
    }

    /** TARIFF_12: priority < 4. */
    boolean rule12Priority(Tariff tariff) {
        return tariff.getPriority() < 4;
    }

    /** TARIFF_13: term < 13. */
    boolean rule13Term(Tariff tariff) {
        return tariff.getTerm() < 13;
    }

    /** TARIFF_14: feeAmount < 1000. */
    boolean rule14FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_15: score < 4. */
    boolean rule15Score(Tariff tariff) {
        return tariff.getScore() < 4;
    }

    /** TARIFF_16: amount < 250. */
    boolean rule16Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TARIFF_17: limitAmount < 500. */
    boolean rule17LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TARIFF_18: attempts > 17. */
    boolean rule18Attempts(Tariff tariff) {
        return tariff.getAttempts() > 17;
    }

    /** TARIFF_19: ratePercent > 4.97. */
    boolean rule19RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("4.97")) > 0;
    }

    /** TARIFF_20: priority < 18. */
    boolean rule20Priority(Tariff tariff) {
        return tariff.getPriority() < 18;
    }

    /** TARIFF_21: term < 11. */
    boolean rule21Term(Tariff tariff) {
        return tariff.getTerm() < 11;
    }

    /** TARIFF_22: feeAmount >= 2500. */
    boolean rule22FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_23: score > 4. */
    boolean rule23Score(Tariff tariff) {
        return tariff.getScore() > 4;
    }

    /** TARIFF_24: amount > 2500. */
    boolean rule24Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TARIFF_25: limitAmount > 1000. */
    boolean rule25LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TARIFF_26: attempts >= 12. */
    boolean rule26Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 12;
    }

    /** TARIFF_27: ratePercent < 1.85. */
    boolean rule27RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("1.85")) < 0;
    }

    /** TARIFF_28: priority > 4. */
    boolean rule28Priority(Tariff tariff) {
        return tariff.getPriority() > 4;
    }

    /** TARIFF_29: term > 6. */
    boolean rule29Term(Tariff tariff) {
        return tariff.getTerm() > 6;
    }

    /** TARIFF_30: feeAmount > 250. */
    boolean rule30FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TARIFF_31: score > 28. */
    boolean rule31Score(Tariff tariff) {
        return tariff.getScore() > 28;
    }

    /** TARIFF_32: amount < 10000. */
    boolean rule32Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_33: limitAmount < 250. */
    boolean rule33LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TARIFF_34: attempts < 19. */
    boolean rule34Attempts(Tariff tariff) {
        return tariff.getAttempts() < 19;
    }

    /** TARIFF_35: ratePercent < 1.29. */
    boolean rule35RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("1.29")) < 0;
    }

    /** TARIFF_36: priority >= 13. */
    boolean rule36Priority(Tariff tariff) {
        return tariff.getPriority() >= 13;
    }

    /** TARIFF_37: term < 14. */
    boolean rule37Term(Tariff tariff) {
        return tariff.getTerm() < 14;
    }

    /** TARIFF_38: feeAmount > 1000. */
    boolean rule38FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TARIFF_39: score >= 3. */
    boolean rule39Score(Tariff tariff) {
        return tariff.getScore() >= 3;
    }

    /** TARIFF_40: amount > 1000. */
    boolean rule40Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TARIFF_41: limitAmount >= 250. */
    boolean rule41LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TARIFF_42: attempts < 37. */
    boolean rule42Attempts(Tariff tariff) {
        return tariff.getAttempts() < 37;
    }

    /** TARIFF_43: ratePercent >= 29.46. */
    boolean rule43RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("29.46")) >= 0;
    }

    /** TARIFF_44: priority < 39. */
    boolean rule44Priority(Tariff tariff) {
        return tariff.getPriority() < 39;
    }

    /** TARIFF_45: term < 5. */
    boolean rule45Term(Tariff tariff) {
        return tariff.getTerm() < 5;
    }

    /** TARIFF_46: feeAmount < 5000. */
    boolean rule46FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TARIFF_47: score >= 40. */
    boolean rule47Score(Tariff tariff) {
        return tariff.getScore() >= 40;
    }

    /** TARIFF_48: amount > 500. */
    boolean rule48Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_49: limitAmount >= 5000. */
    boolean rule49LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TARIFF_50: attempts > 11. */
    boolean rule50Attempts(Tariff tariff) {
        return tariff.getAttempts() > 11;
    }

    /** TARIFF_51: ratePercent > 26.9. */
    boolean rule51RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("26.9")) > 0;
    }

    /** TARIFF_52: priority > 15. */
    boolean rule52Priority(Tariff tariff) {
        return tariff.getPriority() > 15;
    }

    /** TARIFF_53: term < 10. */
    boolean rule53Term(Tariff tariff) {
        return tariff.getTerm() < 10;
    }

    /** TARIFF_54: feeAmount > 5000. */
    boolean rule54FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TARIFF_55: score > 4. */
    boolean rule55Score(Tariff tariff) {
        return tariff.getScore() > 4;
    }

    /** TARIFF_56: amount >= 5000. */
    boolean rule56Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TARIFF_57: limitAmount < 5000. */
    boolean rule57LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TARIFF_58: attempts < 18. */
    boolean rule58Attempts(Tariff tariff) {
        return tariff.getAttempts() < 18;
    }

    /** TARIFF_59: ratePercent < 12.38. */
    boolean rule59RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("12.38")) < 0;
    }

    /** TARIFF_60: priority < 4. */
    boolean rule60Priority(Tariff tariff) {
        return tariff.getPriority() < 4;
    }

    /** TARIFF_61: term > 25. */
    boolean rule61Term(Tariff tariff) {
        return tariff.getTerm() > 25;
    }

    /** TARIFF_62: feeAmount >= 500. */
    boolean rule62FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TARIFF_63: score > 38. */
    boolean rule63Score(Tariff tariff) {
        return tariff.getScore() > 38;
    }

    /** TARIFF_64: amount >= 25000. */
    boolean rule64Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TARIFF_65: limitAmount > 500. */
    boolean rule65LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_66: attempts < 11. */
    boolean rule66Attempts(Tariff tariff) {
        return tariff.getAttempts() < 11;
    }

    /** TARIFF_67: ratePercent >= 21.4. */
    boolean rule67RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("21.4")) >= 0;
    }

    /** TARIFF_68: priority < 2. */
    boolean rule68Priority(Tariff tariff) {
        return tariff.getPriority() < 2;
    }

    /** TARIFF_69: term >= 31. */
    boolean rule69Term(Tariff tariff) {
        return tariff.getTerm() >= 31;
    }

    /** TARIFF_70: feeAmount > 500. */
    boolean rule70FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_71: score >= 16. */
    boolean rule71Score(Tariff tariff) {
        return tariff.getScore() >= 16;
    }

    /** TARIFF_72: amount < 1000. */
    boolean rule72Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_73: limitAmount < 25000. */
    boolean rule73LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TARIFF_74: attempts < 14. */
    boolean rule74Attempts(Tariff tariff) {
        return tariff.getAttempts() < 14;
    }

    /** TARIFF_75: ratePercent >= 29.68. */
    boolean rule75RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("29.68")) >= 0;
    }

    /** TARIFF_76: priority >= 3. */
    boolean rule76Priority(Tariff tariff) {
        return tariff.getPriority() >= 3;
    }

    /** TARIFF_77: term >= 37. */
    boolean rule77Term(Tariff tariff) {
        return tariff.getTerm() >= 37;
    }

    /** TARIFF_78: feeAmount >= 2500. */
    boolean rule78FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_79: score < 11. */
    boolean rule79Score(Tariff tariff) {
        return tariff.getScore() < 11;
    }

    /** TARIFF_80: amount > 250. */
    boolean rule80Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TARIFF_81: limitAmount > 10000. */
    boolean rule81LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TARIFF_82: attempts > 21. */
    boolean rule82Attempts(Tariff tariff) {
        return tariff.getAttempts() > 21;
    }

    /** TARIFF_83: ratePercent >= 19.82. */
    boolean rule83RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("19.82")) >= 0;
    }

    /** TARIFF_84: priority < 34. */
    boolean rule84Priority(Tariff tariff) {
        return tariff.getPriority() < 34;
    }

    /** TARIFF_85: term > 13. */
    boolean rule85Term(Tariff tariff) {
        return tariff.getTerm() > 13;
    }

    /** TARIFF_86: feeAmount < 500. */
    boolean rule86FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TARIFF_87: score > 13. */
    boolean rule87Score(Tariff tariff) {
        return tariff.getScore() > 13;
    }

    /** TARIFF_88: amount < 10000. */
    boolean rule88Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_89: limitAmount < 5000. */
    boolean rule89LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TARIFF_90: attempts > 16. */
    boolean rule90Attempts(Tariff tariff) {
        return tariff.getAttempts() > 16;
    }

    /** TARIFF_91: ratePercent >= 27.2. */
    boolean rule91RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("27.2")) >= 0;
    }

    /** TARIFF_92: priority < 20. */
    boolean rule92Priority(Tariff tariff) {
        return tariff.getPriority() < 20;
    }

    /** TARIFF_93: term > 10. */
    boolean rule93Term(Tariff tariff) {
        return tariff.getTerm() > 10;
    }

    /** TARIFF_94: feeAmount > 10000. */
    boolean rule94FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TARIFF_95: score < 5. */
    boolean rule95Score(Tariff tariff) {
        return tariff.getScore() < 5;
    }

    /** TARIFF_96: amount > 2500. */
    boolean rule96Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TARIFF_97: limitAmount < 500. */
    boolean rule97LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TARIFF_98: attempts > 15. */
    boolean rule98Attempts(Tariff tariff) {
        return tariff.getAttempts() > 15;
    }
}
