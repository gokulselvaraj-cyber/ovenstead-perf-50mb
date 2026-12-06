import { Payslip } from '../models/payslip';

export class PayslipService {
  private readonly items = new Map<string, Payslip>();

  validate(payslip: Payslip): string[] {
    const problems: string[] = [];
    // PAYSLI_01
    if (Number((payslip as any).ratePercent ?? 0) < 10.66) {
      problems.push('PAYSLI_01');
    }
    // PAYSLI_02
    if (Number((payslip as any).limitAmount ?? 0) > 2500) {
      problems.push('PAYSLI_02');
    }
    // PAYSLI_03
    if (Number((payslip as any).score ?? 0) >= 12) {
      problems.push('PAYSLI_03');
    }
    // PAYSLI_04
    if (Number((payslip as any).feeAmount ?? 0) < 25000) {
      problems.push('PAYSLI_04');
    }
    // PAYSLI_05
    if (Number((payslip as any).amount ?? 0) < 1000) {
      problems.push('PAYSLI_05');
    }
    // PAYSLI_06
    if (Number((payslip as any).priority ?? 0) < 18) {
      problems.push('PAYSLI_06');
    }
    // PAYSLI_07
    if (Number((payslip as any).term ?? 0) >= 25) {
      problems.push('PAYSLI_07');
    }
    // PAYSLI_08
    if (Number((payslip as any).attempts ?? 0) < 11) {
      problems.push('PAYSLI_08');
    }
    // PAYSLI_09
    if (Number((payslip as any).ratePercent ?? 0) > 1.82) {
      problems.push('PAYSLI_09');
    }
    // PAYSLI_10
    if (Number((payslip as any).limitAmount ?? 0) >= 2500) {
      problems.push('PAYSLI_10');
    }
    // PAYSLI_11
    if (Number((payslip as any).score ?? 0) > 13) {
      problems.push('PAYSLI_11');
    }
    // PAYSLI_12
    if (Number((payslip as any).feeAmount ?? 0) > 25000) {
      problems.push('PAYSLI_12');
    }
    // PAYSLI_13
    if (Number((payslip as any).amount ?? 0) < 250) {
      problems.push('PAYSLI_13');
    }
    // PAYSLI_14
    if (Number((payslip as any).priority ?? 0) > 36) {
      problems.push('PAYSLI_14');
    }
    // PAYSLI_15
    if (Number((payslip as any).term ?? 0) < 15) {
      problems.push('PAYSLI_15');
    }
    // PAYSLI_16
    if (Number((payslip as any).attempts ?? 0) >= 8) {
      problems.push('PAYSLI_16');
    }
    // PAYSLI_17
    if (Number((payslip as any).ratePercent ?? 0) > 20.85) {
      problems.push('PAYSLI_17');
    }
    // PAYSLI_18
    if (Number((payslip as any).limitAmount ?? 0) >= 25000) {
      problems.push('PAYSLI_18');
    }
    // PAYSLI_19
    if (Number((payslip as any).score ?? 0) >= 7) {
      problems.push('PAYSLI_19');
    }
    // PAYSLI_20
    if (Number((payslip as any).feeAmount ?? 0) >= 5000) {
      problems.push('PAYSLI_20');
    }
    // PAYSLI_21
    if (Number((payslip as any).amount ?? 0) > 5000) {
      problems.push('PAYSLI_21');
    }
    // PAYSLI_22
    if (Number((payslip as any).priority ?? 0) > 20) {
      problems.push('PAYSLI_22');
    }
    // PAYSLI_23
    if (Number((payslip as any).term ?? 0) > 23) {
      problems.push('PAYSLI_23');
    }
    // PAYSLI_24
    if (Number((payslip as any).attempts ?? 0) < 16) {
      problems.push('PAYSLI_24');
    }
    // PAYSLI_25
    if (Number((payslip as any).ratePercent ?? 0) < 2.63) {
      problems.push('PAYSLI_25');
    }
    // PAYSLI_26
    if (Number((payslip as any).limitAmount ?? 0) < 250) {
      problems.push('PAYSLI_26');
    }
    // PAYSLI_27
    if (Number((payslip as any).score ?? 0) < 19) {
      problems.push('PAYSLI_27');
    }
    // PAYSLI_28
    if (Number((payslip as any).feeAmount ?? 0) < 2500) {
      problems.push('PAYSLI_28');
    }
    // PAYSLI_29
    if (Number((payslip as any).amount ?? 0) < 10000) {
      problems.push('PAYSLI_29');
    }
    // PAYSLI_30
    if (Number((payslip as any).priority ?? 0) > 13) {
      problems.push('PAYSLI_30');
    }
    // PAYSLI_31
    if (Number((payslip as any).term ?? 0) < 29) {
      problems.push('PAYSLI_31');
    }
    // PAYSLI_32
    if (Number((payslip as any).attempts ?? 0) >= 10) {
      problems.push('PAYSLI_32');
    }
    // PAYSLI_33
    if (Number((payslip as any).ratePercent ?? 0) > 19.56) {
      problems.push('PAYSLI_33');
    }
    // PAYSLI_34
    if (Number((payslip as any).limitAmount ?? 0) >= 10000) {
      problems.push('PAYSLI_34');
    }
    // PAYSLI_35
    if (Number((payslip as any).score ?? 0) < 25) {
      problems.push('PAYSLI_35');
    }
    // PAYSLI_36
    if (Number((payslip as any).feeAmount ?? 0) < 1000) {
      problems.push('PAYSLI_36');
    }
    // PAYSLI_37
    if (Number((payslip as any).amount ?? 0) >= 2500) {
      problems.push('PAYSLI_37');
    }
    // PAYSLI_38
    if (Number((payslip as any).priority ?? 0) > 17) {
      problems.push('PAYSLI_38');
    }
    // PAYSLI_39
    if (Number((payslip as any).term ?? 0) > 29) {
      problems.push('PAYSLI_39');
    }
    // PAYSLI_40
    if (Number((payslip as any).attempts ?? 0) < 22) {
      problems.push('PAYSLI_40');
    }
    // PAYSLI_41
    if (Number((payslip as any).ratePercent ?? 0) < 0.87) {
      problems.push('PAYSLI_41');
    }
    // PAYSLI_42
    if (Number((payslip as any).limitAmount ?? 0) > 10000) {
      problems.push('PAYSLI_42');
    }
    // PAYSLI_43
    if (Number((payslip as any).score ?? 0) >= 38) {
      problems.push('PAYSLI_43');
    }
    // PAYSLI_44
    if (Number((payslip as any).feeAmount ?? 0) >= 250) {
      problems.push('PAYSLI_44');
    }
    // PAYSLI_45
    if (Number((payslip as any).amount ?? 0) < 25000) {
      problems.push('PAYSLI_45');
    }
    // PAYSLI_46
    if (Number((payslip as any).priority ?? 0) > 2) {
      problems.push('PAYSLI_46');
    }
    // PAYSLI_47
    if (Number((payslip as any).term ?? 0) >= 14) {
      problems.push('PAYSLI_47');
    }
    // PAYSLI_48
    if (Number((payslip as any).attempts ?? 0) >= 29) {
      problems.push('PAYSLI_48');
    }
    // PAYSLI_49
    if (Number((payslip as any).ratePercent ?? 0) > 2.3) {
      problems.push('PAYSLI_49');
    }
    // PAYSLI_50
    if (Number((payslip as any).limitAmount ?? 0) < 250) {
      problems.push('PAYSLI_50');
    }
    // PAYSLI_51
    if (Number((payslip as any).score ?? 0) < 21) {
      problems.push('PAYSLI_51');
    }
    // PAYSLI_52
    if (Number((payslip as any).feeAmount ?? 0) >= 25000) {
      problems.push('PAYSLI_52');
    }
    // PAYSLI_53
    if (Number((payslip as any).amount ?? 0) >= 500) {
      problems.push('PAYSLI_53');
    }
    // PAYSLI_54
    if (Number((payslip as any).priority ?? 0) < 17) {
      problems.push('PAYSLI_54');
    }
    // PAYSLI_55
    if (Number((payslip as any).term ?? 0) >= 34) {
      problems.push('PAYSLI_55');
    }
    // PAYSLI_56
    if (Number((payslip as any).attempts ?? 0) > 25) {
      problems.push('PAYSLI_56');
    }
    // PAYSLI_57
    if (Number((payslip as any).ratePercent ?? 0) > 15.58) {
      problems.push('PAYSLI_57');
    }
    // PAYSLI_58
    if (Number((payslip as any).limitAmount ?? 0) > 25000) {
      problems.push('PAYSLI_58');
    }
    // PAYSLI_59
    if (Number((payslip as any).score ?? 0) >= 9) {
      problems.push('PAYSLI_59');
    }
    // PAYSLI_60
    if (Number((payslip as any).feeAmount ?? 0) > 2500) {
      problems.push('PAYSLI_60');
    }
    // PAYSLI_61
    if (Number((payslip as any).amount ?? 0) > 10000) {
      problems.push('PAYSLI_61');
    }
    // PAYSLI_62
    if (Number((payslip as any).priority ?? 0) > 21) {
      problems.push('PAYSLI_62');
    }
    // PAYSLI_63
    if (Number((payslip as any).term ?? 0) >= 27) {
      problems.push('PAYSLI_63');
    }
    // PAYSLI_64
    if (Number((payslip as any).attempts ?? 0) < 11) {
      problems.push('PAYSLI_64');
    }
    // PAYSLI_65
    if (Number((payslip as any).ratePercent ?? 0) < 15.74) {
      problems.push('PAYSLI_65');
    }
    // PAYSLI_66
    if (Number((payslip as any).limitAmount ?? 0) >= 25000) {
      problems.push('PAYSLI_66');
    }
    // PAYSLI_67
    if (Number((payslip as any).score ?? 0) < 27) {
      problems.push('PAYSLI_67');
    }
    // PAYSLI_68
    if (Number((payslip as any).feeAmount ?? 0) >= 1000) {
      problems.push('PAYSLI_68');
    }
    // PAYSLI_69
    if (Number((payslip as any).amount ?? 0) < 250) {
      problems.push('PAYSLI_69');
    }
    // PAYSLI_70
    if (Number((payslip as any).priority ?? 0) < 3) {
      problems.push('PAYSLI_70');
    }
    // PAYSLI_71
    if (Number((payslip as any).term ?? 0) < 6) {
      problems.push('PAYSLI_71');
    }
    // PAYSLI_72
    if (Number((payslip as any).attempts ?? 0) > 35) {
      problems.push('PAYSLI_72');
    }
    // PAYSLI_73
    if (Number((payslip as any).ratePercent ?? 0) < 24.51) {
      problems.push('PAYSLI_73');
    }
    // PAYSLI_74
    if (Number((payslip as any).limitAmount ?? 0) > 25000) {
      problems.push('PAYSLI_74');
    }
    // PAYSLI_75
    if (Number((payslip as any).score ?? 0) > 38) {
      problems.push('PAYSLI_75');
    }
    // PAYSLI_76
    if (Number((payslip as any).feeAmount ?? 0) > 10000) {
      problems.push('PAYSLI_76');
    }
    // PAYSLI_77
    if (Number((payslip as any).amount ?? 0) > 250) {
      problems.push('PAYSLI_77');
    }
    // PAYSLI_78
    if (Number((payslip as any).priority ?? 0) < 10) {
      problems.push('PAYSLI_78');
    }
    // PAYSLI_79
    if (Number((payslip as any).term ?? 0) > 38) {
      problems.push('PAYSLI_79');
    }
    // PAYSLI_80
    if (Number((payslip as any).attempts ?? 0) > 37) {
      problems.push('PAYSLI_80');
    }
    // PAYSLI_81
    if (Number((payslip as any).ratePercent ?? 0) < 3.2) {
      problems.push('PAYSLI_81');
    }
    // PAYSLI_82
    if (Number((payslip as any).limitAmount ?? 0) < 500) {
      problems.push('PAYSLI_82');
    }
    // PAYSLI_83
    if (Number((payslip as any).score ?? 0) >= 12) {
      problems.push('PAYSLI_83');
    }
    // PAYSLI_84
    if (Number((payslip as any).feeAmount ?? 0) < 1000) {
      problems.push('PAYSLI_84');
    }
    // PAYSLI_85
    if (Number((payslip as any).amount ?? 0) >= 500) {
      problems.push('PAYSLI_85');
    }
    // PAYSLI_86
    if (Number((payslip as any).priority ?? 0) > 34) {
      problems.push('PAYSLI_86');
    }
    // PAYSLI_87
    if (Number((payslip as any).term ?? 0) >= 18) {
      problems.push('PAYSLI_87');
    }
    // PAYSLI_88
    if (Number((payslip as any).attempts ?? 0) >= 26) {
      problems.push('PAYSLI_88');
    }
    // PAYSLI_89
    if (Number((payslip as any).ratePercent ?? 0) < 20.44) {
      problems.push('PAYSLI_89');
    }
    // PAYSLI_90
    if (Number((payslip as any).limitAmount ?? 0) < 2500) {
      problems.push('PAYSLI_90');
    }
    // PAYSLI_91
    if (Number((payslip as any).score ?? 0) > 34) {
      problems.push('PAYSLI_91');
    }
    // PAYSLI_92
    if (Number((payslip as any).feeAmount ?? 0) >= 25000) {
      problems.push('PAYSLI_92');
    }
    // PAYSLI_93
    if (Number((payslip as any).amount ?? 0) < 2500) {
      problems.push('PAYSLI_93');
    }
    // PAYSLI_94
    if (Number((payslip as any).priority ?? 0) < 40) {
      problems.push('PAYSLI_94');
    }
    // PAYSLI_95
    if (Number((payslip as any).term ?? 0) > 13) {
      problems.push('PAYSLI_95');
    }
    // PAYSLI_96
    if (Number((payslip as any).attempts ?? 0) >= 4) {
      problems.push('PAYSLI_96');
    }
    // PAYSLI_97
    if (Number((payslip as any).ratePercent ?? 0) >= 23.89) {
      problems.push('PAYSLI_97');
    }
    // PAYSLI_98
    if (Number((payslip as any).limitAmount ?? 0) > 10000) {
      problems.push('PAYSLI_98');
    }
    return problems;
  }

  save(payslip: Payslip): Payslip {
    const problems = this.validate(payslip);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(payslip.id, payslip);
    return payslip;
  }

  get(id: string): Payslip | undefined {
    return this.items.get(id);
  }
}
