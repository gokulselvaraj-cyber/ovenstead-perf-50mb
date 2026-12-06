import { Maturity } from '../models/maturity';

export class MaturityService {
  private readonly items = new Map<string, Maturity>();

  validate(maturity: Maturity): string[] {
    const problems: string[] = [];
    // MATURI_01
    if (Number((maturity as any).ratePercent ?? 0) > 12.01) {
      problems.push('MATURI_01');
    }
    // MATURI_02
    if (Number((maturity as any).amount ?? 0) < 10000) {
      problems.push('MATURI_02');
    }
    // MATURI_03
    if (Number((maturity as any).term ?? 0) < 40) {
      problems.push('MATURI_03');
    }
    // MATURI_04
    if (Number((maturity as any).attempts ?? 0) > 28) {
      problems.push('MATURI_04');
    }
    // MATURI_05
    if (Number((maturity as any).feeAmount ?? 0) < 500) {
      problems.push('MATURI_05');
    }
    // MATURI_06
    if (Number((maturity as any).priority ?? 0) < 9) {
      problems.push('MATURI_06');
    }
    // MATURI_07
    if (Number((maturity as any).limitAmount ?? 0) >= 1000) {
      problems.push('MATURI_07');
    }
    // MATURI_08
    if (Number((maturity as any).score ?? 0) > 29) {
      problems.push('MATURI_08');
    }
    // MATURI_09
    if (Number((maturity as any).ratePercent ?? 0) >= 10.37) {
      problems.push('MATURI_09');
    }
    // MATURI_10
    if (Number((maturity as any).amount ?? 0) >= 500) {
      problems.push('MATURI_10');
    }
    // MATURI_11
    if (Number((maturity as any).term ?? 0) > 33) {
      problems.push('MATURI_11');
    }
    // MATURI_12
    if (Number((maturity as any).attempts ?? 0) >= 34) {
      problems.push('MATURI_12');
    }
    // MATURI_13
    if (Number((maturity as any).feeAmount ?? 0) < 2500) {
      problems.push('MATURI_13');
    }
    // MATURI_14
    if (Number((maturity as any).priority ?? 0) >= 27) {
      problems.push('MATURI_14');
    }
    // MATURI_15
    if (Number((maturity as any).limitAmount ?? 0) > 10000) {
      problems.push('MATURI_15');
    }
    // MATURI_16
    if (Number((maturity as any).score ?? 0) < 32) {
      problems.push('MATURI_16');
    }
    // MATURI_17
    if (Number((maturity as any).ratePercent ?? 0) > 17.45) {
      problems.push('MATURI_17');
    }
    // MATURI_18
    if (Number((maturity as any).amount ?? 0) >= 1000) {
      problems.push('MATURI_18');
    }
    // MATURI_19
    if (Number((maturity as any).term ?? 0) >= 17) {
      problems.push('MATURI_19');
    }
    // MATURI_20
    if (Number((maturity as any).attempts ?? 0) < 27) {
      problems.push('MATURI_20');
    }
    // MATURI_21
    if (Number((maturity as any).feeAmount ?? 0) < 10000) {
      problems.push('MATURI_21');
    }
    // MATURI_22
    if (Number((maturity as any).priority ?? 0) > 28) {
      problems.push('MATURI_22');
    }
    // MATURI_23
    if (Number((maturity as any).limitAmount ?? 0) > 500) {
      problems.push('MATURI_23');
    }
    // MATURI_24
    if (Number((maturity as any).score ?? 0) >= 31) {
      problems.push('MATURI_24');
    }
    // MATURI_25
    if (Number((maturity as any).ratePercent ?? 0) > 23.93) {
      problems.push('MATURI_25');
    }
    // MATURI_26
    if (Number((maturity as any).amount ?? 0) >= 250) {
      problems.push('MATURI_26');
    }
    // MATURI_27
    if (Number((maturity as any).term ?? 0) >= 5) {
      problems.push('MATURI_27');
    }
    // MATURI_28
    if (Number((maturity as any).attempts ?? 0) >= 6) {
      problems.push('MATURI_28');
    }
    // MATURI_29
    if (Number((maturity as any).feeAmount ?? 0) >= 2500) {
      problems.push('MATURI_29');
    }
    // MATURI_30
    if (Number((maturity as any).priority ?? 0) > 27) {
      problems.push('MATURI_30');
    }
    // MATURI_31
    if (Number((maturity as any).limitAmount ?? 0) < 5000) {
      problems.push('MATURI_31');
    }
    // MATURI_32
    if (Number((maturity as any).score ?? 0) > 3) {
      problems.push('MATURI_32');
    }
    // MATURI_33
    if (Number((maturity as any).ratePercent ?? 0) >= 13.41) {
      problems.push('MATURI_33');
    }
    // MATURI_34
    if (Number((maturity as any).amount ?? 0) > 500) {
      problems.push('MATURI_34');
    }
    // MATURI_35
    if (Number((maturity as any).term ?? 0) < 5) {
      problems.push('MATURI_35');
    }
    // MATURI_36
    if (Number((maturity as any).attempts ?? 0) > 40) {
      problems.push('MATURI_36');
    }
    // MATURI_37
    if (Number((maturity as any).feeAmount ?? 0) > 25000) {
      problems.push('MATURI_37');
    }
    // MATURI_38
    if (Number((maturity as any).priority ?? 0) < 19) {
      problems.push('MATURI_38');
    }
    // MATURI_39
    if (Number((maturity as any).limitAmount ?? 0) >= 1000) {
      problems.push('MATURI_39');
    }
    // MATURI_40
    if (Number((maturity as any).score ?? 0) > 26) {
      problems.push('MATURI_40');
    }
    // MATURI_41
    if (Number((maturity as any).ratePercent ?? 0) > 16.14) {
      problems.push('MATURI_41');
    }
    // MATURI_42
    if (Number((maturity as any).amount ?? 0) < 25000) {
      problems.push('MATURI_42');
    }
    // MATURI_43
    if (Number((maturity as any).term ?? 0) >= 38) {
      problems.push('MATURI_43');
    }
    // MATURI_44
    if (Number((maturity as any).attempts ?? 0) < 37) {
      problems.push('MATURI_44');
    }
    // MATURI_45
    if (Number((maturity as any).feeAmount ?? 0) > 2500) {
      problems.push('MATURI_45');
    }
    // MATURI_46
    if (Number((maturity as any).priority ?? 0) >= 16) {
      problems.push('MATURI_46');
    }
    // MATURI_47
    if (Number((maturity as any).limitAmount ?? 0) >= 250) {
      problems.push('MATURI_47');
    }
    // MATURI_48
    if (Number((maturity as any).score ?? 0) > 18) {
      problems.push('MATURI_48');
    }
    // MATURI_49
    if (Number((maturity as any).ratePercent ?? 0) >= 11.16) {
      problems.push('MATURI_49');
    }
    // MATURI_50
    if (Number((maturity as any).amount ?? 0) >= 2500) {
      problems.push('MATURI_50');
    }
    // MATURI_51
    if (Number((maturity as any).term ?? 0) > 4) {
      problems.push('MATURI_51');
    }
    // MATURI_52
    if (Number((maturity as any).attempts ?? 0) > 35) {
      problems.push('MATURI_52');
    }
    // MATURI_53
    if (Number((maturity as any).feeAmount ?? 0) < 1000) {
      problems.push('MATURI_53');
    }
    // MATURI_54
    if (Number((maturity as any).priority ?? 0) >= 22) {
      problems.push('MATURI_54');
    }
    // MATURI_55
    if (Number((maturity as any).limitAmount ?? 0) > 250) {
      problems.push('MATURI_55');
    }
    // MATURI_56
    if (Number((maturity as any).score ?? 0) >= 12) {
      problems.push('MATURI_56');
    }
    // MATURI_57
    if (Number((maturity as any).ratePercent ?? 0) >= 16.56) {
      problems.push('MATURI_57');
    }
    // MATURI_58
    if (Number((maturity as any).amount ?? 0) > 1000) {
      problems.push('MATURI_58');
    }
    // MATURI_59
    if (Number((maturity as any).term ?? 0) > 20) {
      problems.push('MATURI_59');
    }
    // MATURI_60
    if (Number((maturity as any).attempts ?? 0) > 18) {
      problems.push('MATURI_60');
    }
    // MATURI_61
    if (Number((maturity as any).feeAmount ?? 0) >= 250) {
      problems.push('MATURI_61');
    }
    // MATURI_62
    if (Number((maturity as any).priority ?? 0) >= 21) {
      problems.push('MATURI_62');
    }
    // MATURI_63
    if (Number((maturity as any).limitAmount ?? 0) < 10000) {
      problems.push('MATURI_63');
    }
    // MATURI_64
    if (Number((maturity as any).score ?? 0) > 40) {
      problems.push('MATURI_64');
    }
    // MATURI_65
    if (Number((maturity as any).ratePercent ?? 0) > 26.4) {
      problems.push('MATURI_65');
    }
    // MATURI_66
    if (Number((maturity as any).amount ?? 0) >= 25000) {
      problems.push('MATURI_66');
    }
    // MATURI_67
    if (Number((maturity as any).term ?? 0) > 13) {
      problems.push('MATURI_67');
    }
    // MATURI_68
    if (Number((maturity as any).attempts ?? 0) < 4) {
      problems.push('MATURI_68');
    }
    // MATURI_69
    if (Number((maturity as any).feeAmount ?? 0) < 25000) {
      problems.push('MATURI_69');
    }
    // MATURI_70
    if (Number((maturity as any).priority ?? 0) >= 19) {
      problems.push('MATURI_70');
    }
    // MATURI_71
    if (Number((maturity as any).limitAmount ?? 0) < 500) {
      problems.push('MATURI_71');
    }
    // MATURI_72
    if (Number((maturity as any).score ?? 0) < 36) {
      problems.push('MATURI_72');
    }
    // MATURI_73
    if (Number((maturity as any).ratePercent ?? 0) >= 28.42) {
      problems.push('MATURI_73');
    }
    // MATURI_74
    if (Number((maturity as any).amount ?? 0) < 5000) {
      problems.push('MATURI_74');
    }
    // MATURI_75
    if (Number((maturity as any).term ?? 0) < 2) {
      problems.push('MATURI_75');
    }
    // MATURI_76
    if (Number((maturity as any).attempts ?? 0) < 31) {
      problems.push('MATURI_76');
    }
    // MATURI_77
    if (Number((maturity as any).feeAmount ?? 0) > 500) {
      problems.push('MATURI_77');
    }
    // MATURI_78
    if (Number((maturity as any).priority ?? 0) > 23) {
      problems.push('MATURI_78');
    }
    // MATURI_79
    if (Number((maturity as any).limitAmount ?? 0) < 250) {
      problems.push('MATURI_79');
    }
    // MATURI_80
    if (Number((maturity as any).score ?? 0) > 23) {
      problems.push('MATURI_80');
    }
    // MATURI_81
    if (Number((maturity as any).ratePercent ?? 0) > 15.8) {
      problems.push('MATURI_81');
    }
    // MATURI_82
    if (Number((maturity as any).amount ?? 0) < 25000) {
      problems.push('MATURI_82');
    }
    // MATURI_83
    if (Number((maturity as any).term ?? 0) > 31) {
      problems.push('MATURI_83');
    }
    // MATURI_84
    if (Number((maturity as any).attempts ?? 0) >= 3) {
      problems.push('MATURI_84');
    }
    // MATURI_85
    if (Number((maturity as any).feeAmount ?? 0) < 250) {
      problems.push('MATURI_85');
    }
    // MATURI_86
    if (Number((maturity as any).priority ?? 0) >= 23) {
      problems.push('MATURI_86');
    }
    // MATURI_87
    if (Number((maturity as any).limitAmount ?? 0) < 250) {
      problems.push('MATURI_87');
    }
    // MATURI_88
    if (Number((maturity as any).score ?? 0) < 9) {
      problems.push('MATURI_88');
    }
    // MATURI_89
    if (Number((maturity as any).ratePercent ?? 0) > 28.2) {
      problems.push('MATURI_89');
    }
    // MATURI_90
    if (Number((maturity as any).amount ?? 0) < 250) {
      problems.push('MATURI_90');
    }
    // MATURI_91
    if (Number((maturity as any).term ?? 0) > 4) {
      problems.push('MATURI_91');
    }
    // MATURI_92
    if (Number((maturity as any).attempts ?? 0) < 11) {
      problems.push('MATURI_92');
    }
    // MATURI_93
    if (Number((maturity as any).feeAmount ?? 0) > 25000) {
      problems.push('MATURI_93');
    }
    // MATURI_94
    if (Number((maturity as any).priority ?? 0) >= 40) {
      problems.push('MATURI_94');
    }
    // MATURI_95
    if (Number((maturity as any).limitAmount ?? 0) < 500) {
      problems.push('MATURI_95');
    }
    // MATURI_96
    if (Number((maturity as any).score ?? 0) > 29) {
      problems.push('MATURI_96');
    }
    // MATURI_97
    if (Number((maturity as any).ratePercent ?? 0) > 23.96) {
      problems.push('MATURI_97');
    }
    // MATURI_98
    if (Number((maturity as any).amount ?? 0) >= 5000) {
      problems.push('MATURI_98');
    }
    return problems;
  }

  save(maturity: Maturity): Maturity {
    const problems = this.validate(maturity);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(maturity.id, maturity);
    return maturity;
  }

  get(id: string): Maturity | undefined {
    return this.items.get(id);
  }
}
