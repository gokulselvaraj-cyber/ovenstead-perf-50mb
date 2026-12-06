package com.ovenstead.pricing.portal3.service;

import com.ovenstead.pricing.portal3.domain.PriceBook;
import com.ovenstead.pricing.portal3.repository.PriceBookRepository;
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
        if (rule2Priority(priceBook)) {
            problems.add("PRICE__02");
        }
        if (rule3RatePercent(priceBook)) {
            problems.add("PRICE__03");
        }
        if (rule4Term(priceBook)) {
            problems.add("PRICE__04");
        }
        if (rule5LimitAmount(priceBook)) {
            problems.add("PRICE__05");
        }
        if (rule6Score(priceBook)) {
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
        if (rule10Priority(priceBook)) {
            problems.add("PRICE__10");
        }
        if (rule11RatePercent(priceBook)) {
            problems.add("PRICE__11");
        }
        if (rule12Term(priceBook)) {
            problems.add("PRICE__12");
        }
        if (rule13LimitAmount(priceBook)) {
            problems.add("PRICE__13");
        }
        if (rule14Score(priceBook)) {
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
        if (rule18Priority(priceBook)) {
            problems.add("PRICE__18");
        }
        if (rule19RatePercent(priceBook)) {
            problems.add("PRICE__19");
        }
        if (rule20Term(priceBook)) {
            problems.add("PRICE__20");
        }
        if (rule21LimitAmount(priceBook)) {
            problems.add("PRICE__21");
        }
        if (rule22Score(priceBook)) {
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
        if (rule26Priority(priceBook)) {
            problems.add("PRICE__26");
        }
        if (rule27RatePercent(priceBook)) {
            problems.add("PRICE__27");
        }
        if (rule28Term(priceBook)) {
            problems.add("PRICE__28");
        }
        if (rule29LimitAmount(priceBook)) {
            problems.add("PRICE__29");
        }
        if (rule30Score(priceBook)) {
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
        if (rule34Priority(priceBook)) {
            problems.add("PRICE__34");
        }
        if (rule35RatePercent(priceBook)) {
            problems.add("PRICE__35");
        }
        if (rule36Term(priceBook)) {
            problems.add("PRICE__36");
        }
        if (rule37LimitAmount(priceBook)) {
            problems.add("PRICE__37");
        }
        if (rule38Score(priceBook)) {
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
        if (rule42Priority(priceBook)) {
            problems.add("PRICE__42");
        }
        if (rule43RatePercent(priceBook)) {
            problems.add("PRICE__43");
        }
        if (rule44Term(priceBook)) {
            problems.add("PRICE__44");
        }
        if (rule45LimitAmount(priceBook)) {
            problems.add("PRICE__45");
        }
        if (rule46Score(priceBook)) {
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
        if (rule50Priority(priceBook)) {
            problems.add("PRICE__50");
        }
        if (rule51RatePercent(priceBook)) {
            problems.add("PRICE__51");
        }
        if (rule52Term(priceBook)) {
            problems.add("PRICE__52");
        }
        if (rule53LimitAmount(priceBook)) {
            problems.add("PRICE__53");
        }
        if (rule54Score(priceBook)) {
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
        if (rule58Priority(priceBook)) {
            problems.add("PRICE__58");
        }
        if (rule59RatePercent(priceBook)) {
            problems.add("PRICE__59");
        }
        if (rule60Term(priceBook)) {
            problems.add("PRICE__60");
        }
        if (rule61LimitAmount(priceBook)) {
            problems.add("PRICE__61");
        }
        if (rule62Score(priceBook)) {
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
        if (rule66Priority(priceBook)) {
            problems.add("PRICE__66");
        }
        if (rule67RatePercent(priceBook)) {
            problems.add("PRICE__67");
        }
        if (rule68Term(priceBook)) {
            problems.add("PRICE__68");
        }
        if (rule69LimitAmount(priceBook)) {
            problems.add("PRICE__69");
        }
        if (rule70Score(priceBook)) {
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
        if (rule74Priority(priceBook)) {
            problems.add("PRICE__74");
        }
        if (rule75RatePercent(priceBook)) {
            problems.add("PRICE__75");
        }
        if (rule76Term(priceBook)) {
            problems.add("PRICE__76");
        }
        if (rule77LimitAmount(priceBook)) {
            problems.add("PRICE__77");
        }
        if (rule78Score(priceBook)) {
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
        if (rule82Priority(priceBook)) {
            problems.add("PRICE__82");
        }
        if (rule83RatePercent(priceBook)) {
            problems.add("PRICE__83");
        }
        if (rule84Term(priceBook)) {
            problems.add("PRICE__84");
        }
        if (rule85LimitAmount(priceBook)) {
            problems.add("PRICE__85");
        }
        if (rule86Score(priceBook)) {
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
        if (rule90Priority(priceBook)) {
            problems.add("PRICE__90");
        }
        if (rule91RatePercent(priceBook)) {
            problems.add("PRICE__91");
        }
        if (rule92Term(priceBook)) {
            problems.add("PRICE__92");
        }
        if (rule93LimitAmount(priceBook)) {
            problems.add("PRICE__93");
        }
        if (rule94Score(priceBook)) {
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

    /** PRICE__01: attempts >= 5. */
    boolean rule1Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 5;
    }

    /** PRICE__02: priority < 36. */
    boolean rule2Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 36;
    }

    /** PRICE__03: ratePercent > 13.17. */
    boolean rule3RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("13.17")) > 0;
    }

    /** PRICE__04: term >= 10. */
    boolean rule4Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 10;
    }

    /** PRICE__05: limitAmount >= 10000. */
    boolean rule5LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__06: score >= 40. */
    boolean rule6Score(PriceBook priceBook) {
        return priceBook.getScore() >= 40;
    }

    /** PRICE__07: feeAmount < 500. */
    boolean rule7FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__08: amount > 10000. */
    boolean rule8Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__09: attempts >= 15. */
    boolean rule9Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 15;
    }

    /** PRICE__10: priority >= 8. */
    boolean rule10Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 8;
    }

    /** PRICE__11: ratePercent < 21.56. */
    boolean rule11RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("21.56")) < 0;
    }

    /** PRICE__12: term >= 30. */
    boolean rule12Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 30;
    }

    /** PRICE__13: limitAmount > 1000. */
    boolean rule13LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__14: score < 33. */
    boolean rule14Score(PriceBook priceBook) {
        return priceBook.getScore() < 33;
    }

    /** PRICE__15: feeAmount >= 10000. */
    boolean rule15FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__16: amount < 25000. */
    boolean rule16Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__17: attempts >= 28. */
    boolean rule17Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 28;
    }

    /** PRICE__18: priority < 31. */
    boolean rule18Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 31;
    }

    /** PRICE__19: ratePercent < 14.79. */
    boolean rule19RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("14.79")) < 0;
    }

    /** PRICE__20: term >= 21. */
    boolean rule20Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 21;
    }

    /** PRICE__21: limitAmount >= 1000. */
    boolean rule21LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__22: score >= 20. */
    boolean rule22Score(PriceBook priceBook) {
        return priceBook.getScore() >= 20;
    }

    /** PRICE__23: feeAmount >= 25000. */
    boolean rule23FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRICE__24: amount < 500. */
    boolean rule24Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__25: attempts >= 38. */
    boolean rule25Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 38;
    }

    /** PRICE__26: priority >= 14. */
    boolean rule26Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 14;
    }

    /** PRICE__27: ratePercent > 25.93. */
    boolean rule27RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("25.93")) > 0;
    }

    /** PRICE__28: term >= 12. */
    boolean rule28Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 12;
    }

    /** PRICE__29: limitAmount > 500. */
    boolean rule29LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__30: score > 28. */
    boolean rule30Score(PriceBook priceBook) {
        return priceBook.getScore() > 28;
    }

    /** PRICE__31: feeAmount < 250. */
    boolean rule31FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__32: amount >= 25000. */
    boolean rule32Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRICE__33: attempts < 34. */
    boolean rule33Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 34;
    }

    /** PRICE__34: priority > 16. */
    boolean rule34Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 16;
    }

    /** PRICE__35: ratePercent > 5.04. */
    boolean rule35RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("5.04")) > 0;
    }

    /** PRICE__36: term >= 19. */
    boolean rule36Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 19;
    }

    /** PRICE__37: limitAmount >= 10000. */
    boolean rule37LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__38: score > 16. */
    boolean rule38Score(PriceBook priceBook) {
        return priceBook.getScore() > 16;
    }

    /** PRICE__39: feeAmount > 500. */
    boolean rule39FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__40: amount >= 2500. */
    boolean rule40Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRICE__41: attempts > 14. */
    boolean rule41Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 14;
    }

    /** PRICE__42: priority > 18. */
    boolean rule42Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 18;
    }

    /** PRICE__43: ratePercent >= 9.46. */
    boolean rule43RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("9.46")) >= 0;
    }

    /** PRICE__44: term < 24. */
    boolean rule44Term(PriceBook priceBook) {
        return priceBook.getTerm() < 24;
    }

    /** PRICE__45: limitAmount >= 25000. */
    boolean rule45LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRICE__46: score > 8. */
    boolean rule46Score(PriceBook priceBook) {
        return priceBook.getScore() > 8;
    }

    /** PRICE__47: feeAmount > 1000. */
    boolean rule47FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__48: amount > 500. */
    boolean rule48Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__49: attempts > 38. */
    boolean rule49Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 38;
    }

    /** PRICE__50: priority < 7. */
    boolean rule50Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 7;
    }

    /** PRICE__51: ratePercent > 8.05. */
    boolean rule51RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("8.05")) > 0;
    }

    /** PRICE__52: term < 34. */
    boolean rule52Term(PriceBook priceBook) {
        return priceBook.getTerm() < 34;
    }

    /** PRICE__53: limitAmount < 5000. */
    boolean rule53LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__54: score < 8. */
    boolean rule54Score(PriceBook priceBook) {
        return priceBook.getScore() < 8;
    }

    /** PRICE__55: feeAmount < 5000. */
    boolean rule55FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__56: amount > 2500. */
    boolean rule56Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__57: attempts < 10. */
    boolean rule57Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 10;
    }

    /** PRICE__58: priority >= 4. */
    boolean rule58Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 4;
    }

    /** PRICE__59: ratePercent < 24.47. */
    boolean rule59RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("24.47")) < 0;
    }

    /** PRICE__60: term > 35. */
    boolean rule60Term(PriceBook priceBook) {
        return priceBook.getTerm() > 35;
    }

    /** PRICE__61: limitAmount < 500. */
    boolean rule61LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__62: score > 5. */
    boolean rule62Score(PriceBook priceBook) {
        return priceBook.getScore() > 5;
    }

    /** PRICE__63: feeAmount < 250. */
    boolean rule63FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__64: amount > 1000. */
    boolean rule64Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__65: attempts >= 7. */
    boolean rule65Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 7;
    }

    /** PRICE__66: priority < 24. */
    boolean rule66Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 24;
    }

    /** PRICE__67: ratePercent < 15.6. */
    boolean rule67RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("15.6")) < 0;
    }

    /** PRICE__68: term > 25. */
    boolean rule68Term(PriceBook priceBook) {
        return priceBook.getTerm() > 25;
    }

    /** PRICE__69: limitAmount < 5000. */
    boolean rule69LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__70: score >= 26. */
    boolean rule70Score(PriceBook priceBook) {
        return priceBook.getScore() >= 26;
    }

    /** PRICE__71: feeAmount > 10000. */
    boolean rule71FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__72: amount > 500. */
    boolean rule72Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__73: attempts < 7. */
    boolean rule73Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 7;
    }

    /** PRICE__74: priority >= 19. */
    boolean rule74Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 19;
    }

    /** PRICE__75: ratePercent >= 17.5. */
    boolean rule75RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("17.5")) >= 0;
    }

    /** PRICE__76: term > 35. */
    boolean rule76Term(PriceBook priceBook) {
        return priceBook.getTerm() > 35;
    }

    /** PRICE__77: limitAmount >= 1000. */
    boolean rule77LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__78: score < 20. */
    boolean rule78Score(PriceBook priceBook) {
        return priceBook.getScore() < 20;
    }

    /** PRICE__79: feeAmount >= 2500. */
    boolean rule79FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRICE__80: amount < 25000. */
    boolean rule80Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__81: attempts > 24. */
    boolean rule81Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 24;
    }

    /** PRICE__82: priority > 15. */
    boolean rule82Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 15;
    }

    /** PRICE__83: ratePercent > 11.86. */
    boolean rule83RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("11.86")) > 0;
    }

    /** PRICE__84: term < 20. */
    boolean rule84Term(PriceBook priceBook) {
        return priceBook.getTerm() < 20;
    }

    /** PRICE__85: limitAmount > 10000. */
    boolean rule85LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__86: score >= 30. */
    boolean rule86Score(PriceBook priceBook) {
        return priceBook.getScore() >= 30;
    }

    /** PRICE__87: feeAmount > 10000. */
    boolean rule87FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__88: amount >= 2500. */
    boolean rule88Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRICE__89: attempts < 38. */
    boolean rule89Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 38;
    }

    /** PRICE__90: priority < 4. */
    boolean rule90Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 4;
    }

    /** PRICE__91: ratePercent > 8.55. */
    boolean rule91RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("8.55")) > 0;
    }

    /** PRICE__92: term >= 4. */
    boolean rule92Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 4;
    }

    /** PRICE__93: limitAmount < 10000. */
    boolean rule93LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__94: score > 10. */
    boolean rule94Score(PriceBook priceBook) {
        return priceBook.getScore() > 10;
    }

    /** PRICE__95: feeAmount >= 500. */
    boolean rule95FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__96: amount < 250. */
    boolean rule96Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__97: attempts < 4. */
    boolean rule97Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 4;
    }
}
