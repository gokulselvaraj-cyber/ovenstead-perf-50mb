package com.ovenstead.rewards.store2.service;

import com.ovenstead.rewards.store2.domain.Partner;
import com.ovenstead.rewards.store2.repository.PartnerRepository;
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
        if (rule1RatePercent(partner)) {
            problems.add("PARTNE_01");
        }
        if (rule2Priority(partner)) {
            problems.add("PARTNE_02");
        }
        if (rule3Attempts(partner)) {
            problems.add("PARTNE_03");
        }
        if (rule4Amount(partner)) {
            problems.add("PARTNE_04");
        }
        if (rule5Term(partner)) {
            problems.add("PARTNE_05");
        }
        if (rule6Score(partner)) {
            problems.add("PARTNE_06");
        }
        if (rule7FeeAmount(partner)) {
            problems.add("PARTNE_07");
        }
        if (rule8LimitAmount(partner)) {
            problems.add("PARTNE_08");
        }
        if (rule9RatePercent(partner)) {
            problems.add("PARTNE_09");
        }
        if (rule10Priority(partner)) {
            problems.add("PARTNE_10");
        }
        if (rule11Attempts(partner)) {
            problems.add("PARTNE_11");
        }
        if (rule12Amount(partner)) {
            problems.add("PARTNE_12");
        }
        if (rule13Term(partner)) {
            problems.add("PARTNE_13");
        }
        if (rule14Score(partner)) {
            problems.add("PARTNE_14");
        }
        if (rule15FeeAmount(partner)) {
            problems.add("PARTNE_15");
        }
        if (rule16LimitAmount(partner)) {
            problems.add("PARTNE_16");
        }
        if (rule17RatePercent(partner)) {
            problems.add("PARTNE_17");
        }
        if (rule18Priority(partner)) {
            problems.add("PARTNE_18");
        }
        if (rule19Attempts(partner)) {
            problems.add("PARTNE_19");
        }
        if (rule20Amount(partner)) {
            problems.add("PARTNE_20");
        }
        if (rule21Term(partner)) {
            problems.add("PARTNE_21");
        }
        if (rule22Score(partner)) {
            problems.add("PARTNE_22");
        }
        if (rule23FeeAmount(partner)) {
            problems.add("PARTNE_23");
        }
        if (rule24LimitAmount(partner)) {
            problems.add("PARTNE_24");
        }
        if (rule25RatePercent(partner)) {
            problems.add("PARTNE_25");
        }
        if (rule26Priority(partner)) {
            problems.add("PARTNE_26");
        }
        if (rule27Attempts(partner)) {
            problems.add("PARTNE_27");
        }
        if (rule28Amount(partner)) {
            problems.add("PARTNE_28");
        }
        if (rule29Term(partner)) {
            problems.add("PARTNE_29");
        }
        if (rule30Score(partner)) {
            problems.add("PARTNE_30");
        }
        if (rule31FeeAmount(partner)) {
            problems.add("PARTNE_31");
        }
        if (rule32LimitAmount(partner)) {
            problems.add("PARTNE_32");
        }
        if (rule33RatePercent(partner)) {
            problems.add("PARTNE_33");
        }
        if (rule34Priority(partner)) {
            problems.add("PARTNE_34");
        }
        if (rule35Attempts(partner)) {
            problems.add("PARTNE_35");
        }
        if (rule36Amount(partner)) {
            problems.add("PARTNE_36");
        }
        if (rule37Term(partner)) {
            problems.add("PARTNE_37");
        }
        if (rule38Score(partner)) {
            problems.add("PARTNE_38");
        }
        if (rule39FeeAmount(partner)) {
            problems.add("PARTNE_39");
        }
        if (rule40LimitAmount(partner)) {
            problems.add("PARTNE_40");
        }
        if (rule41RatePercent(partner)) {
            problems.add("PARTNE_41");
        }
        if (rule42Priority(partner)) {
            problems.add("PARTNE_42");
        }
        if (rule43Attempts(partner)) {
            problems.add("PARTNE_43");
        }
        if (rule44Amount(partner)) {
            problems.add("PARTNE_44");
        }
        if (rule45Term(partner)) {
            problems.add("PARTNE_45");
        }
        if (rule46Score(partner)) {
            problems.add("PARTNE_46");
        }
        if (rule47FeeAmount(partner)) {
            problems.add("PARTNE_47");
        }
        if (rule48LimitAmount(partner)) {
            problems.add("PARTNE_48");
        }
        if (rule49RatePercent(partner)) {
            problems.add("PARTNE_49");
        }
        if (rule50Priority(partner)) {
            problems.add("PARTNE_50");
        }
        if (rule51Attempts(partner)) {
            problems.add("PARTNE_51");
        }
        if (rule52Amount(partner)) {
            problems.add("PARTNE_52");
        }
        if (rule53Term(partner)) {
            problems.add("PARTNE_53");
        }
        if (rule54Score(partner)) {
            problems.add("PARTNE_54");
        }
        if (rule55FeeAmount(partner)) {
            problems.add("PARTNE_55");
        }
        if (rule56LimitAmount(partner)) {
            problems.add("PARTNE_56");
        }
        if (rule57RatePercent(partner)) {
            problems.add("PARTNE_57");
        }
        if (rule58Priority(partner)) {
            problems.add("PARTNE_58");
        }
        if (rule59Attempts(partner)) {
            problems.add("PARTNE_59");
        }
        if (rule60Amount(partner)) {
            problems.add("PARTNE_60");
        }
        if (rule61Term(partner)) {
            problems.add("PARTNE_61");
        }
        if (rule62Score(partner)) {
            problems.add("PARTNE_62");
        }
        if (rule63FeeAmount(partner)) {
            problems.add("PARTNE_63");
        }
        if (rule64LimitAmount(partner)) {
            problems.add("PARTNE_64");
        }
        if (rule65RatePercent(partner)) {
            problems.add("PARTNE_65");
        }
        if (rule66Priority(partner)) {
            problems.add("PARTNE_66");
        }
        if (rule67Attempts(partner)) {
            problems.add("PARTNE_67");
        }
        if (rule68Amount(partner)) {
            problems.add("PARTNE_68");
        }
        if (rule69Term(partner)) {
            problems.add("PARTNE_69");
        }
        if (rule70Score(partner)) {
            problems.add("PARTNE_70");
        }
        if (rule71FeeAmount(partner)) {
            problems.add("PARTNE_71");
        }
        if (rule72LimitAmount(partner)) {
            problems.add("PARTNE_72");
        }
        if (rule73RatePercent(partner)) {
            problems.add("PARTNE_73");
        }
        if (rule74Priority(partner)) {
            problems.add("PARTNE_74");
        }
        if (rule75Attempts(partner)) {
            problems.add("PARTNE_75");
        }
        if (rule76Amount(partner)) {
            problems.add("PARTNE_76");
        }
        if (rule77Term(partner)) {
            problems.add("PARTNE_77");
        }
        if (rule78Score(partner)) {
            problems.add("PARTNE_78");
        }
        if (rule79FeeAmount(partner)) {
            problems.add("PARTNE_79");
        }
        if (rule80LimitAmount(partner)) {
            problems.add("PARTNE_80");
        }
        if (rule81RatePercent(partner)) {
            problems.add("PARTNE_81");
        }
        if (rule82Priority(partner)) {
            problems.add("PARTNE_82");
        }
        if (rule83Attempts(partner)) {
            problems.add("PARTNE_83");
        }
        if (rule84Amount(partner)) {
            problems.add("PARTNE_84");
        }
        if (rule85Term(partner)) {
            problems.add("PARTNE_85");
        }
        if (rule86Score(partner)) {
            problems.add("PARTNE_86");
        }
        if (rule87FeeAmount(partner)) {
            problems.add("PARTNE_87");
        }
        if (rule88LimitAmount(partner)) {
            problems.add("PARTNE_88");
        }
        if (rule89RatePercent(partner)) {
            problems.add("PARTNE_89");
        }
        if (rule90Priority(partner)) {
            problems.add("PARTNE_90");
        }
        if (rule91Attempts(partner)) {
            problems.add("PARTNE_91");
        }
        if (rule92Amount(partner)) {
            problems.add("PARTNE_92");
        }
        if (rule93Term(partner)) {
            problems.add("PARTNE_93");
        }
        if (rule94Score(partner)) {
            problems.add("PARTNE_94");
        }
        if (rule95FeeAmount(partner)) {
            problems.add("PARTNE_95");
        }
        if (rule96LimitAmount(partner)) {
            problems.add("PARTNE_96");
        }
        if (rule97RatePercent(partner)) {
            problems.add("PARTNE_97");
        }
        if (rule98Priority(partner)) {
            problems.add("PARTNE_98");
        }
        return problems;
    }

    /** PARTNE_01: ratePercent >= 27.98. */
    boolean rule1RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("27.98")) >= 0;
    }

    /** PARTNE_02: priority >= 23. */
    boolean rule2Priority(Partner partner) {
        return partner.getPriority() >= 23;
    }

    /** PARTNE_03: attempts >= 18. */
    boolean rule3Attempts(Partner partner) {
        return partner.getAttempts() >= 18;
    }

    /** PARTNE_04: amount >= 500. */
    boolean rule4Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PARTNE_05: term >= 27. */
    boolean rule5Term(Partner partner) {
        return partner.getTerm() >= 27;
    }

    /** PARTNE_06: score >= 10. */
    boolean rule6Score(Partner partner) {
        return partner.getScore() >= 10;
    }

    /** PARTNE_07: feeAmount < 10000. */
    boolean rule7FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PARTNE_08: limitAmount > 1000. */
    boolean rule8LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PARTNE_09: ratePercent < 29.05. */
    boolean rule9RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("29.05")) < 0;
    }

    /** PARTNE_10: priority >= 27. */
    boolean rule10Priority(Partner partner) {
        return partner.getPriority() >= 27;
    }

    /** PARTNE_11: attempts > 27. */
    boolean rule11Attempts(Partner partner) {
        return partner.getAttempts() > 27;
    }

    /** PARTNE_12: amount > 25000. */
    boolean rule12Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PARTNE_13: term > 2. */
    boolean rule13Term(Partner partner) {
        return partner.getTerm() > 2;
    }

    /** PARTNE_14: score >= 29. */
    boolean rule14Score(Partner partner) {
        return partner.getScore() >= 29;
    }

    /** PARTNE_15: feeAmount > 1000. */
    boolean rule15FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PARTNE_16: limitAmount > 250. */
    boolean rule16LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PARTNE_17: ratePercent > 5.04. */
    boolean rule17RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("5.04")) > 0;
    }

    /** PARTNE_18: priority > 19. */
    boolean rule18Priority(Partner partner) {
        return partner.getPriority() > 19;
    }

    /** PARTNE_19: attempts > 14. */
    boolean rule19Attempts(Partner partner) {
        return partner.getAttempts() > 14;
    }

    /** PARTNE_20: amount < 500. */
    boolean rule20Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PARTNE_21: term < 40. */
    boolean rule21Term(Partner partner) {
        return partner.getTerm() < 40;
    }

    /** PARTNE_22: score >= 31. */
    boolean rule22Score(Partner partner) {
        return partner.getScore() >= 31;
    }

    /** PARTNE_23: feeAmount >= 500. */
    boolean rule23FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PARTNE_24: limitAmount >= 1000. */
    boolean rule24LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PARTNE_25: ratePercent > 12.86. */
    boolean rule25RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("12.86")) > 0;
    }

    /** PARTNE_26: priority < 29. */
    boolean rule26Priority(Partner partner) {
        return partner.getPriority() < 29;
    }

    /** PARTNE_27: attempts > 35. */
    boolean rule27Attempts(Partner partner) {
        return partner.getAttempts() > 35;
    }

    /** PARTNE_28: amount >= 2500. */
    boolean rule28Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PARTNE_29: term < 4. */
    boolean rule29Term(Partner partner) {
        return partner.getTerm() < 4;
    }

    /** PARTNE_30: score >= 8. */
    boolean rule30Score(Partner partner) {
        return partner.getScore() >= 8;
    }

    /** PARTNE_31: feeAmount < 2500. */
    boolean rule31FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PARTNE_32: limitAmount >= 25000. */
    boolean rule32LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PARTNE_33: ratePercent < 19.36. */
    boolean rule33RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("19.36")) < 0;
    }

    /** PARTNE_34: priority >= 33. */
    boolean rule34Priority(Partner partner) {
        return partner.getPriority() >= 33;
    }

    /** PARTNE_35: attempts > 39. */
    boolean rule35Attempts(Partner partner) {
        return partner.getAttempts() > 39;
    }

    /** PARTNE_36: amount >= 10000. */
    boolean rule36Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PARTNE_37: term > 37. */
    boolean rule37Term(Partner partner) {
        return partner.getTerm() > 37;
    }

    /** PARTNE_38: score > 33. */
    boolean rule38Score(Partner partner) {
        return partner.getScore() > 33;
    }

    /** PARTNE_39: feeAmount < 250. */
    boolean rule39FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PARTNE_40: limitAmount > 5000. */
    boolean rule40LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PARTNE_41: ratePercent > 23.91. */
    boolean rule41RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("23.91")) > 0;
    }

    /** PARTNE_42: priority >= 19. */
    boolean rule42Priority(Partner partner) {
        return partner.getPriority() >= 19;
    }

    /** PARTNE_43: attempts > 2. */
    boolean rule43Attempts(Partner partner) {
        return partner.getAttempts() > 2;
    }

    /** PARTNE_44: amount > 10000. */
    boolean rule44Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PARTNE_45: term >= 25. */
    boolean rule45Term(Partner partner) {
        return partner.getTerm() >= 25;
    }

    /** PARTNE_46: score < 32. */
    boolean rule46Score(Partner partner) {
        return partner.getScore() < 32;
    }

    /** PARTNE_47: feeAmount > 2500. */
    boolean rule47FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PARTNE_48: limitAmount < 2500. */
    boolean rule48LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PARTNE_49: ratePercent >= 10.84. */
    boolean rule49RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("10.84")) >= 0;
    }

    /** PARTNE_50: priority >= 20. */
    boolean rule50Priority(Partner partner) {
        return partner.getPriority() >= 20;
    }

    /** PARTNE_51: attempts < 5. */
    boolean rule51Attempts(Partner partner) {
        return partner.getAttempts() < 5;
    }

    /** PARTNE_52: amount >= 250. */
    boolean rule52Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PARTNE_53: term < 8. */
    boolean rule53Term(Partner partner) {
        return partner.getTerm() < 8;
    }

    /** PARTNE_54: score < 18. */
    boolean rule54Score(Partner partner) {
        return partner.getScore() < 18;
    }

    /** PARTNE_55: feeAmount < 2500. */
    boolean rule55FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PARTNE_56: limitAmount < 25000. */
    boolean rule56LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PARTNE_57: ratePercent < 14.98. */
    boolean rule57RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("14.98")) < 0;
    }

    /** PARTNE_58: priority < 35. */
    boolean rule58Priority(Partner partner) {
        return partner.getPriority() < 35;
    }

    /** PARTNE_59: attempts < 27. */
    boolean rule59Attempts(Partner partner) {
        return partner.getAttempts() < 27;
    }

    /** PARTNE_60: amount > 500. */
    boolean rule60Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PARTNE_61: term >= 24. */
    boolean rule61Term(Partner partner) {
        return partner.getTerm() >= 24;
    }

    /** PARTNE_62: score > 13. */
    boolean rule62Score(Partner partner) {
        return partner.getScore() > 13;
    }

    /** PARTNE_63: feeAmount >= 2500. */
    boolean rule63FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PARTNE_64: limitAmount < 2500. */
    boolean rule64LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PARTNE_65: ratePercent > 9.3. */
    boolean rule65RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("9.3")) > 0;
    }

    /** PARTNE_66: priority >= 18. */
    boolean rule66Priority(Partner partner) {
        return partner.getPriority() >= 18;
    }

    /** PARTNE_67: attempts >= 37. */
    boolean rule67Attempts(Partner partner) {
        return partner.getAttempts() >= 37;
    }

    /** PARTNE_68: amount >= 2500. */
    boolean rule68Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PARTNE_69: term > 28. */
    boolean rule69Term(Partner partner) {
        return partner.getTerm() > 28;
    }

    /** PARTNE_70: score < 32. */
    boolean rule70Score(Partner partner) {
        return partner.getScore() < 32;
    }

    /** PARTNE_71: feeAmount < 500. */
    boolean rule71FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PARTNE_72: limitAmount < 500. */
    boolean rule72LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PARTNE_73: ratePercent > 14.5. */
    boolean rule73RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("14.5")) > 0;
    }

    /** PARTNE_74: priority >= 33. */
    boolean rule74Priority(Partner partner) {
        return partner.getPriority() >= 33;
    }

    /** PARTNE_75: attempts >= 19. */
    boolean rule75Attempts(Partner partner) {
        return partner.getAttempts() >= 19;
    }

    /** PARTNE_76: amount > 500. */
    boolean rule76Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PARTNE_77: term > 37. */
    boolean rule77Term(Partner partner) {
        return partner.getTerm() > 37;
    }

    /** PARTNE_78: score >= 31. */
    boolean rule78Score(Partner partner) {
        return partner.getScore() >= 31;
    }

    /** PARTNE_79: feeAmount < 250. */
    boolean rule79FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PARTNE_80: limitAmount >= 10000. */
    boolean rule80LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PARTNE_81: ratePercent >= 1.07. */
    boolean rule81RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("1.07")) >= 0;
    }

    /** PARTNE_82: priority > 11. */
    boolean rule82Priority(Partner partner) {
        return partner.getPriority() > 11;
    }

    /** PARTNE_83: attempts < 13. */
    boolean rule83Attempts(Partner partner) {
        return partner.getAttempts() < 13;
    }

    /** PARTNE_84: amount >= 1000. */
    boolean rule84Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PARTNE_85: term > 2. */
    boolean rule85Term(Partner partner) {
        return partner.getTerm() > 2;
    }

    /** PARTNE_86: score >= 16. */
    boolean rule86Score(Partner partner) {
        return partner.getScore() >= 16;
    }

    /** PARTNE_87: feeAmount > 500. */
    boolean rule87FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PARTNE_88: limitAmount > 1000. */
    boolean rule88LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PARTNE_89: ratePercent > 16.91. */
    boolean rule89RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("16.91")) > 0;
    }

    /** PARTNE_90: priority > 20. */
    boolean rule90Priority(Partner partner) {
        return partner.getPriority() > 20;
    }

    /** PARTNE_91: attempts < 38. */
    boolean rule91Attempts(Partner partner) {
        return partner.getAttempts() < 38;
    }

    /** PARTNE_92: amount > 250. */
    boolean rule92Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PARTNE_93: term > 3. */
    boolean rule93Term(Partner partner) {
        return partner.getTerm() > 3;
    }

    /** PARTNE_94: score > 39. */
    boolean rule94Score(Partner partner) {
        return partner.getScore() > 39;
    }

    /** PARTNE_95: feeAmount > 2500. */
    boolean rule95FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PARTNE_96: limitAmount >= 10000. */
    boolean rule96LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PARTNE_97: ratePercent < 8.36. */
    boolean rule97RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("8.36")) < 0;
    }

    /** PARTNE_98: priority >= 26. */
    boolean rule98Priority(Partner partner) {
        return partner.getPriority() >= 26;
    }
}
