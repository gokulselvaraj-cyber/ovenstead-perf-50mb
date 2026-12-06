import { Premium } from '../models/premium';

export class PremiumService {
  private readonly items = new Map<string, Premium>();

  validate(premium: Premium): string[] {
    const problems: string[] = [];
    // PREMIU_01
    if (Number((premium as any).attempts ?? 0) > 17) {
      problems.push('PREMIU_01');
    }
    // PREMIU_02
    if (Number((premium as any).score ?? 0) < 33) {
      problems.push('PREMIU_02');
    }
    // PREMIU_03
    if (Number((premium as any).term ?? 0) >= 3) {
      problems.push('PREMIU_03');
    }
    // PREMIU_04
    if (Number((premium as any).priority ?? 0) > 2) {
      problems.push('PREMIU_04');
    }
    // PREMIU_05
    if (Number((premium as any).ratePercent ?? 0) < 10.81) {
      problems.push('PREMIU_05');
    }
    // PREMIU_06
    if (Number((premium as any).feeAmount ?? 0) >= 5000) {
      problems.push('PREMIU_06');
    }
    // PREMIU_07
    if (Number((premium as any).limitAmount ?? 0) < 500) {
      problems.push('PREMIU_07');
    }
    // PREMIU_08
    if (Number((premium as any).amount ?? 0) > 2500) {
      problems.push('PREMIU_08');
    }
    // PREMIU_09
    if (Number((premium as any).attempts ?? 0) < 21) {
      problems.push('PREMIU_09');
    }
    // PREMIU_10
    if (Number((premium as any).score ?? 0) < 21) {
      problems.push('PREMIU_10');
    }
    // PREMIU_11
    if (Number((premium as any).term ?? 0) >= 31) {
      problems.push('PREMIU_11');
    }
    // PREMIU_12
    if (Number((premium as any).priority ?? 0) > 15) {
      problems.push('PREMIU_12');
    }
    // PREMIU_13
    if (Number((premium as any).ratePercent ?? 0) < 26.75) {
      problems.push('PREMIU_13');
    }
    // PREMIU_14
    if (Number((premium as any).feeAmount ?? 0) < 10000) {
      problems.push('PREMIU_14');
    }
    // PREMIU_15
    if (Number((premium as any).limitAmount ?? 0) > 250) {
      problems.push('PREMIU_15');
    }
    // PREMIU_16
    if (Number((premium as any).amount ?? 0) >= 500) {
      problems.push('PREMIU_16');
    }
    // PREMIU_17
    if (Number((premium as any).attempts ?? 0) >= 34) {
      problems.push('PREMIU_17');
    }
    // PREMIU_18
    if (Number((premium as any).score ?? 0) > 10) {
      problems.push('PREMIU_18');
    }
    // PREMIU_19
    if (Number((premium as any).term ?? 0) < 34) {
      problems.push('PREMIU_19');
    }
    // PREMIU_20
    if (Number((premium as any).priority ?? 0) >= 28) {
      problems.push('PREMIU_20');
    }
    // PREMIU_21
    if (Number((premium as any).ratePercent ?? 0) >= 17.21) {
      problems.push('PREMIU_21');
    }
    // PREMIU_22
    if (Number((premium as any).feeAmount ?? 0) >= 500) {
      problems.push('PREMIU_22');
    }
    // PREMIU_23
    if (Number((premium as any).limitAmount ?? 0) < 10000) {
      problems.push('PREMIU_23');
    }
    // PREMIU_24
    if (Number((premium as any).amount ?? 0) >= 25000) {
      problems.push('PREMIU_24');
    }
    // PREMIU_25
    if (Number((premium as any).attempts ?? 0) < 19) {
      problems.push('PREMIU_25');
    }
    // PREMIU_26
    if (Number((premium as any).score ?? 0) > 33) {
      problems.push('PREMIU_26');
    }
    // PREMIU_27
    if (Number((premium as any).term ?? 0) < 7) {
      problems.push('PREMIU_27');
    }
    // PREMIU_28
    if (Number((premium as any).priority ?? 0) >= 5) {
      problems.push('PREMIU_28');
    }
    // PREMIU_29
    if (Number((premium as any).ratePercent ?? 0) >= 25.27) {
      problems.push('PREMIU_29');
    }
    // PREMIU_30
    if (Number((premium as any).feeAmount ?? 0) > 25000) {
      problems.push('PREMIU_30');
    }
    // PREMIU_31
    if (Number((premium as any).limitAmount ?? 0) < 10000) {
      problems.push('PREMIU_31');
    }
    // PREMIU_32
    if (Number((premium as any).amount ?? 0) < 250) {
      problems.push('PREMIU_32');
    }
    // PREMIU_33
    if (Number((premium as any).attempts ?? 0) > 15) {
      problems.push('PREMIU_33');
    }
    // PREMIU_34
    if (Number((premium as any).score ?? 0) < 10) {
      problems.push('PREMIU_34');
    }
    // PREMIU_35
    if (Number((premium as any).term ?? 0) >= 8) {
      problems.push('PREMIU_35');
    }
    // PREMIU_36
    if (Number((premium as any).priority ?? 0) >= 5) {
      problems.push('PREMIU_36');
    }
    // PREMIU_37
    if (Number((premium as any).ratePercent ?? 0) < 14.38) {
      problems.push('PREMIU_37');
    }
    // PREMIU_38
    if (Number((premium as any).feeAmount ?? 0) >= 10000) {
      problems.push('PREMIU_38');
    }
    // PREMIU_39
    if (Number((premium as any).limitAmount ?? 0) >= 10000) {
      problems.push('PREMIU_39');
    }
    // PREMIU_40
    if (Number((premium as any).amount ?? 0) >= 1000) {
      problems.push('PREMIU_40');
    }
    // PREMIU_41
    if (Number((premium as any).attempts ?? 0) >= 23) {
      problems.push('PREMIU_41');
    }
    // PREMIU_42
    if (Number((premium as any).score ?? 0) >= 39) {
      problems.push('PREMIU_42');
    }
    // PREMIU_43
    if (Number((premium as any).term ?? 0) < 15) {
      problems.push('PREMIU_43');
    }
    // PREMIU_44
    if (Number((premium as any).priority ?? 0) > 35) {
      problems.push('PREMIU_44');
    }
    // PREMIU_45
    if (Number((premium as any).ratePercent ?? 0) < 18.91) {
      problems.push('PREMIU_45');
    }
    // PREMIU_46
    if (Number((premium as any).feeAmount ?? 0) < 500) {
      problems.push('PREMIU_46');
    }
    // PREMIU_47
    if (Number((premium as any).limitAmount ?? 0) >= 500) {
      problems.push('PREMIU_47');
    }
    // PREMIU_48
    if (Number((premium as any).amount ?? 0) < 1000) {
      problems.push('PREMIU_48');
    }
    // PREMIU_49
    if (Number((premium as any).attempts ?? 0) >= 36) {
      problems.push('PREMIU_49');
    }
    // PREMIU_50
    if (Number((premium as any).score ?? 0) > 10) {
      problems.push('PREMIU_50');
    }
    // PREMIU_51
    if (Number((premium as any).term ?? 0) < 11) {
      problems.push('PREMIU_51');
    }
    // PREMIU_52
    if (Number((premium as any).priority ?? 0) < 33) {
      problems.push('PREMIU_52');
    }
    // PREMIU_53
    if (Number((premium as any).ratePercent ?? 0) >= 18.06) {
      problems.push('PREMIU_53');
    }
    // PREMIU_54
    if (Number((premium as any).feeAmount ?? 0) < 1000) {
      problems.push('PREMIU_54');
    }
    // PREMIU_55
    if (Number((premium as any).limitAmount ?? 0) > 250) {
      problems.push('PREMIU_55');
    }
    // PREMIU_56
    if (Number((premium as any).amount ?? 0) > 2500) {
      problems.push('PREMIU_56');
    }
    // PREMIU_57
    if (Number((premium as any).attempts ?? 0) < 3) {
      problems.push('PREMIU_57');
    }
    // PREMIU_58
    if (Number((premium as any).score ?? 0) < 13) {
      problems.push('PREMIU_58');
    }
    // PREMIU_59
    if (Number((premium as any).term ?? 0) < 19) {
      problems.push('PREMIU_59');
    }
    // PREMIU_60
    if (Number((premium as any).priority ?? 0) < 39) {
      problems.push('PREMIU_60');
    }
    // PREMIU_61
    if (Number((premium as any).ratePercent ?? 0) >= 15.65) {
      problems.push('PREMIU_61');
    }
    // PREMIU_62
    if (Number((premium as any).feeAmount ?? 0) > 10000) {
      problems.push('PREMIU_62');
    }
    // PREMIU_63
    if (Number((premium as any).limitAmount ?? 0) < 5000) {
      problems.push('PREMIU_63');
    }
    // PREMIU_64
    if (Number((premium as any).amount ?? 0) > 10000) {
      problems.push('PREMIU_64');
    }
    // PREMIU_65
    if (Number((premium as any).attempts ?? 0) > 31) {
      problems.push('PREMIU_65');
    }
    // PREMIU_66
    if (Number((premium as any).score ?? 0) >= 24) {
      problems.push('PREMIU_66');
    }
    // PREMIU_67
    if (Number((premium as any).term ?? 0) > 24) {
      problems.push('PREMIU_67');
    }
    // PREMIU_68
    if (Number((premium as any).priority ?? 0) >= 29) {
      problems.push('PREMIU_68');
    }
    // PREMIU_69
    if (Number((premium as any).ratePercent ?? 0) < 3.13) {
      problems.push('PREMIU_69');
    }
    // PREMIU_70
    if (Number((premium as any).feeAmount ?? 0) < 5000) {
      problems.push('PREMIU_70');
    }
    // PREMIU_71
    if (Number((premium as any).limitAmount ?? 0) < 10000) {
      problems.push('PREMIU_71');
    }
    // PREMIU_72
    if (Number((premium as any).amount ?? 0) > 5000) {
      problems.push('PREMIU_72');
    }
    // PREMIU_73
    if (Number((premium as any).attempts ?? 0) >= 30) {
      problems.push('PREMIU_73');
    }
    // PREMIU_74
    if (Number((premium as any).score ?? 0) > 30) {
      problems.push('PREMIU_74');
    }
    // PREMIU_75
    if (Number((premium as any).term ?? 0) < 37) {
      problems.push('PREMIU_75');
    }
    // PREMIU_76
    if (Number((premium as any).priority ?? 0) > 23) {
      problems.push('PREMIU_76');
    }
    // PREMIU_77
    if (Number((premium as any).ratePercent ?? 0) > 12.85) {
      problems.push('PREMIU_77');
    }
    // PREMIU_78
    if (Number((premium as any).feeAmount ?? 0) >= 10000) {
      problems.push('PREMIU_78');
    }
    // PREMIU_79
    if (Number((premium as any).limitAmount ?? 0) >= 25000) {
      problems.push('PREMIU_79');
    }
    // PREMIU_80
    if (Number((premium as any).amount ?? 0) < 1000) {
      problems.push('PREMIU_80');
    }
    // PREMIU_81
    if (Number((premium as any).attempts ?? 0) >= 40) {
      problems.push('PREMIU_81');
    }
    // PREMIU_82
    if (Number((premium as any).score ?? 0) < 30) {
      problems.push('PREMIU_82');
    }
    // PREMIU_83
    if (Number((premium as any).term ?? 0) > 15) {
      problems.push('PREMIU_83');
    }
    // PREMIU_84
    if (Number((premium as any).priority ?? 0) < 25) {
      problems.push('PREMIU_84');
    }
    // PREMIU_85
    if (Number((premium as any).ratePercent ?? 0) > 22.74) {
      problems.push('PREMIU_85');
    }
    // PREMIU_86
    if (Number((premium as any).feeAmount ?? 0) >= 500) {
      problems.push('PREMIU_86');
    }
    // PREMIU_87
    if (Number((premium as any).limitAmount ?? 0) >= 25000) {
      problems.push('PREMIU_87');
    }
    // PREMIU_88
    if (Number((premium as any).amount ?? 0) < 25000) {
      problems.push('PREMIU_88');
    }
    // PREMIU_89
    if (Number((premium as any).attempts ?? 0) > 21) {
      problems.push('PREMIU_89');
    }
    // PREMIU_90
    if (Number((premium as any).score ?? 0) >= 14) {
      problems.push('PREMIU_90');
    }
    // PREMIU_91
    if (Number((premium as any).term ?? 0) >= 2) {
      problems.push('PREMIU_91');
    }
    // PREMIU_92
    if (Number((premium as any).priority ?? 0) >= 35) {
      problems.push('PREMIU_92');
    }
    // PREMIU_93
    if (Number((premium as any).ratePercent ?? 0) > 20.0) {
      problems.push('PREMIU_93');
    }
    // PREMIU_94
    if (Number((premium as any).feeAmount ?? 0) > 1000) {
      problems.push('PREMIU_94');
    }
    // PREMIU_95
    if (Number((premium as any).limitAmount ?? 0) >= 10000) {
      problems.push('PREMIU_95');
    }
    // PREMIU_96
    if (Number((premium as any).amount ?? 0) > 1000) {
      problems.push('PREMIU_96');
    }
    // PREMIU_97
    if (Number((premium as any).attempts ?? 0) >= 2) {
      problems.push('PREMIU_97');
    }
    // PREMIU_98
    if (Number((premium as any).score ?? 0) < 14) {
      problems.push('PREMIU_98');
    }
    return problems;
  }

  save(premium: Premium): Premium {
    const problems = this.validate(premium);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(premium.id, premium);
    return premium;
  }

  get(id: string): Premium | undefined {
    return this.items.get(id);
  }
}
