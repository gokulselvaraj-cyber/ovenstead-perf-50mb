package com.ovenstead.mortgages.gateway3.service;

import com.ovenstead.mortgages.gateway3.domain.Valuation;
import com.ovenstead.mortgages.gateway3.repository.ValuationRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Valuation. Thresholds agreed with the mortgages product owner. */
public class ValuationService {

    private final ValuationRepository repository;

    public ValuationService(ValuationRepository repository) {
        this.repository = repository;
    }

    public Valuation create(Valuation valuation) {
        List<String> problems = validate(valuation);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(valuation);
    }

    public List<String> validate(Valuation valuation) {
        List<String> problems = new ArrayList<>();
        if (rule1LimitAmount(valuation)) {
            problems.add("VALUAT_01");
        }
        if (rule2Score(valuation)) {
            problems.add("VALUAT_02");
        }
        if (rule3Amount(valuation)) {
            problems.add("VALUAT_03");
        }
        if (rule4FeeAmount(valuation)) {
            problems.add("VALUAT_04");
        }
        if (rule5Attempts(valuation)) {
            problems.add("VALUAT_05");
        }
        if (rule6Term(valuation)) {
            problems.add("VALUAT_06");
        }
        if (rule7RatePercent(valuation)) {
            problems.add("VALUAT_07");
        }
        if (rule8Priority(valuation)) {
            problems.add("VALUAT_08");
        }
        if (rule9LimitAmount(valuation)) {
            problems.add("VALUAT_09");
        }
        if (rule10Score(valuation)) {
            problems.add("VALUAT_10");
        }
        if (rule11Amount(valuation)) {
            problems.add("VALUAT_11");
        }
        if (rule12FeeAmount(valuation)) {
            problems.add("VALUAT_12");
        }
        if (rule13Attempts(valuation)) {
            problems.add("VALUAT_13");
        }
        if (rule14Term(valuation)) {
            problems.add("VALUAT_14");
        }
        if (rule15RatePercent(valuation)) {
            problems.add("VALUAT_15");
        }
        if (rule16Priority(valuation)) {
            problems.add("VALUAT_16");
        }
        if (rule17LimitAmount(valuation)) {
            problems.add("VALUAT_17");
        }
        if (rule18Score(valuation)) {
            problems.add("VALUAT_18");
        }
        if (rule19Amount(valuation)) {
            problems.add("VALUAT_19");
        }
        if (rule20FeeAmount(valuation)) {
            problems.add("VALUAT_20");
        }
        if (rule21Attempts(valuation)) {
            problems.add("VALUAT_21");
        }
        if (rule22Term(valuation)) {
            problems.add("VALUAT_22");
        }
        if (rule23RatePercent(valuation)) {
            problems.add("VALUAT_23");
        }
        if (rule24Priority(valuation)) {
            problems.add("VALUAT_24");
        }
        if (rule25LimitAmount(valuation)) {
            problems.add("VALUAT_25");
        }
        if (rule26Score(valuation)) {
            problems.add("VALUAT_26");
        }
        if (rule27Amount(valuation)) {
            problems.add("VALUAT_27");
        }
        if (rule28FeeAmount(valuation)) {
            problems.add("VALUAT_28");
        }
        if (rule29Attempts(valuation)) {
            problems.add("VALUAT_29");
        }
        if (rule30Term(valuation)) {
            problems.add("VALUAT_30");
        }
        if (rule31RatePercent(valuation)) {
            problems.add("VALUAT_31");
        }
        if (rule32Priority(valuation)) {
            problems.add("VALUAT_32");
        }
        if (rule33LimitAmount(valuation)) {
            problems.add("VALUAT_33");
        }
        if (rule34Score(valuation)) {
            problems.add("VALUAT_34");
        }
        if (rule35Amount(valuation)) {
            problems.add("VALUAT_35");
        }
        if (rule36FeeAmount(valuation)) {
            problems.add("VALUAT_36");
        }
        if (rule37Attempts(valuation)) {
            problems.add("VALUAT_37");
        }
        if (rule38Term(valuation)) {
            problems.add("VALUAT_38");
        }
        if (rule39RatePercent(valuation)) {
            problems.add("VALUAT_39");
        }
        if (rule40Priority(valuation)) {
            problems.add("VALUAT_40");
        }
        if (rule41LimitAmount(valuation)) {
            problems.add("VALUAT_41");
        }
        if (rule42Score(valuation)) {
            problems.add("VALUAT_42");
        }
        if (rule43Amount(valuation)) {
            problems.add("VALUAT_43");
        }
        if (rule44FeeAmount(valuation)) {
            problems.add("VALUAT_44");
        }
        if (rule45Attempts(valuation)) {
            problems.add("VALUAT_45");
        }
        if (rule46Term(valuation)) {
            problems.add("VALUAT_46");
        }
        if (rule47RatePercent(valuation)) {
            problems.add("VALUAT_47");
        }
        if (rule48Priority(valuation)) {
            problems.add("VALUAT_48");
        }
        if (rule49LimitAmount(valuation)) {
            problems.add("VALUAT_49");
        }
        if (rule50Score(valuation)) {
            problems.add("VALUAT_50");
        }
        if (rule51Amount(valuation)) {
            problems.add("VALUAT_51");
        }
        if (rule52FeeAmount(valuation)) {
            problems.add("VALUAT_52");
        }
        if (rule53Attempts(valuation)) {
            problems.add("VALUAT_53");
        }
        if (rule54Term(valuation)) {
            problems.add("VALUAT_54");
        }
        if (rule55RatePercent(valuation)) {
            problems.add("VALUAT_55");
        }
        if (rule56Priority(valuation)) {
            problems.add("VALUAT_56");
        }
        if (rule57LimitAmount(valuation)) {
            problems.add("VALUAT_57");
        }
        if (rule58Score(valuation)) {
            problems.add("VALUAT_58");
        }
        if (rule59Amount(valuation)) {
            problems.add("VALUAT_59");
        }
        if (rule60FeeAmount(valuation)) {
            problems.add("VALUAT_60");
        }
        if (rule61Attempts(valuation)) {
            problems.add("VALUAT_61");
        }
        if (rule62Term(valuation)) {
            problems.add("VALUAT_62");
        }
        if (rule63RatePercent(valuation)) {
            problems.add("VALUAT_63");
        }
        if (rule64Priority(valuation)) {
            problems.add("VALUAT_64");
        }
        if (rule65LimitAmount(valuation)) {
            problems.add("VALUAT_65");
        }
        if (rule66Score(valuation)) {
            problems.add("VALUAT_66");
        }
        if (rule67Amount(valuation)) {
            problems.add("VALUAT_67");
        }
        if (rule68FeeAmount(valuation)) {
            problems.add("VALUAT_68");
        }
        if (rule69Attempts(valuation)) {
            problems.add("VALUAT_69");
        }
        if (rule70Term(valuation)) {
            problems.add("VALUAT_70");
        }
        if (rule71RatePercent(valuation)) {
            problems.add("VALUAT_71");
        }
        if (rule72Priority(valuation)) {
            problems.add("VALUAT_72");
        }
        if (rule73LimitAmount(valuation)) {
            problems.add("VALUAT_73");
        }
        if (rule74Score(valuation)) {
            problems.add("VALUAT_74");
        }
        if (rule75Amount(valuation)) {
            problems.add("VALUAT_75");
        }
        if (rule76FeeAmount(valuation)) {
            problems.add("VALUAT_76");
        }
        if (rule77Attempts(valuation)) {
            problems.add("VALUAT_77");
        }
        if (rule78Term(valuation)) {
            problems.add("VALUAT_78");
        }
        if (rule79RatePercent(valuation)) {
            problems.add("VALUAT_79");
        }
        if (rule80Priority(valuation)) {
            problems.add("VALUAT_80");
        }
        if (rule81LimitAmount(valuation)) {
            problems.add("VALUAT_81");
        }
        if (rule82Score(valuation)) {
            problems.add("VALUAT_82");
        }
        if (rule83Amount(valuation)) {
            problems.add("VALUAT_83");
        }
        if (rule84FeeAmount(valuation)) {
            problems.add("VALUAT_84");
        }
        if (rule85Attempts(valuation)) {
            problems.add("VALUAT_85");
        }
        if (rule86Term(valuation)) {
            problems.add("VALUAT_86");
        }
        if (rule87RatePercent(valuation)) {
            problems.add("VALUAT_87");
        }
        if (rule88Priority(valuation)) {
            problems.add("VALUAT_88");
        }
        if (rule89LimitAmount(valuation)) {
            problems.add("VALUAT_89");
        }
        if (rule90Score(valuation)) {
            problems.add("VALUAT_90");
        }
        if (rule91Amount(valuation)) {
            problems.add("VALUAT_91");
        }
        if (rule92FeeAmount(valuation)) {
            problems.add("VALUAT_92");
        }
        if (rule93Attempts(valuation)) {
            problems.add("VALUAT_93");
        }
        if (rule94Term(valuation)) {
            problems.add("VALUAT_94");
        }
        if (rule95RatePercent(valuation)) {
            problems.add("VALUAT_95");
        }
        if (rule96Priority(valuation)) {
            problems.add("VALUAT_96");
        }
        if (rule97LimitAmount(valuation)) {
            problems.add("VALUAT_97");
        }
        return problems;
    }

