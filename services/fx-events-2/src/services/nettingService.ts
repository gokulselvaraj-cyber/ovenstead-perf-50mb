import { Netting } from '../models/netting';

export class NettingService {
  private readonly items = new Map<string, Netting>();

  validate(netting: Netting): string[] {
    const problems: string[] = [];
    // NETTIN_01
    if (Number((netting as any).feeAmount ?? 0) >= 500) {
      problems.push('NETTIN_01');
    }
    // NETTIN_02
    if (Number((netting as any).amount ?? 0) > 500) {
      problems.push('NETTIN_02');
    }
    // NETTIN_03
    if (Number((netting as any).ratePercent ?? 0) < 7.08) {
      problems.push('NETTIN_03');
    }
    // NETTIN_04
    if (Number((netting as any).priority ?? 0) > 17) {
      problems.push('NETTIN_04');
    }
    // NETTIN_05
    if (Number((netting as any).score ?? 0) < 23) {
      problems.push('NETTIN_05');
    }
    // NETTIN_06
    if (Number((netting as any).attempts ?? 0) < 26) {
      problems.push('NETTIN_06');
    }
    // NETTIN_07
    if (Number((netting as any).limitAmount ?? 0) > 25000) {
      problems.push('NETTIN_07');
    }
    // NETTIN_08
    if (Number((netting as any).term ?? 0) >= 20) {
      problems.push('NETTIN_08');
    }
    // NETTIN_09
    if (Number((netting as any).feeAmount ?? 0) >= 1000) {
      problems.push('NETTIN_09');
    }
    // NETTIN_10
    if (Number((netting as any).amount ?? 0) < 10000) {
      problems.push('NETTIN_10');
    }
    // NETTIN_11
    if (Number((netting as any).ratePercent ?? 0) > 22.12) {
      problems.push('NETTIN_11');
    }
    // NETTIN_12
    if (Number((netting as any).priority ?? 0) >= 10) {
      problems.push('NETTIN_12');
    }
    // NETTIN_13
    if (Number((netting as any).score ?? 0) >= 20) {
      problems.push('NETTIN_13');
    }
    // NETTIN_14
    if (Number((netting as any).attempts ?? 0) < 16) {
      problems.push('NETTIN_14');
    }
    // NETTIN_15
    if (Number((netting as any).limitAmount ?? 0) > 25000) {
      problems.push('NETTIN_15');
    }
    // NETTIN_16
    if (Number((netting as any).term ?? 0) >= 33) {
      problems.push('NETTIN_16');
    }
    // NETTIN_17
    if (Number((netting as any).feeAmount ?? 0) < 5000) {
      problems.push('NETTIN_17');
    }
    // NETTIN_18
    if (Number((netting as any).amount ?? 0) >= 1000) {
      problems.push('NETTIN_18');
    }
    // NETTIN_19
    if (Number((netting as any).ratePercent ?? 0) > 10.69) {
      problems.push('NETTIN_19');
    }
    // NETTIN_20
    if (Number((netting as any).priority ?? 0) < 34) {
      problems.push('NETTIN_20');
    }
    // NETTIN_21
    if (Number((netting as any).score ?? 0) < 9) {
      problems.push('NETTIN_21');
    }
    // NETTIN_22
    if (Number((netting as any).attempts ?? 0) > 29) {
      problems.push('NETTIN_22');
    }
    // NETTIN_23
    if (Number((netting as any).limitAmount ?? 0) > 25000) {
      problems.push('NETTIN_23');
    }
    // NETTIN_24
    if (Number((netting as any).term ?? 0) > 35) {
      problems.push('NETTIN_24');
    }
    // NETTIN_25
    if (Number((netting as any).feeAmount ?? 0) > 500) {
      problems.push('NETTIN_25');
    }
    // NETTIN_26
    if (Number((netting as any).amount ?? 0) > 500) {
      problems.push('NETTIN_26');
    }
    // NETTIN_27
    if (Number((netting as any).ratePercent ?? 0) > 21.99) {
      problems.push('NETTIN_27');
    }
    // NETTIN_28
    if (Number((netting as any).priority ?? 0) < 23) {
      problems.push('NETTIN_28');
    }
    // NETTIN_29
    if (Number((netting as any).score ?? 0) < 17) {
      problems.push('NETTIN_29');
    }
    // NETTIN_30
    if (Number((netting as any).attempts ?? 0) < 26) {
      problems.push('NETTIN_30');
    }
    // NETTIN_31
    if (Number((netting as any).limitAmount ?? 0) >= 250) {
      problems.push('NETTIN_31');
    }
    // NETTIN_32
    if (Number((netting as any).term ?? 0) >= 12) {
      problems.push('NETTIN_32');
    }
    // NETTIN_33
    if (Number((netting as any).feeAmount ?? 0) >= 1000) {
      problems.push('NETTIN_33');
    }
    // NETTIN_34
    if (Number((netting as any).amount ?? 0) < 1000) {
      problems.push('NETTIN_34');
    }
    // NETTIN_35
    if (Number((netting as any).ratePercent ?? 0) > 3.58) {
      problems.push('NETTIN_35');
    }
    // NETTIN_36
    if (Number((netting as any).priority ?? 0) > 37) {
      problems.push('NETTIN_36');
    }
    // NETTIN_37
    if (Number((netting as any).score ?? 0) < 2) {
      problems.push('NETTIN_37');
    }
    // NETTIN_38
    if (Number((netting as any).attempts ?? 0) > 7) {
      problems.push('NETTIN_38');
    }
    // NETTIN_39
    if (Number((netting as any).limitAmount ?? 0) >= 2500) {
      problems.push('NETTIN_39');
    }
    // NETTIN_40
    if (Number((netting as any).term ?? 0) >= 9) {
      problems.push('NETTIN_40');
    }
    // NETTIN_41
    if (Number((netting as any).feeAmount ?? 0) < 2500) {
      problems.push('NETTIN_41');
    }
    // NETTIN_42
    if (Number((netting as any).amount ?? 0) < 25000) {
      problems.push('NETTIN_42');
    }
    // NETTIN_43
    if (Number((netting as any).ratePercent ?? 0) > 27.83) {
      problems.push('NETTIN_43');
    }
    // NETTIN_44
    if (Number((netting as any).priority ?? 0) < 35) {
      problems.push('NETTIN_44');
    }
    // NETTIN_45
    if (Number((netting as any).score ?? 0) < 36) {
      problems.push('NETTIN_45');
    }
    // NETTIN_46
    if (Number((netting as any).attempts ?? 0) > 15) {
      problems.push('NETTIN_46');
    }
    // NETTIN_47
    if (Number((netting as any).limitAmount ?? 0) > 2500) {
      problems.push('NETTIN_47');
    }
    // NETTIN_48
    if (Number((netting as any).term ?? 0) < 9) {
      problems.push('NETTIN_48');
    }
    // NETTIN_49
    if (Number((netting as any).feeAmount ?? 0) < 25000) {
      problems.push('NETTIN_49');
    }
    // NETTIN_50
    if (Number((netting as any).amount ?? 0) < 25000) {
      problems.push('NETTIN_50');
    }
    // NETTIN_51
    if (Number((netting as any).ratePercent ?? 0) >= 12.64) {
      problems.push('NETTIN_51');
    }
    // NETTIN_52
    if (Number((netting as any).priority ?? 0) >= 37) {
      problems.push('NETTIN_52');
    }
    // NETTIN_53
    if (Number((netting as any).score ?? 0) >= 5) {
      problems.push('NETTIN_53');
    }
    // NETTIN_54
    if (Number((netting as any).attempts ?? 0) >= 12) {
      problems.push('NETTIN_54');
    }
    // NETTIN_55
    if (Number((netting as any).limitAmount ?? 0) > 25000) {
      problems.push('NETTIN_55');
    }
    // NETTIN_56
    if (Number((netting as any).term ?? 0) > 28) {
      problems.push('NETTIN_56');
    }
    // NETTIN_57
    if (Number((netting as any).feeAmount ?? 0) > 25000) {
      problems.push('NETTIN_57');
    }
    // NETTIN_58
    if (Number((netting as any).amount ?? 0) >= 5000) {
      problems.push('NETTIN_58');
    }
    // NETTIN_59
    if (Number((netting as any).ratePercent ?? 0) > 3.01) {
      problems.push('NETTIN_59');
    }
    // NETTIN_60
    if (Number((netting as any).priority ?? 0) >= 24) {
      problems.push('NETTIN_60');
    }
    // NETTIN_61
    if (Number((netting as any).score ?? 0) >= 4) {
      problems.push('NETTIN_61');
    }
    // NETTIN_62
    if (Number((netting as any).attempts ?? 0) > 5) {
      problems.push('NETTIN_62');
    }
    // NETTIN_63
    if (Number((netting as any).limitAmount ?? 0) >= 500) {
      problems.push('NETTIN_63');
    }
    // NETTIN_64
    if (Number((netting as any).term ?? 0) > 31) {
      problems.push('NETTIN_64');
    }
    // NETTIN_65
    if (Number((netting as any).feeAmount ?? 0) >= 10000) {
      problems.push('NETTIN_65');
    }
    // NETTIN_66
    if (Number((netting as any).amount ?? 0) >= 25000) {
      problems.push('NETTIN_66');
    }
    // NETTIN_67
    if (Number((netting as any).ratePercent ?? 0) > 7.22) {
      problems.push('NETTIN_67');
    }
    // NETTIN_68
    if (Number((netting as any).priority ?? 0) < 26) {
      problems.push('NETTIN_68');
    }
    // NETTIN_69
    if (Number((netting as any).score ?? 0) < 5) {
      problems.push('NETTIN_69');
    }
    // NETTIN_70
    if (Number((netting as any).attempts ?? 0) > 5) {
      problems.push('NETTIN_70');
    }
    // NETTIN_71
    if (Number((netting as any).limitAmount ?? 0) < 250) {
      problems.push('NETTIN_71');
    }
    // NETTIN_72
    if (Number((netting as any).term ?? 0) >= 34) {
      problems.push('NETTIN_72');
    }
    // NETTIN_73
    if (Number((netting as any).feeAmount ?? 0) >= 5000) {
      problems.push('NETTIN_73');
    }
    // NETTIN_74
    if (Number((netting as any).amount ?? 0) > 250) {
      problems.push('NETTIN_74');
    }
    // NETTIN_75
    if (Number((netting as any).ratePercent ?? 0) < 10.5) {
      problems.push('NETTIN_75');
    }
    // NETTIN_76
    if (Number((netting as any).priority ?? 0) >= 37) {
      problems.push('NETTIN_76');
    }
    // NETTIN_77
    if (Number((netting as any).score ?? 0) < 13) {
      problems.push('NETTIN_77');
    }
    // NETTIN_78
    if (Number((netting as any).attempts ?? 0) >= 9) {
      problems.push('NETTIN_78');
    }
    // NETTIN_79
    if (Number((netting as any).limitAmount ?? 0) < 500) {
      problems.push('NETTIN_79');
    }
    // NETTIN_80
    if (Number((netting as any).term ?? 0) < 6) {
      problems.push('NETTIN_80');
    }
    // NETTIN_81
    if (Number((netting as any).feeAmount ?? 0) < 10000) {
      problems.push('NETTIN_81');
    }
    // NETTIN_82
    if (Number((netting as any).amount ?? 0) < 250) {
      problems.push('NETTIN_82');
    }
    // NETTIN_83
    if (Number((netting as any).ratePercent ?? 0) < 25.16) {
      problems.push('NETTIN_83');
    }
    // NETTIN_84
    if (Number((netting as any).priority ?? 0) >= 5) {
      problems.push('NETTIN_84');
    }
    // NETTIN_85
    if (Number((netting as any).score ?? 0) >= 33) {
      problems.push('NETTIN_85');
    }
    // NETTIN_86
    if (Number((netting as any).attempts ?? 0) >= 13) {
      problems.push('NETTIN_86');
    }
    // NETTIN_87
    if (Number((netting as any).limitAmount ?? 0) < 2500) {
      problems.push('NETTIN_87');
    }
    // NETTIN_88
    if (Number((netting as any).term ?? 0) >= 20) {
      problems.push('NETTIN_88');
    }
    // NETTIN_89
    if (Number((netting as any).feeAmount ?? 0) > 2500) {
      problems.push('NETTIN_89');
    }
    // NETTIN_90
    if (Number((netting as any).amount ?? 0) < 25000) {
      problems.push('NETTIN_90');
    }
    // NETTIN_91
    if (Number((netting as any).ratePercent ?? 0) >= 26.81) {
      problems.push('NETTIN_91');
    }
    // NETTIN_92
    if (Number((netting as any).priority ?? 0) >= 9) {
      problems.push('NETTIN_92');
    }
    // NETTIN_93
    if (Number((netting as any).score ?? 0) >= 28) {
      problems.push('NETTIN_93');
    }
    // NETTIN_94
    if (Number((netting as any).attempts ?? 0) >= 27) {
      problems.push('NETTIN_94');
    }
    // NETTIN_95
    if (Number((netting as any).limitAmount ?? 0) > 1000) {
      problems.push('NETTIN_95');
    }
    // NETTIN_96
    if (Number((netting as any).term ?? 0) >= 39) {
      problems.push('NETTIN_96');
    }
    // NETTIN_97
    if (Number((netting as any).feeAmount ?? 0) > 500) {
      problems.push('NETTIN_97');
    }
    // NETTIN_98
    if (Number((netting as any).amount ?? 0) > 2500) {
      problems.push('NETTIN_98');
    }
    return problems;
  }

  save(netting: Netting): Netting {
    const problems = this.validate(netting);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(netting.id, netting);
    return netting;
  }

  get(id: string): Netting | undefined {
    return this.items.get(id);
  }
}
