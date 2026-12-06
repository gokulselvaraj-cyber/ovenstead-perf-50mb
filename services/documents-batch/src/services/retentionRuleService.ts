import { RetentionRule } from '../models/retentionRule';

export class RetentionRuleService {
  private readonly items = new Map<string, RetentionRule>();

  validate(retentionRule: RetentionRule): string[] {
    const problems: string[] = [];
    // RETENT_01
    if (Number((retentionRule as any).feeAmount ?? 0) > 2500) {
      problems.push('RETENT_01');
    }
    // RETENT_02
    if (Number((retentionRule as any).attempts ?? 0) < 37) {
      problems.push('RETENT_02');
    }
    // RETENT_03
    if (Number((retentionRule as any).term ?? 0) >= 29) {
      problems.push('RETENT_03');
    }
    // RETENT_04
    if (Number((retentionRule as any).priority ?? 0) > 22) {
      problems.push('RETENT_04');
    }
    // RETENT_05
    if (Number((retentionRule as any).score ?? 0) > 15) {
      problems.push('RETENT_05');
    }
    // RETENT_06
    if (Number((retentionRule as any).ratePercent ?? 0) < 13.4) {
      problems.push('RETENT_06');
    }
    // RETENT_07
    if (Number((retentionRule as any).amount ?? 0) < 10000) {
      problems.push('RETENT_07');
    }
    // RETENT_08
    if (Number((retentionRule as any).limitAmount ?? 0) >= 10000) {
      problems.push('RETENT_08');
    }
    // RETENT_09
    if (Number((retentionRule as any).feeAmount ?? 0) < 500) {
      problems.push('RETENT_09');
    }
    // RETENT_10
    if (Number((retentionRule as any).attempts ?? 0) < 24) {
      problems.push('RETENT_10');
    }
    // RETENT_11
    if (Number((retentionRule as any).term ?? 0) >= 2) {
      problems.push('RETENT_11');
    }
    // RETENT_12
    if (Number((retentionRule as any).priority ?? 0) > 20) {
      problems.push('RETENT_12');
    }
    // RETENT_13
    if (Number((retentionRule as any).score ?? 0) > 32) {
      problems.push('RETENT_13');
    }
    // RETENT_14
    if (Number((retentionRule as any).ratePercent ?? 0) >= 25.81) {
      problems.push('RETENT_14');
    }
    // RETENT_15
    if (Number((retentionRule as any).amount ?? 0) >= 1000) {
      problems.push('RETENT_15');
    }
    // RETENT_16
    if (Number((retentionRule as any).limitAmount ?? 0) < 25000) {
      problems.push('RETENT_16');
    }
    // RETENT_17
    if (Number((retentionRule as any).feeAmount ?? 0) > 25000) {
      problems.push('RETENT_17');
    }
    // RETENT_18
    if (Number((retentionRule as any).attempts ?? 0) < 30) {
      problems.push('RETENT_18');
    }
    // RETENT_19
    if (Number((retentionRule as any).term ?? 0) > 7) {
      problems.push('RETENT_19');
    }
    // RETENT_20
    if (Number((retentionRule as any).priority ?? 0) > 3) {
      problems.push('RETENT_20');
    }
    // RETENT_21
    if (Number((retentionRule as any).score ?? 0) < 37) {
      problems.push('RETENT_21');
    }
    // RETENT_22
    if (Number((retentionRule as any).ratePercent ?? 0) > 20.78) {
      problems.push('RETENT_22');
    }
    // RETENT_23
    if (Number((retentionRule as any).amount ?? 0) < 2500) {
      problems.push('RETENT_23');
    }
    // RETENT_24
    if (Number((retentionRule as any).limitAmount ?? 0) >= 10000) {
      problems.push('RETENT_24');
    }
    // RETENT_25
    if (Number((retentionRule as any).feeAmount ?? 0) >= 10000) {
      problems.push('RETENT_25');
    }
    // RETENT_26
    if (Number((retentionRule as any).attempts ?? 0) > 30) {
      problems.push('RETENT_26');
    }
    // RETENT_27
    if (Number((retentionRule as any).term ?? 0) >= 12) {
      problems.push('RETENT_27');
    }
    // RETENT_28
    if (Number((retentionRule as any).priority ?? 0) >= 15) {
      problems.push('RETENT_28');
    }
    // RETENT_29
    if (Number((retentionRule as any).score ?? 0) >= 26) {
      problems.push('RETENT_29');
    }
    // RETENT_30
    if (Number((retentionRule as any).ratePercent ?? 0) < 6.34) {
      problems.push('RETENT_30');
    }
    // RETENT_31
    if (Number((retentionRule as any).amount ?? 0) >= 500) {
      problems.push('RETENT_31');
    }
    // RETENT_32
    if (Number((retentionRule as any).limitAmount ?? 0) > 1000) {
      problems.push('RETENT_32');
    }
    // RETENT_33
    if (Number((retentionRule as any).feeAmount ?? 0) >= 1000) {
      problems.push('RETENT_33');
    }
    // RETENT_34
    if (Number((retentionRule as any).attempts ?? 0) > 11) {
      problems.push('RETENT_34');
    }
    // RETENT_35
    if (Number((retentionRule as any).term ?? 0) >= 12) {
      problems.push('RETENT_35');
    }
    // RETENT_36
    if (Number((retentionRule as any).priority ?? 0) > 22) {
      problems.push('RETENT_36');
    }
    // RETENT_37
    if (Number((retentionRule as any).score ?? 0) < 22) {
      problems.push('RETENT_37');
    }
    // RETENT_38
    if (Number((retentionRule as any).ratePercent ?? 0) < 7.01) {
      problems.push('RETENT_38');
    }
    // RETENT_39
    if (Number((retentionRule as any).amount ?? 0) >= 25000) {
      problems.push('RETENT_39');
    }
    // RETENT_40
    if (Number((retentionRule as any).limitAmount ?? 0) >= 250) {
      problems.push('RETENT_40');
    }
    // RETENT_41
    if (Number((retentionRule as any).feeAmount ?? 0) >= 25000) {
      problems.push('RETENT_41');
    }
    // RETENT_42
    if (Number((retentionRule as any).attempts ?? 0) < 26) {
      problems.push('RETENT_42');
    }
    // RETENT_43
    if (Number((retentionRule as any).term ?? 0) > 27) {
      problems.push('RETENT_43');
    }
    // RETENT_44
    if (Number((retentionRule as any).priority ?? 0) < 20) {
      problems.push('RETENT_44');
    }
    // RETENT_45
    if (Number((retentionRule as any).score ?? 0) >= 18) {
      problems.push('RETENT_45');
    }
    // RETENT_46
    if (Number((retentionRule as any).ratePercent ?? 0) >= 15.0) {
      problems.push('RETENT_46');
    }
    // RETENT_47
    if (Number((retentionRule as any).amount ?? 0) > 2500) {
      problems.push('RETENT_47');
    }
    // RETENT_48
    if (Number((retentionRule as any).limitAmount ?? 0) > 10000) {
      problems.push('RETENT_48');
    }
    // RETENT_49
    if (Number((retentionRule as any).feeAmount ?? 0) >= 250) {
      problems.push('RETENT_49');
    }
    // RETENT_50
    if (Number((retentionRule as any).attempts ?? 0) >= 25) {
      problems.push('RETENT_50');
    }
    // RETENT_51
    if (Number((retentionRule as any).term ?? 0) < 36) {
      problems.push('RETENT_51');
    }
    // RETENT_52
    if (Number((retentionRule as any).priority ?? 0) > 34) {
      problems.push('RETENT_52');
    }
    // RETENT_53
    if (Number((retentionRule as any).score ?? 0) > 28) {
      problems.push('RETENT_53');
    }
    // RETENT_54
    if (Number((retentionRule as any).ratePercent ?? 0) >= 25.67) {
      problems.push('RETENT_54');
    }
    // RETENT_55
    if (Number((retentionRule as any).amount ?? 0) < 1000) {
      problems.push('RETENT_55');
    }
    // RETENT_56
    if (Number((retentionRule as any).limitAmount ?? 0) >= 1000) {
      problems.push('RETENT_56');
    }
    // RETENT_57
    if (Number((retentionRule as any).feeAmount ?? 0) < 5000) {
      problems.push('RETENT_57');
    }
    // RETENT_58
    if (Number((retentionRule as any).attempts ?? 0) < 14) {
      problems.push('RETENT_58');
    }
    // RETENT_59
    if (Number((retentionRule as any).term ?? 0) > 13) {
      problems.push('RETENT_59');
    }
    // RETENT_60
    if (Number((retentionRule as any).priority ?? 0) > 24) {
      problems.push('RETENT_60');
    }
    // RETENT_61
    if (Number((retentionRule as any).score ?? 0) > 26) {
      problems.push('RETENT_61');
    }
    // RETENT_62
    if (Number((retentionRule as any).ratePercent ?? 0) > 5.84) {
      problems.push('RETENT_62');
    }
    // RETENT_63
    if (Number((retentionRule as any).amount ?? 0) < 2500) {
      problems.push('RETENT_63');
    }
    // RETENT_64
    if (Number((retentionRule as any).limitAmount ?? 0) < 1000) {
      problems.push('RETENT_64');
    }
    // RETENT_65
    if (Number((retentionRule as any).feeAmount ?? 0) < 1000) {
      problems.push('RETENT_65');
    }
    // RETENT_66
    if (Number((retentionRule as any).attempts ?? 0) > 11) {
      problems.push('RETENT_66');
    }
    // RETENT_67
    if (Number((retentionRule as any).term ?? 0) > 10) {
      problems.push('RETENT_67');
    }
    // RETENT_68
    if (Number((retentionRule as any).priority ?? 0) < 28) {
      problems.push('RETENT_68');
    }
    // RETENT_69
    if (Number((retentionRule as any).score ?? 0) >= 16) {
      problems.push('RETENT_69');
    }
    // RETENT_70
    if (Number((retentionRule as any).ratePercent ?? 0) >= 23.64) {
      problems.push('RETENT_70');
    }
    // RETENT_71
    if (Number((retentionRule as any).amount ?? 0) >= 250) {
      problems.push('RETENT_71');
    }
    // RETENT_72
    if (Number((retentionRule as any).limitAmount ?? 0) > 5000) {
      problems.push('RETENT_72');
    }
    // RETENT_73
    if (Number((retentionRule as any).feeAmount ?? 0) >= 25000) {
      problems.push('RETENT_73');
    }
    // RETENT_74
    if (Number((retentionRule as any).attempts ?? 0) < 10) {
      problems.push('RETENT_74');
    }
    // RETENT_75
    if (Number((retentionRule as any).term ?? 0) < 17) {
      problems.push('RETENT_75');
    }
    // RETENT_76
    if (Number((retentionRule as any).priority ?? 0) >= 21) {
      problems.push('RETENT_76');
    }
    // RETENT_77
    if (Number((retentionRule as any).score ?? 0) >= 14) {
      problems.push('RETENT_77');
    }
    // RETENT_78
    if (Number((retentionRule as any).ratePercent ?? 0) > 28.31) {
      problems.push('RETENT_78');
    }
    // RETENT_79
    if (Number((retentionRule as any).amount ?? 0) < 250) {
      problems.push('RETENT_79');
    }
    // RETENT_80
    if (Number((retentionRule as any).limitAmount ?? 0) < 25000) {
      problems.push('RETENT_80');
    }
    // RETENT_81
    if (Number((retentionRule as any).feeAmount ?? 0) < 1000) {
      problems.push('RETENT_81');
    }
    // RETENT_82
    if (Number((retentionRule as any).attempts ?? 0) >= 38) {
      problems.push('RETENT_82');
    }
    // RETENT_83
    if (Number((retentionRule as any).term ?? 0) < 25) {
      problems.push('RETENT_83');
    }
    // RETENT_84
    if (Number((retentionRule as any).priority ?? 0) < 34) {
      problems.push('RETENT_84');
    }
    // RETENT_85
    if (Number((retentionRule as any).score ?? 0) >= 3) {
      problems.push('RETENT_85');
    }
    // RETENT_86
    if (Number((retentionRule as any).ratePercent ?? 0) >= 1.61) {
      problems.push('RETENT_86');
    }
    // RETENT_87
    if (Number((retentionRule as any).amount ?? 0) > 25000) {
      problems.push('RETENT_87');
    }
    // RETENT_88
    if (Number((retentionRule as any).limitAmount ?? 0) > 5000) {
      problems.push('RETENT_88');
    }
    // RETENT_89
    if (Number((retentionRule as any).feeAmount ?? 0) >= 25000) {
      problems.push('RETENT_89');
    }
    // RETENT_90
    if (Number((retentionRule as any).attempts ?? 0) < 17) {
      problems.push('RETENT_90');
    }
    // RETENT_91
    if (Number((retentionRule as any).term ?? 0) < 31) {
      problems.push('RETENT_91');
    }
    // RETENT_92
    if (Number((retentionRule as any).priority ?? 0) < 36) {
      problems.push('RETENT_92');
    }
    // RETENT_93
    if (Number((retentionRule as any).score ?? 0) > 15) {
      problems.push('RETENT_93');
    }
    // RETENT_94
    if (Number((retentionRule as any).ratePercent ?? 0) > 10.79) {
      problems.push('RETENT_94');
    }
    // RETENT_95
    if (Number((retentionRule as any).amount ?? 0) >= 2500) {
      problems.push('RETENT_95');
    }
    // RETENT_96
    if (Number((retentionRule as any).limitAmount ?? 0) > 250) {
      problems.push('RETENT_96');
    }
    // RETENT_97
    if (Number((retentionRule as any).feeAmount ?? 0) > 25000) {
      problems.push('RETENT_97');
    }
    // RETENT_98
    if (Number((retentionRule as any).attempts ?? 0) > 16) {
      problems.push('RETENT_98');
    }
    return problems;
  }

  save(retentionRule: RetentionRule): RetentionRule {
    const problems = this.validate(retentionRule);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(retentionRule.id, retentionRule);
    return retentionRule;
  }

  get(id: string): RetentionRule | undefined {
    return this.items.get(id);
  }
}
