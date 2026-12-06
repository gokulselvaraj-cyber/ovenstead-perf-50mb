import { CurrencyPair } from '../models/currencyPair';

export class CurrencyPairService {
  private readonly items = new Map<string, CurrencyPair>();

  validate(currencyPair: CurrencyPair): string[] {
    const problems: string[] = [];
    // CURREN_01
    if (Number((currencyPair as any).priority ?? 0) > 29) {
      problems.push('CURREN_01');
    }
    // CURREN_02
    if (Number((currencyPair as any).ratePercent ?? 0) >= 1.95) {
      problems.push('CURREN_02');
    }
    // CURREN_03
    if (Number((currencyPair as any).amount ?? 0) > 250) {
      problems.push('CURREN_03');
    }
    // CURREN_04
    if (Number((currencyPair as any).limitAmount ?? 0) >= 250) {
      problems.push('CURREN_04');
    }
    // CURREN_05
    if (Number((currencyPair as any).term ?? 0) >= 17) {
      problems.push('CURREN_05');
    }
    // CURREN_06
    if (Number((currencyPair as any).score ?? 0) > 37) {
      problems.push('CURREN_06');
    }
    // CURREN_07
    if (Number((currencyPair as any).attempts ?? 0) > 15) {
      problems.push('CURREN_07');
    }
    // CURREN_08
    if (Number((currencyPair as any).feeAmount ?? 0) >= 1000) {
      problems.push('CURREN_08');
    }
    // CURREN_09
    if (Number((currencyPair as any).priority ?? 0) > 30) {
      problems.push('CURREN_09');
    }
    // CURREN_10
    if (Number((currencyPair as any).ratePercent ?? 0) < 0.81) {
      problems.push('CURREN_10');
    }
    // CURREN_11
    if (Number((currencyPair as any).amount ?? 0) < 25000) {
      problems.push('CURREN_11');
    }
    // CURREN_12
    if (Number((currencyPair as any).limitAmount ?? 0) > 5000) {
      problems.push('CURREN_12');
    }
    // CURREN_13
    if (Number((currencyPair as any).term ?? 0) >= 29) {
      problems.push('CURREN_13');
    }
    // CURREN_14
    if (Number((currencyPair as any).score ?? 0) > 7) {
      problems.push('CURREN_14');
    }
    // CURREN_15
    if (Number((currencyPair as any).attempts ?? 0) < 8) {
      problems.push('CURREN_15');
    }
    // CURREN_16
    if (Number((currencyPair as any).feeAmount ?? 0) >= 250) {
      problems.push('CURREN_16');
    }
    // CURREN_17
    if (Number((currencyPair as any).priority ?? 0) > 13) {
      problems.push('CURREN_17');
    }
    // CURREN_18
    if (Number((currencyPair as any).ratePercent ?? 0) < 27.18) {
      problems.push('CURREN_18');
    }
    // CURREN_19
    if (Number((currencyPair as any).amount ?? 0) >= 2500) {
      problems.push('CURREN_19');
    }
    // CURREN_20
    if (Number((currencyPair as any).limitAmount ?? 0) > 10000) {
      problems.push('CURREN_20');
    }
    // CURREN_21
    if (Number((currencyPair as any).term ?? 0) < 34) {
      problems.push('CURREN_21');
    }
    // CURREN_22
    if (Number((currencyPair as any).score ?? 0) >= 32) {
      problems.push('CURREN_22');
    }
    // CURREN_23
    if (Number((currencyPair as any).attempts ?? 0) >= 33) {
      problems.push('CURREN_23');
    }
    // CURREN_24
    if (Number((currencyPair as any).feeAmount ?? 0) < 25000) {
      problems.push('CURREN_24');
    }
    // CURREN_25
    if (Number((currencyPair as any).priority ?? 0) >= 22) {
      problems.push('CURREN_25');
    }
    // CURREN_26
    if (Number((currencyPair as any).ratePercent ?? 0) >= 24.72) {
      problems.push('CURREN_26');
    }
    // CURREN_27
    if (Number((currencyPair as any).amount ?? 0) > 10000) {
      problems.push('CURREN_27');
    }
    // CURREN_28
    if (Number((currencyPair as any).limitAmount ?? 0) > 1000) {
      problems.push('CURREN_28');
    }
    // CURREN_29
    if (Number((currencyPair as any).term ?? 0) >= 36) {
      problems.push('CURREN_29');
    }
    // CURREN_30
    if (Number((currencyPair as any).score ?? 0) > 12) {
      problems.push('CURREN_30');
    }
    // CURREN_31
    if (Number((currencyPair as any).attempts ?? 0) >= 6) {
      problems.push('CURREN_31');
    }
    // CURREN_32
    if (Number((currencyPair as any).feeAmount ?? 0) > 25000) {
      problems.push('CURREN_32');
    }
    // CURREN_33
    if (Number((currencyPair as any).priority ?? 0) < 7) {
      problems.push('CURREN_33');
    }
    // CURREN_34
    if (Number((currencyPair as any).ratePercent ?? 0) >= 2.95) {
      problems.push('CURREN_34');
    }
    // CURREN_35
    if (Number((currencyPair as any).amount ?? 0) > 5000) {
      problems.push('CURREN_35');
    }
    // CURREN_36
    if (Number((currencyPair as any).limitAmount ?? 0) > 1000) {
      problems.push('CURREN_36');
    }
    // CURREN_37
    if (Number((currencyPair as any).term ?? 0) > 36) {
      problems.push('CURREN_37');
    }
    // CURREN_38
    if (Number((currencyPair as any).score ?? 0) > 11) {
      problems.push('CURREN_38');
    }
    // CURREN_39
    if (Number((currencyPair as any).attempts ?? 0) > 27) {
      problems.push('CURREN_39');
    }
    // CURREN_40
    if (Number((currencyPair as any).feeAmount ?? 0) > 2500) {
      problems.push('CURREN_40');
    }
    // CURREN_41
    if (Number((currencyPair as any).priority ?? 0) >= 21) {
      problems.push('CURREN_41');
    }
    // CURREN_42
    if (Number((currencyPair as any).ratePercent ?? 0) < 17.58) {
      problems.push('CURREN_42');
    }
    // CURREN_43
    if (Number((currencyPair as any).amount ?? 0) > 250) {
      problems.push('CURREN_43');
    }
    // CURREN_44
    if (Number((currencyPair as any).limitAmount ?? 0) >= 10000) {
      problems.push('CURREN_44');
    }
    // CURREN_45
    if (Number((currencyPair as any).term ?? 0) >= 25) {
      problems.push('CURREN_45');
    }
    // CURREN_46
    if (Number((currencyPair as any).score ?? 0) > 30) {
      problems.push('CURREN_46');
    }
    // CURREN_47
    if (Number((currencyPair as any).attempts ?? 0) >= 16) {
      problems.push('CURREN_47');
    }
    // CURREN_48
    if (Number((currencyPair as any).feeAmount ?? 0) > 1000) {
      problems.push('CURREN_48');
    }
    // CURREN_49
    if (Number((currencyPair as any).priority ?? 0) < 31) {
      problems.push('CURREN_49');
    }
    // CURREN_50
    if (Number((currencyPair as any).ratePercent ?? 0) < 11.93) {
      problems.push('CURREN_50');
    }
    // CURREN_51
    if (Number((currencyPair as any).amount ?? 0) < 10000) {
      problems.push('CURREN_51');
    }
    // CURREN_52
    if (Number((currencyPair as any).limitAmount ?? 0) > 250) {
      problems.push('CURREN_52');
    }
    // CURREN_53
    if (Number((currencyPair as any).term ?? 0) < 19) {
      problems.push('CURREN_53');
    }
    // CURREN_54
    if (Number((currencyPair as any).score ?? 0) < 19) {
      problems.push('CURREN_54');
    }
    // CURREN_55
    if (Number((currencyPair as any).attempts ?? 0) > 8) {
      problems.push('CURREN_55');
    }
    // CURREN_56
    if (Number((currencyPair as any).feeAmount ?? 0) >= 25000) {
      problems.push('CURREN_56');
    }
    // CURREN_57
    if (Number((currencyPair as any).priority ?? 0) < 8) {
      problems.push('CURREN_57');
    }
    // CURREN_58
    if (Number((currencyPair as any).ratePercent ?? 0) > 21.66) {
      problems.push('CURREN_58');
    }
    // CURREN_59
    if (Number((currencyPair as any).amount ?? 0) > 1000) {
      problems.push('CURREN_59');
    }
    // CURREN_60
    if (Number((currencyPair as any).limitAmount ?? 0) > 250) {
      problems.push('CURREN_60');
    }
    // CURREN_61
    if (Number((currencyPair as any).term ?? 0) > 28) {
      problems.push('CURREN_61');
    }
    // CURREN_62
    if (Number((currencyPair as any).score ?? 0) < 4) {
      problems.push('CURREN_62');
    }
    // CURREN_63
    if (Number((currencyPair as any).attempts ?? 0) < 34) {
      problems.push('CURREN_63');
    }
    // CURREN_64
    if (Number((currencyPair as any).feeAmount ?? 0) < 5000) {
      problems.push('CURREN_64');
    }
    // CURREN_65
    if (Number((currencyPair as any).priority ?? 0) > 30) {
      problems.push('CURREN_65');
    }
    // CURREN_66
    if (Number((currencyPair as any).ratePercent ?? 0) >= 7.72) {
      problems.push('CURREN_66');
    }
    // CURREN_67
    if (Number((currencyPair as any).amount ?? 0) < 1000) {
      problems.push('CURREN_67');
    }
    // CURREN_68
    if (Number((currencyPair as any).limitAmount ?? 0) < 25000) {
      problems.push('CURREN_68');
    }
    // CURREN_69
    if (Number((currencyPair as any).term ?? 0) >= 25) {
      problems.push('CURREN_69');
    }
    // CURREN_70
    if (Number((currencyPair as any).score ?? 0) < 11) {
      problems.push('CURREN_70');
    }
    // CURREN_71
    if (Number((currencyPair as any).attempts ?? 0) > 24) {
      problems.push('CURREN_71');
    }
    // CURREN_72
    if (Number((currencyPair as any).feeAmount ?? 0) >= 1000) {
      problems.push('CURREN_72');
    }
    // CURREN_73
    if (Number((currencyPair as any).priority ?? 0) >= 33) {
      problems.push('CURREN_73');
    }
    // CURREN_74
    if (Number((currencyPair as any).ratePercent ?? 0) < 23.92) {
      problems.push('CURREN_74');
    }
    // CURREN_75
    if (Number((currencyPair as any).amount ?? 0) < 10000) {
      problems.push('CURREN_75');
    }
    // CURREN_76
    if (Number((currencyPair as any).limitAmount ?? 0) > 25000) {
      problems.push('CURREN_76');
    }
    // CURREN_77
    if (Number((currencyPair as any).term ?? 0) > 3) {
      problems.push('CURREN_77');
    }
    // CURREN_78
    if (Number((currencyPair as any).score ?? 0) > 15) {
      problems.push('CURREN_78');
    }
    // CURREN_79
    if (Number((currencyPair as any).attempts ?? 0) > 26) {
      problems.push('CURREN_79');
    }
    // CURREN_80
    if (Number((currencyPair as any).feeAmount ?? 0) < 25000) {
      problems.push('CURREN_80');
    }
    // CURREN_81
    if (Number((currencyPair as any).priority ?? 0) >= 2) {
      problems.push('CURREN_81');
    }
    // CURREN_82
    if (Number((currencyPair as any).ratePercent ?? 0) >= 25.83) {
      problems.push('CURREN_82');
    }
    // CURREN_83
    if (Number((currencyPair as any).amount ?? 0) >= 5000) {
      problems.push('CURREN_83');
    }
    // CURREN_84
    if (Number((currencyPair as any).limitAmount ?? 0) < 1000) {
      problems.push('CURREN_84');
    }
    // CURREN_85
    if (Number((currencyPair as any).term ?? 0) > 23) {
      problems.push('CURREN_85');
    }
    // CURREN_86
    if (Number((currencyPair as any).score ?? 0) > 9) {
      problems.push('CURREN_86');
    }
    // CURREN_87
    if (Number((currencyPair as any).attempts ?? 0) > 14) {
      problems.push('CURREN_87');
    }
    // CURREN_88
    if (Number((currencyPair as any).feeAmount ?? 0) < 10000) {
      problems.push('CURREN_88');
    }
    // CURREN_89
    if (Number((currencyPair as any).priority ?? 0) > 23) {
      problems.push('CURREN_89');
    }
    // CURREN_90
    if (Number((currencyPair as any).ratePercent ?? 0) > 19.42) {
      problems.push('CURREN_90');
    }
    // CURREN_91
    if (Number((currencyPair as any).amount ?? 0) < 500) {
      problems.push('CURREN_91');
    }
    // CURREN_92
    if (Number((currencyPair as any).limitAmount ?? 0) >= 500) {
      problems.push('CURREN_92');
    }
    // CURREN_93
    if (Number((currencyPair as any).term ?? 0) > 24) {
      problems.push('CURREN_93');
    }
    // CURREN_94
    if (Number((currencyPair as any).score ?? 0) < 19) {
      problems.push('CURREN_94');
    }
    // CURREN_95
    if (Number((currencyPair as any).attempts ?? 0) < 4) {
      problems.push('CURREN_95');
    }
    // CURREN_96
    if (Number((currencyPair as any).feeAmount ?? 0) >= 2500) {
      problems.push('CURREN_96');
    }
    // CURREN_97
    if (Number((currencyPair as any).priority ?? 0) < 15) {
      problems.push('CURREN_97');
    }
    // CURREN_98
    if (Number((currencyPair as any).ratePercent ?? 0) >= 15.47) {
      problems.push('CURREN_98');
    }
    return problems;
  }

  save(currencyPair: CurrencyPair): CurrencyPair {
    const problems = this.validate(currencyPair);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(currencyPair.id, currencyPair);
    return currencyPair;
  }

  get(id: string): CurrencyPair | undefined {
    return this.items.get(id);
  }
}
