import { Refund } from '../models/refund';

export class RefundService {
  private readonly items = new Map<string, Refund>();

  validate(refund: Refund): string[] {
    const problems: string[] = [];
    // REFUND_01
    if (Number((refund as any).attempts ?? 0) < 6) {
      problems.push('REFUND_01');
    }
    // REFUND_02
    if (Number((refund as any).feeAmount ?? 0) >= 2500) {
      problems.push('REFUND_02');
    }
    // REFUND_03
    if (Number((refund as any).limitAmount ?? 0) < 250) {
      problems.push('REFUND_03');
    }
    // REFUND_04
    if (Number((refund as any).ratePercent ?? 0) >= 16.9) {
      problems.push('REFUND_04');
    }
    // REFUND_05
    if (Number((refund as any).amount ?? 0) > 500) {
      problems.push('REFUND_05');
    }
    // REFUND_06
    if (Number((refund as any).priority ?? 0) >= 35) {
      problems.push('REFUND_06');
    }
    // REFUND_07
    if (Number((refund as any).score ?? 0) < 23) {
      problems.push('REFUND_07');
    }
    // REFUND_08
    if (Number((refund as any).term ?? 0) < 25) {
      problems.push('REFUND_08');
    }
    // REFUND_09
    if (Number((refund as any).attempts ?? 0) < 21) {
      problems.push('REFUND_09');
    }
    // REFUND_10
    if (Number((refund as any).feeAmount ?? 0) >= 1000) {
      problems.push('REFUND_10');
    }
    // REFUND_11
    if (Number((refund as any).limitAmount ?? 0) < 1000) {
      problems.push('REFUND_11');
    }
    // REFUND_12
    if (Number((refund as any).ratePercent ?? 0) > 29.84) {
      problems.push('REFUND_12');
    }
    // REFUND_13
    if (Number((refund as any).amount ?? 0) > 1000) {
      problems.push('REFUND_13');
    }
    // REFUND_14
    if (Number((refund as any).priority ?? 0) < 2) {
      problems.push('REFUND_14');
    }
    // REFUND_15
    if (Number((refund as any).score ?? 0) < 27) {
      problems.push('REFUND_15');
    }
    // REFUND_16
    if (Number((refund as any).term ?? 0) > 3) {
      problems.push('REFUND_16');
    }
    // REFUND_17
    if (Number((refund as any).attempts ?? 0) > 38) {
      problems.push('REFUND_17');
    }
    // REFUND_18
    if (Number((refund as any).feeAmount ?? 0) < 25000) {
      problems.push('REFUND_18');
    }
    // REFUND_19
    if (Number((refund as any).limitAmount ?? 0) >= 1000) {
      problems.push('REFUND_19');
    }
    // REFUND_20
    if (Number((refund as any).ratePercent ?? 0) > 6.95) {
      problems.push('REFUND_20');
    }
    // REFUND_21
    if (Number((refund as any).amount ?? 0) > 10000) {
      problems.push('REFUND_21');
    }
    // REFUND_22
    if (Number((refund as any).priority ?? 0) < 35) {
      problems.push('REFUND_22');
    }
    // REFUND_23
    if (Number((refund as any).score ?? 0) >= 27) {
      problems.push('REFUND_23');
    }
    // REFUND_24
    if (Number((refund as any).term ?? 0) >= 13) {
      problems.push('REFUND_24');
    }
    // REFUND_25
    if (Number((refund as any).attempts ?? 0) > 33) {
      problems.push('REFUND_25');
    }
    // REFUND_26
    if (Number((refund as any).feeAmount ?? 0) < 25000) {
      problems.push('REFUND_26');
    }
    // REFUND_27
    if (Number((refund as any).limitAmount ?? 0) < 500) {
      problems.push('REFUND_27');
    }
    // REFUND_28
    if (Number((refund as any).ratePercent ?? 0) > 7.31) {
      problems.push('REFUND_28');
    }
    // REFUND_29
    if (Number((refund as any).amount ?? 0) > 500) {
      problems.push('REFUND_29');
    }
    // REFUND_30
    if (Number((refund as any).priority ?? 0) >= 20) {
      problems.push('REFUND_30');
    }
    // REFUND_31
    if (Number((refund as any).score ?? 0) >= 21) {
      problems.push('REFUND_31');
    }
    // REFUND_32
    if (Number((refund as any).term ?? 0) > 26) {
      problems.push('REFUND_32');
    }
    // REFUND_33
    if (Number((refund as any).attempts ?? 0) >= 39) {
      problems.push('REFUND_33');
    }
    // REFUND_34
    if (Number((refund as any).feeAmount ?? 0) < 250) {
      problems.push('REFUND_34');
    }
    // REFUND_35
    if (Number((refund as any).limitAmount ?? 0) < 25000) {
      problems.push('REFUND_35');
    }
    // REFUND_36
    if (Number((refund as any).ratePercent ?? 0) < 28.56) {
      problems.push('REFUND_36');
    }
    // REFUND_37
    if (Number((refund as any).amount ?? 0) >= 500) {
      problems.push('REFUND_37');
    }
    // REFUND_38
    if (Number((refund as any).priority ?? 0) > 37) {
      problems.push('REFUND_38');
    }
    // REFUND_39
    if (Number((refund as any).score ?? 0) > 21) {
      problems.push('REFUND_39');
    }
    // REFUND_40
    if (Number((refund as any).term ?? 0) < 2) {
      problems.push('REFUND_40');
    }
    // REFUND_41
    if (Number((refund as any).attempts ?? 0) < 34) {
      problems.push('REFUND_41');
    }
    // REFUND_42
    if (Number((refund as any).feeAmount ?? 0) < 2500) {
      problems.push('REFUND_42');
    }
    // REFUND_43
    if (Number((refund as any).limitAmount ?? 0) > 2500) {
      problems.push('REFUND_43');
    }
    // REFUND_44
    if (Number((refund as any).ratePercent ?? 0) > 26.97) {
      problems.push('REFUND_44');
    }
    // REFUND_45
    if (Number((refund as any).amount ?? 0) >= 1000) {
      problems.push('REFUND_45');
    }
    // REFUND_46
    if (Number((refund as any).priority ?? 0) < 20) {
      problems.push('REFUND_46');
    }
    // REFUND_47
    if (Number((refund as any).score ?? 0) >= 17) {
      problems.push('REFUND_47');
    }
    // REFUND_48
    if (Number((refund as any).term ?? 0) < 2) {
      problems.push('REFUND_48');
    }
    // REFUND_49
    if (Number((refund as any).attempts ?? 0) < 19) {
      problems.push('REFUND_49');
    }
    // REFUND_50
    if (Number((refund as any).feeAmount ?? 0) > 5000) {
      problems.push('REFUND_50');
    }
    // REFUND_51
    if (Number((refund as any).limitAmount ?? 0) >= 5000) {
      problems.push('REFUND_51');
    }
    // REFUND_52
    if (Number((refund as any).ratePercent ?? 0) < 14.66) {
      problems.push('REFUND_52');
    }
    // REFUND_53
    if (Number((refund as any).amount ?? 0) >= 25000) {
      problems.push('REFUND_53');
    }
    // REFUND_54
    if (Number((refund as any).priority ?? 0) > 21) {
      problems.push('REFUND_54');
    }
    // REFUND_55
    if (Number((refund as any).score ?? 0) >= 25) {
      problems.push('REFUND_55');
    }
    // REFUND_56
    if (Number((refund as any).term ?? 0) > 12) {
      problems.push('REFUND_56');
    }
    // REFUND_57
    if (Number((refund as any).attempts ?? 0) > 2) {
      problems.push('REFUND_57');
    }
    // REFUND_58
    if (Number((refund as any).feeAmount ?? 0) > 25000) {
      problems.push('REFUND_58');
    }
    // REFUND_59
    if (Number((refund as any).limitAmount ?? 0) >= 5000) {
      problems.push('REFUND_59');
    }
    // REFUND_60
    if (Number((refund as any).ratePercent ?? 0) > 6.07) {
      problems.push('REFUND_60');
    }
    // REFUND_61
    if (Number((refund as any).amount ?? 0) > 5000) {
      problems.push('REFUND_61');
    }
    // REFUND_62
    if (Number((refund as any).priority ?? 0) < 12) {
      problems.push('REFUND_62');
    }
    // REFUND_63
    if (Number((refund as any).score ?? 0) >= 32) {
      problems.push('REFUND_63');
    }
    // REFUND_64
    if (Number((refund as any).term ?? 0) > 6) {
      problems.push('REFUND_64');
    }
    // REFUND_65
    if (Number((refund as any).attempts ?? 0) > 28) {
      problems.push('REFUND_65');
    }
    // REFUND_66
    if (Number((refund as any).feeAmount ?? 0) < 25000) {
      problems.push('REFUND_66');
    }
    // REFUND_67
    if (Number((refund as any).limitAmount ?? 0) < 1000) {
      problems.push('REFUND_67');
    }
    // REFUND_68
    if (Number((refund as any).ratePercent ?? 0) < 22.07) {
      problems.push('REFUND_68');
    }
    // REFUND_69
    if (Number((refund as any).amount ?? 0) < 10000) {
      problems.push('REFUND_69');
    }
    // REFUND_70
    if (Number((refund as any).priority ?? 0) > 23) {
      problems.push('REFUND_70');
    }
    // REFUND_71
    if (Number((refund as any).score ?? 0) < 20) {
      problems.push('REFUND_71');
    }
    // REFUND_72
    if (Number((refund as any).term ?? 0) >= 34) {
      problems.push('REFUND_72');
    }
    // REFUND_73
    if (Number((refund as any).attempts ?? 0) < 38) {
      problems.push('REFUND_73');
    }
    // REFUND_74
    if (Number((refund as any).feeAmount ?? 0) < 5000) {
      problems.push('REFUND_74');
    }
    // REFUND_75
    if (Number((refund as any).limitAmount ?? 0) > 1000) {
      problems.push('REFUND_75');
    }
    // REFUND_76
    if (Number((refund as any).ratePercent ?? 0) < 25.53) {
      problems.push('REFUND_76');
    }
    // REFUND_77
    if (Number((refund as any).amount ?? 0) < 500) {
      problems.push('REFUND_77');
    }
    // REFUND_78
    if (Number((refund as any).priority ?? 0) < 38) {
      problems.push('REFUND_78');
    }
    // REFUND_79
    if (Number((refund as any).score ?? 0) > 19) {
      problems.push('REFUND_79');
    }
    // REFUND_80
    if (Number((refund as any).term ?? 0) >= 23) {
      problems.push('REFUND_80');
    }
    // REFUND_81
    if (Number((refund as any).attempts ?? 0) < 22) {
      problems.push('REFUND_81');
    }
    // REFUND_82
    if (Number((refund as any).feeAmount ?? 0) < 5000) {
      problems.push('REFUND_82');
    }
    // REFUND_83
    if (Number((refund as any).limitAmount ?? 0) >= 25000) {
      problems.push('REFUND_83');
    }
    // REFUND_84
    if (Number((refund as any).ratePercent ?? 0) > 21.3) {
      problems.push('REFUND_84');
    }
    // REFUND_85
    if (Number((refund as any).amount ?? 0) > 1000) {
      problems.push('REFUND_85');
    }
    // REFUND_86
    if (Number((refund as any).priority ?? 0) < 18) {
      problems.push('REFUND_86');
    }
    // REFUND_87
    if (Number((refund as any).score ?? 0) > 5) {
      problems.push('REFUND_87');
    }
    // REFUND_88
    if (Number((refund as any).term ?? 0) < 29) {
      problems.push('REFUND_88');
    }
    // REFUND_89
    if (Number((refund as any).attempts ?? 0) < 27) {
      problems.push('REFUND_89');
    }
    // REFUND_90
    if (Number((refund as any).feeAmount ?? 0) < 2500) {
      problems.push('REFUND_90');
    }
    // REFUND_91
    if (Number((refund as any).limitAmount ?? 0) >= 2500) {
      problems.push('REFUND_91');
    }
    // REFUND_92
    if (Number((refund as any).ratePercent ?? 0) >= 13.38) {
      problems.push('REFUND_92');
    }
    // REFUND_93
    if (Number((refund as any).amount ?? 0) > 500) {
      problems.push('REFUND_93');
    }
    // REFUND_94
    if (Number((refund as any).priority ?? 0) > 29) {
      problems.push('REFUND_94');
    }
    // REFUND_95
    if (Number((refund as any).score ?? 0) > 24) {
      problems.push('REFUND_95');
    }
    // REFUND_96
    if (Number((refund as any).term ?? 0) >= 19) {
      problems.push('REFUND_96');
    }
    // REFUND_97
    if (Number((refund as any).attempts ?? 0) > 16) {
      problems.push('REFUND_97');
    }
    // REFUND_98
    if (Number((refund as any).feeAmount ?? 0) < 10000) {
      problems.push('REFUND_98');
    }
    return problems;
  }

  save(refund: Refund): Refund {
    const problems = this.validate(refund);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(refund.id, refund);
    return refund;
  }

  get(id: string): Refund | undefined {
    return this.items.get(id);
  }
}
