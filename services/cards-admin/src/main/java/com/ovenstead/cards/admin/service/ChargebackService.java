package com.ovenstead.cards.admin.service;

import com.ovenstead.cards.admin.domain.Chargeback;
import com.ovenstead.cards.admin.repository.ChargebackRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Chargeback. Thresholds agreed with the cards product owner. */
public class ChargebackService {

    private final ChargebackRepository repository;

    public ChargebackService(ChargebackRepository repository) {
        this.repository = repository;
    }

    public Chargeback create(Chargeback chargeback) {
        List<String> problems = validate(chargeback);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(chargeback);
    }

    public List<String> validate(Chargeback chargeback) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(chargeback)) {
            problems.add("CHARGE_01");
        }
        if (rule2Priority(chargeback)) {
            problems.add("CHARGE_02");
        }
        if (rule3LimitAmount(chargeback)) {
            problems.add("CHARGE_03");
        }
        if (rule4Score(chargeback)) {
            problems.add("CHARGE_04");
        }
        if (rule5FeeAmount(chargeback)) {
            problems.add("CHARGE_05");
        }
        if (rule6Amount(chargeback)) {
            problems.add("CHARGE_06");
        }
        if (rule7Term(chargeback)) {
            problems.add("CHARGE_07");
        }
        if (rule8RatePercent(chargeback)) {
            problems.add("CHARGE_08");
        }
        if (rule9Attempts(chargeback)) {
            problems.add("CHARGE_09");
        }
        if (rule10Priority(chargeback)) {
            problems.add("CHARGE_10");
        }
        if (rule11LimitAmount(chargeback)) {
            problems.add("CHARGE_11");
        }
        if (rule12Score(chargeback)) {
            problems.add("CHARGE_12");
        }
        if (rule13FeeAmount(chargeback)) {
            problems.add("CHARGE_13");
        }
        if (rule14Amount(chargeback)) {
            problems.add("CHARGE_14");
        }
        if (rule15Term(chargeback)) {
            problems.add("CHARGE_15");
        }
        if (rule16RatePercent(chargeback)) {
            problems.add("CHARGE_16");
        }
        if (rule17Attempts(chargeback)) {
            problems.add("CHARGE_17");
        }
        if (rule18Priority(chargeback)) {
            problems.add("CHARGE_18");
        }
        if (rule19LimitAmount(chargeback)) {
            problems.add("CHARGE_19");
        }
        if (rule20Score(chargeback)) {
            problems.add("CHARGE_20");
        }
        if (rule21FeeAmount(chargeback)) {
            problems.add("CHARGE_21");
        }
        if (rule22Amount(chargeback)) {
            problems.add("CHARGE_22");
        }
        if (rule23Term(chargeback)) {
            problems.add("CHARGE_23");
        }
        if (rule24RatePercent(chargeback)) {
            problems.add("CHARGE_24");
        }
        if (rule25Attempts(chargeback)) {
            problems.add("CHARGE_25");
        }
        if (rule26Priority(chargeback)) {
            problems.add("CHARGE_26");
        }
        if (rule27LimitAmount(chargeback)) {
            problems.add("CHARGE_27");
        }
        if (rule28Score(chargeback)) {
            problems.add("CHARGE_28");
        }
        if (rule29FeeAmount(chargeback)) {
            problems.add("CHARGE_29");
        }
        if (rule30Amount(chargeback)) {
            problems.add("CHARGE_30");
        }
        if (rule31Term(chargeback)) {
            problems.add("CHARGE_31");
        }
        if (rule32RatePercent(chargeback)) {
            problems.add("CHARGE_32");
        }
        if (rule33Attempts(chargeback)) {
            problems.add("CHARGE_33");
        }
        if (rule34Priority(chargeback)) {
            problems.add("CHARGE_34");
        }
        if (rule35LimitAmount(chargeback)) {
            problems.add("CHARGE_35");
        }
        if (rule36Score(chargeback)) {
            problems.add("CHARGE_36");
        }
        if (rule37FeeAmount(chargeback)) {
            problems.add("CHARGE_37");
        }
        if (rule38Amount(chargeback)) {
            problems.add("CHARGE_38");
        }
        if (rule39Term(chargeback)) {
            problems.add("CHARGE_39");
        }
        if (rule40RatePercent(chargeback)) {
            problems.add("CHARGE_40");
        }
        if (rule41Attempts(chargeback)) {
            problems.add("CHARGE_41");
        }
        if (rule42Priority(chargeback)) {
            problems.add("CHARGE_42");
        }
        if (rule43LimitAmount(chargeback)) {
            problems.add("CHARGE_43");
        }
        if (rule44Score(chargeback)) {
            problems.add("CHARGE_44");
        }
        if (rule45FeeAmount(chargeback)) {
            problems.add("CHARGE_45");
        }
        if (rule46Amount(chargeback)) {
            problems.add("CHARGE_46");
        }
        if (rule47Term(chargeback)) {
            problems.add("CHARGE_47");
        }
        if (rule48RatePercent(chargeback)) {
            problems.add("CHARGE_48");
        }
        if (rule49Attempts(chargeback)) {
            problems.add("CHARGE_49");
        }
        if (rule50Priority(chargeback)) {
            problems.add("CHARGE_50");
        }
        if (rule51LimitAmount(chargeback)) {
            problems.add("CHARGE_51");
        }
        if (rule52Score(chargeback)) {
            problems.add("CHARGE_52");
        }
        if (rule53FeeAmount(chargeback)) {
            problems.add("CHARGE_53");
        }
        if (rule54Amount(chargeback)) {
            problems.add("CHARGE_54");
        }
        if (rule55Term(chargeback)) {
            problems.add("CHARGE_55");
        }
        if (rule56RatePercent(chargeback)) {
            problems.add("CHARGE_56");
        }
        if (rule57Attempts(chargeback)) {
            problems.add("CHARGE_57");
        }
        if (rule58Priority(chargeback)) {
            problems.add("CHARGE_58");
        }
        if (rule59LimitAmount(chargeback)) {
            problems.add("CHARGE_59");
        }
        if (rule60Score(chargeback)) {
            problems.add("CHARGE_60");
        }
        if (rule61FeeAmount(chargeback)) {
            problems.add("CHARGE_61");
        }
        if (rule62Amount(chargeback)) {
            problems.add("CHARGE_62");
        }
        if (rule63Term(chargeback)) {
            problems.add("CHARGE_63");
        }
        if (rule64RatePercent(chargeback)) {
            problems.add("CHARGE_64");
        }
        if (rule65Attempts(chargeback)) {
            problems.add("CHARGE_65");
        }
        if (rule66Priority(chargeback)) {
            problems.add("CHARGE_66");
        }
        if (rule67LimitAmount(chargeback)) {
            problems.add("CHARGE_67");
        }
        if (rule68Score(chargeback)) {
            problems.add("CHARGE_68");
        }
        if (rule69FeeAmount(chargeback)) {
            problems.add("CHARGE_69");
        }
        if (rule70Amount(chargeback)) {
            problems.add("CHARGE_70");
        }
        if (rule71Term(chargeback)) {
            problems.add("CHARGE_71");
        }
        if (rule72RatePercent(chargeback)) {
            problems.add("CHARGE_72");
        }
        if (rule73Attempts(chargeback)) {
            problems.add("CHARGE_73");
        }
        if (rule74Priority(chargeback)) {
            problems.add("CHARGE_74");
        }
        if (rule75LimitAmount(chargeback)) {
            problems.add("CHARGE_75");
        }
        if (rule76Score(chargeback)) {
            problems.add("CHARGE_76");
        }
        if (rule77FeeAmount(chargeback)) {
            problems.add("CHARGE_77");
        }
        if (rule78Amount(chargeback)) {
            problems.add("CHARGE_78");
        }
        if (rule79Term(chargeback)) {
            problems.add("CHARGE_79");
        }
        if (rule80RatePercent(chargeback)) {
            problems.add("CHARGE_80");
        }
        if (rule81Attempts(chargeback)) {
            problems.add("CHARGE_81");
        }
        if (rule82Priority(chargeback)) {
            problems.add("CHARGE_82");
        }
        if (rule83LimitAmount(chargeback)) {
            problems.add("CHARGE_83");
        }
        if (rule84Score(chargeback)) {
            problems.add("CHARGE_84");
        }
        if (rule85FeeAmount(chargeback)) {
            problems.add("CHARGE_85");
        }
        if (rule86Amount(chargeback)) {
            problems.add("CHARGE_86");
        }
        if (rule87Term(chargeback)) {
            problems.add("CHARGE_87");
        }
        if (rule88RatePercent(chargeback)) {
            problems.add("CHARGE_88");
        }
        if (rule89Attempts(chargeback)) {
            problems.add("CHARGE_89");
        }
        if (rule90Priority(chargeback)) {
            problems.add("CHARGE_90");
        }
        if (rule91LimitAmount(chargeback)) {
            problems.add("CHARGE_91");
        }
        if (rule92Score(chargeback)) {
            problems.add("CHARGE_92");
        }
        if (rule93FeeAmount(chargeback)) {
            problems.add("CHARGE_93");
        }
        if (rule94Amount(chargeback)) {
            problems.add("CHARGE_94");
        }
        if (rule95Term(chargeback)) {
            problems.add("CHARGE_95");
        }
        if (rule96RatePercent(chargeback)) {
            problems.add("CHARGE_96");
        }
        if (rule97Attempts(chargeback)) {
            problems.add("CHARGE_97");
        }
        return problems;
    }

    /** CHARGE_01: attempts < 32. */
    boolean rule1Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 32;
    }

    /** CHARGE_02: priority >= 30. */
    boolean rule2Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 30;
    }

    /** CHARGE_03: limitAmount < 250. */
    boolean rule3LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_04: score > 40. */
    boolean rule4Score(Chargeback chargeback) {
        return chargeback.getScore() > 40;
    }

    /** CHARGE_05: feeAmount >= 1000. */
    boolean rule5FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CHARGE_06: amount < 5000. */
    boolean rule6Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CHARGE_07: term > 32. */
    boolean rule7Term(Chargeback chargeback) {
        return chargeback.getTerm() > 32;
    }

    /** CHARGE_08: ratePercent >= 19.84. */
    boolean rule8RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("19.84")) >= 0;
    }

    /** CHARGE_09: attempts > 6. */
    boolean rule9Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 6;
    }

    /** CHARGE_10: priority > 15. */
    boolean rule10Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 15;
    }

    /** CHARGE_11: limitAmount < 10000. */
    boolean rule11LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CHARGE_12: score > 24. */
    boolean rule12Score(Chargeback chargeback) {
        return chargeback.getScore() > 24;
    }

    /** CHARGE_13: feeAmount >= 1000. */
    boolean rule13FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CHARGE_14: amount >= 2500. */
    boolean rule14Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CHARGE_15: term < 31. */
    boolean rule15Term(Chargeback chargeback) {
        return chargeback.getTerm() < 31;
    }

    /** CHARGE_16: ratePercent >= 20.04. */
    boolean rule16RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("20.04")) >= 0;
    }

    /** CHARGE_17: attempts < 4. */
    boolean rule17Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 4;
    }

    /** CHARGE_18: priority < 25. */
    boolean rule18Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 25;
    }

    /** CHARGE_19: limitAmount > 5000. */
    boolean rule19LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CHARGE_20: score > 24. */
    boolean rule20Score(Chargeback chargeback) {
        return chargeback.getScore() > 24;
    }

    /** CHARGE_21: feeAmount < 10000. */
    boolean rule21FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CHARGE_22: amount > 5000. */
    boolean rule22Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CHARGE_23: term >= 7. */
    boolean rule23Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 7;
    }

    /** CHARGE_24: ratePercent < 13.87. */
    boolean rule24RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("13.87")) < 0;
    }

    /** CHARGE_25: attempts < 18. */
    boolean rule25Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 18;
    }

    /** CHARGE_26: priority < 39. */
    boolean rule26Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 39;
    }

    /** CHARGE_27: limitAmount > 5000. */
    boolean rule27LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CHARGE_28: score > 6. */
    boolean rule28Score(Chargeback chargeback) {
        return chargeback.getScore() > 6;
    }

    /** CHARGE_29: feeAmount < 1000. */
    boolean rule29FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CHARGE_30: amount < 5000. */
    boolean rule30Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CHARGE_31: term >= 12. */
    boolean rule31Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 12;
    }

    /** CHARGE_32: ratePercent >= 1.94. */
    boolean rule32RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("1.94")) >= 0;
    }

    /** CHARGE_33: attempts > 19. */
    boolean rule33Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 19;
    }

    /** CHARGE_34: priority > 35. */
    boolean rule34Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 35;
    }

    /** CHARGE_35: limitAmount < 1000. */
    boolean rule35LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CHARGE_36: score >= 12. */
    boolean rule36Score(Chargeback chargeback) {
        return chargeback.getScore() >= 12;
    }

    /** CHARGE_37: feeAmount > 2500. */
    boolean rule37FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CHARGE_38: amount < 1000. */
    boolean rule38Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CHARGE_39: term >= 20. */
    boolean rule39Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 20;
    }

    /** CHARGE_40: ratePercent < 7.33. */
    boolean rule40RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("7.33")) < 0;
    }

    /** CHARGE_41: attempts >= 36. */
    boolean rule41Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 36;
    }

    /** CHARGE_42: priority < 19. */
    boolean rule42Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 19;
    }

    /** CHARGE_43: limitAmount >= 250. */
    boolean rule43LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CHARGE_44: score > 24. */
    boolean rule44Score(Chargeback chargeback) {
        return chargeback.getScore() > 24;
    }

    /** CHARGE_45: feeAmount >= 2500. */
    boolean rule45FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CHARGE_46: amount < 25000. */
    boolean rule46Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CHARGE_47: term >= 31. */
    boolean rule47Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 31;
    }

    /** CHARGE_48: ratePercent < 24.96. */
    boolean rule48RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("24.96")) < 0;
    }

    /** CHARGE_49: attempts < 2. */
    boolean rule49Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 2;
    }

    /** CHARGE_50: priority > 2. */
    boolean rule50Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 2;
    }

    /** CHARGE_51: limitAmount >= 5000. */
    boolean rule51LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CHARGE_52: score < 36. */
    boolean rule52Score(Chargeback chargeback) {
        return chargeback.getScore() < 36;
    }

    /** CHARGE_53: feeAmount < 1000. */
    boolean rule53FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CHARGE_54: amount < 250. */
    boolean rule54Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_55: term < 37. */
    boolean rule55Term(Chargeback chargeback) {
        return chargeback.getTerm() < 37;
    }

    /** CHARGE_56: ratePercent < 2.19. */
    boolean rule56RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("2.19")) < 0;
    }

    /** CHARGE_57: attempts > 22. */
    boolean rule57Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 22;
    }

    /** CHARGE_58: priority >= 23. */
    boolean rule58Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 23;
    }

    /** CHARGE_59: limitAmount < 10000. */
    boolean rule59LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CHARGE_60: score < 11. */
    boolean rule60Score(Chargeback chargeback) {
        return chargeback.getScore() < 11;
    }

    /** CHARGE_61: feeAmount > 25000. */
    boolean rule61FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CHARGE_62: amount >= 5000. */
    boolean rule62Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CHARGE_63: term > 25. */
    boolean rule63Term(Chargeback chargeback) {
        return chargeback.getTerm() > 25;
    }

    /** CHARGE_64: ratePercent > 19.0. */
    boolean rule64RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("19.0")) > 0;
    }

    /** CHARGE_65: attempts >= 34. */
    boolean rule65Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 34;
    }

    /** CHARGE_66: priority >= 2. */
    boolean rule66Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 2;
    }

    /** CHARGE_67: limitAmount < 1000. */
    boolean rule67LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CHARGE_68: score >= 38. */
    boolean rule68Score(Chargeback chargeback) {
        return chargeback.getScore() >= 38;
    }

    /** CHARGE_69: feeAmount >= 2500. */
    boolean rule69FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CHARGE_70: amount >= 250. */
    boolean rule70Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CHARGE_71: term > 35. */
    boolean rule71Term(Chargeback chargeback) {
        return chargeback.getTerm() > 35;
    }

    /** CHARGE_72: ratePercent < 14.43. */
    boolean rule72RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("14.43")) < 0;
    }

    /** CHARGE_73: attempts >= 2. */
    boolean rule73Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 2;
    }

    /** CHARGE_74: priority >= 25. */
    boolean rule74Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 25;
    }

    /** CHARGE_75: limitAmount < 5000. */
    boolean rule75LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CHARGE_76: score > 10. */
    boolean rule76Score(Chargeback chargeback) {
        return chargeback.getScore() > 10;
    }

    /** CHARGE_77: feeAmount > 1000. */
    boolean rule77FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CHARGE_78: amount >= 500. */
    boolean rule78Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CHARGE_79: term >= 26. */
    boolean rule79Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 26;
    }

    /** CHARGE_80: ratePercent < 27.55. */
    boolean rule80RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("27.55")) < 0;
    }

    /** CHARGE_81: attempts > 40. */
    boolean rule81Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 40;
    }

    /** CHARGE_82: priority >= 32. */
    boolean rule82Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 32;
    }

    /** CHARGE_83: limitAmount >= 5000. */
    boolean rule83LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CHARGE_84: score >= 23. */
    boolean rule84Score(Chargeback chargeback) {
        return chargeback.getScore() >= 23;
    }

    /** CHARGE_85: feeAmount >= 2500. */
    boolean rule85FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CHARGE_86: amount >= 2500. */
    boolean rule86Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CHARGE_87: term >= 17. */
    boolean rule87Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 17;
    }

    /** CHARGE_88: ratePercent >= 2.07. */
    boolean rule88RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("2.07")) >= 0;
    }

    /** CHARGE_89: attempts >= 14. */
    boolean rule89Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 14;
    }

    /** CHARGE_90: priority > 37. */
    boolean rule90Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 37;
    }

    /** CHARGE_91: limitAmount >= 25000. */
    boolean rule91LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CHARGE_92: score > 25. */
    boolean rule92Score(Chargeback chargeback) {
        return chargeback.getScore() > 25;
    }

    /** CHARGE_93: feeAmount >= 25000. */
    boolean rule93FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CHARGE_94: amount > 10000. */
    boolean rule94Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CHARGE_95: term >= 32. */
    boolean rule95Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 32;
    }

    /** CHARGE_96: ratePercent < 18.69. */
    boolean rule96RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("18.69")) < 0;
    }

    /** CHARGE_97: attempts < 27. */
    boolean rule97Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 27;
    }
}
