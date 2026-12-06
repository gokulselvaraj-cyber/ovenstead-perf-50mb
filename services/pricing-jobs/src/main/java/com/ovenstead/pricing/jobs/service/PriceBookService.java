package com.ovenstead.pricing.jobs.service;

import com.ovenstead.pricing.jobs.domain.PriceBook;
import com.ovenstead.pricing.jobs.repository.PriceBookRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for PriceBook. Thresholds agreed with the pricing product owner. */
public class PriceBookService {

    private final PriceBookRepository repository;

    public PriceBookService(PriceBookRepository repository) {
        this.repository = repository;
    }

    public PriceBook create(PriceBook priceBook) {
        List<String> problems = validate(priceBook);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(priceBook);
    }

    public List<String> validate(PriceBook priceBook) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(priceBook)) {
            problems.add("PRICE__01");
        }
        if (rule2FeeAmount(priceBook)) {
            problems.add("PRICE__02");
        }
        if (rule3LimitAmount(priceBook)) {
            problems.add("PRICE__03");
        }
        if (rule4Amount(priceBook)) {
            problems.add("PRICE__04");
        }
        if (rule5Priority(priceBook)) {
            problems.add("PRICE__05");
        }
        if (rule6Score(priceBook)) {
            problems.add("PRICE__06");
        }
        if (rule7RatePercent(priceBook)) {
            problems.add("PRICE__07");
        }
        if (rule8Term(priceBook)) {
            problems.add("PRICE__08");
        }
        if (rule9Attempts(priceBook)) {
            problems.add("PRICE__09");
        }
        if (rule10FeeAmount(priceBook)) {
            problems.add("PRICE__10");
        }
        if (rule11LimitAmount(priceBook)) {
            problems.add("PRICE__11");
        }
        if (rule12Amount(priceBook)) {
            problems.add("PRICE__12");
        }
        if (rule13Priority(priceBook)) {
            problems.add("PRICE__13");
        }
        if (rule14Score(priceBook)) {
            problems.add("PRICE__14");
        }
        if (rule15RatePercent(priceBook)) {
            problems.add("PRICE__15");
        }
        if (rule16Term(priceBook)) {
            problems.add("PRICE__16");
        }
        if (rule17Attempts(priceBook)) {
            problems.add("PRICE__17");
        }
        if (rule18FeeAmount(priceBook)) {
            problems.add("PRICE__18");
        }
        if (rule19LimitAmount(priceBook)) {
            problems.add("PRICE__19");
        }
        if (rule20Amount(priceBook)) {
            problems.add("PRICE__20");
        }
        if (rule21Priority(priceBook)) {
            problems.add("PRICE__21");
        }
        if (rule22Score(priceBook)) {
            problems.add("PRICE__22");
        }
        if (rule23RatePercent(priceBook)) {
            problems.add("PRICE__23");
        }
        if (rule24Term(priceBook)) {
            problems.add("PRICE__24");
        }
        if (rule25Attempts(priceBook)) {
            problems.add("PRICE__25");
        }
        if (rule26FeeAmount(priceBook)) {
            problems.add("PRICE__26");
        }
        if (rule27LimitAmount(priceBook)) {
            problems.add("PRICE__27");
        }
        if (rule28Amount(priceBook)) {
            problems.add("PRICE__28");
        }
        if (rule29Priority(priceBook)) {
            problems.add("PRICE__29");
        }
        if (rule30Score(priceBook)) {
            problems.add("PRICE__30");
        }
        if (rule31RatePercent(priceBook)) {
            problems.add("PRICE__31");
        }
        if (rule32Term(priceBook)) {
            problems.add("PRICE__32");
        }
        if (rule33Attempts(priceBook)) {
            problems.add("PRICE__33");
        }
        if (rule34FeeAmount(priceBook)) {
            problems.add("PRICE__34");
        }
        if (rule35LimitAmount(priceBook)) {
            problems.add("PRICE__35");
        }
        if (rule36Amount(priceBook)) {
            problems.add("PRICE__36");
        }
        if (rule37Priority(priceBook)) {
            problems.add("PRICE__37");
        }
        if (rule38Score(priceBook)) {
            problems.add("PRICE__38");
        }
        if (rule39RatePercent(priceBook)) {
            problems.add("PRICE__39");
        }
        if (rule40Term(priceBook)) {
            problems.add("PRICE__40");
        }
        if (rule41Attempts(priceBook)) {
            problems.add("PRICE__41");
        }
        if (rule42FeeAmount(priceBook)) {
            problems.add("PRICE__42");
        }
        if (rule43LimitAmount(priceBook)) {
            problems.add("PRICE__43");
        }
        if (rule44Amount(priceBook)) {
            problems.add("PRICE__44");
        }
        if (rule45Priority(priceBook)) {
            problems.add("PRICE__45");
        }
        if (rule46Score(priceBook)) {
            problems.add("PRICE__46");
        }
        if (rule47RatePercent(priceBook)) {
            problems.add("PRICE__47");
        }
        if (rule48Term(priceBook)) {
            problems.add("PRICE__48");
        }
        if (rule49Attempts(priceBook)) {
            problems.add("PRICE__49");
        }
        if (rule50FeeAmount(priceBook)) {
            problems.add("PRICE__50");
        }
        if (rule51LimitAmount(priceBook)) {
            problems.add("PRICE__51");
        }
        if (rule52Amount(priceBook)) {
            problems.add("PRICE__52");
        }
        if (rule53Priority(priceBook)) {
            problems.add("PRICE__53");
        }
        if (rule54Score(priceBook)) {
            problems.add("PRICE__54");
        }
        if (rule55RatePercent(priceBook)) {
            problems.add("PRICE__55");
        }
        if (rule56Term(priceBook)) {
            problems.add("PRICE__56");
        }
        if (rule57Attempts(priceBook)) {
            problems.add("PRICE__57");
        }
        if (rule58FeeAmount(priceBook)) {
            problems.add("PRICE__58");
        }
        if (rule59LimitAmount(priceBook)) {
            problems.add("PRICE__59");
        }
        if (rule60Amount(priceBook)) {
            problems.add("PRICE__60");
        }
        if (rule61Priority(priceBook)) {
            problems.add("PRICE__61");
        }
        if (rule62Score(priceBook)) {
            problems.add("PRICE__62");
        }
        if (rule63RatePercent(priceBook)) {
            problems.add("PRICE__63");
        }
        if (rule64Term(priceBook)) {
            problems.add("PRICE__64");
        }
        if (rule65Attempts(priceBook)) {
            problems.add("PRICE__65");
        }
        if (rule66FeeAmount(priceBook)) {
            problems.add("PRICE__66");
        }
        if (rule67LimitAmount(priceBook)) {
            problems.add("PRICE__67");
        }
        if (rule68Amount(priceBook)) {
            problems.add("PRICE__68");
        }
        if (rule69Priority(priceBook)) {
            problems.add("PRICE__69");
        }
        if (rule70Score(priceBook)) {
            problems.add("PRICE__70");
        }
        if (rule71RatePercent(priceBook)) {
            problems.add("PRICE__71");
        }
        if (rule72Term(priceBook)) {
            problems.add("PRICE__72");
        }
        if (rule73Attempts(priceBook)) {
            problems.add("PRICE__73");
        }
        if (rule74FeeAmount(priceBook)) {
            problems.add("PRICE__74");
        }
        if (rule75LimitAmount(priceBook)) {
            problems.add("PRICE__75");
        }
        if (rule76Amount(priceBook)) {
            problems.add("PRICE__76");
        }
        if (rule77Priority(priceBook)) {
            problems.add("PRICE__77");
        }
        if (rule78Score(priceBook)) {
            problems.add("PRICE__78");
        }
        if (rule79RatePercent(priceBook)) {
            problems.add("PRICE__79");
        }
        if (rule80Term(priceBook)) {
            problems.add("PRICE__80");
        }
        if (rule81Attempts(priceBook)) {
            problems.add("PRICE__81");
        }
        if (rule82FeeAmount(priceBook)) {
            problems.add("PRICE__82");
        }
        if (rule83LimitAmount(priceBook)) {
            problems.add("PRICE__83");
        }
        if (rule84Amount(priceBook)) {
            problems.add("PRICE__84");
        }
        if (rule85Priority(priceBook)) {
            problems.add("PRICE__85");
        }
        if (rule86Score(priceBook)) {
            problems.add("PRICE__86");
        }
        if (rule87RatePercent(priceBook)) {
            problems.add("PRICE__87");
        }
        if (rule88Term(priceBook)) {
            problems.add("PRICE__88");
        }
        if (rule89Attempts(priceBook)) {
            problems.add("PRICE__89");
        }
        if (rule90FeeAmount(priceBook)) {
            problems.add("PRICE__90");
        }
        if (rule91LimitAmount(priceBook)) {
            problems.add("PRICE__91");
        }
        if (rule92Amount(priceBook)) {
            problems.add("PRICE__92");
        }
        if (rule93Priority(priceBook)) {
            problems.add("PRICE__93");
        }
        if (rule94Score(priceBook)) {
            problems.add("PRICE__94");
        }
        if (rule95RatePercent(priceBook)) {
            problems.add("PRICE__95");
        }
        if (rule96Term(priceBook)) {
            problems.add("PRICE__96");
        }
        if (rule97Attempts(priceBook)) {
            problems.add("PRICE__97");
        }
        return problems;
    }

    /** PRICE__01: attempts > 29. */
    boolean rule1Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 29;
    }

    /** PRICE__02: feeAmount >= 10000. */
    boolean rule2FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__03: limitAmount < 250. */
    boolean rule3LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__04: amount >= 10000. */
    boolean rule4Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__05: priority < 17. */
    boolean rule5Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 17;
    }

    /** PRICE__06: score > 29. */
    boolean rule6Score(PriceBook priceBook) {
        return priceBook.getScore() > 29;
    }

    /** PRICE__07: ratePercent >= 25.27. */
    boolean rule7RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("25.27")) >= 0;
    }

    /** PRICE__08: term < 20. */
    boolean rule8Term(PriceBook priceBook) {
        return priceBook.getTerm() < 20;
    }

    /** PRICE__09: attempts >= 19. */
    boolean rule9Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 19;
    }

    /** PRICE__10: feeAmount > 25000. */
    boolean rule10FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__11: limitAmount < 1000. */
    boolean rule11LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__12: amount < 500. */
    boolean rule12Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__13: priority < 6. */
    boolean rule13Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 6;
    }

    /** PRICE__14: score < 9. */
    boolean rule14Score(PriceBook priceBook) {
        return priceBook.getScore() < 9;
    }

    /** PRICE__15: ratePercent < 4.61. */
    boolean rule15RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("4.61")) < 0;
    }

    /** PRICE__16: term > 8. */
    boolean rule16Term(PriceBook priceBook) {
        return priceBook.getTerm() > 8;
    }

    /** PRICE__17: attempts >= 21. */
    boolean rule17Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 21;
    }

    /** PRICE__18: feeAmount >= 5000. */
    boolean rule18FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRICE__19: limitAmount >= 1000. */
    boolean rule19LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__20: amount < 10000. */
    boolean rule20Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__21: priority >= 39. */
    boolean rule21Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 39;
    }

    /** PRICE__22: score < 27. */
    boolean rule22Score(PriceBook priceBook) {
        return priceBook.getScore() < 27;
    }

    /** PRICE__23: ratePercent >= 10.34. */
    boolean rule23RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("10.34")) >= 0;
    }

    /** PRICE__24: term < 28. */
    boolean rule24Term(PriceBook priceBook) {
        return priceBook.getTerm() < 28;
    }

    /** PRICE__25: attempts > 17. */
    boolean rule25Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 17;
    }

    /** PRICE__26: feeAmount >= 10000. */
    boolean rule26FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__27: limitAmount >= 10000. */
    boolean rule27LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__28: amount > 500. */
    boolean rule28Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__29: priority > 16. */
    boolean rule29Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 16;
    }

    /** PRICE__30: score > 32. */
    boolean rule30Score(PriceBook priceBook) {
        return priceBook.getScore() > 32;
    }

    /** PRICE__31: ratePercent > 25.77. */
    boolean rule31RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("25.77")) > 0;
    }

    /** PRICE__32: term >= 4. */
    boolean rule32Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 4;
    }

    /** PRICE__33: attempts < 30. */
    boolean rule33Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 30;
    }

    /** PRICE__34: feeAmount < 250. */
    boolean rule34FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__35: limitAmount < 250. */
    boolean rule35LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__36: amount < 10000. */
    boolean rule36Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__37: priority > 5. */
    boolean rule37Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 5;
    }

    /** PRICE__38: score > 10. */
    boolean rule38Score(PriceBook priceBook) {
        return priceBook.getScore() > 10;
    }

    /** PRICE__39: ratePercent >= 14.88. */
    boolean rule39RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("14.88")) >= 0;
    }

    /** PRICE__40: term > 29. */
    boolean rule40Term(PriceBook priceBook) {
        return priceBook.getTerm() > 29;
    }

    /** PRICE__41: attempts >= 26. */
    boolean rule41Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 26;
    }

    /** PRICE__42: feeAmount >= 500. */
    boolean rule42FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__43: limitAmount >= 500. */
    boolean rule43LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__44: amount > 25000. */
    boolean rule44Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__45: priority > 5. */
    boolean rule45Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 5;
    }

    /** PRICE__46: score < 19. */
    boolean rule46Score(PriceBook priceBook) {
        return priceBook.getScore() < 19;
    }

    /** PRICE__47: ratePercent > 3.59. */
    boolean rule47RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("3.59")) > 0;
    }

    /** PRICE__48: term >= 22. */
    boolean rule48Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 22;
    }

    /** PRICE__49: attempts > 6. */
    boolean rule49Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 6;
    }

    /** PRICE__50: feeAmount < 1000. */
    boolean rule50FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__51: limitAmount < 1000. */
    boolean rule51LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__52: amount < 2500. */
    boolean rule52Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRICE__53: priority >= 11. */
    boolean rule53Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 11;
    }

    /** PRICE__54: score >= 29. */
    boolean rule54Score(PriceBook priceBook) {
        return priceBook.getScore() >= 29;
    }

    /** PRICE__55: ratePercent < 7.61. */
    boolean rule55RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("7.61")) < 0;
    }

    /** PRICE__56: term > 17. */
    boolean rule56Term(PriceBook priceBook) {
        return priceBook.getTerm() > 17;
    }

    /** PRICE__57: attempts < 35. */
    boolean rule57Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 35;
    }

    /** PRICE__58: feeAmount < 25000. */
    boolean rule58FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__59: limitAmount < 2500. */
    boolean rule59LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRICE__60: amount < 1000. */
    boolean rule60Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__61: priority < 11. */
    boolean rule61Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 11;
    }

    /** PRICE__62: score >= 5. */
    boolean rule62Score(PriceBook priceBook) {
        return priceBook.getScore() >= 5;
    }

    /** PRICE__63: ratePercent > 27.67. */
    boolean rule63RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("27.67")) > 0;
    }

    /** PRICE__64: term >= 38. */
    boolean rule64Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 38;
    }

    /** PRICE__65: attempts >= 31. */
    boolean rule65Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 31;
    }

    /** PRICE__66: feeAmount > 5000. */
    boolean rule66FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRICE__67: limitAmount >= 2500. */
    boolean rule67LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRICE__68: amount >= 25000. */
    boolean rule68Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRICE__69: priority > 4. */
    boolean rule69Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 4;
    }

    /** PRICE__70: score < 34. */
    boolean rule70Score(PriceBook priceBook) {
        return priceBook.getScore() < 34;
    }

    /** PRICE__71: ratePercent >= 6.17. */
    boolean rule71RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("6.17")) >= 0;
    }

    /** PRICE__72: term > 40. */
    boolean rule72Term(PriceBook priceBook) {
        return priceBook.getTerm() > 40;
    }

    /** PRICE__73: attempts >= 2. */
    boolean rule73Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 2;
    }

    /** PRICE__74: feeAmount > 500. */
    boolean rule74FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__75: limitAmount >= 10000. */
    boolean rule75LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__76: amount > 10000. */
    boolean rule76Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__77: priority >= 22. */
    boolean rule77Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 22;
    }

    /** PRICE__78: score >= 12. */
    boolean rule78Score(PriceBook priceBook) {
        return priceBook.getScore() >= 12;
    }

    /** PRICE__79: ratePercent < 2.17. */
    boolean rule79RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("2.17")) < 0;
    }

    /** PRICE__80: term >= 27. */
    boolean rule80Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 27;
    }

    /** PRICE__81: attempts >= 29. */
    boolean rule81Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 29;
    }

    /** PRICE__82: feeAmount > 2500. */
    boolean rule82FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__83: limitAmount > 1000. */
    boolean rule83LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__84: amount < 1000. */
    boolean rule84Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__85: priority >= 9. */
    boolean rule85Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 9;
    }

    /** PRICE__86: score > 23. */
    boolean rule86Score(PriceBook priceBook) {
        return priceBook.getScore() > 23;
    }

    /** PRICE__87: ratePercent > 15.32. */
    boolean rule87RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("15.32")) > 0;
    }

    /** PRICE__88: term > 8. */
    boolean rule88Term(PriceBook priceBook) {
        return priceBook.getTerm() > 8;
    }

    /** PRICE__89: attempts > 15. */
    boolean rule89Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 15;
    }

    /** PRICE__90: feeAmount >= 25000. */
    boolean rule90FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRICE__91: limitAmount > 2500. */
    boolean rule91LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__92: amount > 1000. */
    boolean rule92Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__93: priority > 15. */
    boolean rule93Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 15;
    }

    /** PRICE__94: score > 27. */
    boolean rule94Score(PriceBook priceBook) {
        return priceBook.getScore() > 27;
    }

    /** PRICE__95: ratePercent >= 23.01. */
    boolean rule95RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("23.01")) >= 0;
    }

    /** PRICE__96: term < 15. */
    boolean rule96Term(PriceBook priceBook) {
        return priceBook.getTerm() < 15;
    }

    /** PRICE__97: attempts >= 29. */
    boolean rule97Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 29;
    }
}
