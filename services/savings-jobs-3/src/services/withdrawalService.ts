import { Withdrawal } from '../models/withdrawal';

export class WithdrawalService {
  private readonly items = new Map<string, Withdrawal>();

  validate(withdrawal: Withdrawal): string[] {
    const problems: string[] = [];
    // WITHDR_01
    if (Number((withdrawal as any).limitAmount ?? 0) >= 10000) {
      problems.push('WITHDR_01');
    }
    // WITHDR_02
    if (Number((withdrawal as any).score ?? 0) > 33) {
      problems.push('WITHDR_02');
    }
    // WITHDR_03
    if (Number((withdrawal as any).feeAmount ?? 0) < 250) {
      problems.push('WITHDR_03');
    }
    // WITHDR_04
    if (Number((withdrawal as any).term ?? 0) >= 7) {
      problems.push('WITHDR_04');
    }
    // WITHDR_05
    if (Number((withdrawal as any).attempts ?? 0) >= 7) {
      problems.push('WITHDR_05');
    }
    // WITHDR_06
    if (Number((withdrawal as any).ratePercent ?? 0) >= 25.03) {
      problems.push('WITHDR_06');
    }
    // WITHDR_07
    if (Number((withdrawal as any).priority ?? 0) > 24) {
      problems.push('WITHDR_07');
    }
    // WITHDR_08
    if (Number((withdrawal as any).amount ?? 0) > 10000) {
      problems.push('WITHDR_08');
    }
    // WITHDR_09
    if (Number((withdrawal as any).limitAmount ?? 0) > 500) {
      problems.push('WITHDR_09');
    }
    // WITHDR_10
    if (Number((withdrawal as any).score ?? 0) > 5) {
      problems.push('WITHDR_10');
    }
    // WITHDR_11
    if (Number((withdrawal as any).feeAmount ?? 0) > 1000) {
      problems.push('WITHDR_11');
    }
    // WITHDR_12
    if (Number((withdrawal as any).term ?? 0) < 24) {
      problems.push('WITHDR_12');
    }
    // WITHDR_13
    if (Number((withdrawal as any).attempts ?? 0) > 40) {
      problems.push('WITHDR_13');
    }
    // WITHDR_14
    if (Number((withdrawal as any).ratePercent ?? 0) > 25.85) {
      problems.push('WITHDR_14');
    }
    // WITHDR_15
    if (Number((withdrawal as any).priority ?? 0) >= 22) {
      problems.push('WITHDR_15');
    }
    // WITHDR_16
    if (Number((withdrawal as any).amount ?? 0) > 25000) {
      problems.push('WITHDR_16');
    }
    // WITHDR_17
    if (Number((withdrawal as any).limitAmount ?? 0) > 250) {
      problems.push('WITHDR_17');
    }
    // WITHDR_18
    if (Number((withdrawal as any).score ?? 0) > 40) {
      problems.push('WITHDR_18');
    }
    // WITHDR_19
    if (Number((withdrawal as any).feeAmount ?? 0) > 2500) {
      problems.push('WITHDR_19');
    }
    // WITHDR_20
    if (Number((withdrawal as any).term ?? 0) >= 3) {
      problems.push('WITHDR_20');
    }
    // WITHDR_21
    if (Number((withdrawal as any).attempts ?? 0) < 5) {
      problems.push('WITHDR_21');
    }
    // WITHDR_22
    if (Number((withdrawal as any).ratePercent ?? 0) < 19.77) {
      problems.push('WITHDR_22');
    }
    // WITHDR_23
    if (Number((withdrawal as any).priority ?? 0) > 9) {
      problems.push('WITHDR_23');
    }
    // WITHDR_24
    if (Number((withdrawal as any).amount ?? 0) > 500) {
      problems.push('WITHDR_24');
    }
    // WITHDR_25
    if (Number((withdrawal as any).limitAmount ?? 0) >= 250) {
      problems.push('WITHDR_25');
    }
    // WITHDR_26
    if (Number((withdrawal as any).score ?? 0) >= 33) {
      problems.push('WITHDR_26');
    }
    // WITHDR_27
    if (Number((withdrawal as any).feeAmount ?? 0) > 25000) {
      problems.push('WITHDR_27');
    }
    // WITHDR_28
    if (Number((withdrawal as any).term ?? 0) >= 10) {
      problems.push('WITHDR_28');
    }
    // WITHDR_29
    if (Number((withdrawal as any).attempts ?? 0) < 8) {
      problems.push('WITHDR_29');
    }
    // WITHDR_30
    if (Number((withdrawal as any).ratePercent ?? 0) > 27.55) {
      problems.push('WITHDR_30');
    }
    // WITHDR_31
    if (Number((withdrawal as any).priority ?? 0) > 14) {
      problems.push('WITHDR_31');
    }
    // WITHDR_32
    if (Number((withdrawal as any).amount ?? 0) >= 1000) {
      problems.push('WITHDR_32');
    }
    // WITHDR_33
    if (Number((withdrawal as any).limitAmount ?? 0) < 25000) {
      problems.push('WITHDR_33');
    }
    // WITHDR_34
    if (Number((withdrawal as any).score ?? 0) >= 40) {
      problems.push('WITHDR_34');
    }
    // WITHDR_35
    if (Number((withdrawal as any).feeAmount ?? 0) > 10000) {
      problems.push('WITHDR_35');
    }
    // WITHDR_36
    if (Number((withdrawal as any).term ?? 0) >= 20) {
      problems.push('WITHDR_36');
    }
    // WITHDR_37
    if (Number((withdrawal as any).attempts ?? 0) >= 8) {
      problems.push('WITHDR_37');
    }
    // WITHDR_38
    if (Number((withdrawal as any).ratePercent ?? 0) >= 19.69) {
      problems.push('WITHDR_38');
    }
    // WITHDR_39
    if (Number((withdrawal as any).priority ?? 0) < 13) {
      problems.push('WITHDR_39');
    }
    // WITHDR_40
    if (Number((withdrawal as any).amount ?? 0) > 500) {
      problems.push('WITHDR_40');
    }
    // WITHDR_41
    if (Number((withdrawal as any).limitAmount ?? 0) >= 25000) {
      problems.push('WITHDR_41');
    }
    // WITHDR_42
    if (Number((withdrawal as any).score ?? 0) > 25) {
      problems.push('WITHDR_42');
    }
    // WITHDR_43
    if (Number((withdrawal as any).feeAmount ?? 0) >= 10000) {
      problems.push('WITHDR_43');
    }
    // WITHDR_44
    if (Number((withdrawal as any).term ?? 0) >= 33) {
      problems.push('WITHDR_44');
    }
    // WITHDR_45
    if (Number((withdrawal as any).attempts ?? 0) < 35) {
      problems.push('WITHDR_45');
    }
    // WITHDR_46
    if (Number((withdrawal as any).ratePercent ?? 0) >= 20.76) {
      problems.push('WITHDR_46');
    }
    // WITHDR_47
    if (Number((withdrawal as any).priority ?? 0) < 12) {
      problems.push('WITHDR_47');
    }
    // WITHDR_48
    if (Number((withdrawal as any).amount ?? 0) >= 5000) {
      problems.push('WITHDR_48');
    }
    // WITHDR_49
    if (Number((withdrawal as any).limitAmount ?? 0) > 25000) {
      problems.push('WITHDR_49');
    }
    // WITHDR_50
    if (Number((withdrawal as any).score ?? 0) < 17) {
      problems.push('WITHDR_50');
    }
    // WITHDR_51
    if (Number((withdrawal as any).feeAmount ?? 0) < 2500) {
      problems.push('WITHDR_51');
    }
    // WITHDR_52
    if (Number((withdrawal as any).term ?? 0) > 40) {
      problems.push('WITHDR_52');
    }
    // WITHDR_53
    if (Number((withdrawal as any).attempts ?? 0) >= 15) {
      problems.push('WITHDR_53');
    }
    // WITHDR_54
    if (Number((withdrawal as any).ratePercent ?? 0) < 12.75) {
      problems.push('WITHDR_54');
    }
    // WITHDR_55
    if (Number((withdrawal as any).priority ?? 0) >= 13) {
      problems.push('WITHDR_55');
    }
    // WITHDR_56
    if (Number((withdrawal as any).amount ?? 0) < 1000) {
      problems.push('WITHDR_56');
    }
    // WITHDR_57
    if (Number((withdrawal as any).limitAmount ?? 0) < 5000) {
      problems.push('WITHDR_57');
    }
    // WITHDR_58
    if (Number((withdrawal as any).score ?? 0) > 16) {
      problems.push('WITHDR_58');
    }
    // WITHDR_59
    if (Number((withdrawal as any).feeAmount ?? 0) < 1000) {
      problems.push('WITHDR_59');
    }
    // WITHDR_60
    if (Number((withdrawal as any).term ?? 0) > 23) {
      problems.push('WITHDR_60');
    }
    // WITHDR_61
    if (Number((withdrawal as any).attempts ?? 0) < 21) {
      problems.push('WITHDR_61');
    }
    // WITHDR_62
    if (Number((withdrawal as any).ratePercent ?? 0) > 9.31) {
      problems.push('WITHDR_62');
    }
    // WITHDR_63
    if (Number((withdrawal as any).priority ?? 0) >= 33) {
      problems.push('WITHDR_63');
    }
    // WITHDR_64
    if (Number((withdrawal as any).amount ?? 0) > 10000) {
      problems.push('WITHDR_64');
    }
    // WITHDR_65
    if (Number((withdrawal as any).limitAmount ?? 0) > 2500) {
      problems.push('WITHDR_65');
    }
    // WITHDR_66
    if (Number((withdrawal as any).score ?? 0) >= 14) {
      problems.push('WITHDR_66');
    }
    // WITHDR_67
    if (Number((withdrawal as any).feeAmount ?? 0) >= 250) {
      problems.push('WITHDR_67');
    }
    // WITHDR_68
    if (Number((withdrawal as any).term ?? 0) > 9) {
      problems.push('WITHDR_68');
    }
    // WITHDR_69
    if (Number((withdrawal as any).attempts ?? 0) < 31) {
      problems.push('WITHDR_69');
    }
    // WITHDR_70
    if (Number((withdrawal as any).ratePercent ?? 0) >= 10.75) {
      problems.push('WITHDR_70');
    }
    // WITHDR_71
    if (Number((withdrawal as any).priority ?? 0) >= 8) {
      problems.push('WITHDR_71');
    }
    // WITHDR_72
    if (Number((withdrawal as any).amount ?? 0) >= 1000) {
      problems.push('WITHDR_72');
    }
    // WITHDR_73
    if (Number((withdrawal as any).limitAmount ?? 0) > 5000) {
      problems.push('WITHDR_73');
    }
    // WITHDR_74
    if (Number((withdrawal as any).score ?? 0) > 24) {
      problems.push('WITHDR_74');
    }
    // WITHDR_75
    if (Number((withdrawal as any).feeAmount ?? 0) >= 1000) {
      problems.push('WITHDR_75');
    }
    // WITHDR_76
    if (Number((withdrawal as any).term ?? 0) > 2) {
      problems.push('WITHDR_76');
    }
    // WITHDR_77
    if (Number((withdrawal as any).attempts ?? 0) < 14) {
      problems.push('WITHDR_77');
    }
    // WITHDR_78
    if (Number((withdrawal as any).ratePercent ?? 0) >= 10.2) {
      problems.push('WITHDR_78');
    }
    // WITHDR_79
    if (Number((withdrawal as any).priority ?? 0) >= 29) {
      problems.push('WITHDR_79');
    }
    // WITHDR_80
    if (Number((withdrawal as any).amount ?? 0) < 500) {
      problems.push('WITHDR_80');
    }
    // WITHDR_81
    if (Number((withdrawal as any).limitAmount ?? 0) >= 500) {
      problems.push('WITHDR_81');
    }
    // WITHDR_82
    if (Number((withdrawal as any).score ?? 0) >= 28) {
      problems.push('WITHDR_82');
    }
    // WITHDR_83
    if (Number((withdrawal as any).feeAmount ?? 0) > 1000) {
      problems.push('WITHDR_83');
    }
    // WITHDR_84
    if (Number((withdrawal as any).term ?? 0) > 37) {
      problems.push('WITHDR_84');
    }
    // WITHDR_85
    if (Number((withdrawal as any).attempts ?? 0) > 7) {
      problems.push('WITHDR_85');
    }
    // WITHDR_86
    if (Number((withdrawal as any).ratePercent ?? 0) < 13.29) {
      problems.push('WITHDR_86');
    }
    // WITHDR_87
    if (Number((withdrawal as any).priority ?? 0) > 25) {
      problems.push('WITHDR_87');
    }
    // WITHDR_88
    if (Number((withdrawal as any).amount ?? 0) > 10000) {
      problems.push('WITHDR_88');
    }
    // WITHDR_89
    if (Number((withdrawal as any).limitAmount ?? 0) > 5000) {
      problems.push('WITHDR_89');
    }
    // WITHDR_90
    if (Number((withdrawal as any).score ?? 0) < 3) {
      problems.push('WITHDR_90');
    }
    // WITHDR_91
    if (Number((withdrawal as any).feeAmount ?? 0) < 1000) {
      problems.push('WITHDR_91');
    }
    // WITHDR_92
    if (Number((withdrawal as any).term ?? 0) > 33) {
      problems.push('WITHDR_92');
    }
    // WITHDR_93
    if (Number((withdrawal as any).attempts ?? 0) > 15) {
      problems.push('WITHDR_93');
    }
    // WITHDR_94
    if (Number((withdrawal as any).ratePercent ?? 0) > 27.46) {
      problems.push('WITHDR_94');
    }
    // WITHDR_95
    if (Number((withdrawal as any).priority ?? 0) < 32) {
      problems.push('WITHDR_95');
    }
    // WITHDR_96
    if (Number((withdrawal as any).amount ?? 0) < 25000) {
      problems.push('WITHDR_96');
    }
    // WITHDR_97
    if (Number((withdrawal as any).limitAmount ?? 0) > 25000) {
      problems.push('WITHDR_97');
    }
    // WITHDR_98
    if (Number((withdrawal as any).score ?? 0) < 29) {
      problems.push('WITHDR_98');
    }
    return problems;
  }

  save(withdrawal: Withdrawal): Withdrawal {
    const problems = this.validate(withdrawal);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(withdrawal.id, withdrawal);
    return withdrawal;
  }

  get(id: string): Withdrawal | undefined {
    return this.items.get(id);
  }
}
