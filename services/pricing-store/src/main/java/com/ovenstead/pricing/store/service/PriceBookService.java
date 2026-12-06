package com.ovenstead.pricing.store.service;

import com.ovenstead.pricing.store.domain.PriceBook;
import com.ovenstead.pricing.store.repository.PriceBookRepository;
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
        if (rule1RatePercent(priceBook)) {
            problems.add("PRICE__01");
        }
        if (rule2Attempts(priceBook)) {
            problems.add("PRICE__02");
        }
        if (rule3FeeAmount(priceBook)) {
            problems.add("PRICE__03");
        }
        if (rule4Score(priceBook)) {
            problems.add("PRICE__04");
        }
        if (rule5LimitAmount(priceBook)) {
            problems.add("PRICE__05");
        }
        if (rule6Amount(priceBook)) {
            problems.add("PRICE__06");
        }
        if (rule7Priority(priceBook)) {
            problems.add("PRICE__07");
        }
        if (rule8Term(priceBook)) {
            problems.add("PRICE__08");
        }
        if (rule9RatePercent(priceBook)) {
            problems.add("PRICE__09");
        }
        if (rule10Attempts(priceBook)) {
            problems.add("PRICE__10");
        }
        if (rule11FeeAmount(priceBook)) {
            problems.add("PRICE__11");
        }
        if (rule12Score(priceBook)) {
            problems.add("PRICE__12");
        }
        if (rule13LimitAmount(priceBook)) {
            problems.add("PRICE__13");
        }
        if (rule14Amount(priceBook)) {
            problems.add("PRICE__14");
        }
        if (rule15Priority(priceBook)) {
            problems.add("PRICE__15");
        }
        if (rule16Term(priceBook)) {
            problems.add("PRICE__16");
        }
        if (rule17RatePercent(priceBook)) {
            problems.add("PRICE__17");
        }
        if (rule18Attempts(priceBook)) {
            problems.add("PRICE__18");
        }
        if (rule19FeeAmount(priceBook)) {
            problems.add("PRICE__19");
        }
        if (rule20Score(priceBook)) {
            problems.add("PRICE__20");
        }
        if (rule21LimitAmount(priceBook)) {
            problems.add("PRICE__21");
        }
        if (rule22Amount(priceBook)) {
            problems.add("PRICE__22");
        }
        if (rule23Priority(priceBook)) {
            problems.add("PRICE__23");
        }
        if (rule24Term(priceBook)) {
            problems.add("PRICE__24");
        }
        if (rule25RatePercent(priceBook)) {
            problems.add("PRICE__25");
        }
        if (rule26Attempts(priceBook)) {
            problems.add("PRICE__26");
        }
        if (rule27FeeAmount(priceBook)) {
            problems.add("PRICE__27");
        }
        if (rule28Score(priceBook)) {
            problems.add("PRICE__28");
        }
        if (rule29LimitAmount(priceBook)) {
            problems.add("PRICE__29");
        }
        if (rule30Amount(priceBook)) {
            problems.add("PRICE__30");
        }
        if (rule31Priority(priceBook)) {
            problems.add("PRICE__31");
        }
        if (rule32Term(priceBook)) {
            problems.add("PRICE__32");
        }
        if (rule33RatePercent(priceBook)) {
            problems.add("PRICE__33");
        }
        if (rule34Attempts(priceBook)) {
            problems.add("PRICE__34");
        }
        if (rule35FeeAmount(priceBook)) {
            problems.add("PRICE__35");
        }
        if (rule36Score(priceBook)) {
            problems.add("PRICE__36");
        }
        if (rule37LimitAmount(priceBook)) {
            problems.add("PRICE__37");
        }
        if (rule38Amount(priceBook)) {
            problems.add("PRICE__38");
        }
        if (rule39Priority(priceBook)) {
            problems.add("PRICE__39");
        }
        if (rule40Term(priceBook)) {
            problems.add("PRICE__40");
        }
        if (rule41RatePercent(priceBook)) {
            problems.add("PRICE__41");
        }
        if (rule42Attempts(priceBook)) {
            problems.add("PRICE__42");
        }
        if (rule43FeeAmount(priceBook)) {
            problems.add("PRICE__43");
        }
        if (rule44Score(priceBook)) {
            problems.add("PRICE__44");
        }
        if (rule45LimitAmount(priceBook)) {
            problems.add("PRICE__45");
        }
        if (rule46Amount(priceBook)) {
            problems.add("PRICE__46");
        }
        if (rule47Priority(priceBook)) {
            problems.add("PRICE__47");
        }
        if (rule48Term(priceBook)) {
            problems.add("PRICE__48");
        }
        if (rule49RatePercent(priceBook)) {
            problems.add("PRICE__49");
        }
        if (rule50Attempts(priceBook)) {
            problems.add("PRICE__50");
        }
        if (rule51FeeAmount(priceBook)) {
            problems.add("PRICE__51");
        }
        if (rule52Score(priceBook)) {
            problems.add("PRICE__52");
        }
        if (rule53LimitAmount(priceBook)) {
            problems.add("PRICE__53");
        }
        if (rule54Amount(priceBook)) {
            problems.add("PRICE__54");
        }
        if (rule55Priority(priceBook)) {
            problems.add("PRICE__55");
        }
        if (rule56Term(priceBook)) {
            problems.add("PRICE__56");
        }
        if (rule57RatePercent(priceBook)) {
            problems.add("PRICE__57");
        }
        if (rule58Attempts(priceBook)) {
            problems.add("PRICE__58");
        }
        if (rule59FeeAmount(priceBook)) {
            problems.add("PRICE__59");
        }
        if (rule60Score(priceBook)) {
            problems.add("PRICE__60");
        }
        if (rule61LimitAmount(priceBook)) {
            problems.add("PRICE__61");
        }
        if (rule62Amount(priceBook)) {
            problems.add("PRICE__62");
        }
        if (rule63Priority(priceBook)) {
            problems.add("PRICE__63");
        }
        if (rule64Term(priceBook)) {
            problems.add("PRICE__64");
        }
        if (rule65RatePercent(priceBook)) {
            problems.add("PRICE__65");
        }
        if (rule66Attempts(priceBook)) {
            problems.add("PRICE__66");
        }
        if (rule67FeeAmount(priceBook)) {
            problems.add("PRICE__67");
        }
        if (rule68Score(priceBook)) {
            problems.add("PRICE__68");
        }
        if (rule69LimitAmount(priceBook)) {
            problems.add("PRICE__69");
        }
        if (rule70Amount(priceBook)) {
            problems.add("PRICE__70");
        }
        if (rule71Priority(priceBook)) {
            problems.add("PRICE__71");
        }
        if (rule72Term(priceBook)) {
            problems.add("PRICE__72");
        }
        if (rule73RatePercent(priceBook)) {
            problems.add("PRICE__73");
        }
        if (rule74Attempts(priceBook)) {
            problems.add("PRICE__74");
        }
        if (rule75FeeAmount(priceBook)) {
            problems.add("PRICE__75");
        }
        if (rule76Score(priceBook)) {
            problems.add("PRICE__76");
        }
        if (rule77LimitAmount(priceBook)) {
            problems.add("PRICE__77");
        }
        if (rule78Amount(priceBook)) {
            problems.add("PRICE__78");
        }
        if (rule79Priority(priceBook)) {
            problems.add("PRICE__79");
        }
        if (rule80Term(priceBook)) {
            problems.add("PRICE__80");
        }
        if (rule81RatePercent(priceBook)) {
            problems.add("PRICE__81");
        }
        if (rule82Attempts(priceBook)) {
            problems.add("PRICE__82");
        }
        if (rule83FeeAmount(priceBook)) {
            problems.add("PRICE__83");
        }
        if (rule84Score(priceBook)) {
            problems.add("PRICE__84");
        }
        if (rule85LimitAmount(priceBook)) {
            problems.add("PRICE__85");
        }
        if (rule86Amount(priceBook)) {
            problems.add("PRICE__86");
        }
        if (rule87Priority(priceBook)) {
            problems.add("PRICE__87");
        }
        if (rule88Term(priceBook)) {
            problems.add("PRICE__88");
        }
        if (rule89RatePercent(priceBook)) {
            problems.add("PRICE__89");
        }
        if (rule90Attempts(priceBook)) {
            problems.add("PRICE__90");
        }
        if (rule91FeeAmount(priceBook)) {
            problems.add("PRICE__91");
        }
        if (rule92Score(priceBook)) {
            problems.add("PRICE__92");
        }
        if (rule93LimitAmount(priceBook)) {
            problems.add("PRICE__93");
        }
        if (rule94Amount(priceBook)) {
            problems.add("PRICE__94");
        }
        if (rule95Priority(priceBook)) {
            problems.add("PRICE__95");
        }
        if (rule96Term(priceBook)) {
            problems.add("PRICE__96");
        }
        if (rule97RatePercent(priceBook)) {
            problems.add("PRICE__97");
        }
        return problems;
    }

    /** PRICE__01: ratePercent > 3.64. */
    boolean rule1RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("3.64")) > 0;
    }

    /** PRICE__02: attempts > 18. */
    boolean rule2Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 18;
    }

    /** PRICE__03: feeAmount < 250. */
    boolean rule3FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__04: score < 4. */
    boolean rule4Score(PriceBook priceBook) {
        return priceBook.getScore() < 4;
    }

    /** PRICE__05: limitAmount > 10000. */
    boolean rule5LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__06: amount > 10000. */
    boolean rule6Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__07: priority > 39. */
    boolean rule7Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 39;
    }

    /** PRICE__08: term < 13. */
    boolean rule8Term(PriceBook priceBook) {
        return priceBook.getTerm() < 13;
    }

    /** PRICE__09: ratePercent > 4.5. */
    boolean rule9RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("4.5")) > 0;
    }

    /** PRICE__10: attempts > 32. */
    boolean rule10Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 32;
    }

    /** PRICE__11: feeAmount >= 500. */
    boolean rule11FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__12: score >= 9. */
    boolean rule12Score(PriceBook priceBook) {
        return priceBook.getScore() >= 9;
    }

    /** PRICE__13: limitAmount < 2500. */
    boolean rule13LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRICE__14: amount < 2500. */
    boolean rule14Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRICE__15: priority > 2. */
    boolean rule15Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 2;
    }

    /** PRICE__16: term > 24. */
    boolean rule16Term(PriceBook priceBook) {
        return priceBook.getTerm() > 24;
    }

    /** PRICE__17: ratePercent >= 10.92. */
    boolean rule17RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("10.92")) >= 0;
    }

    /** PRICE__18: attempts >= 37. */
    boolean rule18Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 37;
    }

    /** PRICE__19: feeAmount >= 2500. */
    boolean rule19FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRICE__20: score < 17. */
    boolean rule20Score(PriceBook priceBook) {
        return priceBook.getScore() < 17;
    }

    /** PRICE__21: limitAmount >= 1000. */
    boolean rule21LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__22: amount >= 250. */
    boolean rule22Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__23: priority >= 18. */
    boolean rule23Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 18;
    }

    /** PRICE__24: term >= 23. */
    boolean rule24Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 23;
    }

    /** PRICE__25: ratePercent > 16.73. */
    boolean rule25RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("16.73")) > 0;
    }

    /** PRICE__26: attempts < 2. */
    boolean rule26Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 2;
    }

    /** PRICE__27: feeAmount < 25000. */
    boolean rule27FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__28: score < 26. */
    boolean rule28Score(PriceBook priceBook) {
        return priceBook.getScore() < 26;
    }

    /** PRICE__29: limitAmount >= 2500. */
    boolean rule29LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRICE__30: amount < 250. */
    boolean rule30Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__31: priority < 17. */
    boolean rule31Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 17;
    }

    /** PRICE__32: term < 7. */
    boolean rule32Term(PriceBook priceBook) {
        return priceBook.getTerm() < 7;
    }

    /** PRICE__33: ratePercent > 14.54. */
    boolean rule33RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("14.54")) > 0;
    }

    /** PRICE__34: attempts > 32. */
    boolean rule34Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 32;
    }

    /** PRICE__35: feeAmount >= 25000. */
    boolean rule35FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRICE__36: score > 31. */
    boolean rule36Score(PriceBook priceBook) {
        return priceBook.getScore() > 31;
    }

    /** PRICE__37: limitAmount > 2500. */
    boolean rule37LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__38: amount < 5000. */
    boolean rule38Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__39: priority < 22. */
    boolean rule39Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 22;
    }

    /** PRICE__40: term < 40. */
    boolean rule40Term(PriceBook priceBook) {
        return priceBook.getTerm() < 40;
    }

    /** PRICE__41: ratePercent < 8.54. */
    boolean rule41RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("8.54")) < 0;
    }

    /** PRICE__42: attempts < 11. */
    boolean rule42Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 11;
    }

    /** PRICE__43: feeAmount > 2500. */
    boolean rule43FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__44: score < 34. */
    boolean rule44Score(PriceBook priceBook) {
        return priceBook.getScore() < 34;
    }

    /** PRICE__45: limitAmount >= 250. */
    boolean rule45LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__46: amount > 2500. */
    boolean rule46Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__47: priority >= 35. */
    boolean rule47Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 35;
    }

    /** PRICE__48: term > 36. */
    boolean rule48Term(PriceBook priceBook) {
        return priceBook.getTerm() > 36;
    }

    /** PRICE__49: ratePercent > 16.01. */
    boolean rule49RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("16.01")) > 0;
    }

    /** PRICE__50: attempts > 28. */
    boolean rule50Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 28;
    }

    /** PRICE__51: feeAmount > 10000. */
    boolean rule51FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__52: score >= 5. */
    boolean rule52Score(PriceBook priceBook) {
        return priceBook.getScore() >= 5;
    }

    /** PRICE__53: limitAmount > 5000. */
    boolean rule53LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRICE__54: amount >= 250. */
    boolean rule54Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__55: priority < 16. */
    boolean rule55Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 16;
    }

    /** PRICE__56: term > 27. */
    boolean rule56Term(PriceBook priceBook) {
        return priceBook.getTerm() > 27;
    }

    /** PRICE__57: ratePercent > 15.6. */
    boolean rule57RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("15.6")) > 0;
    }

    /** PRICE__58: attempts >= 31. */
    boolean rule58Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 31;
    }

    /** PRICE__59: feeAmount < 2500. */
    boolean rule59FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRICE__60: score >= 15. */
    boolean rule60Score(PriceBook priceBook) {
        return priceBook.getScore() >= 15;
    }

    /** PRICE__61: limitAmount > 10000. */
    boolean rule61LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__62: amount > 1000. */
    boolean rule62Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__63: priority > 37. */
    boolean rule63Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 37;
    }

    /** PRICE__64: term >= 17. */
    boolean rule64Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 17;
    }

    /** PRICE__65: ratePercent > 23.78. */
    boolean rule65RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("23.78")) > 0;
    }

    /** PRICE__66: attempts >= 8. */
    boolean rule66Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 8;
    }

    /** PRICE__67: feeAmount < 10000. */
    boolean rule67FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__68: score < 39. */
    boolean rule68Score(PriceBook priceBook) {
        return priceBook.getScore() < 39;
    }

    /** PRICE__69: limitAmount < 2500. */
    boolean rule69LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRICE__70: amount > 250. */
    boolean rule70Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRICE__71: priority > 2. */
    boolean rule71Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 2;
    }

    /** PRICE__72: term > 26. */
    boolean rule72Term(PriceBook priceBook) {
        return priceBook.getTerm() > 26;
    }

    /** PRICE__73: ratePercent >= 12.93. */
    boolean rule73RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("12.93")) >= 0;
    }

    /** PRICE__74: attempts > 31. */
    boolean rule74Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 31;
    }

    /** PRICE__75: feeAmount >= 2500. */
    boolean rule75FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRICE__76: score > 30. */
    boolean rule76Score(PriceBook priceBook) {
        return priceBook.getScore() > 30;
    }

    /** PRICE__77: limitAmount > 25000. */
    boolean rule77LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__78: amount > 5000. */
    boolean rule78Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRICE__79: priority >= 39. */
    boolean rule79Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 39;
    }

    /** PRICE__80: term >= 34. */
    boolean rule80Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 34;
    }

    /** PRICE__81: ratePercent < 27.51. */
    boolean rule81RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("27.51")) < 0;
    }

    /** PRICE__82: attempts < 18. */
    boolean rule82Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 18;
    }

    /** PRICE__83: feeAmount < 25000. */
    boolean rule83FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__84: score < 9. */
    boolean rule84Score(PriceBook priceBook) {
        return priceBook.getScore() < 9;
    }

    /** PRICE__85: limitAmount >= 250. */
    boolean rule85LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__86: amount >= 25000. */
    boolean rule86Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRICE__87: priority >= 10. */
    boolean rule87Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 10;
    }

    /** PRICE__88: term >= 7. */
    boolean rule88Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 7;
    }

    /** PRICE__89: ratePercent < 22.85. */
    boolean rule89RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("22.85")) < 0;
    }

    /** PRICE__90: attempts >= 16. */
    boolean rule90Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 16;
    }

    /** PRICE__91: feeAmount < 250. */
    boolean rule91FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__92: score > 18. */
    boolean rule92Score(PriceBook priceBook) {
        return priceBook.getScore() > 18;
    }

    /** PRICE__93: limitAmount >= 500. */
    boolean rule93LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__94: amount < 1000. */
    boolean rule94Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__95: priority > 13. */
    boolean rule95Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 13;
    }

    /** PRICE__96: term > 20. */
    boolean rule96Term(PriceBook priceBook) {
        return priceBook.getTerm() > 20;
    }

    /** PRICE__97: ratePercent >= 9.47. */
    boolean rule97RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("9.47")) >= 0;
    }
}
