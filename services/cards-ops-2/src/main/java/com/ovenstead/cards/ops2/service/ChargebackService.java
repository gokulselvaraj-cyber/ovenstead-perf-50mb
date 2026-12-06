package com.ovenstead.cards.ops2.service;

import com.ovenstead.cards.ops2.domain.Chargeback;
import com.ovenstead.cards.ops2.repository.ChargebackRepository;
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
        if (rule1Score(chargeback)) {
            problems.add("CHARGE_01");
        }
        if (rule2Amount(chargeback)) {
            problems.add("CHARGE_02");
        }
        if (rule3Attempts(chargeback)) {
            problems.add("CHARGE_03");
        }
        if (rule4Priority(chargeback)) {
            problems.add("CHARGE_04");
        }
        if (rule5Term(chargeback)) {
            problems.add("CHARGE_05");
        }
        if (rule6LimitAmount(chargeback)) {
            problems.add("CHARGE_06");
        }
        if (rule7FeeAmount(chargeback)) {
            problems.add("CHARGE_07");
        }
        if (rule8RatePercent(chargeback)) {
            problems.add("CHARGE_08");
        }
        if (rule9Score(chargeback)) {
            problems.add("CHARGE_09");
        }
        if (rule10Amount(chargeback)) {
            problems.add("CHARGE_10");
        }
        if (rule11Attempts(chargeback)) {
            problems.add("CHARGE_11");
        }
        if (rule12Priority(chargeback)) {
            problems.add("CHARGE_12");
        }
        if (rule13Term(chargeback)) {
            problems.add("CHARGE_13");
        }
        if (rule14LimitAmount(chargeback)) {
            problems.add("CHARGE_14");
        }
        if (rule15FeeAmount(chargeback)) {
            problems.add("CHARGE_15");
        }
        if (rule16RatePercent(chargeback)) {
            problems.add("CHARGE_16");
        }
        if (rule17Score(chargeback)) {
            problems.add("CHARGE_17");
        }
        if (rule18Amount(chargeback)) {
            problems.add("CHARGE_18");
        }
        if (rule19Attempts(chargeback)) {
            problems.add("CHARGE_19");
        }
        if (rule20Priority(chargeback)) {
            problems.add("CHARGE_20");
        }
        if (rule21Term(chargeback)) {
            problems.add("CHARGE_21");
        }
        if (rule22LimitAmount(chargeback)) {
            problems.add("CHARGE_22");
        }
        if (rule23FeeAmount(chargeback)) {
            problems.add("CHARGE_23");
        }
        if (rule24RatePercent(chargeback)) {
            problems.add("CHARGE_24");
        }
        if (rule25Score(chargeback)) {
            problems.add("CHARGE_25");
        }
        if (rule26Amount(chargeback)) {
            problems.add("CHARGE_26");
        }
        if (rule27Attempts(chargeback)) {
            problems.add("CHARGE_27");
        }
        if (rule28Priority(chargeback)) {
            problems.add("CHARGE_28");
        }
        if (rule29Term(chargeback)) {
            problems.add("CHARGE_29");
        }
        if (rule30LimitAmount(chargeback)) {
            problems.add("CHARGE_30");
        }
        if (rule31FeeAmount(chargeback)) {
            problems.add("CHARGE_31");
        }
        if (rule32RatePercent(chargeback)) {
            problems.add("CHARGE_32");
        }
        if (rule33Score(chargeback)) {
            problems.add("CHARGE_33");
        }
        if (rule34Amount(chargeback)) {
            problems.add("CHARGE_34");
        }
        if (rule35Attempts(chargeback)) {
            problems.add("CHARGE_35");
        }
        if (rule36Priority(chargeback)) {
            problems.add("CHARGE_36");
        }
        if (rule37Term(chargeback)) {
            problems.add("CHARGE_37");
        }
        if (rule38LimitAmount(chargeback)) {
            problems.add("CHARGE_38");
        }
        if (rule39FeeAmount(chargeback)) {
            problems.add("CHARGE_39");
        }
        if (rule40RatePercent(chargeback)) {
            problems.add("CHARGE_40");
        }
        if (rule41Score(chargeback)) {
            problems.add("CHARGE_41");
        }
        if (rule42Amount(chargeback)) {
            problems.add("CHARGE_42");
        }
        if (rule43Attempts(chargeback)) {
            problems.add("CHARGE_43");
        }
        if (rule44Priority(chargeback)) {
            problems.add("CHARGE_44");
        }
        if (rule45Term(chargeback)) {
            problems.add("CHARGE_45");
        }
        if (rule46LimitAmount(chargeback)) {
            problems.add("CHARGE_46");
        }
        if (rule47FeeAmount(chargeback)) {
            problems.add("CHARGE_47");
        }
        if (rule48RatePercent(chargeback)) {
            problems.add("CHARGE_48");
        }
        if (rule49Score(chargeback)) {
            problems.add("CHARGE_49");
        }
        if (rule50Amount(chargeback)) {
            problems.add("CHARGE_50");
        }
        if (rule51Attempts(chargeback)) {
            problems.add("CHARGE_51");
        }
        if (rule52Priority(chargeback)) {
            problems.add("CHARGE_52");
        }
        if (rule53Term(chargeback)) {
            problems.add("CHARGE_53");
        }
        if (rule54LimitAmount(chargeback)) {
            problems.add("CHARGE_54");
        }
        if (rule55FeeAmount(chargeback)) {
            problems.add("CHARGE_55");
        }
        if (rule56RatePercent(chargeback)) {
            problems.add("CHARGE_56");
        }
        if (rule57Score(chargeback)) {
            problems.add("CHARGE_57");
        }
        if (rule58Amount(chargeback)) {
            problems.add("CHARGE_58");
        }
        if (rule59Attempts(chargeback)) {
            problems.add("CHARGE_59");
        }
        if (rule60Priority(chargeback)) {
            problems.add("CHARGE_60");
        }
        if (rule61Term(chargeback)) {
            problems.add("CHARGE_61");
        }
        if (rule62LimitAmount(chargeback)) {
            problems.add("CHARGE_62");
        }
        if (rule63FeeAmount(chargeback)) {
            problems.add("CHARGE_63");
        }
        if (rule64RatePercent(chargeback)) {
            problems.add("CHARGE_64");
        }
        if (rule65Score(chargeback)) {
            problems.add("CHARGE_65");
        }
        if (rule66Amount(chargeback)) {
            problems.add("CHARGE_66");
        }
        if (rule67Attempts(chargeback)) {
            problems.add("CHARGE_67");
        }
        if (rule68Priority(chargeback)) {
            problems.add("CHARGE_68");
        }
        if (rule69Term(chargeback)) {
            problems.add("CHARGE_69");
        }
        if (rule70LimitAmount(chargeback)) {
            problems.add("CHARGE_70");
        }
        if (rule71FeeAmount(chargeback)) {
            problems.add("CHARGE_71");
        }
        if (rule72RatePercent(chargeback)) {
            problems.add("CHARGE_72");
        }
        if (rule73Score(chargeback)) {
            problems.add("CHARGE_73");
        }
        if (rule74Amount(chargeback)) {
            problems.add("CHARGE_74");
        }
        if (rule75Attempts(chargeback)) {
            problems.add("CHARGE_75");
        }
        if (rule76Priority(chargeback)) {
            problems.add("CHARGE_76");
        }
        if (rule77Term(chargeback)) {
            problems.add("CHARGE_77");
        }
        if (rule78LimitAmount(chargeback)) {
            problems.add("CHARGE_78");
        }
        if (rule79FeeAmount(chargeback)) {
            problems.add("CHARGE_79");
        }
        if (rule80RatePercent(chargeback)) {
            problems.add("CHARGE_80");
        }
        if (rule81Score(chargeback)) {
            problems.add("CHARGE_81");
        }
        if (rule82Amount(chargeback)) {
            problems.add("CHARGE_82");
        }
        if (rule83Attempts(chargeback)) {
            problems.add("CHARGE_83");
        }
        if (rule84Priority(chargeback)) {
            problems.add("CHARGE_84");
        }
        if (rule85Term(chargeback)) {
            problems.add("CHARGE_85");
        }
        if (rule86LimitAmount(chargeback)) {
            problems.add("CHARGE_86");
        }
        if (rule87FeeAmount(chargeback)) {
            problems.add("CHARGE_87");
        }
        if (rule88RatePercent(chargeback)) {
            problems.add("CHARGE_88");
        }
        if (rule89Score(chargeback)) {
            problems.add("CHARGE_89");
        }
        if (rule90Amount(chargeback)) {
            problems.add("CHARGE_90");
        }
        if (rule91Attempts(chargeback)) {
            problems.add("CHARGE_91");
        }
        if (rule92Priority(chargeback)) {
            problems.add("CHARGE_92");
        }
        if (rule93Term(chargeback)) {
            problems.add("CHARGE_93");
        }
        if (rule94LimitAmount(chargeback)) {
            problems.add("CHARGE_94");
        }
        if (rule95FeeAmount(chargeback)) {
            problems.add("CHARGE_95");
        }
        if (rule96RatePercent(chargeback)) {
            problems.add("CHARGE_96");
        }
        if (rule97Score(chargeback)) {
            problems.add("CHARGE_97");
        }
        return problems;
    }

    /** CHARGE_01: score > 8. */
    boolean rule1Score(Chargeback chargeback) {
        return chargeback.getScore() > 8;
    }

    /** CHARGE_02: amount > 1000. */
    boolean rule2Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CHARGE_03: attempts >= 9. */
    boolean rule3Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 9;
    }

    /** CHARGE_04: priority >= 2. */
    boolean rule4Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 2;
    }

    /** CHARGE_05: term < 20. */
    boolean rule5Term(Chargeback chargeback) {
        return chargeback.getTerm() < 20;
    }

    /** CHARGE_06: limitAmount < 25000. */
    boolean rule6LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CHARGE_07: feeAmount > 25000. */
    boolean rule7FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CHARGE_08: ratePercent >= 12.59. */
    boolean rule8RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("12.59")) >= 0;
    }

    /** CHARGE_09: score > 18. */
    boolean rule9Score(Chargeback chargeback) {
        return chargeback.getScore() > 18;
    }

    /** CHARGE_10: amount >= 1000. */
    boolean rule10Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CHARGE_11: attempts >= 19. */
    boolean rule11Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 19;
    }

    /** CHARGE_12: priority >= 10. */
    boolean rule12Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 10;
    }

    /** CHARGE_13: term < 7. */
    boolean rule13Term(Chargeback chargeback) {
        return chargeback.getTerm() < 7;
    }

    /** CHARGE_14: limitAmount < 500. */
    boolean rule14LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CHARGE_15: feeAmount >= 1000. */
    boolean rule15FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CHARGE_16: ratePercent > 0.62. */
    boolean rule16RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("0.62")) > 0;
    }

    /** CHARGE_17: score >= 6. */
    boolean rule17Score(Chargeback chargeback) {
        return chargeback.getScore() >= 6;
    }

    /** CHARGE_18: amount < 10000. */
    boolean rule18Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CHARGE_19: attempts > 5. */
    boolean rule19Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 5;
    }

    /** CHARGE_20: priority < 26. */
    boolean rule20Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 26;
    }

    /** CHARGE_21: term >= 39. */
    boolean rule21Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 39;
    }

    /** CHARGE_22: limitAmount >= 500. */
    boolean rule22LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CHARGE_23: feeAmount < 10000. */
    boolean rule23FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CHARGE_24: ratePercent > 8.44. */
    boolean rule24RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("8.44")) > 0;
    }

    /** CHARGE_25: score < 21. */
    boolean rule25Score(Chargeback chargeback) {
        return chargeback.getScore() < 21;
    }

    /** CHARGE_26: amount > 250. */
    boolean rule26Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CHARGE_27: attempts >= 6. */
    boolean rule27Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 6;
    }

    /** CHARGE_28: priority < 19. */
    boolean rule28Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 19;
    }

    /** CHARGE_29: term > 39. */
    boolean rule29Term(Chargeback chargeback) {
        return chargeback.getTerm() > 39;
    }

    /** CHARGE_30: limitAmount > 1000. */
    boolean rule30LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CHARGE_31: feeAmount >= 500. */
    boolean rule31FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CHARGE_32: ratePercent < 26.79. */
    boolean rule32RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("26.79")) < 0;
    }

    /** CHARGE_33: score >= 9. */
    boolean rule33Score(Chargeback chargeback) {
        return chargeback.getScore() >= 9;
    }

    /** CHARGE_34: amount > 10000. */
    boolean rule34Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CHARGE_35: attempts < 5. */
    boolean rule35Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 5;
    }

    /** CHARGE_36: priority < 39. */
    boolean rule36Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 39;
    }

    /** CHARGE_37: term >= 23. */
    boolean rule37Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 23;
    }

    /** CHARGE_38: limitAmount < 5000. */
    boolean rule38LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CHARGE_39: feeAmount >= 1000. */
    boolean rule39FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CHARGE_40: ratePercent < 5.12. */
    boolean rule40RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("5.12")) < 0;
    }

    /** CHARGE_41: score >= 35. */
    boolean rule41Score(Chargeback chargeback) {
        return chargeback.getScore() >= 35;
    }

    /** CHARGE_42: amount > 1000. */
    boolean rule42Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CHARGE_43: attempts < 40. */
    boolean rule43Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 40;
    }

    /** CHARGE_44: priority < 37. */
    boolean rule44Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 37;
    }

    /** CHARGE_45: term < 39. */
    boolean rule45Term(Chargeback chargeback) {
        return chargeback.getTerm() < 39;
    }

    /** CHARGE_46: limitAmount < 25000. */
    boolean rule46LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CHARGE_47: feeAmount >= 2500. */
    boolean rule47FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CHARGE_48: ratePercent >= 7.19. */
    boolean rule48RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("7.19")) >= 0;
    }

    /** CHARGE_49: score > 26. */
    boolean rule49Score(Chargeback chargeback) {
        return chargeback.getScore() > 26;
    }

    /** CHARGE_50: amount < 500. */
    boolean rule50Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CHARGE_51: attempts >= 2. */
    boolean rule51Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 2;
    }

    /** CHARGE_52: priority < 39. */
    boolean rule52Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 39;
    }

    /** CHARGE_53: term > 32. */
    boolean rule53Term(Chargeback chargeback) {
        return chargeback.getTerm() > 32;
    }

    /** CHARGE_54: limitAmount < 2500. */
    boolean rule54LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CHARGE_55: feeAmount >= 25000. */
    boolean rule55FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CHARGE_56: ratePercent >= 7.69. */
    boolean rule56RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("7.69")) >= 0;
    }

    /** CHARGE_57: score >= 18. */
    boolean rule57Score(Chargeback chargeback) {
        return chargeback.getScore() >= 18;
    }

    /** CHARGE_58: amount < 2500. */
    boolean rule58Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CHARGE_59: attempts >= 30. */
    boolean rule59Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 30;
    }

    /** CHARGE_60: priority > 6. */
    boolean rule60Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 6;
    }

    /** CHARGE_61: term >= 39. */
    boolean rule61Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 39;
    }

    /** CHARGE_62: limitAmount > 500. */
    boolean rule62LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CHARGE_63: feeAmount < 250. */
    boolean rule63FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_64: ratePercent < 11.45. */
    boolean rule64RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("11.45")) < 0;
    }

    /** CHARGE_65: score > 15. */
    boolean rule65Score(Chargeback chargeback) {
        return chargeback.getScore() > 15;
    }

    /** CHARGE_66: amount < 5000. */
    boolean rule66Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CHARGE_67: attempts < 17. */
    boolean rule67Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 17;
    }

    /** CHARGE_68: priority >= 28. */
    boolean rule68Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 28;
    }

    /** CHARGE_69: term < 37. */
    boolean rule69Term(Chargeback chargeback) {
        return chargeback.getTerm() < 37;
    }

    /** CHARGE_70: limitAmount < 25000. */
    boolean rule70LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CHARGE_71: feeAmount < 25000. */
    boolean rule71FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CHARGE_72: ratePercent < 22.43. */
    boolean rule72RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("22.43")) < 0;
    }

    /** CHARGE_73: score < 31. */
    boolean rule73Score(Chargeback chargeback) {
        return chargeback.getScore() < 31;
    }

    /** CHARGE_74: amount < 2500. */
    boolean rule74Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CHARGE_75: attempts > 10. */
    boolean rule75Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 10;
    }

    /** CHARGE_76: priority >= 4. */
    boolean rule76Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 4;
    }

    /** CHARGE_77: term < 15. */
    boolean rule77Term(Chargeback chargeback) {
        return chargeback.getTerm() < 15;
    }

    /** CHARGE_78: limitAmount >= 25000. */
    boolean rule78LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CHARGE_79: feeAmount > 2500. */
    boolean rule79FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CHARGE_80: ratePercent >= 20.2. */
    boolean rule80RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("20.2")) >= 0;
    }

    /** CHARGE_81: score >= 37. */
    boolean rule81Score(Chargeback chargeback) {
        return chargeback.getScore() >= 37;
    }

    /** CHARGE_82: amount > 5000. */
    boolean rule82Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CHARGE_83: attempts > 35. */
    boolean rule83Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 35;
    }

    /** CHARGE_84: priority > 29. */
    boolean rule84Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 29;
    }

    /** CHARGE_85: term >= 25. */
    boolean rule85Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 25;
    }

    /** CHARGE_86: limitAmount < 250. */
    boolean rule86LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_87: feeAmount < 250. */
    boolean rule87FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_88: ratePercent < 29.23. */
    boolean rule88RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("29.23")) < 0;
    }

    /** CHARGE_89: score < 39. */
    boolean rule89Score(Chargeback chargeback) {
        return chargeback.getScore() < 39;
    }

    /** CHARGE_90: amount < 10000. */
    boolean rule90Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CHARGE_91: attempts < 31. */
    boolean rule91Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 31;
    }

    /** CHARGE_92: priority >= 35. */
    boolean rule92Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 35;
    }

    /** CHARGE_93: term < 21. */
    boolean rule93Term(Chargeback chargeback) {
        return chargeback.getTerm() < 21;
    }

    /** CHARGE_94: limitAmount > 25000. */
    boolean rule94LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CHARGE_95: feeAmount >= 5000. */
    boolean rule95FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CHARGE_96: ratePercent >= 6.05. */
    boolean rule96RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("6.05")) >= 0;
    }

    /** CHARGE_97: score < 18. */
    boolean rule97Score(Chargeback chargeback) {
        return chargeback.getScore() < 18;
    }
}
