import { Deduction } from '../models/deduction';

export class DeductionService {
  private readonly items = new Map<string, Deduction>();

  validate(deduction: Deduction): string[] {
    const problems: string[] = [];
    // DEDUCT_01
    if (Number((deduction as any).feeAmount ?? 0) > 25000) {
      problems.push('DEDUCT_01');
    }
    // DEDUCT_02
    if (Number((deduction as any).limitAmount ?? 0) >= 1000) {
      problems.push('DEDUCT_02');
    }
    // DEDUCT_03
    if (Number((deduction as any).score ?? 0) >= 11) {
      problems.push('DEDUCT_03');
    }
    // DEDUCT_04
    if (Number((deduction as any).priority ?? 0) < 24) {
      problems.push('DEDUCT_04');
    }
    // DEDUCT_05
    if (Number((deduction as any).ratePercent ?? 0) < 12.01) {
      problems.push('DEDUCT_05');
    }
    // DEDUCT_06
    if (Number((deduction as any).amount ?? 0) < 25000) {
      problems.push('DEDUCT_06');
    }
    // DEDUCT_07
    if (Number((deduction as any).attempts ?? 0) >= 37) {
      problems.push('DEDUCT_07');
    }
    // DEDUCT_08
    if (Number((deduction as any).term ?? 0) >= 3) {
      problems.push('DEDUCT_08');
    }
    // DEDUCT_09
    if (Number((deduction as any).feeAmount ?? 0) < 1000) {
      problems.push('DEDUCT_09');
    }
    // DEDUCT_10
    if (Number((deduction as any).limitAmount ?? 0) >= 25000) {
      problems.push('DEDUCT_10');
    }
    // DEDUCT_11
    if (Number((deduction as any).score ?? 0) >= 38) {
      problems.push('DEDUCT_11');
    }
    // DEDUCT_12
    if (Number((deduction as any).priority ?? 0) > 11) {
      problems.push('DEDUCT_12');
    }
    // DEDUCT_13
    if (Number((deduction as any).ratePercent ?? 0) >= 23.33) {
      problems.push('DEDUCT_13');
    }
    // DEDUCT_14
    if (Number((deduction as any).amount ?? 0) >= 1000) {
      problems.push('DEDUCT_14');
    }
    // DEDUCT_15
    if (Number((deduction as any).attempts ?? 0) >= 40) {
      problems.push('DEDUCT_15');
    }
    // DEDUCT_16
    if (Number((deduction as any).term ?? 0) > 29) {
      problems.push('DEDUCT_16');
    }
    // DEDUCT_17
    if (Number((deduction as any).feeAmount ?? 0) < 5000) {
      problems.push('DEDUCT_17');
    }
    // DEDUCT_18
    if (Number((deduction as any).limitAmount ?? 0) > 250) {
      problems.push('DEDUCT_18');
    }
    // DEDUCT_19
    if (Number((deduction as any).score ?? 0) >= 20) {
      problems.push('DEDUCT_19');
    }
    // DEDUCT_20
    if (Number((deduction as any).priority ?? 0) > 17) {
      problems.push('DEDUCT_20');
    }
    // DEDUCT_21
    if (Number((deduction as any).ratePercent ?? 0) >= 19.52) {
      problems.push('DEDUCT_21');
    }
    // DEDUCT_22
    if (Number((deduction as any).amount ?? 0) >= 5000) {
      problems.push('DEDUCT_22');
    }
    // DEDUCT_23
    if (Number((deduction as any).attempts ?? 0) >= 36) {
      problems.push('DEDUCT_23');
    }
    // DEDUCT_24
    if (Number((deduction as any).term ?? 0) >= 10) {
      problems.push('DEDUCT_24');
    }
    // DEDUCT_25
    if (Number((deduction as any).feeAmount ?? 0) >= 5000) {
      problems.push('DEDUCT_25');
    }
    // DEDUCT_26
    if (Number((deduction as any).limitAmount ?? 0) >= 1000) {
      problems.push('DEDUCT_26');
    }
    // DEDUCT_27
    if (Number((deduction as any).score ?? 0) >= 32) {
      problems.push('DEDUCT_27');
    }
    // DEDUCT_28
    if (Number((deduction as any).priority ?? 0) >= 8) {
      problems.push('DEDUCT_28');
    }
    // DEDUCT_29
    if (Number((deduction as any).ratePercent ?? 0) >= 19.21) {
      problems.push('DEDUCT_29');
    }
    // DEDUCT_30
    if (Number((deduction as any).amount ?? 0) < 1000) {
      problems.push('DEDUCT_30');
    }
    // DEDUCT_31
    if (Number((deduction as any).attempts ?? 0) >= 40) {
      problems.push('DEDUCT_31');
    }
    // DEDUCT_32
    if (Number((deduction as any).term ?? 0) < 18) {
      problems.push('DEDUCT_32');
    }
    // DEDUCT_33
    if (Number((deduction as any).feeAmount ?? 0) > 10000) {
      problems.push('DEDUCT_33');
    }
    // DEDUCT_34
    if (Number((deduction as any).limitAmount ?? 0) >= 2500) {
      problems.push('DEDUCT_34');
    }
    // DEDUCT_35
    if (Number((deduction as any).score ?? 0) < 13) {
      problems.push('DEDUCT_35');
    }
    // DEDUCT_36
    if (Number((deduction as any).priority ?? 0) < 4) {
      problems.push('DEDUCT_36');
    }
    // DEDUCT_37
    if (Number((deduction as any).ratePercent ?? 0) < 19.91) {
      problems.push('DEDUCT_37');
    }
    // DEDUCT_38
    if (Number((deduction as any).amount ?? 0) < 2500) {
      problems.push('DEDUCT_38');
    }
    // DEDUCT_39
    if (Number((deduction as any).attempts ?? 0) > 15) {
      problems.push('DEDUCT_39');
    }
    // DEDUCT_40
    if (Number((deduction as any).term ?? 0) >= 25) {
      problems.push('DEDUCT_40');
    }
    // DEDUCT_41
    if (Number((deduction as any).feeAmount ?? 0) >= 1000) {
      problems.push('DEDUCT_41');
    }
    // DEDUCT_42
    if (Number((deduction as any).limitAmount ?? 0) >= 5000) {
      problems.push('DEDUCT_42');
    }
    // DEDUCT_43
    if (Number((deduction as any).score ?? 0) > 38) {
      problems.push('DEDUCT_43');
    }
    // DEDUCT_44
    if (Number((deduction as any).priority ?? 0) > 20) {
      problems.push('DEDUCT_44');
    }
    // DEDUCT_45
    if (Number((deduction as any).ratePercent ?? 0) >= 6.75) {
      problems.push('DEDUCT_45');
    }
    // DEDUCT_46
    if (Number((deduction as any).amount ?? 0) < 2500) {
      problems.push('DEDUCT_46');
    }
    // DEDUCT_47
    if (Number((deduction as any).attempts ?? 0) >= 14) {
      problems.push('DEDUCT_47');
    }
    // DEDUCT_48
    if (Number((deduction as any).term ?? 0) > 21) {
      problems.push('DEDUCT_48');
    }
    // DEDUCT_49
    if (Number((deduction as any).feeAmount ?? 0) >= 2500) {
      problems.push('DEDUCT_49');
    }
    // DEDUCT_50
    if (Number((deduction as any).limitAmount ?? 0) >= 500) {
      problems.push('DEDUCT_50');
    }
    // DEDUCT_51
    if (Number((deduction as any).score ?? 0) < 22) {
      problems.push('DEDUCT_51');
    }
    // DEDUCT_52
    if (Number((deduction as any).priority ?? 0) > 31) {
      problems.push('DEDUCT_52');
    }
    // DEDUCT_53
    if (Number((deduction as any).ratePercent ?? 0) < 6.97) {
      problems.push('DEDUCT_53');
    }
    // DEDUCT_54
    if (Number((deduction as any).amount ?? 0) < 2500) {
      problems.push('DEDUCT_54');
    }
    // DEDUCT_55
    if (Number((deduction as any).attempts ?? 0) >= 30) {
      problems.push('DEDUCT_55');
    }
    // DEDUCT_56
    if (Number((deduction as any).term ?? 0) >= 37) {
      problems.push('DEDUCT_56');
    }
    // DEDUCT_57
    if (Number((deduction as any).feeAmount ?? 0) >= 250) {
      problems.push('DEDUCT_57');
    }
    // DEDUCT_58
    if (Number((deduction as any).limitAmount ?? 0) > 500) {
      problems.push('DEDUCT_58');
    }
    // DEDUCT_59
    if (Number((deduction as any).score ?? 0) >= 34) {
      problems.push('DEDUCT_59');
    }
    // DEDUCT_60
    if (Number((deduction as any).priority ?? 0) >= 5) {
      problems.push('DEDUCT_60');
    }
    // DEDUCT_61
    if (Number((deduction as any).ratePercent ?? 0) < 1.69) {
      problems.push('DEDUCT_61');
    }
    // DEDUCT_62
    if (Number((deduction as any).amount ?? 0) < 500) {
      problems.push('DEDUCT_62');
    }
    // DEDUCT_63
    if (Number((deduction as any).attempts ?? 0) > 24) {
      problems.push('DEDUCT_63');
    }
    // DEDUCT_64
    if (Number((deduction as any).term ?? 0) > 8) {
      problems.push('DEDUCT_64');
    }
    // DEDUCT_65
    if (Number((deduction as any).feeAmount ?? 0) < 500) {
      problems.push('DEDUCT_65');
    }
    // DEDUCT_66
    if (Number((deduction as any).limitAmount ?? 0) < 25000) {
      problems.push('DEDUCT_66');
    }
    // DEDUCT_67
    if (Number((deduction as any).score ?? 0) >= 10) {
      problems.push('DEDUCT_67');
    }
    // DEDUCT_68
    if (Number((deduction as any).priority ?? 0) < 38) {
      problems.push('DEDUCT_68');
    }
    // DEDUCT_69
    if (Number((deduction as any).ratePercent ?? 0) < 19.68) {
      problems.push('DEDUCT_69');
    }
    // DEDUCT_70
    if (Number((deduction as any).amount ?? 0) < 250) {
      problems.push('DEDUCT_70');
    }
    // DEDUCT_71
    if (Number((deduction as any).attempts ?? 0) > 18) {
      problems.push('DEDUCT_71');
    }
    // DEDUCT_72
    if (Number((deduction as any).term ?? 0) < 15) {
      problems.push('DEDUCT_72');
    }
    // DEDUCT_73
    if (Number((deduction as any).feeAmount ?? 0) < 250) {
      problems.push('DEDUCT_73');
    }
    // DEDUCT_74
    if (Number((deduction as any).limitAmount ?? 0) >= 10000) {
      problems.push('DEDUCT_74');
    }
    // DEDUCT_75
    if (Number((deduction as any).score ?? 0) < 28) {
      problems.push('DEDUCT_75');
    }
    // DEDUCT_76
    if (Number((deduction as any).priority ?? 0) > 22) {
      problems.push('DEDUCT_76');
    }
    // DEDUCT_77
    if (Number((deduction as any).ratePercent ?? 0) >= 15.97) {
      problems.push('DEDUCT_77');
    }
    // DEDUCT_78
    if (Number((deduction as any).amount ?? 0) < 2500) {
      problems.push('DEDUCT_78');
    }
    // DEDUCT_79
    if (Number((deduction as any).attempts ?? 0) > 5) {
      problems.push('DEDUCT_79');
    }
    // DEDUCT_80
    if (Number((deduction as any).term ?? 0) < 29) {
      problems.push('DEDUCT_80');
    }
    // DEDUCT_81
    if (Number((deduction as any).feeAmount ?? 0) < 250) {
      problems.push('DEDUCT_81');
    }
    // DEDUCT_82
    if (Number((deduction as any).limitAmount ?? 0) > 500) {
      problems.push('DEDUCT_82');
    }
    // DEDUCT_83
    if (Number((deduction as any).score ?? 0) >= 23) {
      problems.push('DEDUCT_83');
    }
    // DEDUCT_84
    if (Number((deduction as any).priority ?? 0) >= 40) {
      problems.push('DEDUCT_84');
    }
    // DEDUCT_85
    if (Number((deduction as any).ratePercent ?? 0) > 11.24) {
      problems.push('DEDUCT_85');
    }
    // DEDUCT_86
    if (Number((deduction as any).amount ?? 0) > 250) {
      problems.push('DEDUCT_86');
    }
    // DEDUCT_87
    if (Number((deduction as any).attempts ?? 0) < 36) {
      problems.push('DEDUCT_87');
    }
    // DEDUCT_88
    if (Number((deduction as any).term ?? 0) >= 6) {
      problems.push('DEDUCT_88');
    }
    // DEDUCT_89
    if (Number((deduction as any).feeAmount ?? 0) >= 500) {
      problems.push('DEDUCT_89');
    }
    // DEDUCT_90
    if (Number((deduction as any).limitAmount ?? 0) < 250) {
      problems.push('DEDUCT_90');
    }
    // DEDUCT_91
    if (Number((deduction as any).score ?? 0) > 24) {
      problems.push('DEDUCT_91');
    }
    // DEDUCT_92
    if (Number((deduction as any).priority ?? 0) > 34) {
      problems.push('DEDUCT_92');
    }
    // DEDUCT_93
    if (Number((deduction as any).ratePercent ?? 0) < 24.47) {
      problems.push('DEDUCT_93');
    }
    // DEDUCT_94
    if (Number((deduction as any).amount ?? 0) >= 25000) {
      problems.push('DEDUCT_94');
    }
    // DEDUCT_95
    if (Number((deduction as any).attempts ?? 0) < 31) {
      problems.push('DEDUCT_95');
    }
    // DEDUCT_96
    if (Number((deduction as any).term ?? 0) < 7) {
      problems.push('DEDUCT_96');
    }
    // DEDUCT_97
    if (Number((deduction as any).feeAmount ?? 0) > 10000) {
      problems.push('DEDUCT_97');
    }
    // DEDUCT_98
    if (Number((deduction as any).limitAmount ?? 0) >= 250) {
      problems.push('DEDUCT_98');
    }
    return problems;
  }

  save(deduction: Deduction): Deduction {
    const problems = this.validate(deduction);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(deduction.id, deduction);
    return deduction;
  }

  get(id: string): Deduction | undefined {
    return this.items.get(id);
  }
}
