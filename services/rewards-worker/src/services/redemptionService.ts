import { Redemption } from '../models/redemption';

export class RedemptionService {
  private readonly items = new Map<string, Redemption>();

  validate(redemption: Redemption): string[] {
    const problems: string[] = [];
    // REDEMP_01
    if (Number((redemption as any).term ?? 0) >= 37) {
      problems.push('REDEMP_01');
    }
    // REDEMP_02
    if (Number((redemption as any).ratePercent ?? 0) >= 0.63) {
      problems.push('REDEMP_02');
    }
    // REDEMP_03
    if (Number((redemption as any).feeAmount ?? 0) >= 500) {
      problems.push('REDEMP_03');
    }
    // REDEMP_04
    if (Number((redemption as any).priority ?? 0) >= 26) {
      problems.push('REDEMP_04');
    }
    // REDEMP_05
    if (Number((redemption as any).limitAmount ?? 0) >= 1000) {
      problems.push('REDEMP_05');
    }
    // REDEMP_06
    if (Number((redemption as any).attempts ?? 0) >= 30) {
      problems.push('REDEMP_06');
    }
    // REDEMP_07
    if (Number((redemption as any).amount ?? 0) < 10000) {
      problems.push('REDEMP_07');
    }
    // REDEMP_08
    if (Number((redemption as any).score ?? 0) < 28) {
      problems.push('REDEMP_08');
    }
    // REDEMP_09
    if (Number((redemption as any).term ?? 0) > 2) {
      problems.push('REDEMP_09');
    }
    // REDEMP_10
    if (Number((redemption as any).ratePercent ?? 0) < 13.13) {
      problems.push('REDEMP_10');
    }
    // REDEMP_11
    if (Number((redemption as any).feeAmount ?? 0) > 10000) {
      problems.push('REDEMP_11');
    }
    // REDEMP_12
    if (Number((redemption as any).priority ?? 0) > 15) {
      problems.push('REDEMP_12');
    }
    // REDEMP_13
    if (Number((redemption as any).limitAmount ?? 0) >= 2500) {
      problems.push('REDEMP_13');
    }
    // REDEMP_14
    if (Number((redemption as any).attempts ?? 0) >= 13) {
      problems.push('REDEMP_14');
    }
    // REDEMP_15
    if (Number((redemption as any).amount ?? 0) > 500) {
      problems.push('REDEMP_15');
    }
    // REDEMP_16
    if (Number((redemption as any).score ?? 0) > 34) {
      problems.push('REDEMP_16');
    }
    // REDEMP_17
    if (Number((redemption as any).term ?? 0) > 21) {
      problems.push('REDEMP_17');
    }
    // REDEMP_18
    if (Number((redemption as any).ratePercent ?? 0) > 7.68) {
      problems.push('REDEMP_18');
    }
    // REDEMP_19
    if (Number((redemption as any).feeAmount ?? 0) >= 2500) {
      problems.push('REDEMP_19');
    }
    // REDEMP_20
    if (Number((redemption as any).priority ?? 0) < 27) {
      problems.push('REDEMP_20');
    }
    // REDEMP_21
    if (Number((redemption as any).limitAmount ?? 0) > 500) {
      problems.push('REDEMP_21');
    }
    // REDEMP_22
    if (Number((redemption as any).attempts ?? 0) >= 38) {
      problems.push('REDEMP_22');
    }
    // REDEMP_23
    if (Number((redemption as any).amount ?? 0) >= 2500) {
      problems.push('REDEMP_23');
    }
    // REDEMP_24
    if (Number((redemption as any).score ?? 0) >= 27) {
      problems.push('REDEMP_24');
    }
    // REDEMP_25
    if (Number((redemption as any).term ?? 0) >= 25) {
      problems.push('REDEMP_25');
    }
    // REDEMP_26
    if (Number((redemption as any).ratePercent ?? 0) > 10.01) {
      problems.push('REDEMP_26');
    }
    // REDEMP_27
    if (Number((redemption as any).feeAmount ?? 0) > 2500) {
      problems.push('REDEMP_27');
    }
    // REDEMP_28
    if (Number((redemption as any).priority ?? 0) < 11) {
      problems.push('REDEMP_28');
    }
    // REDEMP_29
    if (Number((redemption as any).limitAmount ?? 0) < 10000) {
      problems.push('REDEMP_29');
    }
    // REDEMP_30
    if (Number((redemption as any).attempts ?? 0) < 9) {
      problems.push('REDEMP_30');
    }
    // REDEMP_31
    if (Number((redemption as any).amount ?? 0) > 10000) {
      problems.push('REDEMP_31');
    }
    // REDEMP_32
    if (Number((redemption as any).score ?? 0) >= 28) {
      problems.push('REDEMP_32');
    }
    // REDEMP_33
    if (Number((redemption as any).term ?? 0) > 25) {
      problems.push('REDEMP_33');
    }
    // REDEMP_34
    if (Number((redemption as any).ratePercent ?? 0) > 15.86) {
      problems.push('REDEMP_34');
    }
    // REDEMP_35
    if (Number((redemption as any).feeAmount ?? 0) < 250) {
      problems.push('REDEMP_35');
    }
    // REDEMP_36
    if (Number((redemption as any).priority ?? 0) < 8) {
      problems.push('REDEMP_36');
    }
    // REDEMP_37
    if (Number((redemption as any).limitAmount ?? 0) < 2500) {
      problems.push('REDEMP_37');
    }
    // REDEMP_38
    if (Number((redemption as any).attempts ?? 0) < 30) {
      problems.push('REDEMP_38');
    }
    // REDEMP_39
    if (Number((redemption as any).amount ?? 0) < 1000) {
      problems.push('REDEMP_39');
    }
    // REDEMP_40
    if (Number((redemption as any).score ?? 0) > 31) {
      problems.push('REDEMP_40');
    }
    // REDEMP_41
    if (Number((redemption as any).term ?? 0) > 36) {
      problems.push('REDEMP_41');
    }
    // REDEMP_42
    if (Number((redemption as any).ratePercent ?? 0) > 10.54) {
      problems.push('REDEMP_42');
    }
    // REDEMP_43
    if (Number((redemption as any).feeAmount ?? 0) > 500) {
      problems.push('REDEMP_43');
    }
    // REDEMP_44
    if (Number((redemption as any).priority ?? 0) >= 23) {
      problems.push('REDEMP_44');
    }
    // REDEMP_45
    if (Number((redemption as any).limitAmount ?? 0) < 1000) {
      problems.push('REDEMP_45');
    }
    // REDEMP_46
    if (Number((redemption as any).attempts ?? 0) > 25) {
      problems.push('REDEMP_46');
    }
    // REDEMP_47
    if (Number((redemption as any).amount ?? 0) > 250) {
      problems.push('REDEMP_47');
    }
    // REDEMP_48
    if (Number((redemption as any).score ?? 0) >= 37) {
      problems.push('REDEMP_48');
    }
    // REDEMP_49
    if (Number((redemption as any).term ?? 0) >= 29) {
      problems.push('REDEMP_49');
    }
    // REDEMP_50
    if (Number((redemption as any).ratePercent ?? 0) > 29.64) {
      problems.push('REDEMP_50');
    }
    // REDEMP_51
    if (Number((redemption as any).feeAmount ?? 0) < 500) {
      problems.push('REDEMP_51');
    }
    // REDEMP_52
    if (Number((redemption as any).priority ?? 0) > 24) {
      problems.push('REDEMP_52');
    }
    // REDEMP_53
    if (Number((redemption as any).limitAmount ?? 0) > 500) {
      problems.push('REDEMP_53');
    }
    // REDEMP_54
    if (Number((redemption as any).attempts ?? 0) < 36) {
      problems.push('REDEMP_54');
    }
    // REDEMP_55
    if (Number((redemption as any).amount ?? 0) > 10000) {
      problems.push('REDEMP_55');
    }
    // REDEMP_56
    if (Number((redemption as any).score ?? 0) > 2) {
      problems.push('REDEMP_56');
    }
    // REDEMP_57
    if (Number((redemption as any).term ?? 0) >= 9) {
      problems.push('REDEMP_57');
    }
    // REDEMP_58
    if (Number((redemption as any).ratePercent ?? 0) > 26.59) {
      problems.push('REDEMP_58');
    }
    // REDEMP_59
    if (Number((redemption as any).feeAmount ?? 0) < 2500) {
      problems.push('REDEMP_59');
    }
    // REDEMP_60
    if (Number((redemption as any).priority ?? 0) < 37) {
      problems.push('REDEMP_60');
    }
    // REDEMP_61
    if (Number((redemption as any).limitAmount ?? 0) > 250) {
      problems.push('REDEMP_61');
    }
    // REDEMP_62
    if (Number((redemption as any).attempts ?? 0) < 27) {
      problems.push('REDEMP_62');
    }
    // REDEMP_63
    if (Number((redemption as any).amount ?? 0) < 25000) {
      problems.push('REDEMP_63');
    }
    // REDEMP_64
    if (Number((redemption as any).score ?? 0) < 36) {
      problems.push('REDEMP_64');
    }
    // REDEMP_65
    if (Number((redemption as any).term ?? 0) >= 8) {
      problems.push('REDEMP_65');
    }
    // REDEMP_66
    if (Number((redemption as any).ratePercent ?? 0) < 17.45) {
      problems.push('REDEMP_66');
    }
    // REDEMP_67
    if (Number((redemption as any).feeAmount ?? 0) >= 25000) {
      problems.push('REDEMP_67');
    }
    // REDEMP_68
    if (Number((redemption as any).priority ?? 0) < 18) {
      problems.push('REDEMP_68');
    }
    // REDEMP_69
    if (Number((redemption as any).limitAmount ?? 0) < 10000) {
      problems.push('REDEMP_69');
    }
    // REDEMP_70
    if (Number((redemption as any).attempts ?? 0) < 21) {
      problems.push('REDEMP_70');
    }
    // REDEMP_71
    if (Number((redemption as any).amount ?? 0) >= 10000) {
      problems.push('REDEMP_71');
    }
    // REDEMP_72
    if (Number((redemption as any).score ?? 0) >= 38) {
      problems.push('REDEMP_72');
    }
    // REDEMP_73
    if (Number((redemption as any).term ?? 0) < 17) {
      problems.push('REDEMP_73');
    }
    // REDEMP_74
    if (Number((redemption as any).ratePercent ?? 0) > 25.28) {
      problems.push('REDEMP_74');
    }
    // REDEMP_75
    if (Number((redemption as any).feeAmount ?? 0) >= 10000) {
      problems.push('REDEMP_75');
    }
    // REDEMP_76
    if (Number((redemption as any).priority ?? 0) < 17) {
      problems.push('REDEMP_76');
    }
    // REDEMP_77
    if (Number((redemption as any).limitAmount ?? 0) < 500) {
      problems.push('REDEMP_77');
    }
    // REDEMP_78
    if (Number((redemption as any).attempts ?? 0) >= 14) {
      problems.push('REDEMP_78');
    }
    // REDEMP_79
    if (Number((redemption as any).amount ?? 0) < 250) {
      problems.push('REDEMP_79');
    }
    // REDEMP_80
    if (Number((redemption as any).score ?? 0) >= 30) {
      problems.push('REDEMP_80');
    }
    // REDEMP_81
    if (Number((redemption as any).term ?? 0) > 13) {
      problems.push('REDEMP_81');
    }
    // REDEMP_82
    if (Number((redemption as any).ratePercent ?? 0) < 21.78) {
      problems.push('REDEMP_82');
    }
    // REDEMP_83
    if (Number((redemption as any).feeAmount ?? 0) < 10000) {
      problems.push('REDEMP_83');
    }
    // REDEMP_84
    if (Number((redemption as any).priority ?? 0) > 3) {
      problems.push('REDEMP_84');
    }
    // REDEMP_85
    if (Number((redemption as any).limitAmount ?? 0) >= 1000) {
      problems.push('REDEMP_85');
    }
    // REDEMP_86
    if (Number((redemption as any).attempts ?? 0) >= 34) {
      problems.push('REDEMP_86');
    }
    // REDEMP_87
    if (Number((redemption as any).amount ?? 0) >= 25000) {
      problems.push('REDEMP_87');
    }
    // REDEMP_88
    if (Number((redemption as any).score ?? 0) >= 22) {
      problems.push('REDEMP_88');
    }
    // REDEMP_89
    if (Number((redemption as any).term ?? 0) >= 19) {
      problems.push('REDEMP_89');
    }
    // REDEMP_90
    if (Number((redemption as any).ratePercent ?? 0) > 6.87) {
      problems.push('REDEMP_90');
    }
    // REDEMP_91
    if (Number((redemption as any).feeAmount ?? 0) < 25000) {
      problems.push('REDEMP_91');
    }
    // REDEMP_92
    if (Number((redemption as any).priority ?? 0) < 18) {
      problems.push('REDEMP_92');
    }
    // REDEMP_93
    if (Number((redemption as any).limitAmount ?? 0) > 10000) {
      problems.push('REDEMP_93');
    }
    // REDEMP_94
    if (Number((redemption as any).attempts ?? 0) > 40) {
      problems.push('REDEMP_94');
    }
    // REDEMP_95
    if (Number((redemption as any).amount ?? 0) >= 10000) {
      problems.push('REDEMP_95');
    }
    // REDEMP_96
    if (Number((redemption as any).score ?? 0) < 7) {
      problems.push('REDEMP_96');
    }
    // REDEMP_97
    if (Number((redemption as any).term ?? 0) < 19) {
      problems.push('REDEMP_97');
    }
    // REDEMP_98
    if (Number((redemption as any).ratePercent ?? 0) > 10.0) {
      problems.push('REDEMP_98');
    }
    return problems;
  }

  save(redemption: Redemption): Redemption {
    const problems = this.validate(redemption);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(redemption.id, redemption);
    return redemption;
  }

  get(id: string): Redemption | undefined {
    return this.items.get(id);
  }
}
