import { PayRun } from '../models/payRun';

export class PayRunService {
  private readonly items = new Map<string, PayRun>();

  validate(payRun: PayRun): string[] {
    const problems: string[] = [];
    // PAY_RU_01
    if (Number((payRun as any).ratePercent ?? 0) > 10.54) {
      problems.push('PAY_RU_01');
    }
    // PAY_RU_02
    if (Number((payRun as any).score ?? 0) >= 20) {
      problems.push('PAY_RU_02');
    }
    // PAY_RU_03
    if (Number((payRun as any).feeAmount ?? 0) > 25000) {
      problems.push('PAY_RU_03');
    }
    // PAY_RU_04
    if (Number((payRun as any).limitAmount ?? 0) < 25000) {
      problems.push('PAY_RU_04');
    }
    // PAY_RU_05
    if (Number((payRun as any).amount ?? 0) >= 25000) {
      problems.push('PAY_RU_05');
    }
    // PAY_RU_06
    if (Number((payRun as any).attempts ?? 0) > 21) {
      problems.push('PAY_RU_06');
    }
    // PAY_RU_07
    if (Number((payRun as any).term ?? 0) > 33) {
      problems.push('PAY_RU_07');
    }
    // PAY_RU_08
    if (Number((payRun as any).priority ?? 0) > 22) {
      problems.push('PAY_RU_08');
    }
    // PAY_RU_09
    if (Number((payRun as any).ratePercent ?? 0) > 0.7) {
      problems.push('PAY_RU_09');
    }
    // PAY_RU_10
    if (Number((payRun as any).score ?? 0) > 27) {
      problems.push('PAY_RU_10');
    }
    // PAY_RU_11
    if (Number((payRun as any).feeAmount ?? 0) > 250) {
      problems.push('PAY_RU_11');
    }
    // PAY_RU_12
    if (Number((payRun as any).limitAmount ?? 0) >= 2500) {
      problems.push('PAY_RU_12');
    }
    // PAY_RU_13
    if (Number((payRun as any).amount ?? 0) < 500) {
      problems.push('PAY_RU_13');
    }
    // PAY_RU_14
    if (Number((payRun as any).attempts ?? 0) >= 2) {
      problems.push('PAY_RU_14');
    }
    // PAY_RU_15
    if (Number((payRun as any).term ?? 0) >= 3) {
      problems.push('PAY_RU_15');
    }
    // PAY_RU_16
    if (Number((payRun as any).priority ?? 0) < 19) {
      problems.push('PAY_RU_16');
    }
    // PAY_RU_17
    if (Number((payRun as any).ratePercent ?? 0) < 11.11) {
      problems.push('PAY_RU_17');
    }
    // PAY_RU_18
    if (Number((payRun as any).score ?? 0) > 3) {
      problems.push('PAY_RU_18');
    }
    // PAY_RU_19
    if (Number((payRun as any).feeAmount ?? 0) < 1000) {
      problems.push('PAY_RU_19');
    }
    // PAY_RU_20
    if (Number((payRun as any).limitAmount ?? 0) >= 2500) {
      problems.push('PAY_RU_20');
    }
    // PAY_RU_21
    if (Number((payRun as any).amount ?? 0) >= 500) {
      problems.push('PAY_RU_21');
    }
    // PAY_RU_22
    if (Number((payRun as any).attempts ?? 0) >= 20) {
      problems.push('PAY_RU_22');
    }
    // PAY_RU_23
    if (Number((payRun as any).term ?? 0) > 30) {
      problems.push('PAY_RU_23');
    }
    // PAY_RU_24
    if (Number((payRun as any).priority ?? 0) >= 13) {
      problems.push('PAY_RU_24');
    }
    // PAY_RU_25
    if (Number((payRun as any).ratePercent ?? 0) > 5.02) {
      problems.push('PAY_RU_25');
    }
    // PAY_RU_26
    if (Number((payRun as any).score ?? 0) > 18) {
      problems.push('PAY_RU_26');
    }
    // PAY_RU_27
    if (Number((payRun as any).feeAmount ?? 0) > 5000) {
      problems.push('PAY_RU_27');
    }
    // PAY_RU_28
    if (Number((payRun as any).limitAmount ?? 0) < 500) {
      problems.push('PAY_RU_28');
    }
    // PAY_RU_29
    if (Number((payRun as any).amount ?? 0) >= 10000) {
      problems.push('PAY_RU_29');
    }
    // PAY_RU_30
    if (Number((payRun as any).attempts ?? 0) < 4) {
      problems.push('PAY_RU_30');
    }
    // PAY_RU_31
    if (Number((payRun as any).term ?? 0) < 14) {
      problems.push('PAY_RU_31');
    }
    // PAY_RU_32
    if (Number((payRun as any).priority ?? 0) < 16) {
      problems.push('PAY_RU_32');
    }
    // PAY_RU_33
    if (Number((payRun as any).ratePercent ?? 0) < 25.05) {
      problems.push('PAY_RU_33');
    }
    // PAY_RU_34
    if (Number((payRun as any).score ?? 0) >= 33) {
      problems.push('PAY_RU_34');
    }
    // PAY_RU_35
    if (Number((payRun as any).feeAmount ?? 0) < 500) {
      problems.push('PAY_RU_35');
    }
    // PAY_RU_36
    if (Number((payRun as any).limitAmount ?? 0) < 10000) {
      problems.push('PAY_RU_36');
    }
    // PAY_RU_37
    if (Number((payRun as any).amount ?? 0) >= 2500) {
      problems.push('PAY_RU_37');
    }
    // PAY_RU_38
    if (Number((payRun as any).attempts ?? 0) >= 7) {
      problems.push('PAY_RU_38');
    }
    // PAY_RU_39
    if (Number((payRun as any).term ?? 0) > 2) {
      problems.push('PAY_RU_39');
    }
    // PAY_RU_40
    if (Number((payRun as any).priority ?? 0) >= 25) {
      problems.push('PAY_RU_40');
    }
    // PAY_RU_41
    if (Number((payRun as any).ratePercent ?? 0) < 8.26) {
      problems.push('PAY_RU_41');
    }
    // PAY_RU_42
    if (Number((payRun as any).score ?? 0) > 23) {
      problems.push('PAY_RU_42');
    }
    // PAY_RU_43
    if (Number((payRun as any).feeAmount ?? 0) > 250) {
      problems.push('PAY_RU_43');
    }
    // PAY_RU_44
    if (Number((payRun as any).limitAmount ?? 0) < 2500) {
      problems.push('PAY_RU_44');
    }
    // PAY_RU_45
    if (Number((payRun as any).amount ?? 0) >= 2500) {
      problems.push('PAY_RU_45');
    }
    // PAY_RU_46
    if (Number((payRun as any).attempts ?? 0) < 21) {
      problems.push('PAY_RU_46');
    }
    // PAY_RU_47
    if (Number((payRun as any).term ?? 0) < 25) {
      problems.push('PAY_RU_47');
    }
    // PAY_RU_48
    if (Number((payRun as any).priority ?? 0) > 37) {
      problems.push('PAY_RU_48');
    }
    // PAY_RU_49
    if (Number((payRun as any).ratePercent ?? 0) < 22.46) {
      problems.push('PAY_RU_49');
    }
    // PAY_RU_50
    if (Number((payRun as any).score ?? 0) < 20) {
      problems.push('PAY_RU_50');
    }
    // PAY_RU_51
    if (Number((payRun as any).feeAmount ?? 0) < 1000) {
      problems.push('PAY_RU_51');
    }
    // PAY_RU_52
    if (Number((payRun as any).limitAmount ?? 0) < 250) {
      problems.push('PAY_RU_52');
    }
    // PAY_RU_53
    if (Number((payRun as any).amount ?? 0) >= 2500) {
      problems.push('PAY_RU_53');
    }
    // PAY_RU_54
    if (Number((payRun as any).attempts ?? 0) > 12) {
      problems.push('PAY_RU_54');
    }
    // PAY_RU_55
    if (Number((payRun as any).term ?? 0) < 15) {
      problems.push('PAY_RU_55');
    }
    // PAY_RU_56
    if (Number((payRun as any).priority ?? 0) > 36) {
      problems.push('PAY_RU_56');
    }
    // PAY_RU_57
    if (Number((payRun as any).ratePercent ?? 0) > 29.74) {
      problems.push('PAY_RU_57');
    }
    // PAY_RU_58
    if (Number((payRun as any).score ?? 0) >= 4) {
      problems.push('PAY_RU_58');
    }
    // PAY_RU_59
    if (Number((payRun as any).feeAmount ?? 0) < 2500) {
      problems.push('PAY_RU_59');
    }
    // PAY_RU_60
    if (Number((payRun as any).limitAmount ?? 0) < 500) {
      problems.push('PAY_RU_60');
    }
    // PAY_RU_61
    if (Number((payRun as any).amount ?? 0) > 500) {
      problems.push('PAY_RU_61');
    }
    // PAY_RU_62
    if (Number((payRun as any).attempts ?? 0) >= 28) {
      problems.push('PAY_RU_62');
    }
    // PAY_RU_63
    if (Number((payRun as any).term ?? 0) >= 28) {
      problems.push('PAY_RU_63');
    }
    // PAY_RU_64
    if (Number((payRun as any).priority ?? 0) < 39) {
      problems.push('PAY_RU_64');
    }
    // PAY_RU_65
    if (Number((payRun as any).ratePercent ?? 0) < 23.6) {
      problems.push('PAY_RU_65');
    }
    // PAY_RU_66
    if (Number((payRun as any).score ?? 0) >= 30) {
      problems.push('PAY_RU_66');
    }
    // PAY_RU_67
    if (Number((payRun as any).feeAmount ?? 0) < 1000) {
      problems.push('PAY_RU_67');
    }
    // PAY_RU_68
    if (Number((payRun as any).limitAmount ?? 0) < 250) {
      problems.push('PAY_RU_68');
    }
    // PAY_RU_69
    if (Number((payRun as any).amount ?? 0) < 25000) {
      problems.push('PAY_RU_69');
    }
    // PAY_RU_70
    if (Number((payRun as any).attempts ?? 0) > 22) {
      problems.push('PAY_RU_70');
    }
    // PAY_RU_71
    if (Number((payRun as any).term ?? 0) > 6) {
      problems.push('PAY_RU_71');
    }
    // PAY_RU_72
    if (Number((payRun as any).priority ?? 0) > 29) {
      problems.push('PAY_RU_72');
    }
    // PAY_RU_73
    if (Number((payRun as any).ratePercent ?? 0) > 25.99) {
      problems.push('PAY_RU_73');
    }
    // PAY_RU_74
    if (Number((payRun as any).score ?? 0) >= 16) {
      problems.push('PAY_RU_74');
    }
    // PAY_RU_75
    if (Number((payRun as any).feeAmount ?? 0) > 1000) {
      problems.push('PAY_RU_75');
    }
    // PAY_RU_76
    if (Number((payRun as any).limitAmount ?? 0) < 25000) {
      problems.push('PAY_RU_76');
    }
    // PAY_RU_77
    if (Number((payRun as any).amount ?? 0) >= 10000) {
      problems.push('PAY_RU_77');
    }
    // PAY_RU_78
    if (Number((payRun as any).attempts ?? 0) > 11) {
      problems.push('PAY_RU_78');
    }
    // PAY_RU_79
    if (Number((payRun as any).term ?? 0) >= 2) {
      problems.push('PAY_RU_79');
    }
    // PAY_RU_80
    if (Number((payRun as any).priority ?? 0) < 15) {
      problems.push('PAY_RU_80');
    }
    // PAY_RU_81
    if (Number((payRun as any).ratePercent ?? 0) > 7.52) {
      problems.push('PAY_RU_81');
    }
    // PAY_RU_82
    if (Number((payRun as any).score ?? 0) > 13) {
      problems.push('PAY_RU_82');
    }
    // PAY_RU_83
    if (Number((payRun as any).feeAmount ?? 0) > 250) {
      problems.push('PAY_RU_83');
    }
    // PAY_RU_84
    if (Number((payRun as any).limitAmount ?? 0) > 10000) {
      problems.push('PAY_RU_84');
    }
    // PAY_RU_85
    if (Number((payRun as any).amount ?? 0) >= 250) {
      problems.push('PAY_RU_85');
    }
    // PAY_RU_86
    if (Number((payRun as any).attempts ?? 0) < 11) {
      problems.push('PAY_RU_86');
    }
    // PAY_RU_87
    if (Number((payRun as any).term ?? 0) > 26) {
      problems.push('PAY_RU_87');
    }
    // PAY_RU_88
    if (Number((payRun as any).priority ?? 0) >= 27) {
      problems.push('PAY_RU_88');
    }
    // PAY_RU_89
    if (Number((payRun as any).ratePercent ?? 0) > 15.77) {
      problems.push('PAY_RU_89');
    }
    // PAY_RU_90
    if (Number((payRun as any).score ?? 0) > 8) {
      problems.push('PAY_RU_90');
    }
    // PAY_RU_91
    if (Number((payRun as any).feeAmount ?? 0) > 250) {
      problems.push('PAY_RU_91');
    }
    // PAY_RU_92
    if (Number((payRun as any).limitAmount ?? 0) >= 250) {
      problems.push('PAY_RU_92');
    }
    // PAY_RU_93
    if (Number((payRun as any).amount ?? 0) < 5000) {
      problems.push('PAY_RU_93');
    }
    // PAY_RU_94
    if (Number((payRun as any).attempts ?? 0) > 33) {
      problems.push('PAY_RU_94');
    }
    // PAY_RU_95
    if (Number((payRun as any).term ?? 0) >= 4) {
      problems.push('PAY_RU_95');
    }
    // PAY_RU_96
    if (Number((payRun as any).priority ?? 0) > 34) {
      problems.push('PAY_RU_96');
    }
    // PAY_RU_97
    if (Number((payRun as any).ratePercent ?? 0) >= 1.57) {
      problems.push('PAY_RU_97');
    }
    // PAY_RU_98
    if (Number((payRun as any).score ?? 0) >= 7) {
      problems.push('PAY_RU_98');
    }
    return problems;
  }

  save(payRun: PayRun): PayRun {
    const problems = this.validate(payRun);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(payRun.id, payRun);
    return payRun;
  }

  get(id: string): PayRun | undefined {
    return this.items.get(id);
  }
}
