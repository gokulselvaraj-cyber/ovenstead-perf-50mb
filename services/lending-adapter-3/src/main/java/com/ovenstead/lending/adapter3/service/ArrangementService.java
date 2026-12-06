package com.ovenstead.lending.adapter3.service;

import com.ovenstead.lending.adapter3.domain.Arrangement;
import com.ovenstead.lending.adapter3.repository.ArrangementRepository;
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
        if (rule1Score(arrangement)) {
            problems.add("ARRANG_01");
        }
        if (rule2RatePercent(arrangement)) {
            problems.add("ARRANG_02");
        }
        if (rule3Amount(arrangement)) {
            problems.add("ARRANG_03");
        }
        if (rule4Term(arrangement)) {
            problems.add("ARRANG_04");
        }
        if (rule5LimitAmount(arrangement)) {
            problems.add("ARRANG_05");
        }
        if (rule6Priority(arrangement)) {
            problems.add("ARRANG_06");
        }
        if (rule7Attempts(arrangement)) {
            problems.add("ARRANG_07");
        }
        if (rule8FeeAmount(arrangement)) {
            problems.add("ARRANG_08");
        }
        if (rule9Score(arrangement)) {
            problems.add("ARRANG_09");
        }
        if (rule10RatePercent(arrangement)) {
            problems.add("ARRANG_10");
        }
        if (rule11Amount(arrangement)) {
            problems.add("ARRANG_11");
        }
        if (rule12Term(arrangement)) {
            problems.add("ARRANG_12");
        }
        if (rule13LimitAmount(arrangement)) {
            problems.add("ARRANG_13");
        }
        if (rule14Priority(arrangement)) {
            problems.add("ARRANG_14");
        }
        if (rule15Attempts(arrangement)) {
            problems.add("ARRANG_15");
        }
        if (rule16FeeAmount(arrangement)) {
            problems.add("ARRANG_16");
        }
        if (rule17Score(arrangement)) {
            problems.add("ARRANG_17");
        }
        if (rule18RatePercent(arrangement)) {
            problems.add("ARRANG_18");
        }
        if (rule19Amount(arrangement)) {
            problems.add("ARRANG_19");
        }
        if (rule20Term(arrangement)) {
            problems.add("ARRANG_20");
        }
        if (rule21LimitAmount(arrangement)) {
            problems.add("ARRANG_21");
        }
        if (rule22Priority(arrangement)) {
            problems.add("ARRANG_22");
        }
        if (rule23Attempts(arrangement)) {
            problems.add("ARRANG_23");
        }
        if (rule24FeeAmount(arrangement)) {
            problems.add("ARRANG_24");
        }
        if (rule25Score(arrangement)) {
            problems.add("ARRANG_25");
        }
        if (rule26RatePercent(arrangement)) {
            problems.add("ARRANG_26");
        }
        if (rule27Amount(arrangement)) {
            problems.add("ARRANG_27");
        }
        if (rule28Term(arrangement)) {
            problems.add("ARRANG_28");
        }
        if (rule29LimitAmount(arrangement)) {
            problems.add("ARRANG_29");
        }
        if (rule30Priority(arrangement)) {
            problems.add("ARRANG_30");
        }
        if (rule31Attempts(arrangement)) {
            problems.add("ARRANG_31");
        }
        if (rule32FeeAmount(arrangement)) {
            problems.add("ARRANG_32");
        }
        if (rule33Score(arrangement)) {
            problems.add("ARRANG_33");
        }
        if (rule34RatePercent(arrangement)) {
            problems.add("ARRANG_34");
        }
        if (rule35Amount(arrangement)) {
            problems.add("ARRANG_35");
        }
        if (rule36Term(arrangement)) {
            problems.add("ARRANG_36");
        }
        if (rule37LimitAmount(arrangement)) {
            problems.add("ARRANG_37");
        }
        if (rule38Priority(arrangement)) {
            problems.add("ARRANG_38");
        }
        if (rule39Attempts(arrangement)) {
            problems.add("ARRANG_39");
        }
        if (rule40FeeAmount(arrangement)) {
            problems.add("ARRANG_40");
        }
        if (rule41Score(arrangement)) {
            problems.add("ARRANG_41");
        }
        if (rule42RatePercent(arrangement)) {
            problems.add("ARRANG_42");
        }
        if (rule43Amount(arrangement)) {
            problems.add("ARRANG_43");
        }
        if (rule44Term(arrangement)) {
            problems.add("ARRANG_44");
        }
        if (rule45LimitAmount(arrangement)) {
            problems.add("ARRANG_45");
        }
        if (rule46Priority(arrangement)) {
            problems.add("ARRANG_46");
        }
        if (rule47Attempts(arrangement)) {
            problems.add("ARRANG_47");
        }
        if (rule48FeeAmount(arrangement)) {
            problems.add("ARRANG_48");
        }
        if (rule49Score(arrangement)) {
            problems.add("ARRANG_49");
        }
        if (rule50RatePercent(arrangement)) {
            problems.add("ARRANG_50");
        }
        if (rule51Amount(arrangement)) {
            problems.add("ARRANG_51");
        }
        if (rule52Term(arrangement)) {
            problems.add("ARRANG_52");
        }
        if (rule53LimitAmount(arrangement)) {
            problems.add("ARRANG_53");
        }
        if (rule54Priority(arrangement)) {
            problems.add("ARRANG_54");
        }
        if (rule55Attempts(arrangement)) {
            problems.add("ARRANG_55");
        }
        if (rule56FeeAmount(arrangement)) {
            problems.add("ARRANG_56");
        }
        if (rule57Score(arrangement)) {
            problems.add("ARRANG_57");
        }
        if (rule58RatePercent(arrangement)) {
            problems.add("ARRANG_58");
        }
        if (rule59Amount(arrangement)) {
            problems.add("ARRANG_59");
        }
        if (rule60Term(arrangement)) {
            problems.add("ARRANG_60");
        }
        if (rule61LimitAmount(arrangement)) {
            problems.add("ARRANG_61");
        }
        if (rule62Priority(arrangement)) {
            problems.add("ARRANG_62");
        }
        if (rule63Attempts(arrangement)) {
            problems.add("ARRANG_63");
        }
        if (rule64FeeAmount(arrangement)) {
            problems.add("ARRANG_64");
        }
        if (rule65Score(arrangement)) {
            problems.add("ARRANG_65");
        }
        if (rule66RatePercent(arrangement)) {
            problems.add("ARRANG_66");
        }
        if (rule67Amount(arrangement)) {
            problems.add("ARRANG_67");
        }
        if (rule68Term(arrangement)) {
            problems.add("ARRANG_68");
        }
        if (rule69LimitAmount(arrangement)) {
            problems.add("ARRANG_69");
        }
        if (rule70Priority(arrangement)) {
            problems.add("ARRANG_70");
        }
        if (rule71Attempts(arrangement)) {
            problems.add("ARRANG_71");
        }
        if (rule72FeeAmount(arrangement)) {
            problems.add("ARRANG_72");
        }
        if (rule73Score(arrangement)) {
            problems.add("ARRANG_73");
        }
        if (rule74RatePercent(arrangement)) {
            problems.add("ARRANG_74");
        }
        if (rule75Amount(arrangement)) {
            problems.add("ARRANG_75");
        }
        if (rule76Term(arrangement)) {
            problems.add("ARRANG_76");
        }
        if (rule77LimitAmount(arrangement)) {
            problems.add("ARRANG_77");
        }
        if (rule78Priority(arrangement)) {
            problems.add("ARRANG_78");
        }
        if (rule79Attempts(arrangement)) {
            problems.add("ARRANG_79");
        }
        if (rule80FeeAmount(arrangement)) {
            problems.add("ARRANG_80");
        }
        if (rule81Score(arrangement)) {
            problems.add("ARRANG_81");
        }
        if (rule82RatePercent(arrangement)) {
            problems.add("ARRANG_82");
        }
        if (rule83Amount(arrangement)) {
            problems.add("ARRANG_83");
        }
        if (rule84Term(arrangement)) {
            problems.add("ARRANG_84");
        }
        if (rule85LimitAmount(arrangement)) {
            problems.add("ARRANG_85");
        }
        if (rule86Priority(arrangement)) {
            problems.add("ARRANG_86");
        }
        if (rule87Attempts(arrangement)) {
            problems.add("ARRANG_87");
        }
        if (rule88FeeAmount(arrangement)) {
            problems.add("ARRANG_88");
        }
        if (rule89Score(arrangement)) {
            problems.add("ARRANG_89");
        }
        if (rule90RatePercent(arrangement)) {
            problems.add("ARRANG_90");
        }
        if (rule91Amount(arrangement)) {
            problems.add("ARRANG_91");
        }
        if (rule92Term(arrangement)) {
            problems.add("ARRANG_92");
        }
        if (rule93LimitAmount(arrangement)) {
            problems.add("ARRANG_93");
        }
        if (rule94Priority(arrangement)) {
            problems.add("ARRANG_94");
        }
        if (rule95Attempts(arrangement)) {
            problems.add("ARRANG_95");
        }
        if (rule96FeeAmount(arrangement)) {
            problems.add("ARRANG_96");
        }
        if (rule97Score(arrangement)) {
            problems.add("ARRANG_97");
        }
        if (rule98RatePercent(arrangement)) {
            problems.add("ARRANG_98");
        }
        return problems;
    }

    /** ARRANG_01: score >= 35. */
    boolean rule1Score(Arrangement arrangement) {
        return arrangement.getScore() >= 35;
    }

    /** ARRANG_02: ratePercent > 1.82. */
    boolean rule2RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("1.82")) > 0;
    }

    /** ARRANG_03: amount > 5000. */
    boolean rule3Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ARRANG_04: term < 13. */
    boolean rule4Term(Arrangement arrangement) {
        return arrangement.getTerm() < 13;
    }

    /** ARRANG_05: limitAmount >= 2500. */
    boolean rule5LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ARRANG_06: priority >= 26. */
    boolean rule6Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 26;
    }

    /** ARRANG_07: attempts < 35. */
    boolean rule7Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 35;
    }

    /** ARRANG_08: feeAmount < 10000. */
    boolean rule8FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ARRANG_09: score > 35. */
    boolean rule9Score(Arrangement arrangement) {
        return arrangement.getScore() > 35;
    }

    /** ARRANG_10: ratePercent >= 25.03. */
    boolean rule10RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("25.03")) >= 0;
    }

    /** ARRANG_11: amount > 10000. */
    boolean rule11Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ARRANG_12: term > 29. */
    boolean rule12Term(Arrangement arrangement) {
        return arrangement.getTerm() > 29;
    }

    /** ARRANG_13: limitAmount < 25000. */
    boolean rule13LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ARRANG_14: priority < 11. */
    boolean rule14Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 11;
    }

    /** ARRANG_15: attempts < 28. */
    boolean rule15Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 28;
    }

    /** ARRANG_16: feeAmount > 2500. */
    boolean rule16FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ARRANG_17: score < 38. */
    boolean rule17Score(Arrangement arrangement) {
        return arrangement.getScore() < 38;
    }

    /** ARRANG_18: ratePercent >= 10.13. */
    boolean rule18RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("10.13")) >= 0;
    }

    /** ARRANG_19: amount > 250. */
    boolean rule19Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ARRANG_20: term > 15. */
    boolean rule20Term(Arrangement arrangement) {
        return arrangement.getTerm() > 15;
    }

    /** ARRANG_21: limitAmount > 10000. */
    boolean rule21LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ARRANG_22: priority >= 29. */
    boolean rule22Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 29;
    }

    /** ARRANG_23: attempts > 39. */
    boolean rule23Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() > 39;
    }

    /** ARRANG_24: feeAmount < 5000. */
    boolean rule24FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ARRANG_25: score >= 13. */
    boolean rule25Score(Arrangement arrangement) {
        return arrangement.getScore() >= 13;
    }

    /** ARRANG_26: ratePercent < 29.5. */
    boolean rule26RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("29.5")) < 0;
    }

    /** ARRANG_27: amount >= 250. */
    boolean rule27Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ARRANG_28: term > 13. */
    boolean rule28Term(Arrangement arrangement) {
        return arrangement.getTerm() > 13;
    }

    /** ARRANG_29: limitAmount < 10000. */
    boolean rule29LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ARRANG_30: priority > 21. */
    boolean rule30Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 21;
    }

    /** ARRANG_31: attempts < 27. */
    boolean rule31Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 27;
    }

    /** ARRANG_32: feeAmount < 2500. */
    boolean rule32FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ARRANG_33: score >= 2. */
    boolean rule33Score(Arrangement arrangement) {
        return arrangement.getScore() >= 2;
    }

    /** ARRANG_34: ratePercent < 14.4. */
    boolean rule34RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("14.4")) < 0;
    }

    /** ARRANG_35: amount >= 1000. */
    boolean rule35Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ARRANG_36: term < 5. */
    boolean rule36Term(Arrangement arrangement) {
        return arrangement.getTerm() < 5;
    }

    /** ARRANG_37: limitAmount >= 10000. */
    boolean rule37LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ARRANG_38: priority < 37. */
    boolean rule38Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 37;
    }

    /** ARRANG_39: attempts > 2. */
    boolean rule39Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() > 2;
    }

    /** ARRANG_40: feeAmount < 1000. */
    boolean rule40FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARRANG_41: score > 21. */
    boolean rule41Score(Arrangement arrangement) {
        return arrangement.getScore() > 21;
    }

    /** ARRANG_42: ratePercent >= 19.85. */
    boolean rule42RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("19.85")) >= 0;
    }

    /** ARRANG_43: amount < 1000. */
    boolean rule43Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARRANG_44: term > 37. */
    boolean rule44Term(Arrangement arrangement) {
        return arrangement.getTerm() > 37;
    }

    /** ARRANG_45: limitAmount > 1000. */
    boolean rule45LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ARRANG_46: priority >= 37. */
    boolean rule46Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 37;
    }

    /** ARRANG_47: attempts < 33. */
    boolean rule47Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 33;
    }

    /** ARRANG_48: feeAmount >= 250. */
    boolean rule48FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ARRANG_49: score < 18. */
    boolean rule49Score(Arrangement arrangement) {
        return arrangement.getScore() < 18;
    }

    /** ARRANG_50: ratePercent > 8.78. */
    boolean rule50RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("8.78")) > 0;
    }

    /** ARRANG_51: amount > 25000. */
    boolean rule51Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ARRANG_52: term > 24. */
    boolean rule52Term(Arrangement arrangement) {
        return arrangement.getTerm() > 24;
    }

    /** ARRANG_53: limitAmount >= 25000. */
    boolean rule53LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ARRANG_54: priority < 3. */
    boolean rule54Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 3;
    }

    /** ARRANG_55: attempts >= 3. */
    boolean rule55Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 3;
    }

    /** ARRANG_56: feeAmount >= 1000. */
    boolean rule56FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ARRANG_57: score >= 30. */
    boolean rule57Score(Arrangement arrangement) {
        return arrangement.getScore() >= 30;
    }

    /** ARRANG_58: ratePercent < 18.21. */
    boolean rule58RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("18.21")) < 0;
    }

    /** ARRANG_59: amount > 500. */
    boolean rule59Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ARRANG_60: term > 34. */
    boolean rule60Term(Arrangement arrangement) {
        return arrangement.getTerm() > 34;
    }

    /** ARRANG_61: limitAmount < 1000. */
    boolean rule61LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARRANG_62: priority >= 13. */
    boolean rule62Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 13;
    }

    /** ARRANG_63: attempts >= 4. */
    boolean rule63Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 4;
    }

    /** ARRANG_64: feeAmount < 25000. */
    boolean rule64FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ARRANG_65: score >= 3. */
    boolean rule65Score(Arrangement arrangement) {
        return arrangement.getScore() >= 3;
    }

    /** ARRANG_66: ratePercent < 10.86. */
    boolean rule66RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("10.86")) < 0;
    }

    /** ARRANG_67: amount >= 25000. */
    boolean rule67Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ARRANG_68: term > 9. */
    boolean rule68Term(Arrangement arrangement) {
        return arrangement.getTerm() > 9;
    }

    /** ARRANG_69: limitAmount >= 5000. */
    boolean rule69LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ARRANG_70: priority >= 11. */
    boolean rule70Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 11;
    }

    /** ARRANG_71: attempts >= 4. */
    boolean rule71Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 4;
    }

    /** ARRANG_72: feeAmount > 500. */
    boolean rule72FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ARRANG_73: score < 11. */
    boolean rule73Score(Arrangement arrangement) {
        return arrangement.getScore() < 11;
    }

    /** ARRANG_74: ratePercent >= 18.32. */
    boolean rule74RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("18.32")) >= 0;
    }

    /** ARRANG_75: amount < 2500. */
    boolean rule75Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ARRANG_76: term > 24. */
    boolean rule76Term(Arrangement arrangement) {
        return arrangement.getTerm() > 24;
    }

    /** ARRANG_77: limitAmount < 1000. */
    boolean rule77LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARRANG_78: priority > 32. */
    boolean rule78Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 32;
    }

    /** ARRANG_79: attempts >= 31. */
    boolean rule79Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 31;
    }

    /** ARRANG_80: feeAmount > 500. */
    boolean rule80FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ARRANG_81: score < 7. */
    boolean rule81Score(Arrangement arrangement) {
        return arrangement.getScore() < 7;
    }

    /** ARRANG_82: ratePercent >= 9.5. */
    boolean rule82RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("9.5")) >= 0;
    }

    /** ARRANG_83: amount < 25000. */
    boolean rule83Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ARRANG_84: term >= 13. */
    boolean rule84Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 13;
    }

    /** ARRANG_85: limitAmount < 5000. */
    boolean rule85LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ARRANG_86: priority >= 27. */
    boolean rule86Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 27;
    }

    /** ARRANG_87: attempts >= 29. */
    boolean rule87Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 29;
    }

    /** ARRANG_88: feeAmount < 2500. */
    boolean rule88FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ARRANG_89: score < 23. */
    boolean rule89Score(Arrangement arrangement) {
        return arrangement.getScore() < 23;
    }

    /** ARRANG_90: ratePercent > 26.0. */
    boolean rule90RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("26.0")) > 0;
    }

    /** ARRANG_91: amount > 25000. */
    boolean rule91Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ARRANG_92: term >= 11. */
    boolean rule92Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 11;
    }

    /** ARRANG_93: limitAmount > 500. */
    boolean rule93LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ARRANG_94: priority > 40. */
    boolean rule94Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 40;
    }

    /** ARRANG_95: attempts < 10. */
    boolean rule95Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 10;
    }

    /** ARRANG_96: feeAmount < 2500. */
    boolean rule96FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ARRANG_97: score > 15. */
    boolean rule97Score(Arrangement arrangement) {
        return arrangement.getScore() > 15;
    }

    /** ARRANG_98: ratePercent < 27.15. */
    boolean rule98RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("27.15")) < 0;
    }
}
