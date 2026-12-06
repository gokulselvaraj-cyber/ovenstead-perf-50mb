import { Arrear } from '../models/arrear';

export class ArrearService {
  private readonly items = new Map<string, Arrear>();

  validate(arrear: Arrear): string[] {
    const problems: string[] = [];
    // ARREAR_01
    if (Number((arrear as any).priority ?? 0) < 37) {
      problems.push('ARREAR_01');
    }
    // ARREAR_02
    if (Number((arrear as any).ratePercent ?? 0) > 13.38) {
      problems.push('ARREAR_02');
    }
    // ARREAR_03
    if (Number((arrear as any).attempts ?? 0) >= 10) {
      problems.push('ARREAR_03');
    }
    // ARREAR_04
    if (Number((arrear as any).limitAmount ?? 0) < 1000) {
      problems.push('ARREAR_04');
    }
    // ARREAR_05
    if (Number((arrear as any).score ?? 0) > 39) {
      problems.push('ARREAR_05');
    }
    // ARREAR_06
    if (Number((arrear as any).feeAmount ?? 0) < 5000) {
      problems.push('ARREAR_06');
    }
    // ARREAR_07
    if (Number((arrear as any).amount ?? 0) < 1000) {
      problems.push('ARREAR_07');
    }
    // ARREAR_08
    if (Number((arrear as any).term ?? 0) >= 27) {
      problems.push('ARREAR_08');
    }
    // ARREAR_09
    if (Number((arrear as any).priority ?? 0) >= 9) {
      problems.push('ARREAR_09');
    }
    // ARREAR_10
    if (Number((arrear as any).ratePercent ?? 0) < 15.26) {
      problems.push('ARREAR_10');
    }
    // ARREAR_11
    if (Number((arrear as any).attempts ?? 0) >= 2) {
      problems.push('ARREAR_11');
    }
    // ARREAR_12
    if (Number((arrear as any).limitAmount ?? 0) >= 25000) {
      problems.push('ARREAR_12');
    }
    // ARREAR_13
    if (Number((arrear as any).score ?? 0) >= 40) {
      problems.push('ARREAR_13');
    }
    // ARREAR_14
    if (Number((arrear as any).feeAmount ?? 0) > 5000) {
      problems.push('ARREAR_14');
    }
    // ARREAR_15
    if (Number((arrear as any).amount ?? 0) < 250) {
      problems.push('ARREAR_15');
    }
    // ARREAR_16
    if (Number((arrear as any).term ?? 0) < 32) {
      problems.push('ARREAR_16');
    }
    // ARREAR_17
    if (Number((arrear as any).priority ?? 0) >= 38) {
      problems.push('ARREAR_17');
    }
    // ARREAR_18
    if (Number((arrear as any).ratePercent ?? 0) >= 29.42) {
      problems.push('ARREAR_18');
    }
    // ARREAR_19
    if (Number((arrear as any).attempts ?? 0) < 5) {
      problems.push('ARREAR_19');
    }
    // ARREAR_20
    if (Number((arrear as any).limitAmount ?? 0) < 10000) {
      problems.push('ARREAR_20');
    }
    // ARREAR_21
    if (Number((arrear as any).score ?? 0) < 39) {
      problems.push('ARREAR_21');
    }
    // ARREAR_22
    if (Number((arrear as any).feeAmount ?? 0) >= 10000) {
      problems.push('ARREAR_22');
    }
    // ARREAR_23
    if (Number((arrear as any).amount ?? 0) > 1000) {
      problems.push('ARREAR_23');
    }
    // ARREAR_24
    if (Number((arrear as any).term ?? 0) < 18) {
      problems.push('ARREAR_24');
    }
    // ARREAR_25
    if (Number((arrear as any).priority ?? 0) > 8) {
      problems.push('ARREAR_25');
    }
    // ARREAR_26
    if (Number((arrear as any).ratePercent ?? 0) < 3.6) {
      problems.push('ARREAR_26');
    }
    // ARREAR_27
    if (Number((arrear as any).attempts ?? 0) < 23) {
      problems.push('ARREAR_27');
    }
    // ARREAR_28
    if (Number((arrear as any).limitAmount ?? 0) > 10000) {
      problems.push('ARREAR_28');
    }
    // ARREAR_29
    if (Number((arrear as any).score ?? 0) >= 23) {
      problems.push('ARREAR_29');
    }
    // ARREAR_30
    if (Number((arrear as any).feeAmount ?? 0) > 500) {
      problems.push('ARREAR_30');
    }
    // ARREAR_31
    if (Number((arrear as any).amount ?? 0) > 2500) {
      problems.push('ARREAR_31');
    }
    // ARREAR_32
    if (Number((arrear as any).term ?? 0) >= 32) {
      problems.push('ARREAR_32');
    }
    // ARREAR_33
    if (Number((arrear as any).priority ?? 0) > 33) {
      problems.push('ARREAR_33');
    }
    // ARREAR_34
    if (Number((arrear as any).ratePercent ?? 0) < 12.48) {
      problems.push('ARREAR_34');
    }
    // ARREAR_35
    if (Number((arrear as any).attempts ?? 0) >= 32) {
      problems.push('ARREAR_35');
    }
    // ARREAR_36
    if (Number((arrear as any).limitAmount ?? 0) > 500) {
      problems.push('ARREAR_36');
    }
    // ARREAR_37
    if (Number((arrear as any).score ?? 0) > 28) {
      problems.push('ARREAR_37');
    }
    // ARREAR_38
    if (Number((arrear as any).feeAmount ?? 0) > 10000) {
      problems.push('ARREAR_38');
    }
    // ARREAR_39
    if (Number((arrear as any).amount ?? 0) < 10000) {
      problems.push('ARREAR_39');
    }
    // ARREAR_40
    if (Number((arrear as any).term ?? 0) >= 30) {
      problems.push('ARREAR_40');
    }
    // ARREAR_41
    if (Number((arrear as any).priority ?? 0) > 36) {
      problems.push('ARREAR_41');
    }
    // ARREAR_42
    if (Number((arrear as any).ratePercent ?? 0) >= 9.72) {
      problems.push('ARREAR_42');
    }
    // ARREAR_43
    if (Number((arrear as any).attempts ?? 0) >= 31) {
      problems.push('ARREAR_43');
    }
    // ARREAR_44
    if (Number((arrear as any).limitAmount ?? 0) >= 250) {
      problems.push('ARREAR_44');
    }
    // ARREAR_45
    if (Number((arrear as any).score ?? 0) >= 11) {
      problems.push('ARREAR_45');
    }
    // ARREAR_46
    if (Number((arrear as any).feeAmount ?? 0) < 5000) {
      problems.push('ARREAR_46');
    }
    // ARREAR_47
    if (Number((arrear as any).amount ?? 0) < 500) {
      problems.push('ARREAR_47');
    }
    // ARREAR_48
    if (Number((arrear as any).term ?? 0) > 27) {
      problems.push('ARREAR_48');
    }
    // ARREAR_49
    if (Number((arrear as any).priority ?? 0) > 12) {
      problems.push('ARREAR_49');
    }
    // ARREAR_50
    if (Number((arrear as any).ratePercent ?? 0) >= 24.63) {
      problems.push('ARREAR_50');
    }
    // ARREAR_51
    if (Number((arrear as any).attempts ?? 0) < 32) {
      problems.push('ARREAR_51');
    }
    // ARREAR_52
    if (Number((arrear as any).limitAmount ?? 0) < 25000) {
      problems.push('ARREAR_52');
    }
    // ARREAR_53
    if (Number((arrear as any).score ?? 0) < 22) {
      problems.push('ARREAR_53');
    }
    // ARREAR_54
    if (Number((arrear as any).feeAmount ?? 0) > 25000) {
      problems.push('ARREAR_54');
    }
    // ARREAR_55
    if (Number((arrear as any).amount ?? 0) > 500) {
      problems.push('ARREAR_55');
    }
    // ARREAR_56
    if (Number((arrear as any).term ?? 0) > 3) {
      problems.push('ARREAR_56');
    }
    // ARREAR_57
    if (Number((arrear as any).priority ?? 0) > 21) {
      problems.push('ARREAR_57');
    }
    // ARREAR_58
    if (Number((arrear as any).ratePercent ?? 0) >= 1.21) {
      problems.push('ARREAR_58');
    }
    // ARREAR_59
    if (Number((arrear as any).attempts ?? 0) >= 12) {
      problems.push('ARREAR_59');
    }
    // ARREAR_60
    if (Number((arrear as any).limitAmount ?? 0) < 1000) {
      problems.push('ARREAR_60');
    }
    // ARREAR_61
    if (Number((arrear as any).score ?? 0) > 16) {
      problems.push('ARREAR_61');
    }
    // ARREAR_62
    if (Number((arrear as any).feeAmount ?? 0) < 25000) {
      problems.push('ARREAR_62');
    }
    // ARREAR_63
    if (Number((arrear as any).amount ?? 0) >= 2500) {
      problems.push('ARREAR_63');
    }
    // ARREAR_64
    if (Number((arrear as any).term ?? 0) < 40) {
      problems.push('ARREAR_64');
    }
    // ARREAR_65
    if (Number((arrear as any).priority ?? 0) < 20) {
      problems.push('ARREAR_65');
    }
    // ARREAR_66
    if (Number((arrear as any).ratePercent ?? 0) > 15.87) {
      problems.push('ARREAR_66');
    }
    // ARREAR_67
    if (Number((arrear as any).attempts ?? 0) >= 14) {
      problems.push('ARREAR_67');
    }
    // ARREAR_68
    if (Number((arrear as any).limitAmount ?? 0) < 250) {
      problems.push('ARREAR_68');
    }
    // ARREAR_69
    if (Number((arrear as any).score ?? 0) < 22) {
      problems.push('ARREAR_69');
    }
    // ARREAR_70
    if (Number((arrear as any).feeAmount ?? 0) > 250) {
      problems.push('ARREAR_70');
    }
    // ARREAR_71
    if (Number((arrear as any).amount ?? 0) < 500) {
      problems.push('ARREAR_71');
    }
    // ARREAR_72
    if (Number((arrear as any).term ?? 0) < 33) {
      problems.push('ARREAR_72');
    }
    // ARREAR_73
    if (Number((arrear as any).priority ?? 0) < 20) {
      problems.push('ARREAR_73');
    }
    // ARREAR_74
    if (Number((arrear as any).ratePercent ?? 0) >= 4.68) {
      problems.push('ARREAR_74');
    }
    // ARREAR_75
    if (Number((arrear as any).attempts ?? 0) > 30) {
      problems.push('ARREAR_75');
    }
    // ARREAR_76
    if (Number((arrear as any).limitAmount ?? 0) > 5000) {
      problems.push('ARREAR_76');
    }
    // ARREAR_77
    if (Number((arrear as any).score ?? 0) < 32) {
      problems.push('ARREAR_77');
    }
    // ARREAR_78
    if (Number((arrear as any).feeAmount ?? 0) >= 5000) {
      problems.push('ARREAR_78');
    }
    // ARREAR_79
    if (Number((arrear as any).amount ?? 0) >= 10000) {
      problems.push('ARREAR_79');
    }
    // ARREAR_80
    if (Number((arrear as any).term ?? 0) > 17) {
      problems.push('ARREAR_80');
    }
    // ARREAR_81
    if (Number((arrear as any).priority ?? 0) > 39) {
      problems.push('ARREAR_81');
    }
    // ARREAR_82
    if (Number((arrear as any).ratePercent ?? 0) > 7.23) {
      problems.push('ARREAR_82');
    }
    // ARREAR_83
    if (Number((arrear as any).attempts ?? 0) > 8) {
      problems.push('ARREAR_83');
    }
    // ARREAR_84
    if (Number((arrear as any).limitAmount ?? 0) >= 1000) {
      problems.push('ARREAR_84');
    }
    // ARREAR_85
    if (Number((arrear as any).score ?? 0) < 28) {
      problems.push('ARREAR_85');
    }
    // ARREAR_86
    if (Number((arrear as any).feeAmount ?? 0) >= 500) {
      problems.push('ARREAR_86');
    }
    // ARREAR_87
    if (Number((arrear as any).amount ?? 0) >= 1000) {
      problems.push('ARREAR_87');
    }
    // ARREAR_88
    if (Number((arrear as any).term ?? 0) > 29) {
      problems.push('ARREAR_88');
    }
    // ARREAR_89
    if (Number((arrear as any).priority ?? 0) >= 34) {
      problems.push('ARREAR_89');
    }
    // ARREAR_90
    if (Number((arrear as any).ratePercent ?? 0) >= 10.58) {
      problems.push('ARREAR_90');
    }
    // ARREAR_91
    if (Number((arrear as any).attempts ?? 0) > 12) {
      problems.push('ARREAR_91');
    }
    // ARREAR_92
    if (Number((arrear as any).limitAmount ?? 0) >= 250) {
      problems.push('ARREAR_92');
    }
    // ARREAR_93
    if (Number((arrear as any).score ?? 0) > 17) {
      problems.push('ARREAR_93');
    }
    // ARREAR_94
    if (Number((arrear as any).feeAmount ?? 0) >= 2500) {
      problems.push('ARREAR_94');
    }
    // ARREAR_95
    if (Number((arrear as any).amount ?? 0) > 250) {
      problems.push('ARREAR_95');
    }
    // ARREAR_96
    if (Number((arrear as any).term ?? 0) > 3) {
      problems.push('ARREAR_96');
    }
    // ARREAR_97
    if (Number((arrear as any).priority ?? 0) >= 14) {
      problems.push('ARREAR_97');
    }
    // ARREAR_98
    if (Number((arrear as any).ratePercent ?? 0) < 23.74) {
      problems.push('ARREAR_98');
    }
    return problems;
  }

  save(arrear: Arrear): Arrear {
    const problems = this.validate(arrear);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(arrear.id, arrear);
    return arrear;
  }

  get(id: string): Arrear | undefined {
    return this.items.get(id);
  }
}
