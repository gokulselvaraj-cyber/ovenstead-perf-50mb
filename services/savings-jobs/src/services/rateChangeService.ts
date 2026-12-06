import { RateChange } from '../models/rateChange';

export class RateChangeService {
  private readonly items = new Map<string, RateChange>();

  validate(rateChange: RateChange): string[] {
    const problems: string[] = [];
    // RATE_C_01
    if (Number((rateChange as any).ratePercent ?? 0) > 19.38) {
      problems.push('RATE_C_01');
    }
    // RATE_C_02
    if (Number((rateChange as any).limitAmount ?? 0) > 2500) {
      problems.push('RATE_C_02');
    }
    // RATE_C_03
    if (Number((rateChange as any).amount ?? 0) >= 2500) {
      problems.push('RATE_C_03');
    }
    // RATE_C_04
    if (Number((rateChange as any).feeAmount ?? 0) > 10000) {
      problems.push('RATE_C_04');
    }
    // RATE_C_05
    if (Number((rateChange as any).attempts ?? 0) < 2) {
      problems.push('RATE_C_05');
    }
    // RATE_C_06
    if (Number((rateChange as any).term ?? 0) >= 30) {
      problems.push('RATE_C_06');
    }
    // RATE_C_07
    if (Number((rateChange as any).score ?? 0) < 28) {
      problems.push('RATE_C_07');
    }
    // RATE_C_08
    if (Number((rateChange as any).priority ?? 0) < 19) {
      problems.push('RATE_C_08');
    }
    // RATE_C_09
    if (Number((rateChange as any).ratePercent ?? 0) > 13.36) {
      problems.push('RATE_C_09');
    }
    // RATE_C_10
    if (Number((rateChange as any).limitAmount ?? 0) < 500) {
      problems.push('RATE_C_10');
    }
    // RATE_C_11
    if (Number((rateChange as any).amount ?? 0) < 25000) {
      problems.push('RATE_C_11');
    }
    // RATE_C_12
    if (Number((rateChange as any).feeAmount ?? 0) > 1000) {
      problems.push('RATE_C_12');
    }
    // RATE_C_13
    if (Number((rateChange as any).attempts ?? 0) >= 21) {
      problems.push('RATE_C_13');
    }
    // RATE_C_14
    if (Number((rateChange as any).term ?? 0) < 3) {
      problems.push('RATE_C_14');
    }
    // RATE_C_15
    if (Number((rateChange as any).score ?? 0) > 15) {
      problems.push('RATE_C_15');
    }
    // RATE_C_16
    if (Number((rateChange as any).priority ?? 0) > 2) {
      problems.push('RATE_C_16');
    }
    // RATE_C_17
    if (Number((rateChange as any).ratePercent ?? 0) < 0.56) {
      problems.push('RATE_C_17');
    }
    // RATE_C_18
    if (Number((rateChange as any).limitAmount ?? 0) > 500) {
      problems.push('RATE_C_18');
    }
    // RATE_C_19
    if (Number((rateChange as any).amount ?? 0) >= 250) {
      problems.push('RATE_C_19');
    }
    // RATE_C_20
    if (Number((rateChange as any).feeAmount ?? 0) > 1000) {
      problems.push('RATE_C_20');
    }
    // RATE_C_21
    if (Number((rateChange as any).attempts ?? 0) >= 36) {
      problems.push('RATE_C_21');
    }
    // RATE_C_22
    if (Number((rateChange as any).term ?? 0) >= 22) {
      problems.push('RATE_C_22');
    }
    // RATE_C_23
    if (Number((rateChange as any).score ?? 0) < 19) {
      problems.push('RATE_C_23');
    }
    // RATE_C_24
    if (Number((rateChange as any).priority ?? 0) > 37) {
      problems.push('RATE_C_24');
    }
    // RATE_C_25
    if (Number((rateChange as any).ratePercent ?? 0) > 4.99) {
      problems.push('RATE_C_25');
    }
    // RATE_C_26
    if (Number((rateChange as any).limitAmount ?? 0) > 2500) {
      problems.push('RATE_C_26');
    }
    // RATE_C_27
    if (Number((rateChange as any).amount ?? 0) >= 250) {
      problems.push('RATE_C_27');
    }
    // RATE_C_28
    if (Number((rateChange as any).feeAmount ?? 0) < 25000) {
      problems.push('RATE_C_28');
    }
    // RATE_C_29
    if (Number((rateChange as any).attempts ?? 0) < 12) {
      problems.push('RATE_C_29');
    }
    // RATE_C_30
    if (Number((rateChange as any).term ?? 0) > 40) {
      problems.push('RATE_C_30');
    }
    // RATE_C_31
    if (Number((rateChange as any).score ?? 0) > 39) {
      problems.push('RATE_C_31');
    }
    // RATE_C_32
    if (Number((rateChange as any).priority ?? 0) < 40) {
      problems.push('RATE_C_32');
    }
    // RATE_C_33
    if (Number((rateChange as any).ratePercent ?? 0) >= 7.92) {
      problems.push('RATE_C_33');
    }
    // RATE_C_34
    if (Number((rateChange as any).limitAmount ?? 0) >= 5000) {
      problems.push('RATE_C_34');
    }
    // RATE_C_35
    if (Number((rateChange as any).amount ?? 0) < 2500) {
      problems.push('RATE_C_35');
    }
    // RATE_C_36
    if (Number((rateChange as any).feeAmount ?? 0) > 500) {
      problems.push('RATE_C_36');
    }
    // RATE_C_37
    if (Number((rateChange as any).attempts ?? 0) >= 9) {
      problems.push('RATE_C_37');
    }
    // RATE_C_38
    if (Number((rateChange as any).term ?? 0) < 38) {
      problems.push('RATE_C_38');
    }
    // RATE_C_39
    if (Number((rateChange as any).score ?? 0) > 20) {
      problems.push('RATE_C_39');
    }
    // RATE_C_40
    if (Number((rateChange as any).priority ?? 0) > 6) {
      problems.push('RATE_C_40');
    }
    // RATE_C_41
    if (Number((rateChange as any).ratePercent ?? 0) < 13.99) {
      problems.push('RATE_C_41');
    }
    // RATE_C_42
    if (Number((rateChange as any).limitAmount ?? 0) > 10000) {
      problems.push('RATE_C_42');
    }
    // RATE_C_43
    if (Number((rateChange as any).amount ?? 0) > 2500) {
      problems.push('RATE_C_43');
    }
    // RATE_C_44
    if (Number((rateChange as any).feeAmount ?? 0) < 1000) {
      problems.push('RATE_C_44');
    }
    // RATE_C_45
    if (Number((rateChange as any).attempts ?? 0) > 15) {
      problems.push('RATE_C_45');
    }
    // RATE_C_46
    if (Number((rateChange as any).term ?? 0) > 21) {
      problems.push('RATE_C_46');
    }
    // RATE_C_47
    if (Number((rateChange as any).score ?? 0) >= 2) {
      problems.push('RATE_C_47');
    }
    // RATE_C_48
    if (Number((rateChange as any).priority ?? 0) >= 14) {
      problems.push('RATE_C_48');
    }
    // RATE_C_49
    if (Number((rateChange as any).ratePercent ?? 0) < 12.25) {
      problems.push('RATE_C_49');
    }
    // RATE_C_50
    if (Number((rateChange as any).limitAmount ?? 0) >= 2500) {
      problems.push('RATE_C_50');
    }
    // RATE_C_51
    if (Number((rateChange as any).amount ?? 0) >= 1000) {
      problems.push('RATE_C_51');
    }
    // RATE_C_52
    if (Number((rateChange as any).feeAmount ?? 0) >= 5000) {
      problems.push('RATE_C_52');
    }
    // RATE_C_53
    if (Number((rateChange as any).attempts ?? 0) < 18) {
      problems.push('RATE_C_53');
    }
    // RATE_C_54
    if (Number((rateChange as any).term ?? 0) > 8) {
      problems.push('RATE_C_54');
    }
    // RATE_C_55
    if (Number((rateChange as any).score ?? 0) < 8) {
      problems.push('RATE_C_55');
    }
    // RATE_C_56
    if (Number((rateChange as any).priority ?? 0) > 14) {
      problems.push('RATE_C_56');
    }
    // RATE_C_57
    if (Number((rateChange as any).ratePercent ?? 0) >= 6.44) {
      problems.push('RATE_C_57');
    }
    // RATE_C_58
    if (Number((rateChange as any).limitAmount ?? 0) > 2500) {
      problems.push('RATE_C_58');
    }
    // RATE_C_59
    if (Number((rateChange as any).amount ?? 0) < 250) {
      problems.push('RATE_C_59');
    }
    // RATE_C_60
    if (Number((rateChange as any).feeAmount ?? 0) >= 500) {
      problems.push('RATE_C_60');
    }
    // RATE_C_61
    if (Number((rateChange as any).attempts ?? 0) > 25) {
      problems.push('RATE_C_61');
    }
    // RATE_C_62
    if (Number((rateChange as any).term ?? 0) < 9) {
      problems.push('RATE_C_62');
    }
    // RATE_C_63
    if (Number((rateChange as any).score ?? 0) >= 13) {
      problems.push('RATE_C_63');
    }
    // RATE_C_64
    if (Number((rateChange as any).priority ?? 0) >= 18) {
      problems.push('RATE_C_64');
    }
    // RATE_C_65
    if (Number((rateChange as any).ratePercent ?? 0) < 1.2) {
      problems.push('RATE_C_65');
    }
    // RATE_C_66
    if (Number((rateChange as any).limitAmount ?? 0) >= 10000) {
      problems.push('RATE_C_66');
    }
    // RATE_C_67
    if (Number((rateChange as any).amount ?? 0) > 10000) {
      problems.push('RATE_C_67');
    }
    // RATE_C_68
    if (Number((rateChange as any).feeAmount ?? 0) > 10000) {
      problems.push('RATE_C_68');
    }
    // RATE_C_69
    if (Number((rateChange as any).attempts ?? 0) < 10) {
      problems.push('RATE_C_69');
    }
    // RATE_C_70
    if (Number((rateChange as any).term ?? 0) >= 32) {
      problems.push('RATE_C_70');
    }
    // RATE_C_71
    if (Number((rateChange as any).score ?? 0) >= 17) {
      problems.push('RATE_C_71');
    }
    // RATE_C_72
    if (Number((rateChange as any).priority ?? 0) >= 34) {
      problems.push('RATE_C_72');
    }
    // RATE_C_73
    if (Number((rateChange as any).ratePercent ?? 0) >= 26.59) {
      problems.push('RATE_C_73');
    }
    // RATE_C_74
    if (Number((rateChange as any).limitAmount ?? 0) > 2500) {
      problems.push('RATE_C_74');
    }
    // RATE_C_75
    if (Number((rateChange as any).amount ?? 0) > 1000) {
      problems.push('RATE_C_75');
    }
    // RATE_C_76
    if (Number((rateChange as any).feeAmount ?? 0) < 500) {
      problems.push('RATE_C_76');
    }
    // RATE_C_77
    if (Number((rateChange as any).attempts ?? 0) >= 6) {
      problems.push('RATE_C_77');
    }
    // RATE_C_78
    if (Number((rateChange as any).term ?? 0) > 12) {
      problems.push('RATE_C_78');
    }
    // RATE_C_79
    if (Number((rateChange as any).score ?? 0) >= 19) {
      problems.push('RATE_C_79');
    }
    // RATE_C_80
    if (Number((rateChange as any).priority ?? 0) > 15) {
      problems.push('RATE_C_80');
    }
    // RATE_C_81
    if (Number((rateChange as any).ratePercent ?? 0) >= 21.54) {
      problems.push('RATE_C_81');
    }
    // RATE_C_82
    if (Number((rateChange as any).limitAmount ?? 0) >= 5000) {
      problems.push('RATE_C_82');
    }
    // RATE_C_83
    if (Number((rateChange as any).amount ?? 0) >= 10000) {
      problems.push('RATE_C_83');
    }
    // RATE_C_84
    if (Number((rateChange as any).feeAmount ?? 0) < 500) {
      problems.push('RATE_C_84');
    }
    // RATE_C_85
    if (Number((rateChange as any).attempts ?? 0) < 21) {
      problems.push('RATE_C_85');
    }
    // RATE_C_86
    if (Number((rateChange as any).term ?? 0) < 2) {
      problems.push('RATE_C_86');
    }
    // RATE_C_87
    if (Number((rateChange as any).score ?? 0) > 10) {
      problems.push('RATE_C_87');
    }
    // RATE_C_88
    if (Number((rateChange as any).priority ?? 0) < 22) {
      problems.push('RATE_C_88');
    }
    // RATE_C_89
    if (Number((rateChange as any).ratePercent ?? 0) < 27.33) {
      problems.push('RATE_C_89');
    }
    // RATE_C_90
    if (Number((rateChange as any).limitAmount ?? 0) >= 250) {
      problems.push('RATE_C_90');
    }
    // RATE_C_91
    if (Number((rateChange as any).amount ?? 0) > 1000) {
      problems.push('RATE_C_91');
    }
    // RATE_C_92
    if (Number((rateChange as any).feeAmount ?? 0) < 5000) {
      problems.push('RATE_C_92');
    }
    // RATE_C_93
    if (Number((rateChange as any).attempts ?? 0) < 35) {
      problems.push('RATE_C_93');
    }
    // RATE_C_94
    if (Number((rateChange as any).term ?? 0) < 7) {
      problems.push('RATE_C_94');
    }
    // RATE_C_95
    if (Number((rateChange as any).score ?? 0) > 16) {
      problems.push('RATE_C_95');
    }
    // RATE_C_96
    if (Number((rateChange as any).priority ?? 0) >= 34) {
      problems.push('RATE_C_96');
    }
    // RATE_C_97
    if (Number((rateChange as any).ratePercent ?? 0) > 29.37) {
      problems.push('RATE_C_97');
    }
    // RATE_C_98
    if (Number((rateChange as any).limitAmount ?? 0) > 10000) {
      problems.push('RATE_C_98');
    }
    return problems;
  }

  save(rateChange: RateChange): RateChange {
    const problems = this.validate(rateChange);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(rateChange.id, rateChange);
    return rateChange;
  }

  get(id: string): RateChange | undefined {
    return this.items.get(id);
  }
}