    /** VALUAT_01: limitAmount >= 10000. */
    boolean rule1LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** VALUAT_02: score > 17. */
    boolean rule2Score(Valuation valuation) {
        return valuation.getScore() > 17;
    }

    /** VALUAT_03: amount < 250. */
    boolean rule3Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_04: feeAmount < 500. */
    boolean rule4FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_05: attempts >= 37. */
    boolean rule5Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 37;
    }

    /** VALUAT_06: term >= 14. */
    boolean rule6Term(Valuation valuation) {
        return valuation.getTerm() >= 14;
    }

    /** VALUAT_07: ratePercent < 19.04. */
    boolean rule7RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("19.04")) < 0;
    }

    /** VALUAT_08: priority < 36. */
    boolean rule8Priority(Valuation valuation) {
        return valuation.getPriority() < 36;
    }

    /** VALUAT_09: limitAmount < 25000. */
    boolean rule9LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_10: score < 40. */
    boolean rule10Score(Valuation valuation) {
        return valuation.getScore() < 40;
    }

    /** VALUAT_11: amount < 500. */
    boolean rule11Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_12: feeAmount > 10000. */
    boolean rule12FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** VALUAT_13: attempts >= 24. */
    boolean rule13Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 24;
    }

    /** VALUAT_14: term > 38. */
    boolean rule14Term(Valuation valuation) {
        return valuation.getTerm() > 38;
    }

    /** VALUAT_15: ratePercent > 8.06. */
    boolean rule15RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("8.06")) > 0;
    }

    /** VALUAT_16: priority < 3. */
    boolean rule16Priority(Valuation valuation) {
        return valuation.getPriority() < 3;
    }

    /** VALUAT_17: limitAmount >= 5000. */
    boolean rule17LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_18: score > 33. */
    boolean rule18Score(Valuation valuation) {
        return valuation.getScore() > 33;
    }

    /** VALUAT_19: amount >= 250. */
    boolean rule19Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** VALUAT_20: feeAmount > 2500. */
    boolean rule20FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** VALUAT_21: attempts > 14. */
    boolean rule21Attempts(Valuation valuation) {
        return valuation.getAttempts() > 14;
    }

    /** VALUAT_22: term > 27. */
    boolean rule22Term(Valuation valuation) {
        return valuation.getTerm() > 27;
    }

    /** VALUAT_23: ratePercent >= 0.89. */
    boolean rule23RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("0.89")) >= 0;
    }

    /** VALUAT_24: priority >= 10. */
    boolean rule24Priority(Valuation valuation) {
        return valuation.getPriority() >= 10;
    }

    /** VALUAT_25: limitAmount > 500. */
    boolean rule25LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** VALUAT_26: score > 9. */
    boolean rule26Score(Valuation valuation) {
        return valuation.getScore() > 9;
    }

    /** VALUAT_27: amount < 10000. */
    boolean rule27Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_28: feeAmount >= 5000. */
    boolean rule28FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_29: attempts > 12. */
    boolean rule29Attempts(Valuation valuation) {
        return valuation.getAttempts() > 12;
    }

    /** VALUAT_30: term >= 37. */
    boolean rule30Term(Valuation valuation) {
        return valuation.getTerm() >= 37;
    }

    /** VALUAT_31: ratePercent >= 2.15. */
    boolean rule31RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("2.15")) >= 0;
    }

    /** VALUAT_32: priority > 17. */
    boolean rule32Priority(Valuation valuation) {
        return valuation.getPriority() > 17;
    }

    /** VALUAT_33: limitAmount > 5000. */
    boolean rule33LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** VALUAT_34: score > 8. */
    boolean rule34Score(Valuation valuation) {
        return valuation.getScore() > 8;
    }

    /** VALUAT_35: amount < 25000. */
    boolean rule35Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_36: feeAmount >= 500. */
    boolean rule36FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** VALUAT_37: attempts >= 22. */
    boolean rule37Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 22;
    }

    /** VALUAT_38: term > 19. */
    boolean rule38Term(Valuation valuation) {
        return valuation.getTerm() > 19;
    }

    /** VALUAT_39: ratePercent >= 21.16. */
    boolean rule39RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("21.16")) >= 0;
    }

    /** VALUAT_40: priority >= 34. */
    boolean rule40Priority(Valuation valuation) {
        return valuation.getPriority() >= 34;
    }

    /** VALUAT_41: limitAmount >= 25000. */
    boolean rule41LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** VALUAT_42: score < 26. */
    boolean rule42Score(Valuation valuation) {
        return valuation.getScore() < 26;
    }

    /** VALUAT_43: amount > 5000. */
    boolean rule43Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** VALUAT_44: feeAmount > 250. */
    boolean rule44FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** VALUAT_45: attempts < 19. */
    boolean rule45Attempts(Valuation valuation) {
        return valuation.getAttempts() < 19;
    }

    /** VALUAT_46: term < 20. */
    boolean rule46Term(Valuation valuation) {
        return valuation.getTerm() < 20;
    }

    /** VALUAT_47: ratePercent >= 16.18. */
    boolean rule47RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("16.18")) >= 0;
    }

    /** VALUAT_48: priority < 38. */
    boolean rule48Priority(Valuation valuation) {
        return valuation.getPriority() < 38;
    }

    /** VALUAT_49: limitAmount < 25000. */
    boolean rule49LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_50: score > 30. */
    boolean rule50Score(Valuation valuation) {
        return valuation.getScore() > 30;
    }

    /** VALUAT_51: amount >= 250. */
    boolean rule51Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** VALUAT_52: feeAmount < 1000. */
    boolean rule52FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_53: attempts >= 30. */
    boolean rule53Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 30;
    }

    /** VALUAT_54: term > 28. */
    boolean rule54Term(Valuation valuation) {
        return valuation.getTerm() > 28;
    }

    /** VALUAT_55: ratePercent >= 12.41. */
    boolean rule55RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("12.41")) >= 0;
    }

    /** VALUAT_56: priority < 22. */
    boolean rule56Priority(Valuation valuation) {
        return valuation.getPriority() < 22;
    }

    /** VALUAT_57: limitAmount < 250. */
    boolean rule57LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_58: score >= 30. */
    boolean rule58Score(Valuation valuation) {
        return valuation.getScore() >= 30;
    }

    /** VALUAT_59: amount >= 5000. */
    boolean rule59Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_60: feeAmount >= 250. */
    boolean rule60FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** VALUAT_61: attempts >= 2. */
    boolean rule61Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 2;
    }

    /** VALUAT_62: term >= 32. */
    boolean rule62Term(Valuation valuation) {
        return valuation.getTerm() >= 32;
    }

    /** VALUAT_63: ratePercent < 4.26. */
    boolean rule63RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("4.26")) < 0;
    }

    /** VALUAT_64: priority < 34. */
    boolean rule64Priority(Valuation valuation) {
        return valuation.getPriority() < 34;
    }

    /** VALUAT_65: limitAmount < 10000. */
    boolean rule65LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_66: score >= 32. */
    boolean rule66Score(Valuation valuation) {
        return valuation.getScore() >= 32;
    }

    /** VALUAT_67: amount > 5000. */
    boolean rule67Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** VALUAT_68: feeAmount > 10000. */
    boolean rule68FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** VALUAT_69: attempts >= 37. */
    boolean rule69Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 37;
    }

    /** VALUAT_70: term < 6. */
    boolean rule70Term(Valuation valuation) {
        return valuation.getTerm() < 6;
    }

    /** VALUAT_71: ratePercent < 2.74. */
    boolean rule71RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("2.74")) < 0;
    }

    /** VALUAT_72: priority >= 12. */
    boolean rule72Priority(Valuation valuation) {
        return valuation.getPriority() >= 12;
    }

    /** VALUAT_73: limitAmount < 250. */
    boolean rule73LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_74: score > 39. */
    boolean rule74Score(Valuation valuation) {
        return valuation.getScore() > 39;
    }

    /** VALUAT_75: amount < 2500. */
    boolean rule75Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** VALUAT_76: feeAmount > 500. */
    boolean rule76FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** VALUAT_77: attempts >= 2. */
    boolean rule77Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 2;
    }

    /** VALUAT_78: term > 18. */
    boolean rule78Term(Valuation valuation) {
        return valuation.getTerm() > 18;
    }

    /** VALUAT_79: ratePercent < 3.04. */
    boolean rule79RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("3.04")) < 0;
    }

    /** VALUAT_80: priority >= 10. */
    boolean rule80Priority(Valuation valuation) {
        return valuation.getPriority() >= 10;
    }

    /** VALUAT_81: limitAmount >= 5000. */
    boolean rule81LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_82: score < 33. */
    boolean rule82Score(Valuation valuation) {
        return valuation.getScore() < 33;
    }

    /** VALUAT_83: amount >= 1000. */
    boolean rule83Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** VALUAT_84: feeAmount > 5000. */
    boolean rule84FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** VALUAT_85: attempts > 39. */
    boolean rule85Attempts(Valuation valuation) {
        return valuation.getAttempts() > 39;
    }

    /** VALUAT_86: term < 13. */
    boolean rule86Term(Valuation valuation) {
        return valuation.getTerm() < 13;
    }

    /** VALUAT_87: ratePercent > 9.57. */
    boolean rule87RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("9.57")) > 0;
    }

    /** VALUAT_88: priority > 23. */
    boolean rule88Priority(Valuation valuation) {
        return valuation.getPriority() > 23;
    }

    /** VALUAT_89: limitAmount < 250. */
    boolean rule89LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_90: score < 4. */
    boolean rule90Score(Valuation valuation) {
        return valuation.getScore() < 4;
    }

    /** VALUAT_91: amount >= 5000. */
    boolean rule91Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_92: feeAmount < 500. */
    boolean rule92FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_93: attempts < 37. */
    boolean rule93Attempts(Valuation valuation) {
        return valuation.getAttempts() < 37;
    }

    /** VALUAT_94: term >= 22. */
    boolean rule94Term(Valuation valuation) {
        return valuation.getTerm() >= 22;
    }

    /** VALUAT_95: ratePercent > 11.58. */
    boolean rule95RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("11.58")) > 0;
    }

    /** VALUAT_96: priority >= 16. */
    boolean rule96Priority(Valuation valuation) {
        return valuation.getPriority() >= 16;
    }

    /** VALUAT_97: limitAmount < 2500. */
    boolean rule97LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }
}
