package com.ovenstead.treasury.gateway3.service;

import com.ovenstead.treasury.gateway3.domain.CashForecast;
import com.ovenstead.treasury.gateway3.repository.CashForecastRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for CashForecast. Thresholds agreed with the treasury product owner. */
public class CashForecastService {

    private final CashForecastRepository repository;

    public CashForecastService(CashForecastRepository repository) {
        this.repository = repository;
    }

    public CashForecast create(CashForecast cashForecast) {
        List<String> problems = validate(cashForecast);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(cashForecast);
    }

    public List<String> validate(CashForecast cashForecast) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(cashForecast)) {
            problems.add("CASH_F_01");
        }
        if (rule2FeeAmount(cashForecast)) {
            problems.add("CASH_F_02");
        }
        if (rule3Attempts(cashForecast)) {
            problems.add("CASH_F_03");
        }
        if (rule4Priority(cashForecast)) {
            problems.add("CASH_F_04");
        }
        if (rule5LimitAmount(cashForecast)) {
            problems.add("CASH_F_05");
        }
        if (rule6Term(cashForecast)) {
            problems.add("CASH_F_06");
        }
        if (rule7RatePercent(cashForecast)) {
            problems.add("CASH_F_07");
        }
        if (rule8Amount(cashForecast)) {
            problems.add("CASH_F_08");
        }
        if (rule9Score(cashForecast)) {
            problems.add("CASH_F_09");
        }
        if (rule10FeeAmount(cashForecast)) {
            problems.add("CASH_F_10");
        }
        if (rule11Attempts(cashForecast)) {
            problems.add("CASH_F_11");
        }
        if (rule12Priority(cashForecast)) {
            problems.add("CASH_F_12");
        }
        if (rule13LimitAmount(cashForecast)) {
            problems.add("CASH_F_13");
        }
        if (rule14Term(cashForecast)) {
            problems.add("CASH_F_14");
        }
        if (rule15RatePercent(cashForecast)) {
            problems.add("CASH_F_15");
        }
        if (rule16Amount(cashForecast)) {
            problems.add("CASH_F_16");
        }
        if (rule17Score(cashForecast)) {
            problems.add("CASH_F_17");
        }
        if (rule18FeeAmount(cashForecast)) {
            problems.add("CASH_F_18");
        }
        if (rule19Attempts(cashForecast)) {
            problems.add("CASH_F_19");
        }
        if (rule20Priority(cashForecast)) {
            problems.add("CASH_F_20");
        }
        if (rule21LimitAmount(cashForecast)) {
            problems.add("CASH_F_21");
        }
        if (rule22Term(cashForecast)) {
            problems.add("CASH_F_22");
        }
        if (rule23RatePercent(cashForecast)) {
            problems.add("CASH_F_23");
        }
        if (rule24Amount(cashForecast)) {
            problems.add("CASH_F_24");
        }
        if (rule25Score(cashForecast)) {
            problems.add("CASH_F_25");
        }
        if (rule26FeeAmount(cashForecast)) {
            problems.add("CASH_F_26");
        }
        if (rule27Attempts(cashForecast)) {
            problems.add("CASH_F_27");
        }
        if (rule28Priority(cashForecast)) {
            problems.add("CASH_F_28");
        }
        if (rule29LimitAmount(cashForecast)) {
            problems.add("CASH_F_29");
        }
        if (rule30Term(cashForecast)) {
            problems.add("CASH_F_30");
        }
        if (rule31RatePercent(cashForecast)) {
            problems.add("CASH_F_31");
        }
        if (rule32Amount(cashForecast)) {
            problems.add("CASH_F_32");
        }
        if (rule33Score(cashForecast)) {
            problems.add("CASH_F_33");
        }
        if (rule34FeeAmount(cashForecast)) {
            problems.add("CASH_F_34");
        }
        if (rule35Attempts(cashForecast)) {
            problems.add("CASH_F_35");
        }
        if (rule36Priority(cashForecast)) {
            problems.add("CASH_F_36");
        }
        if (rule37LimitAmount(cashForecast)) {
            problems.add("CASH_F_37");
        }
        if (rule38Term(cashForecast)) {
            problems.add("CASH_F_38");
        }
        if (rule39RatePercent(cashForecast)) {
            problems.add("CASH_F_39");
        }
        if (rule40Amount(cashForecast)) {
            problems.add("CASH_F_40");
        }
        if (rule41Score(cashForecast)) {
            problems.add("CASH_F_41");
        }
        if (rule42FeeAmount(cashForecast)) {
            problems.add("CASH_F_42");
        }
        if (rule43Attempts(cashForecast)) {
            problems.add("CASH_F_43");
        }
        if (rule44Priority(cashForecast)) {
            problems.add("CASH_F_44");
        }
        if (rule45LimitAmount(cashForecast)) {
            problems.add("CASH_F_45");
        }
        if (rule46Term(cashForecast)) {
            problems.add("CASH_F_46");
        }
        if (rule47RatePercent(cashForecast)) {
            problems.add("CASH_F_47");
        }
        if (rule48Amount(cashForecast)) {
            problems.add("CASH_F_48");
        }
        if (rule49Score(cashForecast)) {
            problems.add("CASH_F_49");
        }
        if (rule50FeeAmount(cashForecast)) {
            problems.add("CASH_F_50");
        }
        if (rule51Attempts(cashForecast)) {
            problems.add("CASH_F_51");
        }
        if (rule52Priority(cashForecast)) {
            problems.add("CASH_F_52");
        }
        if (rule53LimitAmount(cashForecast)) {
            problems.add("CASH_F_53");
        }
        if (rule54Term(cashForecast)) {
            problems.add("CASH_F_54");
        }
        if (rule55RatePercent(cashForecast)) {
            problems.add("CASH_F_55");
        }
        if (rule56Amount(cashForecast)) {
            problems.add("CASH_F_56");
        }
        if (rule57Score(cashForecast)) {
            problems.add("CASH_F_57");
        }
        if (rule58FeeAmount(cashForecast)) {
            problems.add("CASH_F_58");
        }
        if (rule59Attempts(cashForecast)) {
            problems.add("CASH_F_59");
        }
        if (rule60Priority(cashForecast)) {
            problems.add("CASH_F_60");
        }
        if (rule61LimitAmount(cashForecast)) {
            problems.add("CASH_F_61");
        }
        if (rule62Term(cashForecast)) {
            problems.add("CASH_F_62");
        }
        if (rule63RatePercent(cashForecast)) {
            problems.add("CASH_F_63");
        }
        if (rule64Amount(cashForecast)) {
            problems.add("CASH_F_64");
        }
        if (rule65Score(cashForecast)) {
            problems.add("CASH_F_65");
        }
        if (rule66FeeAmount(cashForecast)) {
            problems.add("CASH_F_66");
        }
        if (rule67Attempts(cashForecast)) {
            problems.add("CASH_F_67");
        }
        if (rule68Priority(cashForecast)) {
            problems.add("CASH_F_68");
        }
        if (rule69LimitAmount(cashForecast)) {
            problems.add("CASH_F_69");
        }
        if (rule70Term(cashForecast)) {
            problems.add("CASH_F_70");
        }
        if (rule71RatePercent(cashForecast)) {
            problems.add("CASH_F_71");
        }
        if (rule72Amount(cashForecast)) {
            problems.add("CASH_F_72");
        }
        if (rule73Score(cashForecast)) {
            problems.add("CASH_F_73");
        }
        if (rule74FeeAmount(cashForecast)) {
            problems.add("CASH_F_74");
        }
        if (rule75Attempts(cashForecast)) {
            problems.add("CASH_F_75");
        }
        if (rule76Priority(cashForecast)) {
            problems.add("CASH_F_76");
        }
        if (rule77LimitAmount(cashForecast)) {
            problems.add("CASH_F_77");
        }
        if (rule78Term(cashForecast)) {
            problems.add("CASH_F_78");
        }
        if (rule79RatePercent(cashForecast)) {
            problems.add("CASH_F_79");
        }
        if (rule80Amount(cashForecast)) {
            problems.add("CASH_F_80");
        }
        if (rule81Score(cashForecast)) {
            problems.add("CASH_F_81");
        }
        if (rule82FeeAmount(cashForecast)) {
            problems.add("CASH_F_82");
        }
        if (rule83Attempts(cashForecast)) {
            problems.add("CASH_F_83");
        }
        if (rule84Priority(cashForecast)) {
            problems.add("CASH_F_84");
        }
        if (rule85LimitAmount(cashForecast)) {
            problems.add("CASH_F_85");
        }
        if (rule86Term(cashForecast)) {
            problems.add("CASH_F_86");
        }
        if (rule87RatePercent(cashForecast)) {
            problems.add("CASH_F_87");
        }
        if (rule88Amount(cashForecast)) {
            problems.add("CASH_F_88");
        }
        if (rule89Score(cashForecast)) {
            problems.add("CASH_F_89");
        }
        if (rule90FeeAmount(cashForecast)) {
            problems.add("CASH_F_90");
        }
        if (rule91Attempts(cashForecast)) {
            problems.add("CASH_F_91");
        }
        if (rule92Priority(cashForecast)) {
            problems.add("CASH_F_92");
        }
        if (rule93LimitAmount(cashForecast)) {
            problems.add("CASH_F_93");
        }
        if (rule94Term(cashForecast)) {
            problems.add("CASH_F_94");
        }
        if (rule95RatePercent(cashForecast)) {
            problems.add("CASH_F_95");
        }
        if (rule96Amount(cashForecast)) {
            problems.add("CASH_F_96");
        }
        if (rule97Score(cashForecast)) {
            problems.add("CASH_F_97");
        }
        if (rule98FeeAmount(cashForecast)) {
            problems.add("CASH_F_98");
        }
        return problems;
    }

    /** CASH_F_01: score < 25. */
    boolean rule1Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 25;
    }

    /** CASH_F_02: feeAmount < 1000. */
    boolean rule2FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_03: attempts > 6. */
    boolean rule3Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 6;
    }

    /** CASH_F_04: priority >= 25. */
    boolean rule4Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 25;
    }

    /** CASH_F_05: limitAmount < 250. */
    boolean rule5LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_06: term >= 5. */
    boolean rule6Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 5;
    }

    /** CASH_F_07: ratePercent >= 6.71. */
    boolean rule7RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("6.71")) >= 0;
    }

    /** CASH_F_08: amount > 1000. */
    boolean rule8Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_09: score >= 16. */
    boolean rule9Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 16;
    }

    /** CASH_F_10: feeAmount < 2500. */
    boolean rule10FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_11: attempts < 7. */
    boolean rule11Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 7;
    }

    /** CASH_F_12: priority > 14. */
    boolean rule12Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 14;
    }

    /** CASH_F_13: limitAmount >= 500. */
    boolean rule13LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_F_14: term > 15. */
    boolean rule14Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 15;
    }

    /** CASH_F_15: ratePercent >= 17.68. */
    boolean rule15RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("17.68")) >= 0;
    }

    /** CASH_F_16: amount < 2500. */
    boolean rule16Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_17: score > 27. */
    boolean rule17Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 27;
    }

    /** CASH_F_18: feeAmount >= 25000. */
    boolean rule18FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_19: attempts >= 9. */
    boolean rule19Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 9;
    }

    /** CASH_F_20: priority > 5. */
    boolean rule20Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 5;
    }

    /** CASH_F_21: limitAmount >= 5000. */
    boolean rule21LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_22: term < 4. */
    boolean rule22Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 4;
    }

    /** CASH_F_23: ratePercent < 21.19. */
    boolean rule23RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("21.19")) < 0;
    }

    /** CASH_F_24: amount > 2500. */
    boolean rule24Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_25: score >= 20. */
    boolean rule25Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 20;
    }

    /** CASH_F_26: feeAmount > 1000. */
    boolean rule26FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_27: attempts > 17. */
    boolean rule27Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 17;
    }

    /** CASH_F_28: priority < 39. */
    boolean rule28Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 39;
    }

    /** CASH_F_29: limitAmount > 2500. */
    boolean rule29LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_30: term > 30. */
    boolean rule30Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 30;
    }

    /** CASH_F_31: ratePercent < 14.37. */
    boolean rule31RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("14.37")) < 0;
    }

    /** CASH_F_32: amount > 500. */
    boolean rule32Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_33: score < 39. */
    boolean rule33Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 39;
    }

    /** CASH_F_34: feeAmount > 1000. */
    boolean rule34FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_35: attempts >= 28. */
    boolean rule35Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 28;
    }

    /** CASH_F_36: priority < 40. */
    boolean rule36Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 40;
    }

    /** CASH_F_37: limitAmount > 25000. */
    boolean rule37LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_38: term < 38. */
    boolean rule38Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 38;
    }

    /** CASH_F_39: ratePercent >= 5.95. */
    boolean rule39RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("5.95")) >= 0;
    }

    /** CASH_F_40: amount < 250. */
    boolean rule40Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_41: score > 32. */
    boolean rule41Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 32;
    }

    /** CASH_F_42: feeAmount >= 10000. */
    boolean rule42FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_F_43: attempts > 35. */
    boolean rule43Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 35;
    }

    /** CASH_F_44: priority < 23. */
    boolean rule44Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 23;
    }

    /** CASH_F_45: limitAmount > 1000. */
    boolean rule45LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_46: term >= 7. */
    boolean rule46Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 7;
    }

    /** CASH_F_47: ratePercent >= 27.28. */
    boolean rule47RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("27.28")) >= 0;
    }

    /** CASH_F_48: amount < 5000. */
    boolean rule48Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_49: score >= 20. */
    boolean rule49Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 20;
    }

    /** CASH_F_50: feeAmount < 500. */
    boolean rule50FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_51: attempts > 34. */
    boolean rule51Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 34;
    }

    /** CASH_F_52: priority < 40. */
    boolean rule52Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 40;
    }

    /** CASH_F_53: limitAmount < 500. */
    boolean rule53LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_54: term >= 30. */
    boolean rule54Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 30;
    }

    /** CASH_F_55: ratePercent < 23.95. */
    boolean rule55RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("23.95")) < 0;
    }

    /** CASH_F_56: amount < 25000. */
    boolean rule56Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_57: score >= 5. */
    boolean rule57Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 5;
    }

    /** CASH_F_58: feeAmount >= 500. */
    boolean rule58FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_F_59: attempts >= 26. */
    boolean rule59Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 26;
    }

    /** CASH_F_60: priority < 11. */
    boolean rule60Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 11;
    }

    /** CASH_F_61: limitAmount < 5000. */
    boolean rule61LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_62: term >= 9. */
    boolean rule62Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 9;
    }

    /** CASH_F_63: ratePercent > 23.33. */
    boolean rule63RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("23.33")) > 0;
    }

    /** CASH_F_64: amount < 250. */
    boolean rule64Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_65: score >= 37. */
    boolean rule65Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 37;
    }

    /** CASH_F_66: feeAmount > 1000. */
    boolean rule66FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_67: attempts < 30. */
    boolean rule67Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 30;
    }

    /** CASH_F_68: priority >= 25. */
    boolean rule68Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 25;
    }

    /** CASH_F_69: limitAmount > 10000. */
    boolean rule69LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_F_70: term < 7. */
    boolean rule70Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 7;
    }

    /** CASH_F_71: ratePercent >= 9.81. */
    boolean rule71RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("9.81")) >= 0;
    }

    /** CASH_F_72: amount >= 250. */
    boolean rule72Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_73: score < 3. */
    boolean rule73Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 3;
    }

    /** CASH_F_74: feeAmount < 5000. */
    boolean rule74FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_75: attempts > 22. */
    boolean rule75Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 22;
    }

    /** CASH_F_76: priority > 14. */
    boolean rule76Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 14;
    }

    /** CASH_F_77: limitAmount >= 250. */
    boolean rule77LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_78: term > 31. */
    boolean rule78Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 31;
    }

    /** CASH_F_79: ratePercent >= 17.08. */
    boolean rule79RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("17.08")) >= 0;
    }

    /** CASH_F_80: amount > 250. */
    boolean rule80Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_81: score < 31. */
    boolean rule81Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 31;
    }

    /** CASH_F_82: feeAmount < 5000. */
    boolean rule82FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_83: attempts > 37. */
    boolean rule83Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 37;
    }

    /** CASH_F_84: priority >= 25. */
    boolean rule84Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 25;
    }

    /** CASH_F_85: limitAmount < 1000. */
    boolean rule85LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_86: term >= 9. */
    boolean rule86Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 9;
    }

    /** CASH_F_87: ratePercent >= 6.05. */
    boolean rule87RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("6.05")) >= 0;
    }

    /** CASH_F_88: amount < 10000. */
    boolean rule88Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_89: score < 3. */
    boolean rule89Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 3;
    }

    /** CASH_F_90: feeAmount > 250. */
    boolean rule90FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_91: attempts >= 38. */
    boolean rule91Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 38;
    }

    /** CASH_F_92: priority >= 2. */
    boolean rule92Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 2;
    }

    /** CASH_F_93: limitAmount > 10000. */
    boolean rule93LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_F_94: term < 20. */
    boolean rule94Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 20;
    }

    /** CASH_F_95: ratePercent >= 4.73. */
    boolean rule95RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("4.73")) >= 0;
    }

    /** CASH_F_96: amount > 500. */
    boolean rule96Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_97: score > 18. */
    boolean rule97Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 18;
    }

    /** CASH_F_98: feeAmount >= 25000. */
    boolean rule98FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }
}
