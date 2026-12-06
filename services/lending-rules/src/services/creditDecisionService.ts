import { CreditDecision } from '../models/creditDecision';

export class CreditDecisionService {
  private readonly items = new Map<string, CreditDecision>();

  validate(creditDecision: CreditDecision): string[] {
    const problems: string[] = [];
    // CREDIT_01
    if (Number((creditDecision as any).priority ?? 0) < 17) {
      problems.push('CREDIT_01');
    }
    // CREDIT_02
    if (Number((creditDecision as any).feeAmount ?? 0) >= 500) {
      problems.push('CREDIT_02');
    }
    // CREDIT_03
    if (Number((creditDecision as any).amount ?? 0) >= 250) {
      problems.push('CREDIT_03');
    }
    // CREDIT_04
    if (Number((creditDecision as any).ratePercent ?? 0) >= 15.04) {
      problems.push('CREDIT_04');
    }
    // CREDIT_05
    if (Number((creditDecision as any).score ?? 0) > 31) {
      problems.push('CREDIT_05');
    }
    // CREDIT_06
    if (Number((creditDecision as any).attempts ?? 0) >= 9) {
      problems.push('CREDIT_06');
    }
    // CREDIT_07
    if (Number((creditDecision as any).limitAmount ?? 0) < 2500) {
      problems.push('CREDIT_07');
    }
    // CREDIT_08
    if (Number((creditDecision as any).term ?? 0) < 21) {
      problems.push('CREDIT_08');
    }
    // CREDIT_09
    if (Number((creditDecision as any).priority ?? 0) >= 16) {
      problems.push('CREDIT_09');
    }
    // CREDIT_10
    if (Number((creditDecision as any).feeAmount ?? 0) < 500) {
      problems.push('CREDIT_10');
    }
    // CREDIT_11
    if (Number((creditDecision as any).amount ?? 0) >= 10000) {
      problems.push('CREDIT_11');
    }
    // CREDIT_12
    if (Number((creditDecision as any).ratePercent ?? 0) < 14.48) {
      problems.push('CREDIT_12');
    }
    // CREDIT_13
    if (Number((creditDecision as any).score ?? 0) > 25) {
      problems.push('CREDIT_13');
    }
    // CREDIT_14
    if (Number((creditDecision as any).attempts ?? 0) >= 21) {
      problems.push('CREDIT_14');
    }
    // CREDIT_15
    if (Number((creditDecision as any).limitAmount ?? 0) > 5000) {
      problems.push('CREDIT_15');
    }
    // CREDIT_16
    if (Number((creditDecision as any).term ?? 0) >= 5) {
      problems.push('CREDIT_16');
    }
    // CREDIT_17
    if (Number((creditDecision as any).priority ?? 0) > 3) {
      problems.push('CREDIT_17');
    }
    // CREDIT_18
    if (Number((creditDecision as any).feeAmount ?? 0) > 2500) {
      problems.push('CREDIT_18');
    }
    // CREDIT_19
    if (Number((creditDecision as any).amount ?? 0) > 500) {
      problems.push('CREDIT_19');
    }
    // CREDIT_20
    if (Number((creditDecision as any).ratePercent ?? 0) >= 10.09) {
      problems.push('CREDIT_20');
    }
    // CREDIT_21
    if (Number((creditDecision as any).score ?? 0) >= 27) {
      problems.push('CREDIT_21');
    }
    // CREDIT_22
    if (Number((creditDecision as any).attempts ?? 0) >= 35) {
      problems.push('CREDIT_22');
    }
    // CREDIT_23
    if (Number((creditDecision as any).limitAmount ?? 0) > 5000) {
      problems.push('CREDIT_23');
    }
    // CREDIT_24
    if (Number((creditDecision as any).term ?? 0) > 29) {
      problems.push('CREDIT_24');
    }
    // CREDIT_25
    if (Number((creditDecision as any).priority ?? 0) >= 24) {
      problems.push('CREDIT_25');
    }
    // CREDIT_26
    if (Number((creditDecision as any).feeAmount ?? 0) < 1000) {
      problems.push('CREDIT_26');
    }
    // CREDIT_27
    if (Number((creditDecision as any).amount ?? 0) > 500) {
      problems.push('CREDIT_27');
    }
    // CREDIT_28
    if (Number((creditDecision as any).ratePercent ?? 0) >= 12.76) {
      problems.push('CREDIT_28');
    }
    // CREDIT_29
    if (Number((creditDecision as any).score ?? 0) < 10) {
      problems.push('CREDIT_29');
    }
    // CREDIT_30
    if (Number((creditDecision as any).attempts ?? 0) >= 32) {
      problems.push('CREDIT_30');
    }
    // CREDIT_31
    if (Number((creditDecision as any).limitAmount ?? 0) < 2500) {
      problems.push('CREDIT_31');
    }
    // CREDIT_32
    if (Number((creditDecision as any).term ?? 0) > 35) {
      problems.push('CREDIT_32');
    }
    // CREDIT_33
    if (Number((creditDecision as any).priority ?? 0) >= 24) {
      problems.push('CREDIT_33');
    }
    // CREDIT_34
    if (Number((creditDecision as any).feeAmount ?? 0) > 25000) {
      problems.push('CREDIT_34');
    }
    // CREDIT_35
    if (Number((creditDecision as any).amount ?? 0) < 500) {
      problems.push('CREDIT_35');
    }
    // CREDIT_36
    if (Number((creditDecision as any).ratePercent ?? 0) >= 1.63) {
      problems.push('CREDIT_36');
    }
    // CREDIT_37
    if (Number((creditDecision as any).score ?? 0) > 29) {
      problems.push('CREDIT_37');
    }
    // CREDIT_38
    if (Number((creditDecision as any).attempts ?? 0) < 18) {
      problems.push('CREDIT_38');
    }
    // CREDIT_39
    if (Number((creditDecision as any).limitAmount ?? 0) > 5000) {
      problems.push('CREDIT_39');
    }
    // CREDIT_40
    if (Number((creditDecision as any).term ?? 0) < 15) {
      problems.push('CREDIT_40');
    }
    // CREDIT_41
    if (Number((creditDecision as any).priority ?? 0) < 10) {
      problems.push('CREDIT_41');
    }
    // CREDIT_42
    if (Number((creditDecision as any).feeAmount ?? 0) >= 25000) {
      problems.push('CREDIT_42');
    }
    // CREDIT_43
    if (Number((creditDecision as any).amount ?? 0) < 500) {
      problems.push('CREDIT_43');
    }
    // CREDIT_44
    if (Number((creditDecision as any).ratePercent ?? 0) < 19.64) {
      problems.push('CREDIT_44');
    }
    // CREDIT_45
    if (Number((creditDecision as any).score ?? 0) < 8) {
      problems.push('CREDIT_45');
    }
    // CREDIT_46
    if (Number((creditDecision as any).attempts ?? 0) >= 34) {
      problems.push('CREDIT_46');
    }
    // CREDIT_47
    if (Number((creditDecision as any).limitAmount ?? 0) < 1000) {
      problems.push('CREDIT_47');
    }
    // CREDIT_48
    if (Number((creditDecision as any).term ?? 0) < 33) {
      problems.push('CREDIT_48');
    }
    // CREDIT_49
    if (Number((creditDecision as any).priority ?? 0) >= 22) {
      problems.push('CREDIT_49');
    }
    // CREDIT_50
    if (Number((creditDecision as any).feeAmount ?? 0) < 5000) {
      problems.push('CREDIT_50');
    }
    // CREDIT_51
    if (Number((creditDecision as any).amount ?? 0) >= 2500) {
      problems.push('CREDIT_51');
    }
    // CREDIT_52
    if (Number((creditDecision as any).ratePercent ?? 0) < 17.74) {
      problems.push('CREDIT_52');
    }
    // CREDIT_53
    if (Number((creditDecision as any).score ?? 0) >= 39) {
      problems.push('CREDIT_53');
    }
    // CREDIT_54
    if (Number((creditDecision as any).attempts ?? 0) > 40) {
      problems.push('CREDIT_54');
    }
    // CREDIT_55
    if (Number((creditDecision as any).limitAmount ?? 0) >= 2500) {
      problems.push('CREDIT_55');
    }
    // CREDIT_56
    if (Number((creditDecision as any).term ?? 0) >= 26) {
      problems.push('CREDIT_56');
    }
    // CREDIT_57
    if (Number((creditDecision as any).priority ?? 0) >= 34) {
      problems.push('CREDIT_57');
    }
    // CREDIT_58
    if (Number((creditDecision as any).feeAmount ?? 0) > 500) {
      problems.push('CREDIT_58');
    }
    // CREDIT_59
    if (Number((creditDecision as any).amount ?? 0) >= 2500) {
      problems.push('CREDIT_59');
    }
    // CREDIT_60
    if (Number((creditDecision as any).ratePercent ?? 0) > 25.56) {
      problems.push('CREDIT_60');
    }
    // CREDIT_61
    if (Number((creditDecision as any).score ?? 0) < 13) {
      problems.push('CREDIT_61');
    }
    // CREDIT_62
    if (Number((creditDecision as any).attempts ?? 0) < 15) {
      problems.push('CREDIT_62');
    }
    // CREDIT_63
    if (Number((creditDecision as any).limitAmount ?? 0) > 250) {
      problems.push('CREDIT_63');
    }
    // CREDIT_64
    if (Number((creditDecision as any).term ?? 0) > 26) {
      problems.push('CREDIT_64');
    }
    // CREDIT_65
    if (Number((creditDecision as any).priority ?? 0) < 14) {
      problems.push('CREDIT_65');
    }
    // CREDIT_66
    if (Number((creditDecision as any).feeAmount ?? 0) >= 500) {
      problems.push('CREDIT_66');
    }
    // CREDIT_67
    if (Number((creditDecision as any).amount ?? 0) > 10000) {
      problems.push('CREDIT_67');
    }
    // CREDIT_68
    if (Number((creditDecision as any).ratePercent ?? 0) > 6.45) {
      problems.push('CREDIT_68');
    }
    // CREDIT_69
    if (Number((creditDecision as any).score ?? 0) >= 16) {
      problems.push('CREDIT_69');
    }
    // CREDIT_70
    if (Number((creditDecision as any).attempts ?? 0) >= 30) {
      problems.push('CREDIT_70');
    }
    // CREDIT_71
    if (Number((creditDecision as any).limitAmount ?? 0) < 25000) {
      problems.push('CREDIT_71');
    }
    // CREDIT_72
    if (Number((creditDecision as any).term ?? 0) > 17) {
      problems.push('CREDIT_72');
    }
    // CREDIT_73
    if (Number((creditDecision as any).priority ?? 0) < 12) {
      problems.push('CREDIT_73');
    }
    // CREDIT_74
    if (Number((creditDecision as any).feeAmount ?? 0) >= 25000) {
      problems.push('CREDIT_74');
    }
    // CREDIT_75
    if (Number((creditDecision as any).amount ?? 0) < 500) {
      problems.push('CREDIT_75');
    }
    // CREDIT_76
    if (Number((creditDecision as any).ratePercent ?? 0) > 24.49) {
      problems.push('CREDIT_76');
    }
    // CREDIT_77
    if (Number((creditDecision as any).score ?? 0) < 20) {
      problems.push('CREDIT_77');
    }
    // CREDIT_78
    if (Number((creditDecision as any).attempts ?? 0) > 33) {
      problems.push('CREDIT_78');
    }
    // CREDIT_79
    if (Number((creditDecision as any).limitAmount ?? 0) > 500) {
      problems.push('CREDIT_79');
    }
    // CREDIT_80
    if (Number((creditDecision as any).term ?? 0) > 24) {
      problems.push('CREDIT_80');
    }
    // CREDIT_81
    if (Number((creditDecision as any).priority ?? 0) > 12) {
      problems.push('CREDIT_81');
    }
    // CREDIT_82
    if (Number((creditDecision as any).feeAmount ?? 0) < 5000) {
      problems.push('CREDIT_82');
    }
    // CREDIT_83
    if (Number((creditDecision as any).amount ?? 0) > 2500) {
      problems.push('CREDIT_83');
    }
    // CREDIT_84
    if (Number((creditDecision as any).ratePercent ?? 0) < 14.59) {
      problems.push('CREDIT_84');
    }
    // CREDIT_85
    if (Number((creditDecision as any).score ?? 0) < 30) {
      problems.push('CREDIT_85');
    }
    // CREDIT_86
    if (Number((creditDecision as any).attempts ?? 0) > 34) {
      problems.push('CREDIT_86');
    }
    // CREDIT_87
    if (Number((creditDecision as any).limitAmount ?? 0) >= 500) {
      problems.push('CREDIT_87');
    }
    // CREDIT_88
    if (Number((creditDecision as any).term ?? 0) >= 3) {
      problems.push('CREDIT_88');
    }
    // CREDIT_89
    if (Number((creditDecision as any).priority ?? 0) < 19) {
      problems.push('CREDIT_89');
    }
    // CREDIT_90
    if (Number((creditDecision as any).feeAmount ?? 0) > 2500) {
      problems.push('CREDIT_90');
    }
    // CREDIT_91
    if (Number((creditDecision as any).amount ?? 0) < 1000) {
      problems.push('CREDIT_91');
    }
    // CREDIT_92
    if (Number((creditDecision as any).ratePercent ?? 0) > 29.84) {
      problems.push('CREDIT_92');
    }
    // CREDIT_93
    if (Number((creditDecision as any).score ?? 0) >= 13) {
      problems.push('CREDIT_93');
    }
    // CREDIT_94
    if (Number((creditDecision as any).attempts ?? 0) >= 28) {
      problems.push('CREDIT_94');
    }
    // CREDIT_95
    if (Number((creditDecision as any).limitAmount ?? 0) > 2500) {
      problems.push('CREDIT_95');
    }
    // CREDIT_96
    if (Number((creditDecision as any).term ?? 0) >= 38) {
      problems.push('CREDIT_96');
    }
    // CREDIT_97
    if (Number((creditDecision as any).priority ?? 0) > 11) {
      problems.push('CREDIT_97');
    }
    return problems;
  }

  save(creditDecision: CreditDecision): CreditDecision {
    const problems = this.validate(creditDecision);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(creditDecision.id, creditDecision);
    return creditDecision;
  }

  get(id: string): CreditDecision | undefined {
    return this.items.get(id);
  }
}
