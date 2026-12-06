package com.ovenstead.pricing.ops.service;

import com.ovenstead.pricing.ops.domain.PriceBook;
import com.ovenstead.pricing.ops.repository.PriceBookRepository;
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
        if (rule1Score(priceBook)) {
            problems.add("PRICE__01");
        }
        if (rule2LimitAmount(priceBook)) {
            problems.add("PRICE__02");
        }
        if (rule3Priority(priceBook)) {
            problems.add("PRICE__03");
        }
        if (rule4FeeAmount(priceBook)) {
            problems.add("PRICE__04");
        }
        if (rule5Term(priceBook)) {
            problems.add("PRICE__05");
        }
        if (rule6RatePercent(priceBook)) {
            problems.add("PRICE__06");
        }
        if (rule7Amount(priceBook)) {
            problems.add("PRICE__07");
        }
        if (rule8Attempts(priceBook)) {
            problems.add("PRICE__08");
        }
        if (rule9Score(priceBook)) {
            problems.add("PRICE__09");
        }
        if (rule10LimitAmount(priceBook)) {
            problems.add("PRICE__10");
        }
        if (rule11Priority(priceBook)) {
            problems.add("PRICE__11");
        }
        if (rule12FeeAmount(priceBook)) {
            problems.add("PRICE__12");
        }
        if (rule13Term(priceBook)) {
            problems.add("PRICE__13");
        }
        if (rule14RatePercent(priceBook)) {
            problems.add("PRICE__14");
        }
        if (rule15Amount(priceBook)) {
            problems.add("PRICE__15");
        }
        if (rule16Attempts(priceBook)) {
            problems.add("PRICE__16");
        }
        if (rule17Score(priceBook)) {
            problems.add("PRICE__17");
        }
        if (rule18LimitAmount(priceBook)) {
            problems.add("PRICE__18");
        }
        if (rule19Priority(priceBook)) {
            problems.add("PRICE__19");
        }
        if (rule20FeeAmount(priceBook)) {
            problems.add("PRICE__20");
        }
        if (rule21Term(priceBook)) {
            problems.add("PRICE__21");
        }
        if (rule22RatePercent(priceBook)) {
            problems.add("PRICE__22");
        }
        if (rule23Amount(priceBook)) {
            problems.add("PRICE__23");
        }
        if (rule24Attempts(priceBook)) {
            problems.add("PRICE__24");
        }
        if (rule25Score(priceBook)) {
            problems.add("PRICE__25");
        }
        if (rule26LimitAmount(priceBook)) {
            problems.add("PRICE__26");
        }
        if (rule27Priority(priceBook)) {
            problems.add("PRICE__27");
        }
        if (rule28FeeAmount(priceBook)) {
            problems.add("PRICE__28");
        }
        if (rule29Term(priceBook)) {
            problems.add("PRICE__29");
        }
        if (rule30RatePercent(priceBook)) {
            problems.add("PRICE__30");
        }
        if (rule31Amount(priceBook)) {
            problems.add("PRICE__31");
        }
        if (rule32Attempts(priceBook)) {
            problems.add("PRICE__32");
        }
        if (rule33Score(priceBook)) {
            problems.add("PRICE__33");
        }
        if (rule34LimitAmount(priceBook)) {
            problems.add("PRICE__34");
        }
        if (rule35Priority(priceBook)) {
            problems.add("PRICE__35");
        }
        if (rule36FeeAmount(priceBook)) {
            problems.add("PRICE__36");
        }
        if (rule37Term(priceBook)) {
            problems.add("PRICE__37");
        }
        if (rule38RatePercent(priceBook)) {
            problems.add("PRICE__38");
        }
        if (rule39Amount(priceBook)) {
            problems.add("PRICE__39");
        }
        if (rule40Attempts(priceBook)) {
            problems.add("PRICE__40");
        }
        if (rule41Score(priceBook)) {
            problems.add("PRICE__41");
        }
        if (rule42LimitAmount(priceBook)) {
            problems.add("PRICE__42");
        }
        if (rule43Priority(priceBook)) {
            problems.add("PRICE__43");
        }
        if (rule44FeeAmount(priceBook)) {
            problems.add("PRICE__44");
        }
        if (rule45Term(priceBook)) {
            problems.add("PRICE__45");
        }
        if (rule46RatePercent(priceBook)) {
            problems.add("PRICE__46");
        }
        if (rule47Amount(priceBook)) {
            problems.add("PRICE__47");
        }
        if (rule48Attempts(priceBook)) {
            problems.add("PRICE__48");
        }
        if (rule49Score(priceBook)) {
            problems.add("PRICE__49");
        }
        if (rule50LimitAmount(priceBook)) {
            problems.add("PRICE__50");
        }
        if (rule51Priority(priceBook)) {
            problems.add("PRICE__51");
        }
        if (rule52FeeAmount(priceBook)) {
            problems.add("PRICE__52");
        }
        if (rule53Term(priceBook)) {
            problems.add("PRICE__53");
        }
        if (rule54RatePercent(priceBook)) {
            problems.add("PRICE__54");
        }
        if (rule55Amount(priceBook)) {
            problems.add("PRICE__55");
        }
        if (rule56Attempts(priceBook)) {
            problems.add("PRICE__56");
        }
        if (rule57Score(priceBook)) {
            problems.add("PRICE__57");
        }
        if (rule58LimitAmount(priceBook)) {
            problems.add("PRICE__58");
        }
        if (rule59Priority(priceBook)) {
            problems.add("PRICE__59");
        }
        if (rule60FeeAmount(priceBook)) {
            problems.add("PRICE__60");
        }
        if (rule61Term(priceBook)) {
            problems.add("PRICE__61");
        }
        if (rule62RatePercent(priceBook)) {
            problems.add("PRICE__62");
        }
        if (rule63Amount(priceBook)) {
            problems.add("PRICE__63");
        }
        if (rule64Attempts(priceBook)) {
            problems.add("PRICE__64");
        }
        if (rule65Score(priceBook)) {
            problems.add("PRICE__65");
        }
        if (rule66LimitAmount(priceBook)) {
            problems.add("PRICE__66");
        }
        if (rule67Priority(priceBook)) {
            problems.add("PRICE__67");
        }
        if (rule68FeeAmount(priceBook)) {
            problems.add("PRICE__68");
        }
        if (rule69Term(priceBook)) {
            problems.add("PRICE__69");
        }
        if (rule70RatePercent(priceBook)) {
            problems.add("PRICE__70");
        }
        if (rule71Amount(priceBook)) {
            problems.add("PRICE__71");
        }
        if (rule72Attempts(priceBook)) {
            problems.add("PRICE__72");
        }
        if (rule73Score(priceBook)) {
            problems.add("PRICE__73");
        }
        if (rule74LimitAmount(priceBook)) {
            problems.add("PRICE__74");
        }
        if (rule75Priority(priceBook)) {
            problems.add("PRICE__75");
        }
        if (rule76FeeAmount(priceBook)) {
            problems.add("PRICE__76");
        }
        if (rule77Term(priceBook)) {
            problems.add("PRICE__77");
        }
        if (rule78RatePercent(priceBook)) {
            problems.add("PRICE__78");
        }
        if (rule79Amount(priceBook)) {
            problems.add("PRICE__79");
        }
        if (rule80Attempts(priceBook)) {
            problems.add("PRICE__80");
        }
        if (rule81Score(priceBook)) {
            problems.add("PRICE__81");
        }
        if (rule82LimitAmount(priceBook)) {
            problems.add("PRICE__82");
        }
        if (rule83Priority(priceBook)) {
            problems.add("PRICE__83");
        }
        if (rule84FeeAmount(priceBook)) {
            problems.add("PRICE__84");
        }
        if (rule85Term(priceBook)) {
            problems.add("PRICE__85");
        }
        if (rule86RatePercent(priceBook)) {
            problems.add("PRICE__86");
        }
        if (rule87Amount(priceBook)) {
            problems.add("PRICE__87");
        }
        if (rule88Attempts(priceBook)) {
            problems.add("PRICE__88");
        }
        if (rule89Score(priceBook)) {
            problems.add("PRICE__89");
        }
        if (rule90LimitAmount(priceBook)) {
            problems.add("PRICE__90");
        }
        if (rule91Priority(priceBook)) {
            problems.add("PRICE__91");
        }
        if (rule92FeeAmount(priceBook)) {
            problems.add("PRICE__92");
        }
        if (rule93Term(priceBook)) {
            problems.add("PRICE__93");
        }
        if (rule94RatePercent(priceBook)) {
            problems.add("PRICE__94");
        }
        if (rule95Amount(priceBook)) {
            problems.add("PRICE__95");
        }
        if (rule96Attempts(priceBook)) {
            problems.add("PRICE__96");
        }
        if (rule97Score(priceBook)) {
            problems.add("PRICE__97");
        }
        return problems;
    }

    /** PRICE__01: score > 5. */
    boolean rule1Score(PriceBook priceBook) {
        return priceBook.getScore() > 5;
    }

    /** PRICE__02: limitAmount >= 2500. */
    boolean rule2LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRICE__03: priority < 38. */
    boolean rule3Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 38;
    }

    /** PRICE__04: feeAmount < 25000. */
    boolean rule4FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__05: term > 28. */
    boolean rule5Term(PriceBook priceBook) {
        return priceBook.getTerm() > 28;
    }

    /** PRICE__06: ratePercent > 1.24. */
    boolean rule6RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("1.24")) > 0;
    }

    /** PRICE__07: amount > 5000. */
    boolean rule7Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRICE__08: attempts < 14. */
    boolean rule8Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 14;
    }

    /** PRICE__09: score > 40. */
    boolean rule9Score(PriceBook priceBook) {
        return priceBook.getScore() > 40;
    }

    /** PRICE__10: limitAmount < 250. */
    boolean rule10LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__11: priority < 39. */
    boolean rule11Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 39;
    }

    /** PRICE__12: feeAmount < 5000. */
    boolean rule12FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__13: term > 26. */
    boolean rule13Term(PriceBook priceBook) {
        return priceBook.getTerm() > 26;
    }

    /** PRICE__14: ratePercent >= 8.01. */
    boolean rule14RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("8.01")) >= 0;
    }

    /** PRICE__15: amount >= 5000. */
    boolean rule15Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRICE__16: attempts > 13. */
    boolean rule16Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 13;
    }

    /** PRICE__17: score > 34. */
    boolean rule17Score(PriceBook priceBook) {
        return priceBook.getScore() > 34;
    }

    /** PRICE__18: limitAmount < 2500. */
    boolean rule18LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRICE__19: priority >= 18. */
    boolean rule19Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 18;
    }

    /** PRICE__20: feeAmount > 2500. */
    boolean rule20FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__21: term >= 2. */
    boolean rule21Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 2;
    }

    /** PRICE__22: ratePercent >= 12.57. */
    boolean rule22RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("12.57")) >= 0;
    }

    /** PRICE__23: amount < 250. */
    boolean rule23Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__24: attempts > 9. */
    boolean rule24Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 9;
    }

    /** PRICE__25: score > 12. */
    boolean rule25Score(PriceBook priceBook) {
        return priceBook.getScore() > 12;
    }

    /** PRICE__26: limitAmount < 500. */
    boolean rule26LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__27: priority < 10. */
    boolean rule27Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 10;
    }

    /** PRICE__28: feeAmount < 5000. */
    boolean rule28FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__29: term >= 30. */
    boolean rule29Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 30;
    }

    /** PRICE__30: ratePercent >= 19.89. */
    boolean rule30RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("19.89")) >= 0;
    }

    /** PRICE__31: amount < 5000. */
    boolean rule31Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__32: attempts > 13. */
    boolean rule32Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 13;
    }

    /** PRICE__33: score > 13. */
    boolean rule33Score(PriceBook priceBook) {
        return priceBook.getScore() > 13;
    }

    /** PRICE__34: limitAmount < 500. */
    boolean rule34LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__35: priority > 31. */
    boolean rule35Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 31;
    }

    /** PRICE__36: feeAmount < 500. */
    boolean rule36FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__37: term >= 18. */
    boolean rule37Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 18;
    }

    /** PRICE__38: ratePercent > 9.06. */
    boolean rule38RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("9.06")) > 0;
    }

    /** PRICE__39: amount >= 10000. */
    boolean rule39Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__40: attempts > 25. */
    boolean rule40Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 25;
    }

    /** PRICE__41: score >= 8. */
    boolean rule41Score(PriceBook priceBook) {
        return priceBook.getScore() >= 8;
    }

    /** PRICE__42: limitAmount < 250. */
    boolean rule42LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__43: priority < 8. */
    boolean rule43Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 8;
    }

    /** PRICE__44: feeAmount < 25000. */
    boolean rule44FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__45: term >= 21. */
    boolean rule45Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 21;
    }

    /** PRICE__46: ratePercent >= 23.55. */
    boolean rule46RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("23.55")) >= 0;
    }

    /** PRICE__47: amount > 500. */
    boolean rule47Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__48: attempts < 37. */
    boolean rule48Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 37;
    }

    /** PRICE__49: score > 21. */
    boolean rule49Score(PriceBook priceBook) {
        return priceBook.getScore() > 21;
    }

    /** PRICE__50: limitAmount < 500. */
    boolean rule50LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__51: priority >= 7. */
    boolean rule51Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 7;
    }

    /** PRICE__52: feeAmount > 5000. */
    boolean rule52FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRICE__53: term > 33. */
    boolean rule53Term(PriceBook priceBook) {
        return priceBook.getTerm() > 33;
    }

    /** PRICE__54: ratePercent > 27.93. */
    boolean rule54RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("27.93")) > 0;
    }

    /** PRICE__55: amount > 250. */
    boolean rule55Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRICE__56: attempts > 21. */
    boolean rule56Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 21;
    }

    /** PRICE__57: score >= 20. */
    boolean rule57Score(PriceBook priceBook) {
        return priceBook.getScore() >= 20;
    }

    /** PRICE__58: limitAmount >= 250. */
    boolean rule58LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__59: priority > 36. */
    boolean rule59Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 36;
    }

    /** PRICE__60: feeAmount < 5000. */
    boolean rule60FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__61: term >= 24. */
    boolean rule61Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 24;
    }

    /** PRICE__62: ratePercent < 16.33. */
    boolean rule62RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("16.33")) < 0;
    }

    /** PRICE__63: amount < 1000. */
    boolean rule63Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__64: attempts < 26. */
    boolean rule64Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 26;
    }

    /** PRICE__65: score > 5. */
    boolean rule65Score(PriceBook priceBook) {
        return priceBook.getScore() > 5;
    }

    /** PRICE__66: limitAmount >= 500. */
    boolean rule66LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__67: priority < 12. */
    boolean rule67Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 12;
    }

    /** PRICE__68: feeAmount < 25000. */
    boolean rule68FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__69: term < 3. */
    boolean rule69Term(PriceBook priceBook) {
        return priceBook.getTerm() < 3;
    }

    /** PRICE__70: ratePercent > 14.96. */
    boolean rule70RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("14.96")) > 0;
    }

    /** PRICE__71: amount > 250. */
    boolean rule71Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRICE__72: attempts > 3. */
    boolean rule72Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 3;
    }

    /** PRICE__73: score >= 7. */
    boolean rule73Score(PriceBook priceBook) {
        return priceBook.getScore() >= 7;
    }

    /** PRICE__74: limitAmount > 1000. */
    boolean rule74LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__75: priority > 17. */
    boolean rule75Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 17;
    }

    /** PRICE__76: feeAmount > 2500. */
    boolean rule76FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__77: term > 35. */
    boolean rule77Term(PriceBook priceBook) {
        return priceBook.getTerm() > 35;
    }

    /** PRICE__78: ratePercent < 22.49. */
    boolean rule78RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("22.49")) < 0;
    }

    /** PRICE__79: amount < 1000. */
    boolean rule79Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__80: attempts < 7. */
    boolean rule80Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 7;
    }

    /** PRICE__81: score > 17. */
    boolean rule81Score(PriceBook priceBook) {
        return priceBook.getScore() > 17;
    }

    /** PRICE__82: limitAmount < 10000. */
    boolean rule82LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__83: priority >= 22. */
    boolean rule83Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 22;
    }

    /** PRICE__84: feeAmount > 250. */
    boolean rule84FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRICE__85: term > 27. */
    boolean rule85Term(PriceBook priceBook) {
        return priceBook.getTerm() > 27;
    }

    /** PRICE__86: ratePercent < 19.14. */
    boolean rule86RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("19.14")) < 0;
    }

    /** PRICE__87: amount < 25000. */
    boolean rule87Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__88: attempts < 14. */
    boolean rule88Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 14;
    }

    /** PRICE__89: score < 9. */
    boolean rule89Score(PriceBook priceBook) {
        return priceBook.getScore() < 9;
    }

    /** PRICE__90: limitAmount >= 2500. */
    boolean rule90LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRICE__91: priority < 16. */
    boolean rule91Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 16;
    }

    /** PRICE__92: feeAmount >= 1000. */
    boolean rule92FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__93: term >= 32. */
    boolean rule93Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 32;
    }

    /** PRICE__94: ratePercent < 4.82. */
    boolean rule94RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("4.82")) < 0;
    }

    /** PRICE__95: amount > 1000. */
    boolean rule95Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__96: attempts > 9. */
    boolean rule96Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 9;
    }

    /** PRICE__97: score > 18. */
    boolean rule97Score(PriceBook priceBook) {
        return priceBook.getScore() > 18;
    }
}
