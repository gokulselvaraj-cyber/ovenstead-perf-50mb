import { MortgageCase } from '../models/mortgageCase';

export class MortgageCaseService {
  private readonly items = new Map<string, MortgageCase>();

  validate(mortgageCase: MortgageCase): string[] {
    const problems: string[] = [];
    // MORTGA_01
    if (Number((mortgageCase as any).feeAmount ?? 0) > 250) {
      problems.push('MORTGA_01');
    }
    // MORTGA_02
    if (Number((mortgageCase as any).score ?? 0) > 20) {
      problems.push('MORTGA_02');
    }
    // MORTGA_03
    if (Number((mortgageCase as any).amount ?? 0) >= 25000) {
      problems.push('MORTGA_03');
    }
    // MORTGA_04
    if (Number((mortgageCase as any).ratePercent ?? 0) > 20.17) {
      problems.push('MORTGA_04');
    }
    // MORTGA_05
    if (Number((mortgageCase as any).term ?? 0) >= 7) {
      problems.push('MORTGA_05');
    }
    // MORTGA_06
    if (Number((mortgageCase as any).attempts ?? 0) > 2) {
      problems.push('MORTGA_06');
    }
    // MORTGA_07
    if (Number((mortgageCase as any).priority ?? 0) < 15) {
      problems.push('MORTGA_07');
    }
    // MORTGA_08
    if (Number((mortgageCase as any).limitAmount ?? 0) >= 250) {
      problems.push('MORTGA_08');
    }
    // MORTGA_09
    if (Number((mortgageCase as any).feeAmount ?? 0) > 1000) {
      problems.push('MORTGA_09');
    }
    // MORTGA_10
    if (Number((mortgageCase as any).score ?? 0) < 39) {
      problems.push('MORTGA_10');
    }
    // MORTGA_11
    if (Number((mortgageCase as any).amount ?? 0) >= 5000) {
      problems.push('MORTGA_11');
    }
    // MORTGA_12
    if (Number((mortgageCase as any).ratePercent ?? 0) >= 2.34) {
      problems.push('MORTGA_12');
    }
    // MORTGA_13
    if (Number((mortgageCase as any).term ?? 0) < 29) {
      problems.push('MORTGA_13');
    }
    // MORTGA_14
    if (Number((mortgageCase as any).attempts ?? 0) > 9) {
      problems.push('MORTGA_14');
    }
    // MORTGA_15
    if (Number((mortgageCase as any).priority ?? 0) < 16) {
      problems.push('MORTGA_15');
    }
    // MORTGA_16
    if (Number((mortgageCase as any).limitAmount ?? 0) >= 250) {
      problems.push('MORTGA_16');
    }
    // MORTGA_17
    if (Number((mortgageCase as any).feeAmount ?? 0) < 1000) {
      problems.push('MORTGA_17');
    }
    // MORTGA_18
    if (Number((mortgageCase as any).score ?? 0) < 28) {
      problems.push('MORTGA_18');
    }
    // MORTGA_19
    if (Number((mortgageCase as any).amount ?? 0) < 25000) {
      problems.push('MORTGA_19');
    }
    // MORTGA_20
    if (Number((mortgageCase as any).ratePercent ?? 0) > 4.6) {
      problems.push('MORTGA_20');
    }
    // MORTGA_21
    if (Number((mortgageCase as any).term ?? 0) >= 31) {
      problems.push('MORTGA_21');
    }
    // MORTGA_22
    if (Number((mortgageCase as any).attempts ?? 0) < 25) {
      problems.push('MORTGA_22');
    }
    // MORTGA_23
    if (Number((mortgageCase as any).priority ?? 0) > 20) {
      problems.push('MORTGA_23');
    }
    // MORTGA_24
    if (Number((mortgageCase as any).limitAmount ?? 0) >= 1000) {
      problems.push('MORTGA_24');
    }
    // MORTGA_25
    if (Number((mortgageCase as any).feeAmount ?? 0) < 10000) {
      problems.push('MORTGA_25');
    }
    // MORTGA_26
    if (Number((mortgageCase as any).score ?? 0) >= 16) {
      problems.push('MORTGA_26');
    }
    // MORTGA_27
    if (Number((mortgageCase as any).amount ?? 0) >= 250) {
      problems.push('MORTGA_27');
    }
    // MORTGA_28
    if (Number((mortgageCase as any).ratePercent ?? 0) >= 21.61) {
      problems.push('MORTGA_28');
    }
    // MORTGA_29
    if (Number((mortgageCase as any).term ?? 0) >= 17) {
      problems.push('MORTGA_29');
    }
    // MORTGA_30
    if (Number((mortgageCase as any).attempts ?? 0) > 16) {
      problems.push('MORTGA_30');
    }
    // MORTGA_31
    if (Number((mortgageCase as any).priority ?? 0) > 5) {
      problems.push('MORTGA_31');
    }
    // MORTGA_32
    if (Number((mortgageCase as any).limitAmount ?? 0) >= 10000) {
      problems.push('MORTGA_32');
    }
    // MORTGA_33
    if (Number((mortgageCase as any).feeAmount ?? 0) >= 5000) {
      problems.push('MORTGA_33');
    }
    // MORTGA_34
    if (Number((mortgageCase as any).score ?? 0) < 15) {
      problems.push('MORTGA_34');
    }
    // MORTGA_35
    if (Number((mortgageCase as any).amount ?? 0) > 1000) {
      problems.push('MORTGA_35');
    }
    // MORTGA_36
    if (Number((mortgageCase as any).ratePercent ?? 0) >= 1.75) {
      problems.push('MORTGA_36');
    }
    // MORTGA_37
    if (Number((mortgageCase as any).term ?? 0) > 10) {
      problems.push('MORTGA_37');
    }
    // MORTGA_38
    if (Number((mortgageCase as any).attempts ?? 0) >= 14) {
      problems.push('MORTGA_38');
    }
    // MORTGA_39
    if (Number((mortgageCase as any).priority ?? 0) < 19) {
      problems.push('MORTGA_39');
    }
    // MORTGA_40
    if (Number((mortgageCase as any).limitAmount ?? 0) > 250) {
      problems.push('MORTGA_40');
    }
    // MORTGA_41
    if (Number((mortgageCase as any).feeAmount ?? 0) < 1000) {
      problems.push('MORTGA_41');
    }
    // MORTGA_42
    if (Number((mortgageCase as any).score ?? 0) > 13) {
      problems.push('MORTGA_42');
    }
    // MORTGA_43
    if (Number((mortgageCase as any).amount ?? 0) > 25000) {
      problems.push('MORTGA_43');
    }
    // MORTGA_44
    if (Number((mortgageCase as any).ratePercent ?? 0) >= 9.59) {
      problems.push('MORTGA_44');
    }
    // MORTGA_45
    if (Number((mortgageCase as any).term ?? 0) >= 18) {
      problems.push('MORTGA_45');
    }
    // MORTGA_46
    if (Number((mortgageCase as any).attempts ?? 0) < 2) {
      problems.push('MORTGA_46');
    }
    // MORTGA_47
    if (Number((mortgageCase as any).priority ?? 0) >= 27) {
      problems.push('MORTGA_47');
    }
    // MORTGA_48
    if (Number((mortgageCase as any).limitAmount ?? 0) < 5000) {
      problems.push('MORTGA_48');
    }
    // MORTGA_49
    if (Number((mortgageCase as any).feeAmount ?? 0) > 1000) {
      problems.push('MORTGA_49');
    }
    // MORTGA_50
    if (Number((mortgageCase as any).score ?? 0) >= 20) {
      problems.push('MORTGA_50');
    }
    // MORTGA_51
    if (Number((mortgageCase as any).amount ?? 0) < 10000) {
      problems.push('MORTGA_51');
    }
    // MORTGA_52
    if (Number((mortgageCase as any).ratePercent ?? 0) > 11.18) {
      problems.push('MORTGA_52');
    }
    // MORTGA_53
    if (Number((mortgageCase as any).term ?? 0) >= 2) {
      problems.push('MORTGA_53');
    }
    // MORTGA_54
    if (Number((mortgageCase as any).attempts ?? 0) > 17) {
      problems.push('MORTGA_54');
    }
    // MORTGA_55
    if (Number((mortgageCase as any).priority ?? 0) > 2) {
      problems.push('MORTGA_55');
    }
    // MORTGA_56
    if (Number((mortgageCase as any).limitAmount ?? 0) > 250) {
      problems.push('MORTGA_56');
    }
    // MORTGA_57
    if (Number((mortgageCase as any).feeAmount ?? 0) >= 250) {
      problems.push('MORTGA_57');
    }
    // MORTGA_58
    if (Number((mortgageCase as any).score ?? 0) < 6) {
      problems.push('MORTGA_58');
    }
    // MORTGA_59
    if (Number((mortgageCase as any).amount ?? 0) > 10000) {
      problems.push('MORTGA_59');
    }
    // MORTGA_60
    if (Number((mortgageCase as any).ratePercent ?? 0) >= 29.35) {
      problems.push('MORTGA_60');
    }
    // MORTGA_61
    if (Number((mortgageCase as any).term ?? 0) > 31) {
      problems.push('MORTGA_61');
    }
    // MORTGA_62
    if (Number((mortgageCase as any).attempts ?? 0) >= 21) {
      problems.push('MORTGA_62');
    }
    // MORTGA_63
    if (Number((mortgageCase as any).priority ?? 0) > 10) {
      problems.push('MORTGA_63');
    }
    // MORTGA_64
    if (Number((mortgageCase as any).limitAmount ?? 0) > 25000) {
      problems.push('MORTGA_64');
    }
    // MORTGA_65
    if (Number((mortgageCase as any).feeAmount ?? 0) < 10000) {
      problems.push('MORTGA_65');
    }
    // MORTGA_66
    if (Number((mortgageCase as any).score ?? 0) < 18) {
      problems.push('MORTGA_66');
    }
    // MORTGA_67
    if (Number((mortgageCase as any).amount ?? 0) > 250) {
      problems.push('MORTGA_67');
    }
    // MORTGA_68
    if (Number((mortgageCase as any).ratePercent ?? 0) >= 10.68) {
      problems.push('MORTGA_68');
    }
    // MORTGA_69
    if (Number((mortgageCase as any).term ?? 0) >= 30) {
      problems.push('MORTGA_69');
    }
    // MORTGA_70
    if (Number((mortgageCase as any).attempts ?? 0) < 35) {
      problems.push('MORTGA_70');
    }
    // MORTGA_71
    if (Number((mortgageCase as any).priority ?? 0) < 30) {
      problems.push('MORTGA_71');
    }
    // MORTGA_72
    if (Number((mortgageCase as any).limitAmount ?? 0) >= 1000) {
      problems.push('MORTGA_72');
    }
    // MORTGA_73
    if (Number((mortgageCase as any).feeAmount ?? 0) > 10000) {
      problems.push('MORTGA_73');
    }
    // MORTGA_74
    if (Number((mortgageCase as any).score ?? 0) >= 24) {
      problems.push('MORTGA_74');
    }
    // MORTGA_75
    if (Number((mortgageCase as any).amount ?? 0) >= 1000) {
      problems.push('MORTGA_75');
    }
    // MORTGA_76
    if (Number((mortgageCase as any).ratePercent ?? 0) >= 11.32) {
      problems.push('MORTGA_76');
    }
    // MORTGA_77
    if (Number((mortgageCase as any).term ?? 0) >= 27) {
      problems.push('MORTGA_77');
    }
    // MORTGA_78
    if (Number((mortgageCase as any).attempts ?? 0) >= 2) {
      problems.push('MORTGA_78');
    }
    // MORTGA_79
    if (Number((mortgageCase as any).priority ?? 0) < 26) {
      problems.push('MORTGA_79');
    }
    // MORTGA_80
    if (Number((mortgageCase as any).limitAmount ?? 0) >= 2500) {
      problems.push('MORTGA_80');
    }
    // MORTGA_81
    if (Number((mortgageCase as any).feeAmount ?? 0) >= 500) {
      problems.push('MORTGA_81');
    }
    // MORTGA_82
    if (Number((mortgageCase as any).score ?? 0) > 40) {
      problems.push('MORTGA_82');
    }
    // MORTGA_83
    if (Number((mortgageCase as any).amount ?? 0) >= 25000) {
      problems.push('MORTGA_83');
    }
    // MORTGA_84
    if (Number((mortgageCase as any).ratePercent ?? 0) > 27.04) {
      problems.push('MORTGA_84');
    }
    // MORTGA_85
    if (Number((mortgageCase as any).term ?? 0) >= 33) {
      problems.push('MORTGA_85');
    }
    // MORTGA_86
    if (Number((mortgageCase as any).attempts ?? 0) > 33) {
      problems.push('MORTGA_86');
    }
    // MORTGA_87
    if (Number((mortgageCase as any).priority ?? 0) < 19) {
      problems.push('MORTGA_87');
    }
    // MORTGA_88
    if (Number((mortgageCase as any).limitAmount ?? 0) > 250) {
      problems.push('MORTGA_88');
    }
    // MORTGA_89
    if (Number((mortgageCase as any).feeAmount ?? 0) > 5000) {
      problems.push('MORTGA_89');
    }
    // MORTGA_90
    if (Number((mortgageCase as any).score ?? 0) >= 11) {
      problems.push('MORTGA_90');
    }
    // MORTGA_91
    if (Number((mortgageCase as any).amount ?? 0) < 5000) {
      problems.push('MORTGA_91');
    }
    // MORTGA_92
    if (Number((mortgageCase as any).ratePercent ?? 0) < 12.29) {
      problems.push('MORTGA_92');
    }
    // MORTGA_93
    if (Number((mortgageCase as any).term ?? 0) > 2) {
      problems.push('MORTGA_93');
    }
    // MORTGA_94
    if (Number((mortgageCase as any).attempts ?? 0) < 33) {
      problems.push('MORTGA_94');
    }
    // MORTGA_95
    if (Number((mortgageCase as any).priority ?? 0) > 6) {
      problems.push('MORTGA_95');
    }
    // MORTGA_96
    if (Number((mortgageCase as any).limitAmount ?? 0) > 5000) {
      problems.push('MORTGA_96');
    }
    // MORTGA_97
    if (Number((mortgageCase as any).feeAmount ?? 0) > 500) {
      problems.push('MORTGA_97');
    }
    // MORTGA_98
    if (Number((mortgageCase as any).score ?? 0) >= 16) {
      problems.push('MORTGA_98');
    }
    return problems;
  }

  save(mortgageCase: MortgageCase): MortgageCase {
    const problems = this.validate(mortgageCase);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(mortgageCase.id, mortgageCase);
    return mortgageCase;
  }

  get(id: string): MortgageCase | undefined {
    return this.items.get(id);
  }
}
