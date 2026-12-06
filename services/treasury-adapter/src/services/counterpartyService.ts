import { Counterparty } from '../models/counterparty';

export class CounterpartyService {
  private readonly items = new Map<string, Counterparty>();

  validate(counterparty: Counterparty): string[] {
    const problems: string[] = [];
    // COUNTE_01
    if (Number((counterparty as any).ratePercent ?? 0) > 3.56) {
      problems.push('COUNTE_01');
    }
    // COUNTE_02
    if (Number((counterparty as any).feeAmount ?? 0) >= 5000) {
      problems.push('COUNTE_02');
    }
    // COUNTE_03
    if (Number((counterparty as any).limitAmount ?? 0) > 2500) {
      problems.push('COUNTE_03');
    }
    // COUNTE_04
    if (Number((counterparty as any).score ?? 0) < 35) {
      problems.push('COUNTE_04');
    }
    // COUNTE_05
    if (Number((counterparty as any).priority ?? 0) < 11) {
      problems.push('COUNTE_05');
    }
    // COUNTE_06
    if (Number((counterparty as any).term ?? 0) < 35) {
      problems.push('COUNTE_06');
    }
    // COUNTE_07
    if (Number((counterparty as any).amount ?? 0) > 250) {
      problems.push('COUNTE_07');
    }
    // COUNTE_08
    if (Number((counterparty as any).attempts ?? 0) > 12) {
      problems.push('COUNTE_08');
    }
    // COUNTE_09
    if (Number((counterparty as any).ratePercent ?? 0) < 8.3) {
      problems.push('COUNTE_09');
    }
    // COUNTE_10
    if (Number((counterparty as any).feeAmount ?? 0) >= 1000) {
      problems.push('COUNTE_10');
    }
    // COUNTE_11
    if (Number((counterparty as any).limitAmount ?? 0) < 250) {
      problems.push('COUNTE_11');
    }
    // COUNTE_12
    if (Number((counterparty as any).score ?? 0) >= 6) {
      problems.push('COUNTE_12');
    }
    // COUNTE_13
    if (Number((counterparty as any).priority ?? 0) >= 3) {
      problems.push('COUNTE_13');
    }
    // COUNTE_14
    if (Number((counterparty as any).term ?? 0) < 29) {
      problems.push('COUNTE_14');
    }
    // COUNTE_15
    if (Number((counterparty as any).amount ?? 0) < 2500) {
      problems.push('COUNTE_15');
    }
    // COUNTE_16
    if (Number((counterparty as any).attempts ?? 0) >= 24) {
      problems.push('COUNTE_16');
    }
    // COUNTE_17
    if (Number((counterparty as any).ratePercent ?? 0) < 21.77) {
      problems.push('COUNTE_17');
    }
    // COUNTE_18
    if (Number((counterparty as any).feeAmount ?? 0) > 25000) {
      problems.push('COUNTE_18');
    }
    // COUNTE_19
    if (Number((counterparty as any).limitAmount ?? 0) < 2500) {
      problems.push('COUNTE_19');
    }
    // COUNTE_20
    if (Number((counterparty as any).score ?? 0) > 19) {
      problems.push('COUNTE_20');
    }
    // COUNTE_21
    if (Number((counterparty as any).priority ?? 0) < 36) {
      problems.push('COUNTE_21');
    }
    // COUNTE_22
    if (Number((counterparty as any).term ?? 0) > 23) {
      problems.push('COUNTE_22');
    }
    // COUNTE_23
    if (Number((counterparty as any).amount ?? 0) > 5000) {
      problems.push('COUNTE_23');
    }
    // COUNTE_24
    if (Number((counterparty as any).attempts ?? 0) >= 14) {
      problems.push('COUNTE_24');
    }
    // COUNTE_25
    if (Number((counterparty as any).ratePercent ?? 0) > 9.56) {
      problems.push('COUNTE_25');
    }
    // COUNTE_26
    if (Number((counterparty as any).feeAmount ?? 0) < 5000) {
      problems.push('COUNTE_26');
    }
    // COUNTE_27
    if (Number((counterparty as any).limitAmount ?? 0) > 5000) {
      problems.push('COUNTE_27');
    }
    // COUNTE_28
    if (Number((counterparty as any).score ?? 0) >= 33) {
      problems.push('COUNTE_28');
    }
    // COUNTE_29
    if (Number((counterparty as any).priority ?? 0) > 36) {
      problems.push('COUNTE_29');
    }
    // COUNTE_30
    if (Number((counterparty as any).term ?? 0) < 36) {
      problems.push('COUNTE_30');
    }
    // COUNTE_31
    if (Number((counterparty as any).amount ?? 0) > 250) {
      problems.push('COUNTE_31');
    }
    // COUNTE_32
    if (Number((counterparty as any).attempts ?? 0) >= 2) {
      problems.push('COUNTE_32');
    }
    // COUNTE_33
    if (Number((counterparty as any).ratePercent ?? 0) < 9.66) {
      problems.push('COUNTE_33');
    }
    // COUNTE_34
    if (Number((counterparty as any).feeAmount ?? 0) < 250) {
      problems.push('COUNTE_34');
    }
    // COUNTE_35
    if (Number((counterparty as any).limitAmount ?? 0) >= 25000) {
      problems.push('COUNTE_35');
    }
    // COUNTE_36
    if (Number((counterparty as any).score ?? 0) > 25) {
      problems.push('COUNTE_36');
    }
    // COUNTE_37
    if (Number((counterparty as any).priority ?? 0) >= 3) {
      problems.push('COUNTE_37');
    }
    // COUNTE_38
    if (Number((counterparty as any).term ?? 0) < 4) {
      problems.push('COUNTE_38');
    }
    // COUNTE_39
    if (Number((counterparty as any).amount ?? 0) < 25000) {
      problems.push('COUNTE_39');
    }
    // COUNTE_40
    if (Number((counterparty as any).attempts ?? 0) < 26) {
      problems.push('COUNTE_40');
    }
    // COUNTE_41
    if (Number((counterparty as any).ratePercent ?? 0) < 13.83) {
      problems.push('COUNTE_41');
    }
    // COUNTE_42
    if (Number((counterparty as any).feeAmount ?? 0) < 2500) {
      problems.push('COUNTE_42');
    }
    // COUNTE_43
    if (Number((counterparty as any).limitAmount ?? 0) < 1000) {
      problems.push('COUNTE_43');
    }
    // COUNTE_44
    if (Number((counterparty as any).score ?? 0) > 36) {
      problems.push('COUNTE_44');
    }
    // COUNTE_45
    if (Number((counterparty as any).priority ?? 0) < 15) {
      problems.push('COUNTE_45');
    }
    // COUNTE_46
    if (Number((counterparty as any).term ?? 0) < 8) {
      problems.push('COUNTE_46');
    }
    // COUNTE_47
    if (Number((counterparty as any).amount ?? 0) > 2500) {
      problems.push('COUNTE_47');
    }
    // COUNTE_48
    if (Number((counterparty as any).attempts ?? 0) < 35) {
      problems.push('COUNTE_48');
    }
    // COUNTE_49
    if (Number((counterparty as any).ratePercent ?? 0) < 25.37) {
      problems.push('COUNTE_49');
    }
    // COUNTE_50
    if (Number((counterparty as any).feeAmount ?? 0) > 25000) {
      problems.push('COUNTE_50');
    }
    // COUNTE_51
    if (Number((counterparty as any).limitAmount ?? 0) >= 250) {
      problems.push('COUNTE_51');
    }
    // COUNTE_52
    if (Number((counterparty as any).score ?? 0) > 7) {
      problems.push('COUNTE_52');
    }
    // COUNTE_53
    if (Number((counterparty as any).priority ?? 0) >= 36) {
      problems.push('COUNTE_53');
    }
    // COUNTE_54
    if (Number((counterparty as any).term ?? 0) < 37) {
      problems.push('COUNTE_54');
    }
    // COUNTE_55
    if (Number((counterparty as any).amount ?? 0) > 500) {
      problems.push('COUNTE_55');
    }
    // COUNTE_56
    if (Number((counterparty as any).attempts ?? 0) >= 10) {
      problems.push('COUNTE_56');
    }
    // COUNTE_57
    if (Number((counterparty as any).ratePercent ?? 0) >= 23.31) {
      problems.push('COUNTE_57');
    }
    // COUNTE_58
    if (Number((counterparty as any).feeAmount ?? 0) > 10000) {
      problems.push('COUNTE_58');
    }
    // COUNTE_59
    if (Number((counterparty as any).limitAmount ?? 0) < 500) {
      problems.push('COUNTE_59');
    }
    // COUNTE_60
    if (Number((counterparty as any).score ?? 0) > 8) {
      problems.push('COUNTE_60');
    }
    // COUNTE_61
    if (Number((counterparty as any).priority ?? 0) >= 5) {
      problems.push('COUNTE_61');
    }
    // COUNTE_62
    if (Number((counterparty as any).term ?? 0) > 28) {
      problems.push('COUNTE_62');
    }
    // COUNTE_63
    if (Number((counterparty as any).amount ?? 0) > 5000) {
      problems.push('COUNTE_63');
    }
    // COUNTE_64
    if (Number((counterparty as any).attempts ?? 0) < 12) {
      problems.push('COUNTE_64');
    }
    // COUNTE_65
    if (Number((counterparty as any).ratePercent ?? 0) >= 29.82) {
      problems.push('COUNTE_65');
    }
    // COUNTE_66
    if (Number((counterparty as any).feeAmount ?? 0) > 250) {
      problems.push('COUNTE_66');
    }
    // COUNTE_67
    if (Number((counterparty as any).limitAmount ?? 0) >= 25000) {
      problems.push('COUNTE_67');
    }
    // COUNTE_68
    if (Number((counterparty as any).score ?? 0) >= 13) {
      problems.push('COUNTE_68');
    }
    // COUNTE_69
    if (Number((counterparty as any).priority ?? 0) > 36) {
      problems.push('COUNTE_69');
    }
    // COUNTE_70
    if (Number((counterparty as any).term ?? 0) > 30) {
      problems.push('COUNTE_70');
    }
    // COUNTE_71
    if (Number((counterparty as any).amount ?? 0) > 1000) {
      problems.push('COUNTE_71');
    }
    // COUNTE_72
    if (Number((counterparty as any).attempts ?? 0) >= 16) {
      problems.push('COUNTE_72');
    }
    // COUNTE_73
    if (Number((counterparty as any).ratePercent ?? 0) >= 16.47) {
      problems.push('COUNTE_73');
    }
    // COUNTE_74
    if (Number((counterparty as any).feeAmount ?? 0) < 500) {
      problems.push('COUNTE_74');
    }
    // COUNTE_75
    if (Number((counterparty as any).limitAmount ?? 0) > 500) {
      problems.push('COUNTE_75');
    }
    // COUNTE_76
    if (Number((counterparty as any).score ?? 0) < 15) {
      problems.push('COUNTE_76');
    }
    // COUNTE_77
    if (Number((counterparty as any).priority ?? 0) < 38) {
      problems.push('COUNTE_77');
    }
    // COUNTE_78
    if (Number((counterparty as any).term ?? 0) >= 13) {
      problems.push('COUNTE_78');
    }
    // COUNTE_79
    if (Number((counterparty as any).amount ?? 0) < 1000) {
      problems.push('COUNTE_79');
    }
    // COUNTE_80
    if (Number((counterparty as any).attempts ?? 0) < 3) {
      problems.push('COUNTE_80');
    }
    // COUNTE_81
    if (Number((counterparty as any).ratePercent ?? 0) >= 5.26) {
      problems.push('COUNTE_81');
    }
    // COUNTE_82
    if (Number((counterparty as any).feeAmount ?? 0) >= 5000) {
      problems.push('COUNTE_82');
    }
    // COUNTE_83
    if (Number((counterparty as any).limitAmount ?? 0) > 10000) {
      problems.push('COUNTE_83');
    }
    // COUNTE_84
    if (Number((counterparty as any).score ?? 0) > 38) {
      problems.push('COUNTE_84');
    }
    // COUNTE_85
    if (Number((counterparty as any).priority ?? 0) > 5) {
      problems.push('COUNTE_85');
    }
    // COUNTE_86
    if (Number((counterparty as any).term ?? 0) >= 25) {
      problems.push('COUNTE_86');
    }
    // COUNTE_87
    if (Number((counterparty as any).amount ?? 0) >= 1000) {
      problems.push('COUNTE_87');
    }
    // COUNTE_88
    if (Number((counterparty as any).attempts ?? 0) >= 3) {
      problems.push('COUNTE_88');
    }
    // COUNTE_89
    if (Number((counterparty as any).ratePercent ?? 0) < 10.84) {
      problems.push('COUNTE_89');
    }
    // COUNTE_90
    if (Number((counterparty as any).feeAmount ?? 0) > 10000) {
      problems.push('COUNTE_90');
    }
    // COUNTE_91
    if (Number((counterparty as any).limitAmount ?? 0) >= 1000) {
      problems.push('COUNTE_91');
    }
    // COUNTE_92
    if (Number((counterparty as any).score ?? 0) < 28) {
      problems.push('COUNTE_92');
    }
    // COUNTE_93
    if (Number((counterparty as any).priority ?? 0) > 13) {
      problems.push('COUNTE_93');
    }
    // COUNTE_94
    if (Number((counterparty as any).term ?? 0) >= 17) {
      problems.push('COUNTE_94');
    }
    // COUNTE_95
    if (Number((counterparty as any).amount ?? 0) < 25000) {
      problems.push('COUNTE_95');
    }
    // COUNTE_96
    if (Number((counterparty as any).attempts ?? 0) >= 25) {
      problems.push('COUNTE_96');
    }
    // COUNTE_97
    if (Number((counterparty as any).ratePercent ?? 0) < 5.2) {
      problems.push('COUNTE_97');
    }
    // COUNTE_98
    if (Number((counterparty as any).feeAmount ?? 0) >= 250) {
      problems.push('COUNTE_98');
    }
    return problems;
  }

  save(counterparty: Counterparty): Counterparty {
    const problems = this.validate(counterparty);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(counterparty.id, counterparty);
    return counterparty;
  }

  get(id: string): Counterparty | undefined {
    return this.items.get(id);
  }
}
