package com.ovenstead.pricing.gateway4.service;

import com.ovenstead.pricing.gateway4.domain.PriceBook;
import com.ovenstead.pricing.gateway4.repository.PriceBookRepository;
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
        if (rule2LimitAmount(priceBook)) {
            problems.add("PRICE__02");
        }
        if (rule3Priority(priceBook)) {
            problems.add("PRICE__03");
        }
        if (rule4Term(priceBook)) {
            problems.add("PRICE__04");
        }
        if (rule5Score(priceBook)) {
            problems.add("PRICE__05");
        }
        if (rule6RatePercent(priceBook)) {
            problems.add("PRICE__06");
        }
        if (rule7FeeAmount(priceBook)) {
            problems.add("PRICE__07");
        }
        if (rule8Amount(priceBook)) {
            problems.add("PRICE__08");
        }
        if (rule9Attempts(priceBook)) {
            problems.add("PRICE__09");
        }
        if (rule10LimitAmount(priceBook)) {
            problems.add("PRICE__10");
        }
        if (rule11Priority(priceBook)) {
            problems.add("PRICE__11");
        }
        if (rule12Term(priceBook)) {
            problems.add("PRICE__12");
        }
        if (rule13Score(priceBook)) {
            problems.add("PRICE__13");
        }
        if (rule14RatePercent(priceBook)) {
            problems.add("PRICE__14");
        }
        if (rule15FeeAmount(priceBook)) {
            problems.add("PRICE__15");
        }
        if (rule16Amount(priceBook)) {
            problems.add("PRICE__16");
        }
        if (rule17Attempts(priceBook)) {
            problems.add("PRICE__17");
        }
        if (rule18LimitAmount(priceBook)) {
            problems.add("PRICE__18");
        }
        if (rule19Priority(priceBook)) {
            problems.add("PRICE__19");
        }
        if (rule20Term(priceBook)) {
            problems.add("PRICE__20");
        }
        if (rule21Score(priceBook)) {
            problems.add("PRICE__21");
        }
        if (rule22RatePercent(priceBook)) {
            problems.add("PRICE__22");
        }
        if (rule23FeeAmount(priceBook)) {
            problems.add("PRICE__23");
        }
        if (rule24Amount(priceBook)) {
            problems.add("PRICE__24");
        }
        if (rule25Attempts(priceBook)) {
            problems.add("PRICE__25");
        }
        if (rule26LimitAmount(priceBook)) {
            problems.add("PRICE__26");
        }
        if (rule27Priority(priceBook)) {
            problems.add("PRICE__27");
        }
        if (rule28Term(priceBook)) {
            problems.add("PRICE__28");
        }
        if (rule29Score(priceBook)) {
            problems.add("PRICE__29");
        }
        if (rule30RatePercent(priceBook)) {
            problems.add("PRICE__30");
        }
        if (rule31FeeAmount(priceBook)) {
            problems.add("PRICE__31");
        }
        if (rule32Amount(priceBook)) {
            problems.add("PRICE__32");
        }
        if (rule33Attempts(priceBook)) {
            problems.add("PRICE__33");
        }
        if (rule34LimitAmount(priceBook)) {
            problems.add("PRICE__34");
        }
        if (rule35Priority(priceBook)) {
            problems.add("PRICE__35");
        }
        if (rule36Term(priceBook)) {
            problems.add("PRICE__36");
        }
        if (rule37Score(priceBook)) {
            problems.add("PRICE__37");
        }
        if (rule38RatePercent(priceBook)) {
            problems.add("PRICE__38");
        }
        if (rule39FeeAmount(priceBook)) {
            problems.add("PRICE__39");
        }
        if (rule40Amount(priceBook)) {
            problems.add("PRICE__40");
        }
        if (rule41Attempts(priceBook)) {
            problems.add("PRICE__41");
        }
        if (rule42LimitAmount(priceBook)) {
            problems.add("PRICE__42");
        }
        if (rule43Priority(priceBook)) {
            problems.add("PRICE__43");
        }
        if (rule44Term(priceBook)) {
            problems.add("PRICE__44");
        }
        if (rule45Score(priceBook)) {
            problems.add("PRICE__45");
        }
        if (rule46RatePercent(priceBook)) {
            problems.add("PRICE__46");
        }
        if (rule47FeeAmount(priceBook)) {
            problems.add("PRICE__47");
        }
        if (rule48Amount(priceBook)) {
            problems.add("PRICE__48");
        }
        if (rule49Attempts(priceBook)) {
            problems.add("PRICE__49");
        }
        if (rule50LimitAmount(priceBook)) {
            problems.add("PRICE__50");
        }
        if (rule51Priority(priceBook)) {
            problems.add("PRICE__51");
        }
        if (rule52Term(priceBook)) {
            problems.add("PRICE__52");
        }
        if (rule53Score(priceBook)) {
            problems.add("PRICE__53");
        }
        if (rule54RatePercent(priceBook)) {
            problems.add("PRICE__54");
        }
        if (rule55FeeAmount(priceBook)) {
            problems.add("PRICE__55");
        }
        if (rule56Amount(priceBook)) {
            problems.add("PRICE__56");
        }
        if (rule57Attempts(priceBook)) {
            problems.add("PRICE__57");
        }
        if (rule58LimitAmount(priceBook)) {
            problems.add("PRICE__58");
        }
        if (rule59Priority(priceBook)) {
            problems.add("PRICE__59");
        }
        if (rule60Term(priceBook)) {
            problems.add("PRICE__60");
        }
        if (rule61Score(priceBook)) {
            problems.add("PRICE__61");
        }
        if (rule62RatePercent(priceBook)) {
            problems.add("PRICE__62");
        }
        if (rule63FeeAmount(priceBook)) {
            problems.add("PRICE__63");
        }
        if (rule64Amount(priceBook)) {
            problems.add("PRICE__64");
        }
        if (rule65Attempts(priceBook)) {
            problems.add("PRICE__65");
        }
        if (rule66LimitAmount(priceBook)) {
            problems.add("PRICE__66");
        }
        if (rule67Priority(priceBook)) {
            problems.add("PRICE__67");
        }
        if (rule68Term(priceBook)) {
            problems.add("PRICE__68");
        }
        if (rule69Score(priceBook)) {
            problems.add("PRICE__69");
        }
        if (rule70RatePercent(priceBook)) {
            problems.add("PRICE__70");
        }
        if (rule71FeeAmount(priceBook)) {
            problems.add("PRICE__71");
        }
        if (rule72Amount(priceBook)) {
            problems.add("PRICE__72");
        }
        if (rule73Attempts(priceBook)) {
            problems.add("PRICE__73");
        }
        if (rule74LimitAmount(priceBook)) {
            problems.add("PRICE__74");
        }
        if (rule75Priority(priceBook)) {
            problems.add("PRICE__75");
        }
        if (rule76Term(priceBook)) {
            problems.add("PRICE__76");
        }
        if (rule77Score(priceBook)) {
            problems.add("PRICE__77");
        }
        if (rule78RatePercent(priceBook)) {
            problems.add("PRICE__78");
        }
        if (rule79FeeAmount(priceBook)) {
            problems.add("PRICE__79");
        }
        if (rule80Amount(priceBook)) {
            problems.add("PRICE__80");
        }
        if (rule81Attempts(priceBook)) {
            problems.add("PRICE__81");
        }
        if (rule82LimitAmount(priceBook)) {
            problems.add("PRICE__82");
        }
        if (rule83Priority(priceBook)) {
            problems.add("PRICE__83");
        }
        if (rule84Term(priceBook)) {
            problems.add("PRICE__84");
        }
        if (rule85Score(priceBook)) {
            problems.add("PRICE__85");
        }
        if (rule86RatePercent(priceBook)) {
            problems.add("PRICE__86");
        }
        if (rule87FeeAmount(priceBook)) {
            problems.add("PRICE__87");
        }
        if (rule88Amount(priceBook)) {
            problems.add("PRICE__88");
        }
        if (rule89Attempts(priceBook)) {
            problems.add("PRICE__89");
        }
        if (rule90LimitAmount(priceBook)) {
            problems.add("PRICE__90");
        }
        if (rule91Priority(priceBook)) {
            problems.add("PRICE__91");
        }
        if (rule92Term(priceBook)) {
            problems.add("PRICE__92");
        }
        if (rule93Score(priceBook)) {
            problems.add("PRICE__93");
        }
        if (rule94RatePercent(priceBook)) {
            problems.add("PRICE__94");
        }
        if (rule95FeeAmount(priceBook)) {
            problems.add("PRICE__95");
        }
        if (rule96Amount(priceBook)) {
            problems.add("PRICE__96");
        }
        if (rule97Attempts(priceBook)) {
            problems.add("PRICE__97");
        }
        return problems;
    }

    /** PRICE__01: attempts > 23. */
    boolean rule1Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 23;
    }

    /** PRICE__02: limitAmount > 500. */
    boolean rule2LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__03: priority < 40. */
    boolean rule3Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 40;
    }

    /** PRICE__04: term > 34. */
    boolean rule4Term(PriceBook priceBook) {
        return priceBook.getTerm() > 34;
    }

    /** PRICE__05: score >= 31. */
    boolean rule5Score(PriceBook priceBook) {
        return priceBook.getScore() >= 31;
    }

    /** PRICE__06: ratePercent > 5.15. */
    boolean rule6RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("5.15")) > 0;
    }

    /** PRICE__07: feeAmount < 5000. */
    boolean rule7FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__08: amount < 250. */
    boolean rule8Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__09: attempts < 7. */
    boolean rule9Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 7;
    }

    /** PRICE__10: limitAmount < 500. */
    boolean rule10LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__11: priority >= 39. */
    boolean rule11Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 39;
    }

    /** PRICE__12: term < 2. */
    boolean rule12Term(PriceBook priceBook) {
        return priceBook.getTerm() < 2;
    }

    /** PRICE__13: score >= 16. */
    boolean rule13Score(PriceBook priceBook) {
        return priceBook.getScore() >= 16;
    }

    /** PRICE__14: ratePercent > 19.65. */
    boolean rule14RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("19.65")) > 0;
    }

    /** PRICE__15: feeAmount >= 500. */
    boolean rule15FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__16: amount >= 5000. */
    boolean rule16Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRICE__17: attempts > 5. */
    boolean rule17Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 5;
    }

    /** PRICE__18: limitAmount > 500. */
    boolean rule18LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__19: priority < 12. */
    boolean rule19Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 12;
    }

    /** PRICE__20: term > 20. */
    boolean rule20Term(PriceBook priceBook) {
        return priceBook.getTerm() > 20;
    }

    /** PRICE__21: score > 29. */
    boolean rule21Score(PriceBook priceBook) {
        return priceBook.getScore() > 29;
    }

    /** PRICE__22: ratePercent > 4.18. */
    boolean rule22RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("4.18")) > 0;
    }

    /** PRICE__23: feeAmount < 500. */
    boolean rule23FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__24: amount > 25000. */
    boolean rule24Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__25: attempts > 18. */
    boolean rule25Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 18;
    }

    /** PRICE__26: limitAmount < 25000. */
    boolean rule26LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__27: priority > 32. */
    boolean rule27Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 32;
    }

    /** PRICE__28: term >= 23. */
    boolean rule28Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 23;
    }

    /** PRICE__29: score < 4. */
    boolean rule29Score(PriceBook priceBook) {
        return priceBook.getScore() < 4;
    }

    /** PRICE__30: ratePercent >= 28.82. */
    boolean rule30RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("28.82")) >= 0;
    }

    /** PRICE__31: feeAmount >= 250. */
    boolean rule31FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__32: amount > 1000. */
    boolean rule32Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__33: attempts < 34. */
    boolean rule33Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 34;
    }

    /** PRICE__34: limitAmount >= 10000. */
    boolean rule34LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__35: priority >= 21. */
    boolean rule35Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 21;
    }

    /** PRICE__36: term > 9. */
    boolean rule36Term(PriceBook priceBook) {
        return priceBook.getTerm() > 9;
    }

    /** PRICE__37: score > 7. */
    boolean rule37Score(PriceBook priceBook) {
        return priceBook.getScore() > 7;
    }

    /** PRICE__38: ratePercent < 16.34. */
    boolean rule38RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("16.34")) < 0;
    }

    /** PRICE__39: feeAmount >= 25000. */
    boolean rule39FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRICE__40: amount >= 25000. */
    boolean rule40Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRICE__41: attempts < 36. */
    boolean rule41Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 36;
    }

    /** PRICE__42: limitAmount < 10000. */
    boolean rule42LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__43: priority < 13. */
    boolean rule43Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 13;
    }

    /** PRICE__44: term > 6. */
    boolean rule44Term(PriceBook priceBook) {
        return priceBook.getTerm() > 6;
    }

    /** PRICE__45: score > 22. */
    boolean rule45Score(PriceBook priceBook) {
        return priceBook.getScore() > 22;
    }

    /** PRICE__46: ratePercent >= 25.56. */
    boolean rule46RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("25.56")) >= 0;
    }

    /** PRICE__47: feeAmount >= 2500. */
    boolean rule47FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRICE__48: amount >= 1000. */
    boolean rule48Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__49: attempts > 22. */
    boolean rule49Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 22;
    }

    /** PRICE__50: limitAmount < 5000. */
    boolean rule50LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__51: priority > 32. */
    boolean rule51Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 32;
    }

    /** PRICE__52: term < 27. */
    boolean rule52Term(PriceBook priceBook) {
        return priceBook.getTerm() < 27;
    }

    /** PRICE__53: score >= 3. */
    boolean rule53Score(PriceBook priceBook) {
        return priceBook.getScore() >= 3;
    }

    /** PRICE__54: ratePercent > 11.45. */
    boolean rule54RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("11.45")) > 0;
    }

    /** PRICE__55: feeAmount < 5000. */
    boolean rule55FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__56: amount < 2500. */
    boolean rule56Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRICE__57: attempts < 26. */
    boolean rule57Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 26;
    }

    /** PRICE__58: limitAmount > 250. */
    boolean rule58LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRICE__59: priority < 13. */
    boolean rule59Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 13;
    }

    /** PRICE__60: term < 20. */
    boolean rule60Term(PriceBook priceBook) {
        return priceBook.getTerm() < 20;
    }

    /** PRICE__61: score >= 22. */
    boolean rule61Score(PriceBook priceBook) {
        return priceBook.getScore() >= 22;
    }

    /** PRICE__62: ratePercent >= 29.77. */
    boolean rule62RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("29.77")) >= 0;
    }

    /** PRICE__63: feeAmount > 25000. */
    boolean rule63FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__64: amount > 500. */
    boolean rule64Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__65: attempts > 24. */
    boolean rule65Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 24;
    }

    /** PRICE__66: limitAmount > 250. */
    boolean rule66LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRICE__67: priority < 8. */
    boolean rule67Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 8;
    }

    /** PRICE__68: term >= 22. */
    boolean rule68Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 22;
    }

    /** PRICE__69: score > 25. */
    boolean rule69Score(PriceBook priceBook) {
        return priceBook.getScore() > 25;
    }

    /** PRICE__70: ratePercent > 6.15. */
    boolean rule70RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("6.15")) > 0;
    }

    /** PRICE__71: feeAmount >= 500. */
    boolean rule71FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__72: amount > 5000. */
    boolean rule72Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRICE__73: attempts < 18. */
    boolean rule73Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 18;
    }

    /** PRICE__74: limitAmount >= 2500. */
    boolean rule74LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRICE__75: priority < 2. */
    boolean rule75Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 2;
    }

    /** PRICE__76: term >= 33. */
    boolean rule76Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 33;
    }

    /** PRICE__77: score > 35. */
    boolean rule77Score(PriceBook priceBook) {
        return priceBook.getScore() > 35;
    }

    /** PRICE__78: ratePercent >= 4.93. */
    boolean rule78RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("4.93")) >= 0;
    }

    /** PRICE__79: feeAmount >= 250. */
    boolean rule79FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__80: amount < 2500. */
    boolean rule80Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRICE__81: attempts < 14. */
    boolean rule81Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 14;
    }

    /** PRICE__82: limitAmount > 1000. */
    boolean rule82LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__83: priority >= 30. */
    boolean rule83Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 30;
    }

    /** PRICE__84: term > 10. */
    boolean rule84Term(PriceBook priceBook) {
        return priceBook.getTerm() > 10;
    }

    /** PRICE__85: score >= 7. */
    boolean rule85Score(PriceBook priceBook) {
        return priceBook.getScore() >= 7;
    }

    /** PRICE__86: ratePercent > 21.89. */
    boolean rule86RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("21.89")) > 0;
    }

    /** PRICE__87: feeAmount > 500. */
    boolean rule87FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__88: amount > 2500. */
    boolean rule88Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__89: attempts < 27. */
    boolean rule89Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 27;
    }

    /** PRICE__90: limitAmount < 25000. */
    boolean rule90LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__91: priority < 10. */
    boolean rule91Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 10;
    }

    /** PRICE__92: term >= 28. */
    boolean rule92Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 28;
    }

    /** PRICE__93: score > 14. */
    boolean rule93Score(PriceBook priceBook) {
        return priceBook.getScore() > 14;
    }

    /** PRICE__94: ratePercent >= 29.29. */
    boolean rule94RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("29.29")) >= 0;
    }

    /** PRICE__95: feeAmount > 5000. */
    boolean rule95FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRICE__96: amount >= 10000. */
    boolean rule96Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__97: attempts > 30. */
    boolean rule97Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 30;
    }
}
