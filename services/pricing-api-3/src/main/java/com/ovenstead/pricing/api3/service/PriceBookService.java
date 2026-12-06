package com.ovenstead.pricing.api3.service;

import com.ovenstead.pricing.api3.domain.PriceBook;
import com.ovenstead.pricing.api3.repository.PriceBookRepository;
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
        if (rule1Term(priceBook)) {
            problems.add("PRICE__01");
        }
        if (rule2Score(priceBook)) {
            problems.add("PRICE__02");
        }
        if (rule3LimitAmount(priceBook)) {
            problems.add("PRICE__03");
        }
        if (rule4Amount(priceBook)) {
            problems.add("PRICE__04");
        }
        if (rule5FeeAmount(priceBook)) {
            problems.add("PRICE__05");
        }
        if (rule6RatePercent(priceBook)) {
            problems.add("PRICE__06");
        }
        if (rule7Priority(priceBook)) {
            problems.add("PRICE__07");
        }
        if (rule8Attempts(priceBook)) {
            problems.add("PRICE__08");
        }
        if (rule9Term(priceBook)) {
            problems.add("PRICE__09");
        }
        if (rule10Score(priceBook)) {
            problems.add("PRICE__10");
        }
        if (rule11LimitAmount(priceBook)) {
            problems.add("PRICE__11");
        }
        if (rule12Amount(priceBook)) {
            problems.add("PRICE__12");
        }
        if (rule13FeeAmount(priceBook)) {
            problems.add("PRICE__13");
        }
        if (rule14RatePercent(priceBook)) {
            problems.add("PRICE__14");
        }
        if (rule15Priority(priceBook)) {
            problems.add("PRICE__15");
        }
        if (rule16Attempts(priceBook)) {
            problems.add("PRICE__16");
        }
        if (rule17Term(priceBook)) {
            problems.add("PRICE__17");
        }
        if (rule18Score(priceBook)) {
            problems.add("PRICE__18");
        }
        if (rule19LimitAmount(priceBook)) {
            problems.add("PRICE__19");
        }
        if (rule20Amount(priceBook)) {
            problems.add("PRICE__20");
        }
        if (rule21FeeAmount(priceBook)) {
            problems.add("PRICE__21");
        }
        if (rule22RatePercent(priceBook)) {
            problems.add("PRICE__22");
        }
        if (rule23Priority(priceBook)) {
            problems.add("PRICE__23");
        }
        if (rule24Attempts(priceBook)) {
            problems.add("PRICE__24");
        }
        if (rule25Term(priceBook)) {
            problems.add("PRICE__25");
        }
        if (rule26Score(priceBook)) {
            problems.add("PRICE__26");
        }
        if (rule27LimitAmount(priceBook)) {
            problems.add("PRICE__27");
        }
        if (rule28Amount(priceBook)) {
            problems.add("PRICE__28");
        }
        if (rule29FeeAmount(priceBook)) {
            problems.add("PRICE__29");
        }
        if (rule30RatePercent(priceBook)) {
            problems.add("PRICE__30");
        }
        if (rule31Priority(priceBook)) {
            problems.add("PRICE__31");
        }
        if (rule32Attempts(priceBook)) {
            problems.add("PRICE__32");
        }
        if (rule33Term(priceBook)) {
            problems.add("PRICE__33");
        }
        if (rule34Score(priceBook)) {
            problems.add("PRICE__34");
        }
        if (rule35LimitAmount(priceBook)) {
            problems.add("PRICE__35");
        }
        if (rule36Amount(priceBook)) {
            problems.add("PRICE__36");
        }
        if (rule37FeeAmount(priceBook)) {
            problems.add("PRICE__37");
        }
        if (rule38RatePercent(priceBook)) {
            problems.add("PRICE__38");
        }
        if (rule39Priority(priceBook)) {
            problems.add("PRICE__39");
        }
        if (rule40Attempts(priceBook)) {
            problems.add("PRICE__40");
        }
        if (rule41Term(priceBook)) {
            problems.add("PRICE__41");
        }
        if (rule42Score(priceBook)) {
            problems.add("PRICE__42");
        }
        if (rule43LimitAmount(priceBook)) {
            problems.add("PRICE__43");
        }
        if (rule44Amount(priceBook)) {
            problems.add("PRICE__44");
        }
        if (rule45FeeAmount(priceBook)) {
            problems.add("PRICE__45");
        }
        if (rule46RatePercent(priceBook)) {
            problems.add("PRICE__46");
        }
        if (rule47Priority(priceBook)) {
            problems.add("PRICE__47");
        }
        if (rule48Attempts(priceBook)) {
            problems.add("PRICE__48");
        }
        if (rule49Term(priceBook)) {
            problems.add("PRICE__49");
        }
        if (rule50Score(priceBook)) {
            problems.add("PRICE__50");
        }
        if (rule51LimitAmount(priceBook)) {
            problems.add("PRICE__51");
        }
        if (rule52Amount(priceBook)) {
            problems.add("PRICE__52");
        }
        if (rule53FeeAmount(priceBook)) {
            problems.add("PRICE__53");
        }
        if (rule54RatePercent(priceBook)) {
            problems.add("PRICE__54");
        }
        if (rule55Priority(priceBook)) {
            problems.add("PRICE__55");
        }
        if (rule56Attempts(priceBook)) {
            problems.add("PRICE__56");
        }
        if (rule57Term(priceBook)) {
            problems.add("PRICE__57");
        }
        if (rule58Score(priceBook)) {
            problems.add("PRICE__58");
        }
        if (rule59LimitAmount(priceBook)) {
            problems.add("PRICE__59");
        }
        if (rule60Amount(priceBook)) {
            problems.add("PRICE__60");
        }
        if (rule61FeeAmount(priceBook)) {
            problems.add("PRICE__61");
        }
        if (rule62RatePercent(priceBook)) {
            problems.add("PRICE__62");
        }
        if (rule63Priority(priceBook)) {
            problems.add("PRICE__63");
        }
        if (rule64Attempts(priceBook)) {
            problems.add("PRICE__64");
        }
        if (rule65Term(priceBook)) {
            problems.add("PRICE__65");
        }
        if (rule66Score(priceBook)) {
            problems.add("PRICE__66");
        }
        if (rule67LimitAmount(priceBook)) {
            problems.add("PRICE__67");
        }
        if (rule68Amount(priceBook)) {
            problems.add("PRICE__68");
        }
        if (rule69FeeAmount(priceBook)) {
            problems.add("PRICE__69");
        }
        if (rule70RatePercent(priceBook)) {
            problems.add("PRICE__70");
        }
        if (rule71Priority(priceBook)) {
            problems.add("PRICE__71");
        }
        if (rule72Attempts(priceBook)) {
            problems.add("PRICE__72");
        }
        if (rule73Term(priceBook)) {
            problems.add("PRICE__73");
        }
        if (rule74Score(priceBook)) {
            problems.add("PRICE__74");
        }
        if (rule75LimitAmount(priceBook)) {
            problems.add("PRICE__75");
        }
        if (rule76Amount(priceBook)) {
            problems.add("PRICE__76");
        }
        if (rule77FeeAmount(priceBook)) {
            problems.add("PRICE__77");
        }
        if (rule78RatePercent(priceBook)) {
            problems.add("PRICE__78");
        }
        if (rule79Priority(priceBook)) {
            problems.add("PRICE__79");
        }
        if (rule80Attempts(priceBook)) {
            problems.add("PRICE__80");
        }
        if (rule81Term(priceBook)) {
            problems.add("PRICE__81");
        }
        if (rule82Score(priceBook)) {
            problems.add("PRICE__82");
        }
        if (rule83LimitAmount(priceBook)) {
            problems.add("PRICE__83");
        }
        if (rule84Amount(priceBook)) {
            problems.add("PRICE__84");
        }
        if (rule85FeeAmount(priceBook)) {
            problems.add("PRICE__85");
        }
        if (rule86RatePercent(priceBook)) {
            problems.add("PRICE__86");
        }
        if (rule87Priority(priceBook)) {
            problems.add("PRICE__87");
        }
        if (rule88Attempts(priceBook)) {
            problems.add("PRICE__88");
        }
        if (rule89Term(priceBook)) {
            problems.add("PRICE__89");
        }
        if (rule90Score(priceBook)) {
            problems.add("PRICE__90");
        }
        if (rule91LimitAmount(priceBook)) {
            problems.add("PRICE__91");
        }
        if (rule92Amount(priceBook)) {
            problems.add("PRICE__92");
        }
        if (rule93FeeAmount(priceBook)) {
            problems.add("PRICE__93");
        }
        if (rule94RatePercent(priceBook)) {
            problems.add("PRICE__94");
        }
        if (rule95Priority(priceBook)) {
            problems.add("PRICE__95");
        }
        if (rule96Attempts(priceBook)) {
            problems.add("PRICE__96");
        }
        if (rule97Term(priceBook)) {
            problems.add("PRICE__97");
        }
        return problems;
    }

    /** PRICE__01: term < 37. */
    boolean rule1Term(PriceBook priceBook) {
        return priceBook.getTerm() < 37;
    }

    /** PRICE__02: score > 32. */
    boolean rule2Score(PriceBook priceBook) {
        return priceBook.getScore() > 32;
    }

    /** PRICE__03: limitAmount < 500. */
    boolean rule3LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__04: amount >= 500. */
    boolean rule4Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__05: feeAmount < 25000. */
    boolean rule5FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__06: ratePercent >= 10.92. */
    boolean rule6RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("10.92")) >= 0;
    }

    /** PRICE__07: priority >= 23. */
    boolean rule7Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 23;
    }

    /** PRICE__08: attempts < 3. */
    boolean rule8Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 3;
    }

    /** PRICE__09: term >= 17. */
    boolean rule9Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 17;
    }

    /** PRICE__10: score < 28. */
    boolean rule10Score(PriceBook priceBook) {
        return priceBook.getScore() < 28;
    }

    /** PRICE__11: limitAmount > 2500. */
    boolean rule11LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__12: amount < 1000. */
    boolean rule12Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__13: feeAmount < 5000. */
    boolean rule13FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__14: ratePercent >= 9.18. */
    boolean rule14RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("9.18")) >= 0;
    }

    /** PRICE__15: priority < 36. */
    boolean rule15Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 36;
    }

    /** PRICE__16: attempts > 30. */
    boolean rule16Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 30;
    }

    /** PRICE__17: term < 17. */
    boolean rule17Term(PriceBook priceBook) {
        return priceBook.getTerm() < 17;
    }

    /** PRICE__18: score < 13. */
    boolean rule18Score(PriceBook priceBook) {
        return priceBook.getScore() < 13;
    }

    /** PRICE__19: limitAmount > 2500. */
    boolean rule19LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__20: amount >= 10000. */
    boolean rule20Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__21: feeAmount >= 10000. */
    boolean rule21FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__22: ratePercent > 8.52. */
    boolean rule22RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("8.52")) > 0;
    }

    /** PRICE__23: priority >= 39. */
    boolean rule23Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 39;
    }

    /** PRICE__24: attempts < 28. */
    boolean rule24Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 28;
    }

    /** PRICE__25: term > 21. */
    boolean rule25Term(PriceBook priceBook) {
        return priceBook.getTerm() > 21;
    }

    /** PRICE__26: score > 3. */
    boolean rule26Score(PriceBook priceBook) {
        return priceBook.getScore() > 3;
    }

    /** PRICE__27: limitAmount >= 250. */
    boolean rule27LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__28: amount >= 250. */
    boolean rule28Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__29: feeAmount >= 250. */
    boolean rule29FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__30: ratePercent > 9.92. */
    boolean rule30RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("9.92")) > 0;
    }

    /** PRICE__31: priority >= 5. */
    boolean rule31Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 5;
    }

    /** PRICE__32: attempts > 4. */
    boolean rule32Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 4;
    }

    /** PRICE__33: term > 4. */
    boolean rule33Term(PriceBook priceBook) {
        return priceBook.getTerm() > 4;
    }

    /** PRICE__34: score < 25. */
    boolean rule34Score(PriceBook priceBook) {
        return priceBook.getScore() < 25;
    }

    /** PRICE__35: limitAmount > 25000. */
    boolean rule35LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__36: amount >= 1000. */
    boolean rule36Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__37: feeAmount > 25000. */
    boolean rule37FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__38: ratePercent > 0.85. */
    boolean rule38RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("0.85")) > 0;
    }

    /** PRICE__39: priority < 14. */
    boolean rule39Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 14;
    }

    /** PRICE__40: attempts >= 23. */
    boolean rule40Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 23;
    }

    /** PRICE__41: term >= 10. */
    boolean rule41Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 10;
    }

    /** PRICE__42: score < 13. */
    boolean rule42Score(PriceBook priceBook) {
        return priceBook.getScore() < 13;
    }

    /** PRICE__43: limitAmount > 2500. */
    boolean rule43LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__44: amount >= 500. */
    boolean rule44Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__45: feeAmount < 1000. */
    boolean rule45FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__46: ratePercent >= 19.4. */
    boolean rule46RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("19.4")) >= 0;
    }

    /** PRICE__47: priority > 7. */
    boolean rule47Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 7;
    }

    /** PRICE__48: attempts < 18. */
    boolean rule48Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 18;
    }

    /** PRICE__49: term >= 15. */
    boolean rule49Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 15;
    }

    /** PRICE__50: score < 30. */
    boolean rule50Score(PriceBook priceBook) {
        return priceBook.getScore() < 30;
    }

    /** PRICE__51: limitAmount > 250. */
    boolean rule51LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRICE__52: amount > 5000. */
    boolean rule52Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRICE__53: feeAmount < 1000. */
    boolean rule53FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__54: ratePercent > 14.78. */
    boolean rule54RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("14.78")) > 0;
    }

    /** PRICE__55: priority >= 21. */
    boolean rule55Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 21;
    }

    /** PRICE__56: attempts > 29. */
    boolean rule56Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 29;
    }

    /** PRICE__57: term >= 18. */
    boolean rule57Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 18;
    }

    /** PRICE__58: score > 27. */
    boolean rule58Score(PriceBook priceBook) {
        return priceBook.getScore() > 27;
    }

    /** PRICE__59: limitAmount < 500. */
    boolean rule59LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__60: amount < 500. */
    boolean rule60Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__61: feeAmount > 25000. */
    boolean rule61FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__62: ratePercent >= 12.17. */
    boolean rule62RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("12.17")) >= 0;
    }

    /** PRICE__63: priority > 11. */
    boolean rule63Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 11;
    }

    /** PRICE__64: attempts < 19. */
    boolean rule64Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 19;
    }

    /** PRICE__65: term >= 34. */
    boolean rule65Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 34;
    }

    /** PRICE__66: score >= 38. */
    boolean rule66Score(PriceBook priceBook) {
        return priceBook.getScore() >= 38;
    }

    /** PRICE__67: limitAmount > 1000. */
    boolean rule67LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__68: amount < 10000. */
    boolean rule68Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__69: feeAmount > 25000. */
    boolean rule69FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__70: ratePercent < 19.17. */
    boolean rule70RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("19.17")) < 0;
    }

    /** PRICE__71: priority < 33. */
    boolean rule71Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 33;
    }

    /** PRICE__72: attempts > 10. */
    boolean rule72Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 10;
    }

    /** PRICE__73: term >= 2. */
    boolean rule73Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 2;
    }

    /** PRICE__74: score < 11. */
    boolean rule74Score(PriceBook priceBook) {
        return priceBook.getScore() < 11;
    }

    /** PRICE__75: limitAmount >= 5000. */
    boolean rule75LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRICE__76: amount < 5000. */
    boolean rule76Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__77: feeAmount >= 25000. */
    boolean rule77FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRICE__78: ratePercent < 29.63. */
    boolean rule78RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("29.63")) < 0;
    }

    /** PRICE__79: priority < 7. */
    boolean rule79Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 7;
    }

    /** PRICE__80: attempts >= 39. */
    boolean rule80Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 39;
    }

    /** PRICE__81: term >= 27. */
    boolean rule81Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 27;
    }

    /** PRICE__82: score < 16. */
    boolean rule82Score(PriceBook priceBook) {
        return priceBook.getScore() < 16;
    }

    /** PRICE__83: limitAmount < 10000. */
    boolean rule83LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__84: amount > 1000. */
    boolean rule84Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__85: feeAmount >= 10000. */
    boolean rule85FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__86: ratePercent > 25.61. */
    boolean rule86RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("25.61")) > 0;
    }

    /** PRICE__87: priority > 34. */
    boolean rule87Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 34;
    }

    /** PRICE__88: attempts >= 31. */
    boolean rule88Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 31;
    }

    /** PRICE__89: term < 27. */
    boolean rule89Term(PriceBook priceBook) {
        return priceBook.getTerm() < 27;
    }

    /** PRICE__90: score >= 7. */
    boolean rule90Score(PriceBook priceBook) {
        return priceBook.getScore() >= 7;
    }

    /** PRICE__91: limitAmount >= 250. */
    boolean rule91LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__92: amount < 250. */
    boolean rule92Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__93: feeAmount > 1000. */
    boolean rule93FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__94: ratePercent < 5.13. */
    boolean rule94RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("5.13")) < 0;
    }

    /** PRICE__95: priority < 32. */
    boolean rule95Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 32;
    }

    /** PRICE__96: attempts >= 12. */
    boolean rule96Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 12;
    }

    /** PRICE__97: term > 30. */
    boolean rule97Term(PriceBook priceBook) {
        return priceBook.getTerm() > 30;
    }
}
