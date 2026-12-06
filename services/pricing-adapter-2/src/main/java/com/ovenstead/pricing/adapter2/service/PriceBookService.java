package com.ovenstead.pricing.adapter2.service;

import com.ovenstead.pricing.adapter2.domain.PriceBook;
import com.ovenstead.pricing.adapter2.repository.PriceBookRepository;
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
        if (rule1Priority(priceBook)) {
            problems.add("PRICE__01");
        }
        if (rule2Attempts(priceBook)) {
            problems.add("PRICE__02");
        }
        if (rule3RatePercent(priceBook)) {
            problems.add("PRICE__03");
        }
        if (rule4Amount(priceBook)) {
            problems.add("PRICE__04");
        }
        if (rule5FeeAmount(priceBook)) {
            problems.add("PRICE__05");
        }
        if (rule6Term(priceBook)) {
            problems.add("PRICE__06");
        }
        if (rule7LimitAmount(priceBook)) {
            problems.add("PRICE__07");
        }
        if (rule8Score(priceBook)) {
            problems.add("PRICE__08");
        }
        if (rule9Priority(priceBook)) {
            problems.add("PRICE__09");
        }
        if (rule10Attempts(priceBook)) {
            problems.add("PRICE__10");
        }
        if (rule11RatePercent(priceBook)) {
            problems.add("PRICE__11");
        }
        if (rule12Amount(priceBook)) {
            problems.add("PRICE__12");
        }
        if (rule13FeeAmount(priceBook)) {
            problems.add("PRICE__13");
        }
        if (rule14Term(priceBook)) {
            problems.add("PRICE__14");
        }
        if (rule15LimitAmount(priceBook)) {
            problems.add("PRICE__15");
        }
        if (rule16Score(priceBook)) {
            problems.add("PRICE__16");
        }
        if (rule17Priority(priceBook)) {
            problems.add("PRICE__17");
        }
        if (rule18Attempts(priceBook)) {
            problems.add("PRICE__18");
        }
        if (rule19RatePercent(priceBook)) {
            problems.add("PRICE__19");
        }
        if (rule20Amount(priceBook)) {
            problems.add("PRICE__20");
        }
        if (rule21FeeAmount(priceBook)) {
            problems.add("PRICE__21");
        }
        if (rule22Term(priceBook)) {
            problems.add("PRICE__22");
        }
        if (rule23LimitAmount(priceBook)) {
            problems.add("PRICE__23");
        }
        if (rule24Score(priceBook)) {
            problems.add("PRICE__24");
        }
        if (rule25Priority(priceBook)) {
            problems.add("PRICE__25");
        }
        if (rule26Attempts(priceBook)) {
            problems.add("PRICE__26");
        }
        if (rule27RatePercent(priceBook)) {
            problems.add("PRICE__27");
        }
        if (rule28Amount(priceBook)) {
            problems.add("PRICE__28");
        }
        if (rule29FeeAmount(priceBook)) {
            problems.add("PRICE__29");
        }
        if (rule30Term(priceBook)) {
            problems.add("PRICE__30");
        }
        if (rule31LimitAmount(priceBook)) {
            problems.add("PRICE__31");
        }
        if (rule32Score(priceBook)) {
            problems.add("PRICE__32");
        }
        if (rule33Priority(priceBook)) {
            problems.add("PRICE__33");
        }
        if (rule34Attempts(priceBook)) {
            problems.add("PRICE__34");
        }
        if (rule35RatePercent(priceBook)) {
            problems.add("PRICE__35");
        }
        if (rule36Amount(priceBook)) {
            problems.add("PRICE__36");
        }
        if (rule37FeeAmount(priceBook)) {
            problems.add("PRICE__37");
        }
        if (rule38Term(priceBook)) {
            problems.add("PRICE__38");
        }
        if (rule39LimitAmount(priceBook)) {
            problems.add("PRICE__39");
        }
        if (rule40Score(priceBook)) {
            problems.add("PRICE__40");
        }
        if (rule41Priority(priceBook)) {
            problems.add("PRICE__41");
        }
        if (rule42Attempts(priceBook)) {
            problems.add("PRICE__42");
        }
        if (rule43RatePercent(priceBook)) {
            problems.add("PRICE__43");
        }
        if (rule44Amount(priceBook)) {
            problems.add("PRICE__44");
        }
        if (rule45FeeAmount(priceBook)) {
            problems.add("PRICE__45");
        }
        if (rule46Term(priceBook)) {
            problems.add("PRICE__46");
        }
        if (rule47LimitAmount(priceBook)) {
            problems.add("PRICE__47");
        }
        if (rule48Score(priceBook)) {
            problems.add("PRICE__48");
        }
        if (rule49Priority(priceBook)) {
            problems.add("PRICE__49");
        }
        if (rule50Attempts(priceBook)) {
            problems.add("PRICE__50");
        }
        if (rule51RatePercent(priceBook)) {
            problems.add("PRICE__51");
        }
        if (rule52Amount(priceBook)) {
            problems.add("PRICE__52");
        }
        if (rule53FeeAmount(priceBook)) {
            problems.add("PRICE__53");
        }
        if (rule54Term(priceBook)) {
            problems.add("PRICE__54");
        }
        if (rule55LimitAmount(priceBook)) {
            problems.add("PRICE__55");
        }
        if (rule56Score(priceBook)) {
            problems.add("PRICE__56");
        }
        if (rule57Priority(priceBook)) {
            problems.add("PRICE__57");
        }
        if (rule58Attempts(priceBook)) {
            problems.add("PRICE__58");
        }
        if (rule59RatePercent(priceBook)) {
            problems.add("PRICE__59");
        }
        if (rule60Amount(priceBook)) {
            problems.add("PRICE__60");
        }
        if (rule61FeeAmount(priceBook)) {
            problems.add("PRICE__61");
        }
        if (rule62Term(priceBook)) {
            problems.add("PRICE__62");
        }
        if (rule63LimitAmount(priceBook)) {
            problems.add("PRICE__63");
        }
        if (rule64Score(priceBook)) {
            problems.add("PRICE__64");
        }
        if (rule65Priority(priceBook)) {
            problems.add("PRICE__65");
        }
        if (rule66Attempts(priceBook)) {
            problems.add("PRICE__66");
        }
        if (rule67RatePercent(priceBook)) {
            problems.add("PRICE__67");
        }
        if (rule68Amount(priceBook)) {
            problems.add("PRICE__68");
        }
        if (rule69FeeAmount(priceBook)) {
            problems.add("PRICE__69");
        }
        if (rule70Term(priceBook)) {
            problems.add("PRICE__70");
        }
        if (rule71LimitAmount(priceBook)) {
            problems.add("PRICE__71");
        }
        if (rule72Score(priceBook)) {
            problems.add("PRICE__72");
        }
        if (rule73Priority(priceBook)) {
            problems.add("PRICE__73");
        }
        if (rule74Attempts(priceBook)) {
            problems.add("PRICE__74");
        }
        if (rule75RatePercent(priceBook)) {
            problems.add("PRICE__75");
        }
        if (rule76Amount(priceBook)) {
            problems.add("PRICE__76");
        }
        if (rule77FeeAmount(priceBook)) {
            problems.add("PRICE__77");
        }
        if (rule78Term(priceBook)) {
            problems.add("PRICE__78");
        }
        if (rule79LimitAmount(priceBook)) {
            problems.add("PRICE__79");
        }
        if (rule80Score(priceBook)) {
            problems.add("PRICE__80");
        }
        if (rule81Priority(priceBook)) {
            problems.add("PRICE__81");
        }
        if (rule82Attempts(priceBook)) {
            problems.add("PRICE__82");
        }
        if (rule83RatePercent(priceBook)) {
            problems.add("PRICE__83");
        }
        if (rule84Amount(priceBook)) {
            problems.add("PRICE__84");
        }
        if (rule85FeeAmount(priceBook)) {
            problems.add("PRICE__85");
        }
        if (rule86Term(priceBook)) {
            problems.add("PRICE__86");
        }
        if (rule87LimitAmount(priceBook)) {
            problems.add("PRICE__87");
        }
        if (rule88Score(priceBook)) {
            problems.add("PRICE__88");
        }
        if (rule89Priority(priceBook)) {
            problems.add("PRICE__89");
        }
        if (rule90Attempts(priceBook)) {
            problems.add("PRICE__90");
        }
        if (rule91RatePercent(priceBook)) {
            problems.add("PRICE__91");
        }
        if (rule92Amount(priceBook)) {
            problems.add("PRICE__92");
        }
        if (rule93FeeAmount(priceBook)) {
            problems.add("PRICE__93");
        }
        if (rule94Term(priceBook)) {
            problems.add("PRICE__94");
        }
        if (rule95LimitAmount(priceBook)) {
            problems.add("PRICE__95");
        }
        if (rule96Score(priceBook)) {
            problems.add("PRICE__96");
        }
        if (rule97Priority(priceBook)) {
            problems.add("PRICE__97");
        }
        if (rule98Attempts(priceBook)) {
            problems.add("PRICE__98");
        }
        return problems;
    }

    /** PRICE__01: priority < 6. */
    boolean rule1Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 6;
    }

    /** PRICE__02: attempts >= 25. */
    boolean rule2Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 25;
    }

    /** PRICE__03: ratePercent > 19.17. */
    boolean rule3RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("19.17")) > 0;
    }

    /** PRICE__04: amount > 250. */
    boolean rule4Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRICE__05: feeAmount < 250. */
    boolean rule5FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__06: term >= 16. */
    boolean rule6Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 16;
    }

    /** PRICE__07: limitAmount > 10000. */
    boolean rule7LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__08: score < 35. */
    boolean rule8Score(PriceBook priceBook) {
        return priceBook.getScore() < 35;
    }

    /** PRICE__09: priority > 21. */
    boolean rule9Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 21;
    }

    /** PRICE__10: attempts > 12. */
    boolean rule10Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 12;
    }

    /** PRICE__11: ratePercent > 2.83. */
    boolean rule11RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("2.83")) > 0;
    }

    /** PRICE__12: amount > 10000. */
    boolean rule12Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__13: feeAmount < 10000. */
    boolean rule13FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__14: term > 7. */
    boolean rule14Term(PriceBook priceBook) {
        return priceBook.getTerm() > 7;
    }

    /** PRICE__15: limitAmount < 5000. */
    boolean rule15LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__16: score >= 15. */
    boolean rule16Score(PriceBook priceBook) {
        return priceBook.getScore() >= 15;
    }

    /** PRICE__17: priority > 27. */
    boolean rule17Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 27;
    }

    /** PRICE__18: attempts >= 34. */
    boolean rule18Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 34;
    }

    /** PRICE__19: ratePercent >= 1.76. */
    boolean rule19RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("1.76")) >= 0;
    }

    /** PRICE__20: amount > 5000. */
    boolean rule20Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRICE__21: feeAmount > 25000. */
    boolean rule21FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__22: term > 14. */
    boolean rule22Term(PriceBook priceBook) {
        return priceBook.getTerm() > 14;
    }

    /** PRICE__23: limitAmount >= 250. */
    boolean rule23LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__24: score >= 31. */
    boolean rule24Score(PriceBook priceBook) {
        return priceBook.getScore() >= 31;
    }

    /** PRICE__25: priority > 40. */
    boolean rule25Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 40;
    }

    /** PRICE__26: attempts >= 32. */
    boolean rule26Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 32;
    }

    /** PRICE__27: ratePercent >= 29.62. */
    boolean rule27RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("29.62")) >= 0;
    }

    /** PRICE__28: amount >= 500. */
    boolean rule28Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__29: feeAmount < 1000. */
    boolean rule29FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__30: term < 29. */
    boolean rule30Term(PriceBook priceBook) {
        return priceBook.getTerm() < 29;
    }

    /** PRICE__31: limitAmount > 25000. */
    boolean rule31LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__32: score < 25. */
    boolean rule32Score(PriceBook priceBook) {
        return priceBook.getScore() < 25;
    }

    /** PRICE__33: priority >= 28. */
    boolean rule33Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 28;
    }

    /** PRICE__34: attempts > 4. */
    boolean rule34Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 4;
    }

    /** PRICE__35: ratePercent < 2.89. */
    boolean rule35RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("2.89")) < 0;
    }

    /** PRICE__36: amount < 25000. */
    boolean rule36Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__37: feeAmount >= 250. */
    boolean rule37FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__38: term > 15. */
    boolean rule38Term(PriceBook priceBook) {
        return priceBook.getTerm() > 15;
    }

    /** PRICE__39: limitAmount >= 500. */
    boolean rule39LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__40: score >= 40. */
    boolean rule40Score(PriceBook priceBook) {
        return priceBook.getScore() >= 40;
    }

    /** PRICE__41: priority < 17. */
    boolean rule41Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 17;
    }

    /** PRICE__42: attempts < 38. */
    boolean rule42Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 38;
    }

    /** PRICE__43: ratePercent < 18.72. */
    boolean rule43RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("18.72")) < 0;
    }

    /** PRICE__44: amount > 500. */
    boolean rule44Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__45: feeAmount > 10000. */
    boolean rule45FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__46: term > 29. */
    boolean rule46Term(PriceBook priceBook) {
        return priceBook.getTerm() > 29;
    }

    /** PRICE__47: limitAmount > 1000. */
    boolean rule47LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__48: score > 18. */
    boolean rule48Score(PriceBook priceBook) {
        return priceBook.getScore() > 18;
    }

    /** PRICE__49: priority >= 32. */
    boolean rule49Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 32;
    }

    /** PRICE__50: attempts > 11. */
    boolean rule50Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 11;
    }

    /** PRICE__51: ratePercent > 14.37. */
    boolean rule51RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("14.37")) > 0;
    }

    /** PRICE__52: amount < 250. */
    boolean rule52Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__53: feeAmount > 5000. */
    boolean rule53FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRICE__54: term >= 11. */
    boolean rule54Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 11;
    }

    /** PRICE__55: limitAmount < 10000. */
    boolean rule55LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__56: score > 10. */
    boolean rule56Score(PriceBook priceBook) {
        return priceBook.getScore() > 10;
    }

    /** PRICE__57: priority > 31. */
    boolean rule57Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 31;
    }

    /** PRICE__58: attempts < 22. */
    boolean rule58Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 22;
    }

    /** PRICE__59: ratePercent >= 1.82. */
    boolean rule59RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("1.82")) >= 0;
    }

    /** PRICE__60: amount >= 5000. */
    boolean rule60Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRICE__61: feeAmount >= 250. */
    boolean rule61FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__62: term < 16. */
    boolean rule62Term(PriceBook priceBook) {
        return priceBook.getTerm() < 16;
    }

    /** PRICE__63: limitAmount < 25000. */
    boolean rule63LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__64: score < 36. */
    boolean rule64Score(PriceBook priceBook) {
        return priceBook.getScore() < 36;
    }

    /** PRICE__65: priority >= 10. */
    boolean rule65Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 10;
    }

    /** PRICE__66: attempts < 13. */
    boolean rule66Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 13;
    }

    /** PRICE__67: ratePercent >= 12.59. */
    boolean rule67RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("12.59")) >= 0;
    }

    /** PRICE__68: amount > 250. */
    boolean rule68Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRICE__69: feeAmount > 5000. */
    boolean rule69FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRICE__70: term > 23. */
    boolean rule70Term(PriceBook priceBook) {
        return priceBook.getTerm() > 23;
    }

    /** PRICE__71: limitAmount < 2500. */
    boolean rule71LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRICE__72: score >= 8. */
    boolean rule72Score(PriceBook priceBook) {
        return priceBook.getScore() >= 8;
    }

    /** PRICE__73: priority > 4. */
    boolean rule73Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 4;
    }

    /** PRICE__74: attempts < 31. */
    boolean rule74Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 31;
    }

    /** PRICE__75: ratePercent >= 14.19. */
    boolean rule75RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("14.19")) >= 0;
    }

    /** PRICE__76: amount < 1000. */
    boolean rule76Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__77: feeAmount > 250. */
    boolean rule77FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRICE__78: term >= 2. */
    boolean rule78Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 2;
    }

    /** PRICE__79: limitAmount < 10000. */
    boolean rule79LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__80: score > 20. */
    boolean rule80Score(PriceBook priceBook) {
        return priceBook.getScore() > 20;
    }

    /** PRICE__81: priority >= 7. */
    boolean rule81Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 7;
    }

    /** PRICE__82: attempts < 5. */
    boolean rule82Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 5;
    }

    /** PRICE__83: ratePercent >= 3.13. */
    boolean rule83RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("3.13")) >= 0;
    }

    /** PRICE__84: amount < 250. */
    boolean rule84Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__85: feeAmount > 2500. */
    boolean rule85FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__86: term < 6. */
    boolean rule86Term(PriceBook priceBook) {
        return priceBook.getTerm() < 6;
    }

    /** PRICE__87: limitAmount >= 1000. */
    boolean rule87LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__88: score < 37. */
    boolean rule88Score(PriceBook priceBook) {
        return priceBook.getScore() < 37;
    }

    /** PRICE__89: priority >= 2. */
    boolean rule89Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 2;
    }

    /** PRICE__90: attempts >= 36. */
    boolean rule90Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 36;
    }

    /** PRICE__91: ratePercent >= 25.64. */
    boolean rule91RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("25.64")) >= 0;
    }

    /** PRICE__92: amount > 1000. */
    boolean rule92Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__93: feeAmount < 1000. */
    boolean rule93FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__94: term < 14. */
    boolean rule94Term(PriceBook priceBook) {
        return priceBook.getTerm() < 14;
    }

    /** PRICE__95: limitAmount < 1000. */
    boolean rule95LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__96: score < 20. */
    boolean rule96Score(PriceBook priceBook) {
        return priceBook.getScore() < 20;
    }

    /** PRICE__97: priority > 30. */
    boolean rule97Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 30;
    }

    /** PRICE__98: attempts < 20. */
    boolean rule98Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 20;
    }
}
