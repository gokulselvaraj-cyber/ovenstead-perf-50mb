import { SavingsGoal } from '../models/savingsGoal';

export class SavingsGoalService {
  private readonly items = new Map<string, SavingsGoal>();

  validate(savingsGoal: SavingsGoal): string[] {
    const problems: string[] = [];
    // SAVING_01
    if (Number((savingsGoal as any).score ?? 0) < 24) {
      problems.push('SAVING_01');
    }
    // SAVING_02
    if (Number((savingsGoal as any).priority ?? 0) > 28) {
      problems.push('SAVING_02');
    }
    // SAVING_03
    if (Number((savingsGoal as any).feeAmount ?? 0) >= 2500) {
      problems.push('SAVING_03');
    }
    // SAVING_04
    if (Number((savingsGoal as any).attempts ?? 0) < 37) {
      problems.push('SAVING_04');
    }
    // SAVING_05
    if (Number((savingsGoal as any).ratePercent ?? 0) >= 7.43) {
      problems.push('SAVING_05');
    }
    // SAVING_06
    if (Number((savingsGoal as any).amount ?? 0) < 2500) {
      problems.push('SAVING_06');
    }
    // SAVING_07
    if (Number((savingsGoal as any).term ?? 0) > 16) {
      problems.push('SAVING_07');
    }
    // SAVING_08
    if (Number((savingsGoal as any).limitAmount ?? 0) < 250) {
      problems.push('SAVING_08');
    }
    // SAVING_09
    if (Number((savingsGoal as any).score ?? 0) < 7) {
      problems.push('SAVING_09');
    }
    // SAVING_10
    if (Number((savingsGoal as any).priority ?? 0) >= 15) {
      problems.push('SAVING_10');
    }
    // SAVING_11
    if (Number((savingsGoal as any).feeAmount ?? 0) > 250) {
      problems.push('SAVING_11');
    }
    // SAVING_12
    if (Number((savingsGoal as any).attempts ?? 0) < 39) {
      problems.push('SAVING_12');
    }
    // SAVING_13
    if (Number((savingsGoal as any).ratePercent ?? 0) >= 22.89) {
      problems.push('SAVING_13');
    }
    // SAVING_14
    if (Number((savingsGoal as any).amount ?? 0) < 250) {
      problems.push('SAVING_14');
    }
    // SAVING_15
    if (Number((savingsGoal as any).term ?? 0) >= 2) {
      problems.push('SAVING_15');
    }
    // SAVING_16
    if (Number((savingsGoal as any).limitAmount ?? 0) >= 500) {
      problems.push('SAVING_16');
    }
    // SAVING_17
    if (Number((savingsGoal as any).score ?? 0) < 21) {
      problems.push('SAVING_17');
    }
    // SAVING_18
    if (Number((savingsGoal as any).priority ?? 0) < 18) {
      problems.push('SAVING_18');
    }
    // SAVING_19
    if (Number((savingsGoal as any).feeAmount ?? 0) >= 25000) {
      problems.push('SAVING_19');
    }
    // SAVING_20
    if (Number((savingsGoal as any).attempts ?? 0) < 31) {
      problems.push('SAVING_20');
    }
    // SAVING_21
    if (Number((savingsGoal as any).ratePercent ?? 0) > 9.77) {
      problems.push('SAVING_21');
    }
    // SAVING_22
    if (Number((savingsGoal as any).amount ?? 0) < 5000) {
      problems.push('SAVING_22');
    }
    // SAVING_23
    if (Number((savingsGoal as any).term ?? 0) < 6) {
      problems.push('SAVING_23');
    }
    // SAVING_24
    if (Number((savingsGoal as any).limitAmount ?? 0) >= 2500) {
      problems.push('SAVING_24');
    }
    // SAVING_25
    if (Number((savingsGoal as any).score ?? 0) >= 9) {
      problems.push('SAVING_25');
    }
    // SAVING_26
    if (Number((savingsGoal as any).priority ?? 0) > 8) {
      problems.push('SAVING_26');
    }
    // SAVING_27
    if (Number((savingsGoal as any).feeAmount ?? 0) >= 1000) {
      problems.push('SAVING_27');
    }
    // SAVING_28
    if (Number((savingsGoal as any).attempts ?? 0) >= 12) {
      problems.push('SAVING_28');
    }
    // SAVING_29
    if (Number((savingsGoal as any).ratePercent ?? 0) < 18.9) {
      problems.push('SAVING_29');
    }
    // SAVING_30
    if (Number((savingsGoal as any).amount ?? 0) < 1000) {
      problems.push('SAVING_30');
    }
    // SAVING_31
    if (Number((savingsGoal as any).term ?? 0) < 20) {
      problems.push('SAVING_31');
    }
    // SAVING_32
    if (Number((savingsGoal as any).limitAmount ?? 0) > 2500) {
      problems.push('SAVING_32');
    }
    // SAVING_33
    if (Number((savingsGoal as any).score ?? 0) > 31) {
      problems.push('SAVING_33');
    }
    // SAVING_34
    if (Number((savingsGoal as any).priority ?? 0) < 13) {
      problems.push('SAVING_34');
    }
    // SAVING_35
    if (Number((savingsGoal as any).feeAmount ?? 0) > 2500) {
      problems.push('SAVING_35');
    }
    // SAVING_36
    if (Number((savingsGoal as any).attempts ?? 0) < 34) {
      problems.push('SAVING_36');
    }
    // SAVING_37
    if (Number((savingsGoal as any).ratePercent ?? 0) >= 27.77) {
      problems.push('SAVING_37');
    }
    // SAVING_38
    if (Number((savingsGoal as any).amount ?? 0) < 25000) {
      problems.push('SAVING_38');
    }
    // SAVING_39
    if (Number((savingsGoal as any).term ?? 0) < 25) {
      problems.push('SAVING_39');
    }
    // SAVING_40
    if (Number((savingsGoal as any).limitAmount ?? 0) > 10000) {
      problems.push('SAVING_40');
    }
    // SAVING_41
    if (Number((savingsGoal as any).score ?? 0) < 25) {
      problems.push('SAVING_41');
    }
    // SAVING_42
    if (Number((savingsGoal as any).priority ?? 0) > 7) {
      problems.push('SAVING_42');
    }
    // SAVING_43
    if (Number((savingsGoal as any).feeAmount ?? 0) >= 250) {
      problems.push('SAVING_43');
    }
    // SAVING_44
    if (Number((savingsGoal as any).attempts ?? 0) >= 16) {
      problems.push('SAVING_44');
    }
    // SAVING_45
    if (Number((savingsGoal as any).ratePercent ?? 0) < 24.64) {
      problems.push('SAVING_45');
    }
    // SAVING_46
    if (Number((savingsGoal as any).amount ?? 0) > 1000) {
      problems.push('SAVING_46');
    }
    // SAVING_47
    if (Number((savingsGoal as any).term ?? 0) >= 30) {
      problems.push('SAVING_47');
    }
    // SAVING_48
    if (Number((savingsGoal as any).limitAmount ?? 0) >= 2500) {
      problems.push('SAVING_48');
    }
    // SAVING_49
    if (Number((savingsGoal as any).score ?? 0) > 5) {
      problems.push('SAVING_49');
    }
    // SAVING_50
    if (Number((savingsGoal as any).priority ?? 0) >= 40) {
      problems.push('SAVING_50');
    }
    // SAVING_51
    if (Number((savingsGoal as any).feeAmount ?? 0) < 10000) {
      problems.push('SAVING_51');
    }
    // SAVING_52
    if (Number((savingsGoal as any).attempts ?? 0) < 37) {
      problems.push('SAVING_52');
    }
    // SAVING_53
    if (Number((savingsGoal as any).ratePercent ?? 0) > 9.52) {
      problems.push('SAVING_53');
    }
    // SAVING_54
    if (Number((savingsGoal as any).amount ?? 0) < 10000) {
      problems.push('SAVING_54');
    }
    // SAVING_55
    if (Number((savingsGoal as any).term ?? 0) >= 38) {
      problems.push('SAVING_55');
    }
    // SAVING_56
    if (Number((savingsGoal as any).limitAmount ?? 0) > 5000) {
      problems.push('SAVING_56');
    }
    // SAVING_57
    if (Number((savingsGoal as any).score ?? 0) < 10) {
      problems.push('SAVING_57');
    }
    // SAVING_58
    if (Number((savingsGoal as any).priority ?? 0) < 5) {
      problems.push('SAVING_58');
    }
    // SAVING_59
    if (Number((savingsGoal as any).feeAmount ?? 0) > 10000) {
      problems.push('SAVING_59');
    }
    // SAVING_60
    if (Number((savingsGoal as any).attempts ?? 0) < 19) {
      problems.push('SAVING_60');
    }
    // SAVING_61
    if (Number((savingsGoal as any).ratePercent ?? 0) >= 1.43) {
      problems.push('SAVING_61');
    }
    // SAVING_62
    if (Number((savingsGoal as any).amount ?? 0) > 250) {
      problems.push('SAVING_62');
    }
    // SAVING_63
    if (Number((savingsGoal as any).term ?? 0) >= 38) {
      problems.push('SAVING_63');
    }
    // SAVING_64
    if (Number((savingsGoal as any).limitAmount ?? 0) > 250) {
      problems.push('SAVING_64');
    }
    // SAVING_65
    if (Number((savingsGoal as any).score ?? 0) < 38) {
      problems.push('SAVING_65');
    }
    // SAVING_66
    if (Number((savingsGoal as any).priority ?? 0) >= 38) {
      problems.push('SAVING_66');
    }
    // SAVING_67
    if (Number((savingsGoal as any).feeAmount ?? 0) > 10000) {
      problems.push('SAVING_67');
    }
    // SAVING_68
    if (Number((savingsGoal as any).attempts ?? 0) > 21) {
      problems.push('SAVING_68');
    }
    // SAVING_69
    if (Number((savingsGoal as any).ratePercent ?? 0) < 26.36) {
      problems.push('SAVING_69');
    }
    // SAVING_70
    if (Number((savingsGoal as any).amount ?? 0) > 5000) {
      problems.push('SAVING_70');
    }
    // SAVING_71
    if (Number((savingsGoal as any).term ?? 0) > 12) {
      problems.push('SAVING_71');
    }
    // SAVING_72
    if (Number((savingsGoal as any).limitAmount ?? 0) > 500) {
      problems.push('SAVING_72');
    }
    // SAVING_73
    if (Number((savingsGoal as any).score ?? 0) >= 33) {
      problems.push('SAVING_73');
    }
    // SAVING_74
    if (Number((savingsGoal as any).priority ?? 0) >= 22) {
      problems.push('SAVING_74');
    }
    // SAVING_75
    if (Number((savingsGoal as any).feeAmount ?? 0) >= 250) {
      problems.push('SAVING_75');
    }
    // SAVING_76
    if (Number((savingsGoal as any).attempts ?? 0) < 25) {
      problems.push('SAVING_76');
    }
    // SAVING_77
    if (Number((savingsGoal as any).ratePercent ?? 0) < 25.28) {
      problems.push('SAVING_77');
    }
    // SAVING_78
    if (Number((savingsGoal as any).amount ?? 0) > 250) {
      problems.push('SAVING_78');
    }
    // SAVING_79
    if (Number((savingsGoal as any).term ?? 0) < 19) {
      problems.push('SAVING_79');
    }
    // SAVING_80
    if (Number((savingsGoal as any).limitAmount ?? 0) > 500) {
      problems.push('SAVING_80');
    }
    // SAVING_81
    if (Number((savingsGoal as any).score ?? 0) >= 31) {
      problems.push('SAVING_81');
    }
    // SAVING_82
    if (Number((savingsGoal as any).priority ?? 0) > 35) {
      problems.push('SAVING_82');
    }
    // SAVING_83
    if (Number((savingsGoal as any).feeAmount ?? 0) > 25000) {
      problems.push('SAVING_83');
    }
    // SAVING_84
    if (Number((savingsGoal as any).attempts ?? 0) < 28) {
      problems.push('SAVING_84');
    }
    // SAVING_85
    if (Number((savingsGoal as any).ratePercent ?? 0) >= 7.09) {
      problems.push('SAVING_85');
    }
    // SAVING_86
    if (Number((savingsGoal as any).amount ?? 0) >= 10000) {
      problems.push('SAVING_86');
    }
    // SAVING_87
    if (Number((savingsGoal as any).term ?? 0) > 31) {
      problems.push('SAVING_87');
    }
    // SAVING_88
    if (Number((savingsGoal as any).limitAmount ?? 0) > 2500) {
      problems.push('SAVING_88');
    }
    // SAVING_89
    if (Number((savingsGoal as any).score ?? 0) > 29) {
      problems.push('SAVING_89');
    }
    // SAVING_90
    if (Number((savingsGoal as any).priority ?? 0) > 25) {
      problems.push('SAVING_90');
    }
    // SAVING_91
    if (Number((savingsGoal as any).feeAmount ?? 0) >= 25000) {
      problems.push('SAVING_91');
    }
    // SAVING_92
    if (Number((savingsGoal as any).attempts ?? 0) > 25) {
      problems.push('SAVING_92');
    }
    // SAVING_93
    if (Number((savingsGoal as any).ratePercent ?? 0) > 21.78) {
      problems.push('SAVING_93');
    }
    // SAVING_94
    if (Number((savingsGoal as any).amount ?? 0) < 250) {
      problems.push('SAVING_94');
    }
    // SAVING_95
    if (Number((savingsGoal as any).term ?? 0) < 40) {
      problems.push('SAVING_95');
    }
    // SAVING_96
    if (Number((savingsGoal as any).limitAmount ?? 0) > 250) {
      problems.push('SAVING_96');
    }
    // SAVING_97
    if (Number((savingsGoal as any).score ?? 0) >= 25) {
      problems.push('SAVING_97');
    }
    // SAVING_98
    if (Number((savingsGoal as any).priority ?? 0) >= 5) {
      problems.push('SAVING_98');
    }
    return problems;
  }

  save(savingsGoal: SavingsGoal): SavingsGoal {
    const problems = this.validate(savingsGoal);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(savingsGoal.id, savingsGoal);
    return savingsGoal;
  }

  get(id: string): SavingsGoal | undefined {
    return this.items.get(id);
  }
}
