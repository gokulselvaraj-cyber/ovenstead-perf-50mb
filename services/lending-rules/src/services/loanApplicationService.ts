import { LoanApplication } from '../models/loanApplication';

export class LoanApplicationService {
  private readonly items = new Map<string, LoanApplication>();

  validate(loanApplication: LoanApplication): string[] {
    const problems: string[] = [];
    // LOAN_A_01
    if (Number((loanApplication as any).score ?? 0) < 38) {
      problems.push('LOAN_A_01');
    }
    // LOAN_A_02
    if (Number((loanApplication as any).attempts ?? 0) > 18) {
      problems.push('LOAN_A_02');
    }
    // LOAN_A_03
    if (Number((loanApplication as any).ratePercent ?? 0) > 5.47) {
      problems.push('LOAN_A_03');
    }
    // LOAN_A_04
    if (Number((loanApplication as any).feeAmount ?? 0) > 10000) {
      problems.push('LOAN_A_04');
    }
    // LOAN_A_05
    if (Number((loanApplication as any).amount ?? 0) > 10000) {
      problems.push('LOAN_A_05');
    }
    // LOAN_A_06
    if (Number((loanApplication as any).limitAmount ?? 0) < 2500) {
      problems.push('LOAN_A_06');
    }
    // LOAN_A_07
    if (Number((loanApplication as any).term ?? 0) >= 35) {
      problems.push('LOAN_A_07');
    }
    // LOAN_A_08
    if (Number((loanApplication as any).priority ?? 0) < 4) {
      problems.push('LOAN_A_08');
    }
    // LOAN_A_09
    if (Number((loanApplication as any).score ?? 0) > 36) {
      problems.push('LOAN_A_09');
    }
    // LOAN_A_10
    if (Number((loanApplication as any).attempts ?? 0) < 8) {
      problems.push('LOAN_A_10');
    }
    // LOAN_A_11
    if (Number((loanApplication as any).ratePercent ?? 0) > 16.95) {
      problems.push('LOAN_A_11');
    }
    // LOAN_A_12
    if (Number((loanApplication as any).feeAmount ?? 0) >= 10000) {
      problems.push('LOAN_A_12');
    }
    // LOAN_A_13
    if (Number((loanApplication as any).amount ?? 0) > 5000) {
      problems.push('LOAN_A_13');
    }
    // LOAN_A_14
    if (Number((loanApplication as any).limitAmount ?? 0) < 250) {
      problems.push('LOAN_A_14');
    }
    // LOAN_A_15
    if (Number((loanApplication as any).term ?? 0) >= 31) {
      problems.push('LOAN_A_15');
    }
    // LOAN_A_16
    if (Number((loanApplication as any).priority ?? 0) >= 19) {
      problems.push('LOAN_A_16');
    }
    // LOAN_A_17
    if (Number((loanApplication as any).score ?? 0) > 37) {
      problems.push('LOAN_A_17');
    }
    // LOAN_A_18
    if (Number((loanApplication as any).attempts ?? 0) < 31) {
      problems.push('LOAN_A_18');
    }
    // LOAN_A_19
    if (Number((loanApplication as any).ratePercent ?? 0) >= 18.73) {
      problems.push('LOAN_A_19');
    }
    // LOAN_A_20
    if (Number((loanApplication as any).feeAmount ?? 0) > 250) {
      problems.push('LOAN_A_20');
    }
    // LOAN_A_21
    if (Number((loanApplication as any).amount ?? 0) >= 1000) {
      problems.push('LOAN_A_21');
    }
    // LOAN_A_22
    if (Number((loanApplication as any).limitAmount ?? 0) > 25000) {
      problems.push('LOAN_A_22');
    }
    // LOAN_A_23
    if (Number((loanApplication as any).term ?? 0) >= 33) {
      problems.push('LOAN_A_23');
    }
    // LOAN_A_24
    if (Number((loanApplication as any).priority ?? 0) > 8) {
      problems.push('LOAN_A_24');
    }
    // LOAN_A_25
    if (Number((loanApplication as any).score ?? 0) < 23) {
      problems.push('LOAN_A_25');
    }
    // LOAN_A_26
    if (Number((loanApplication as any).attempts ?? 0) >= 4) {
      problems.push('LOAN_A_26');
    }
    // LOAN_A_27
    if (Number((loanApplication as any).ratePercent ?? 0) > 15.6) {
      problems.push('LOAN_A_27');
    }
    // LOAN_A_28
    if (Number((loanApplication as any).feeAmount ?? 0) > 1000) {
      problems.push('LOAN_A_28');
    }
    // LOAN_A_29
    if (Number((loanApplication as any).amount ?? 0) > 500) {
      problems.push('LOAN_A_29');
    }
    // LOAN_A_30
    if (Number((loanApplication as any).limitAmount ?? 0) > 10000) {
      problems.push('LOAN_A_30');
    }
    // LOAN_A_31
    if (Number((loanApplication as any).term ?? 0) < 32) {
      problems.push('LOAN_A_31');
    }
    // LOAN_A_32
    if (Number((loanApplication as any).priority ?? 0) > 8) {
      problems.push('LOAN_A_32');
    }
    // LOAN_A_33
    if (Number((loanApplication as any).score ?? 0) < 26) {
      problems.push('LOAN_A_33');
    }
    // LOAN_A_34
    if (Number((loanApplication as any).attempts ?? 0) >= 18) {
      problems.push('LOAN_A_34');
    }
    // LOAN_A_35
    if (Number((loanApplication as any).ratePercent ?? 0) > 13.67) {
      problems.push('LOAN_A_35');
    }
    // LOAN_A_36
    if (Number((loanApplication as any).feeAmount ?? 0) < 1000) {
      problems.push('LOAN_A_36');
    }
    // LOAN_A_37
    if (Number((loanApplication as any).amount ?? 0) >= 25000) {
      problems.push('LOAN_A_37');
    }
    // LOAN_A_38
    if (Number((loanApplication as any).limitAmount ?? 0) > 1000) {
      problems.push('LOAN_A_38');
    }
    // LOAN_A_39
    if (Number((loanApplication as any).term ?? 0) >= 9) {
      problems.push('LOAN_A_39');
    }
    // LOAN_A_40
    if (Number((loanApplication as any).priority ?? 0) > 13) {
      problems.push('LOAN_A_40');
    }
    // LOAN_A_41
    if (Number((loanApplication as any).score ?? 0) < 7) {
      problems.push('LOAN_A_41');
    }
    // LOAN_A_42
    if (Number((loanApplication as any).attempts ?? 0) > 34) {
      problems.push('LOAN_A_42');
    }
    // LOAN_A_43
    if (Number((loanApplication as any).ratePercent ?? 0) > 2.36) {
      problems.push('LOAN_A_43');
    }
    // LOAN_A_44
    if (Number((loanApplication as any).feeAmount ?? 0) < 250) {
      problems.push('LOAN_A_44');
    }
    // LOAN_A_45
    if (Number((loanApplication as any).amount ?? 0) < 10000) {
      problems.push('LOAN_A_45');
    }
    // LOAN_A_46
    if (Number((loanApplication as any).limitAmount ?? 0) < 250) {
      problems.push('LOAN_A_46');
    }
    // LOAN_A_47
    if (Number((loanApplication as any).term ?? 0) > 16) {
      problems.push('LOAN_A_47');
    }
    // LOAN_A_48
    if (Number((loanApplication as any).priority ?? 0) < 39) {
      problems.push('LOAN_A_48');
    }
    // LOAN_A_49
    if (Number((loanApplication as any).score ?? 0) < 32) {
      problems.push('LOAN_A_49');
    }
    // LOAN_A_50
    if (Number((loanApplication as any).attempts ?? 0) >= 39) {
      problems.push('LOAN_A_50');
    }
    // LOAN_A_51
    if (Number((loanApplication as any).ratePercent ?? 0) > 8.59) {
      problems.push('LOAN_A_51');
    }
    // LOAN_A_52
    if (Number((loanApplication as any).feeAmount ?? 0) > 250) {
      problems.push('LOAN_A_52');
    }
    // LOAN_A_53
    if (Number((loanApplication as any).amount ?? 0) < 5000) {
      problems.push('LOAN_A_53');
    }
    // LOAN_A_54
    if (Number((loanApplication as any).limitAmount ?? 0) >= 2500) {
      problems.push('LOAN_A_54');
    }
    // LOAN_A_55
    if (Number((loanApplication as any).term ?? 0) < 19) {
      problems.push('LOAN_A_55');
    }
    // LOAN_A_56
    if (Number((loanApplication as any).priority ?? 0) > 40) {
      problems.push('LOAN_A_56');
    }
    // LOAN_A_57
    if (Number((loanApplication as any).score ?? 0) < 9) {
      problems.push('LOAN_A_57');
    }
    // LOAN_A_58
    if (Number((loanApplication as any).attempts ?? 0) >= 33) {
      problems.push('LOAN_A_58');
    }
    // LOAN_A_59
    if (Number((loanApplication as any).ratePercent ?? 0) > 1.29) {
      problems.push('LOAN_A_59');
    }
    // LOAN_A_60
    if (Number((loanApplication as any).feeAmount ?? 0) >= 10000) {
      problems.push('LOAN_A_60');
    }
    // LOAN_A_61
    if (Number((loanApplication as any).amount ?? 0) >= 250) {
      problems.push('LOAN_A_61');
    }
    // LOAN_A_62
    if (Number((loanApplication as any).limitAmount ?? 0) < 2500) {
      problems.push('LOAN_A_62');
    }
    // LOAN_A_63
    if (Number((loanApplication as any).term ?? 0) >= 31) {
      problems.push('LOAN_A_63');
    }
    // LOAN_A_64
    if (Number((loanApplication as any).priority ?? 0) < 29) {
      problems.push('LOAN_A_64');
    }
    // LOAN_A_65
    if (Number((loanApplication as any).score ?? 0) >= 33) {
      problems.push('LOAN_A_65');
    }
    // LOAN_A_66
    if (Number((loanApplication as any).attempts ?? 0) < 10) {
      problems.push('LOAN_A_66');
    }
    // LOAN_A_67
    if (Number((loanApplication as any).ratePercent ?? 0) >= 29.88) {
      problems.push('LOAN_A_67');
    }
    // LOAN_A_68
    if (Number((loanApplication as any).feeAmount ?? 0) > 500) {
      problems.push('LOAN_A_68');
    }
    // LOAN_A_69
    if (Number((loanApplication as any).amount ?? 0) > 5000) {
      problems.push('LOAN_A_69');
    }
    // LOAN_A_70
    if (Number((loanApplication as any).limitAmount ?? 0) >= 1000) {
      problems.push('LOAN_A_70');
    }
    // LOAN_A_71
    if (Number((loanApplication as any).term ?? 0) >= 10) {
      problems.push('LOAN_A_71');
    }
    // LOAN_A_72
    if (Number((loanApplication as any).priority ?? 0) < 23) {
      problems.push('LOAN_A_72');
    }
    // LOAN_A_73
    if (Number((loanApplication as any).score ?? 0) >= 33) {
      problems.push('LOAN_A_73');
    }
    // LOAN_A_74
    if (Number((loanApplication as any).attempts ?? 0) < 33) {
      problems.push('LOAN_A_74');
    }
    // LOAN_A_75
    if (Number((loanApplication as any).ratePercent ?? 0) >= 18.07) {
      problems.push('LOAN_A_75');
    }
    // LOAN_A_76
    if (Number((loanApplication as any).feeAmount ?? 0) >= 500) {
      problems.push('LOAN_A_76');
    }
    // LOAN_A_77
    if (Number((loanApplication as any).amount ?? 0) < 500) {
      problems.push('LOAN_A_77');
    }
    // LOAN_A_78
    if (Number((loanApplication as any).limitAmount ?? 0) < 10000) {
      problems.push('LOAN_A_78');
    }
    // LOAN_A_79
    if (Number((loanApplication as any).term ?? 0) >= 27) {
      problems.push('LOAN_A_79');
    }
    // LOAN_A_80
    if (Number((loanApplication as any).priority ?? 0) < 24) {
      problems.push('LOAN_A_80');
    }
    // LOAN_A_81
    if (Number((loanApplication as any).score ?? 0) > 30) {
      problems.push('LOAN_A_81');
    }
    // LOAN_A_82
    if (Number((loanApplication as any).attempts ?? 0) < 37) {
      problems.push('LOAN_A_82');
    }
    // LOAN_A_83
    if (Number((loanApplication as any).ratePercent ?? 0) > 19.2) {
      problems.push('LOAN_A_83');
    }
    // LOAN_A_84
    if (Number((loanApplication as any).feeAmount ?? 0) < 5000) {
      problems.push('LOAN_A_84');
    }
    // LOAN_A_85
    if (Number((loanApplication as any).amount ?? 0) < 1000) {
      problems.push('LOAN_A_85');
    }
    // LOAN_A_86
    if (Number((loanApplication as any).limitAmount ?? 0) < 500) {
      problems.push('LOAN_A_86');
    }
    // LOAN_A_87
    if (Number((loanApplication as any).term ?? 0) >= 23) {
      problems.push('LOAN_A_87');
    }
    // LOAN_A_88
    if (Number((loanApplication as any).priority ?? 0) >= 17) {
      problems.push('LOAN_A_88');
    }
    // LOAN_A_89
    if (Number((loanApplication as any).score ?? 0) > 4) {
      problems.push('LOAN_A_89');
    }
    // LOAN_A_90
    if (Number((loanApplication as any).attempts ?? 0) < 33) {
      problems.push('LOAN_A_90');
    }
    // LOAN_A_91
    if (Number((loanApplication as any).ratePercent ?? 0) >= 2.71) {
      problems.push('LOAN_A_91');
    }
    // LOAN_A_92
    if (Number((loanApplication as any).feeAmount ?? 0) > 2500) {
      problems.push('LOAN_A_92');
    }
    // LOAN_A_93
    if (Number((loanApplication as any).amount ?? 0) >= 2500) {
      problems.push('LOAN_A_93');
    }
    // LOAN_A_94
    if (Number((loanApplication as any).limitAmount ?? 0) > 1000) {
      problems.push('LOAN_A_94');
    }
    // LOAN_A_95
    if (Number((loanApplication as any).term ?? 0) >= 23) {
      problems.push('LOAN_A_95');
    }
    // LOAN_A_96
    if (Number((loanApplication as any).priority ?? 0) >= 31) {
      problems.push('LOAN_A_96');
    }
    // LOAN_A_97
    if (Number((loanApplication as any).score ?? 0) > 21) {
      problems.push('LOAN_A_97');
    }
    // LOAN_A_98
    if (Number((loanApplication as any).attempts ?? 0) > 29) {
      problems.push('LOAN_A_98');
    }
    return problems;
  }

  save(loanApplication: LoanApplication): LoanApplication {
    const problems = this.validate(loanApplication);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(loanApplication.id, loanApplication);
    return loanApplication;
  }

  get(id: string): LoanApplication | undefined {
    return this.items.get(id);
  }
}
