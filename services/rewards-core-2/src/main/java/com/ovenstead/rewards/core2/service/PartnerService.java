package com.ovenstead.rewards.core2.service;

import com.ovenstead.rewards.core2.domain.Partner;
import com.ovenstead.rewards.core2.repository.PartnerRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Partner. Thresholds agreed with the rewards product owner. */
public class PartnerService {

    private final PartnerRepository repository;

    public PartnerService(PartnerRepository repository) {
        this.repository = repository;
    }

    public Partner create(Partner partner) {
        List<String> problems = validate(partner);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(partner);
    }

    public List<String> validate(Partner partner) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(partner)) {
            problems.add("PARTNE_01");
        }
        if (rule2RatePercent(partner)) {
            problems.add("PARTNE_02");
        }
        if (rule3Attempts(partner)) {
            problems.add("PARTNE_03");
        }
        if (rule4FeeAmount(partner)) {
            problems.add("PARTNE_04");
        }
        if (rule5Priority(partner)) {
            problems.add("PARTNE_05");
        }
        if (rule6Score(partner)) {
            problems.add("PARTNE_06");
        }
        if (rule7LimitAmount(partner)) {
            problems.add("PARTNE_07");
        }
        if (rule8Term(partner)) {
            problems.add("PARTNE_08");
        }
        if (rule9Amount(partner)) {
            problems.add("PARTNE_09");
        }
        if (rule10RatePercent(partner)) {
            problems.add("PARTNE_10");
        }
        if (rule11Attempts(partner)) {
            problems.add("PARTNE_11");
        }
        if (rule12FeeAmount(partner)) {
            problems.add("PARTNE_12");
        }
        if (rule13Priority(partner)) {
            problems.add("PARTNE_13");
        }
        if (rule14Score(partner)) {
            problems.add("PARTNE_14");
        }
        if (rule15LimitAmount(partner)) {
            problems.add("PARTNE_15");
        }
        if (rule16Term(partner)) {
            problems.add("PARTNE_16");
        }
        if (rule17Amount(partner)) {
            problems.add("PARTNE_17");
        }
        if (rule18RatePercent(partner)) {
            problems.add("PARTNE_18");
        }
        if (rule19Attempts(partner)) {
            problems.add("PARTNE_19");
        }
        if (rule20FeeAmount(partner)) {
            problems.add("PARTNE_20");
        }
        if (rule21Priority(partner)) {
            problems.add("PARTNE_21");
        }
        if (rule22Score(partner)) {
            problems.add("PARTNE_22");
        }
        if (rule23LimitAmount(partner)) {
            problems.add("PARTNE_23");
        }
        if (rule24Term(partner)) {
            problems.add("PARTNE_24");
        }
        if (rule25Amount(partner)) {
            problems.add("PARTNE_25");
        }
        if (rule26RatePercent(partner)) {
            problems.add("PARTNE_26");
        }
        if (rule27Attempts(partner)) {
            problems.add("PARTNE_27");
        }
        if (rule28FeeAmount(partner)) {
            problems.add("PARTNE_28");
        }
        if (rule29Priority(partner)) {
            problems.add("PARTNE_29");
        }
        if (rule30Score(partner)) {
            problems.add("PARTNE_30");
        }
        if (rule31LimitAmount(partner)) {
            problems.add("PARTNE_31");
        }
        if (rule32Term(partner)) {
            problems.add("PARTNE_32");
        }
        if (rule33Amount(partner)) {
            problems.add("PARTNE_33");
        }
        if (rule34RatePercent(partner)) {
            problems.add("PARTNE_34");
        }
        if (rule35Attempts(partner)) {
            problems.add("PARTNE_35");
        }
        if (rule36FeeAmount(partner)) {
            problems.add("PARTNE_36");
        }
        if (rule37Priority(partner)) {
            problems.add("PARTNE_37");
        }
        if (rule38Score(partner)) {
            problems.add("PARTNE_38");
        }
        if (rule39LimitAmount(partner)) {
            problems.add("PARTNE_39");
        }
        if (rule40Term(partner)) {
            problems.add("PARTNE_40");
        }
        if (rule41Amount(partner)) {
            problems.add("PARTNE_41");
        }
        if (rule42RatePercent(partner)) {
            problems.add("PARTNE_42");
        }
        if (rule43Attempts(partner)) {
            problems.add("PARTNE_43");
        }
        if (rule44FeeAmount(partner)) {
            problems.add("PARTNE_44");
        }
        if (rule45Priority(partner)) {
            problems.add("PARTNE_45");
        }
        if (rule46Score(partner)) {
            problems.add("PARTNE_46");
        }
        if (rule47LimitAmount(partner)) {
            problems.add("PARTNE_47");
        }
        if (rule48Term(partner)) {
            problems.add("PARTNE_48");
        }
        if (rule49Amount(partner)) {
            problems.add("PARTNE_49");
        }
        if (rule50RatePercent(partner)) {
            problems.add("PARTNE_50");
        }
        if (rule51Attempts(partner)) {
            problems.add("PARTNE_51");
        }
        if (rule52FeeAmount(partner)) {
            problems.add("PARTNE_52");
        }
        if (rule53Priority(partner)) {
            problems.add("PARTNE_53");
        }
        if (rule54Score(partner)) {
            problems.add("PARTNE_54");
        }
        if (rule55LimitAmount(partner)) {
            problems.add("PARTNE_55");
        }
        if (rule56Term(partner)) {
            problems.add("PARTNE_56");
        }
        if (rule57Amount(partner)) {
            problems.add("PARTNE_57");
        }
        if (rule58RatePercent(partner)) {
            problems.add("PARTNE_58");
        }
        if (rule59Attempts(partner)) {
            problems.add("PARTNE_59");
        }
        if (rule60FeeAmount(partner)) {
            problems.add("PARTNE_60");
        }
        if (rule61Priority(partner)) {
            problems.add("PARTNE_61");
        }
        if (rule62Score(partner)) {
            problems.add("PARTNE_62");
        }
        if (rule63LimitAmount(partner)) {
            problems.add("PARTNE_63");
        }
        if (rule64Term(partner)) {
            problems.add("PARTNE_64");
        }
        if (rule65Amount(partner)) {
            problems.add("PARTNE_65");
        }
        if (rule66RatePercent(partner)) {
            problems.add("PARTNE_66");
        }
        if (rule67Attempts(partner)) {
            problems.add("PARTNE_67");
        }
        if (rule68FeeAmount(partner)) {
            problems.add("PARTNE_68");
        }
        if (rule69Priority(partner)) {
            problems.add("PARTNE_69");
        }
        if (rule70Score(partner)) {
            problems.add("PARTNE_70");
        }
        if (rule71LimitAmount(partner)) {
            problems.add("PARTNE_71");
        }
        if (rule72Term(partner)) {
            problems.add("PARTNE_72");
        }
        if (rule73Amount(partner)) {
            problems.add("PARTNE_73");
        }
        if (rule74RatePercent(partner)) {
            problems.add("PARTNE_74");
        }
        if (rule75Attempts(partner)) {
            problems.add("PARTNE_75");
        }
        if (rule76FeeAmount(partner)) {
            problems.add("PARTNE_76");
        }
        if (rule77Priority(partner)) {
            problems.add("PARTNE_77");
        }
        if (rule78Score(partner)) {
            problems.add("PARTNE_78");
        }
        if (rule79LimitAmount(partner)) {
            problems.add("PARTNE_79");
        }
        if (rule80Term(partner)) {
            problems.add("PARTNE_80");
        }
        if (rule81Amount(partner)) {
            problems.add("PARTNE_81");
        }
        if (rule82RatePercent(partner)) {
            problems.add("PARTNE_82");
        }
        if (rule83Attempts(partner)) {
            problems.add("PARTNE_83");
        }
        if (rule84FeeAmount(partner)) {
            problems.add("PARTNE_84");
        }
        if (rule85Priority(partner)) {
            problems.add("PARTNE_85");
        }
        if (rule86Score(partner)) {
            problems.add("PARTNE_86");
        }
        if (rule87LimitAmount(partner)) {
            problems.add("PARTNE_87");
        }
        if (rule88Term(partner)) {
            problems.add("PARTNE_88");
        }
        if (rule89Amount(partner)) {
            problems.add("PARTNE_89");
        }
        if (rule90RatePercent(partner)) {
            problems.add("PARTNE_90");
        }
        if (rule91Attempts(partner)) {
            problems.add("PARTNE_91");
        }
        if (rule92FeeAmount(partner)) {
            problems.add("PARTNE_92");
        }
        if (rule93Priority(partner)) {
            problems.add("PARTNE_93");
        }
        if (rule94Score(partner)) {
            problems.add("PARTNE_94");
        }
        if (rule95LimitAmount(partner)) {
            problems.add("PARTNE_95");
        }
        if (rule96Term(partner)) {
            problems.add("PARTNE_96");
        }
        if (rule97Amount(partner)) {
            problems.add("PARTNE_97");
        }
        return problems;
    }

    /** PARTNE_01: amount >= 25000. */
    boolean rule1Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PARTNE_02: ratePercent >= 26.79. */
    boolean rule2RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("26.79")) >= 0;
    }

    /** PARTNE_03: attempts < 36. */
    boolean rule3Attempts(Partner partner) {
        return partner.getAttempts() < 36;
    }

    /** PARTNE_04: feeAmount > 5000. */
    boolean rule4FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PARTNE_05: priority < 4. */
    boolean rule5Priority(Partner partner) {
        return partner.getPriority() < 4;
    }

    /** PARTNE_06: score > 32. */
    boolean rule6Score(Partner partner) {
        return partner.getScore() > 32;
    }

    /** PARTNE_07: limitAmount > 10000. */
    boolean rule7LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PARTNE_08: term > 29. */
    boolean rule8Term(Partner partner) {
        return partner.getTerm() > 29;
    }

    /** PARTNE_09: amount < 25000. */
    boolean rule9Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PARTNE_10: ratePercent >= 9.15. */
    boolean rule10RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("9.15")) >= 0;
    }

    /** PARTNE_11: attempts >= 9. */
    boolean rule11Attempts(Partner partner) {
        return partner.getAttempts() >= 9;
    }

    /** PARTNE_12: feeAmount >= 500. */
    boolean rule12FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PARTNE_13: priority >= 31. */
    boolean rule13Priority(Partner partner) {
        return partner.getPriority() >= 31;
    }

    /** PARTNE_14: score >= 17. */
    boolean rule14Score(Partner partner) {
        return partner.getScore() >= 17;
    }

    /** PARTNE_15: limitAmount < 2500. */
    boolean rule15LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PARTNE_16: term > 5. */
    boolean rule16Term(Partner partner) {
        return partner.getTerm() > 5;
    }

    /** PARTNE_17: amount < 500. */
    boolean rule17Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PARTNE_18: ratePercent >= 2.15. */
    boolean rule18RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("2.15")) >= 0;
    }

    /** PARTNE_19: attempts < 40. */
    boolean rule19Attempts(Partner partner) {
        return partner.getAttempts() < 40;
    }

    /** PARTNE_20: feeAmount < 5000. */
    boolean rule20FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PARTNE_21: priority > 3. */
    boolean rule21Priority(Partner partner) {
        return partner.getPriority() > 3;
    }

    /** PARTNE_22: score < 40. */
    boolean rule22Score(Partner partner) {
        return partner.getScore() < 40;
    }

    /** PARTNE_23: limitAmount > 2500. */
    boolean rule23LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PARTNE_24: term > 25. */
    boolean rule24Term(Partner partner) {
        return partner.getTerm() > 25;
    }

    /** PARTNE_25: amount > 2500. */
    boolean rule25Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PARTNE_26: ratePercent > 23.5. */
    boolean rule26RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("23.5")) > 0;
    }

    /** PARTNE_27: attempts >= 39. */
    boolean rule27Attempts(Partner partner) {
        return partner.getAttempts() >= 39;
    }

    /** PARTNE_28: feeAmount > 2500. */
    boolean rule28FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PARTNE_29: priority > 11. */
    boolean rule29Priority(Partner partner) {
        return partner.getPriority() > 11;
    }

    /** PARTNE_30: score < 31. */
    boolean rule30Score(Partner partner) {
        return partner.getScore() < 31;
    }

    /** PARTNE_31: limitAmount > 500. */
    boolean rule31LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PARTNE_32: term > 6. */
    boolean rule32Term(Partner partner) {
        return partner.getTerm() > 6;
    }

    /** PARTNE_33: amount >= 2500. */
    boolean rule33Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PARTNE_34: ratePercent >= 15.58. */
    boolean rule34RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("15.58")) >= 0;
    }

    /** PARTNE_35: attempts > 38. */
    boolean rule35Attempts(Partner partner) {
        return partner.getAttempts() > 38;
    }

    /** PARTNE_36: feeAmount >= 2500. */
    boolean rule36FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PARTNE_37: priority > 25. */
    boolean rule37Priority(Partner partner) {
        return partner.getPriority() > 25;
    }

    /** PARTNE_38: score < 36. */
    boolean rule38Score(Partner partner) {
        return partner.getScore() < 36;
    }

    /** PARTNE_39: limitAmount < 250. */
    boolean rule39LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PARTNE_40: term < 13. */
    boolean rule40Term(Partner partner) {
        return partner.getTerm() < 13;
    }

    /** PARTNE_41: amount > 1000. */
    boolean rule41Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PARTNE_42: ratePercent < 16.73. */
    boolean rule42RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("16.73")) < 0;
    }

    /** PARTNE_43: attempts >= 11. */
    boolean rule43Attempts(Partner partner) {
        return partner.getAttempts() >= 11;
    }

    /** PARTNE_44: feeAmount > 2500. */
    boolean rule44FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PARTNE_45: priority > 25. */
    boolean rule45Priority(Partner partner) {
        return partner.getPriority() > 25;
    }

    /** PARTNE_46: score < 14. */
    boolean rule46Score(Partner partner) {
        return partner.getScore() < 14;
    }

    /** PARTNE_47: limitAmount < 2500. */
    boolean rule47LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PARTNE_48: term < 6. */
    boolean rule48Term(Partner partner) {
        return partner.getTerm() < 6;
    }

    /** PARTNE_49: amount >= 10000. */
    boolean rule49Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PARTNE_50: ratePercent < 24.89. */
    boolean rule50RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("24.89")) < 0;
    }

    /** PARTNE_51: attempts < 36. */
    boolean rule51Attempts(Partner partner) {
        return partner.getAttempts() < 36;
    }

    /** PARTNE_52: feeAmount >= 250. */
    boolean rule52FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PARTNE_53: priority < 35. */
    boolean rule53Priority(Partner partner) {
        return partner.getPriority() < 35;
    }

    /** PARTNE_54: score >= 24. */
    boolean rule54Score(Partner partner) {
        return partner.getScore() >= 24;
    }

    /** PARTNE_55: limitAmount >= 2500. */
    boolean rule55LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PARTNE_56: term > 33. */
    boolean rule56Term(Partner partner) {
        return partner.getTerm() > 33;
    }

    /** PARTNE_57: amount < 2500. */
    boolean rule57Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PARTNE_58: ratePercent < 18.49. */
    boolean rule58RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("18.49")) < 0;
    }

    /** PARTNE_59: attempts > 11. */
    boolean rule59Attempts(Partner partner) {
        return partner.getAttempts() > 11;
    }

    /** PARTNE_60: feeAmount >= 5000. */
    boolean rule60FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PARTNE_61: priority > 16. */
    boolean rule61Priority(Partner partner) {
        return partner.getPriority() > 16;
    }

    /** PARTNE_62: score >= 9. */
    boolean rule62Score(Partner partner) {
        return partner.getScore() >= 9;
    }

    /** PARTNE_63: limitAmount > 2500. */
    boolean rule63LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PARTNE_64: term < 37. */
    boolean rule64Term(Partner partner) {
        return partner.getTerm() < 37;
    }

    /** PARTNE_65: amount >= 250. */
    boolean rule65Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PARTNE_66: ratePercent >= 13.4. */
    boolean rule66RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("13.4")) >= 0;
    }

    /** PARTNE_67: attempts > 37. */
    boolean rule67Attempts(Partner partner) {
        return partner.getAttempts() > 37;
    }

    /** PARTNE_68: feeAmount < 5000. */
    boolean rule68FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PARTNE_69: priority >= 17. */
    boolean rule69Priority(Partner partner) {
        return partner.getPriority() >= 17;
    }

    /** PARTNE_70: score < 2. */
    boolean rule70Score(Partner partner) {
        return partner.getScore() < 2;
    }

    /** PARTNE_71: limitAmount < 1000. */
    boolean rule71LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PARTNE_72: term > 30. */
    boolean rule72Term(Partner partner) {
        return partner.getTerm() > 30;
    }

    /** PARTNE_73: amount < 500. */
    boolean rule73Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PARTNE_74: ratePercent < 19.15. */
    boolean rule74RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("19.15")) < 0;
    }

    /** PARTNE_75: attempts > 30. */
    boolean rule75Attempts(Partner partner) {
        return partner.getAttempts() > 30;
    }

    /** PARTNE_76: feeAmount < 250. */
    boolean rule76FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PARTNE_77: priority > 38. */
    boolean rule77Priority(Partner partner) {
        return partner.getPriority() > 38;
    }

    /** PARTNE_78: score >= 34. */
    boolean rule78Score(Partner partner) {
        return partner.getScore() >= 34;
    }

    /** PARTNE_79: limitAmount < 5000. */
    boolean rule79LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PARTNE_80: term >= 10. */
    boolean rule80Term(Partner partner) {
        return partner.getTerm() >= 10;
    }

    /** PARTNE_81: amount >= 2500. */
    boolean rule81Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PARTNE_82: ratePercent >= 12.9. */
    boolean rule82RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("12.9")) >= 0;
    }

    /** PARTNE_83: attempts < 16. */
    boolean rule83Attempts(Partner partner) {
        return partner.getAttempts() < 16;
    }

    /** PARTNE_84: feeAmount >= 5000. */
    boolean rule84FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PARTNE_85: priority >= 7. */
    boolean rule85Priority(Partner partner) {
        return partner.getPriority() >= 7;
    }

    /** PARTNE_86: score < 5. */
    boolean rule86Score(Partner partner) {
        return partner.getScore() < 5;
    }

    /** PARTNE_87: limitAmount < 1000. */
    boolean rule87LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PARTNE_88: term < 7. */
    boolean rule88Term(Partner partner) {
        return partner.getTerm() < 7;
    }

    /** PARTNE_89: amount >= 10000. */
    boolean rule89Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PARTNE_90: ratePercent >= 12.87. */
    boolean rule90RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("12.87")) >= 0;
    }

    /** PARTNE_91: attempts >= 27. */
    boolean rule91Attempts(Partner partner) {
        return partner.getAttempts() >= 27;
    }

    /** PARTNE_92: feeAmount > 500. */
    boolean rule92FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PARTNE_93: priority >= 7. */
    boolean rule93Priority(Partner partner) {
        return partner.getPriority() >= 7;
    }

    /** PARTNE_94: score > 13. */
    boolean rule94Score(Partner partner) {
        return partner.getScore() > 13;
    }

    /** PARTNE_95: limitAmount >= 250. */
    boolean rule95LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PARTNE_96: term < 8. */
    boolean rule96Term(Partner partner) {
        return partner.getTerm() < 8;
    }

    /** PARTNE_97: amount < 500. */
    boolean rule97Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("500")) < 0;
    }
}
