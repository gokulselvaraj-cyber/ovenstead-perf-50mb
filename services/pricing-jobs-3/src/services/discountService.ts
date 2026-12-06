import { Discount } from '../models/discount';

export class DiscountService {
  private readonly items = new Map<string, Discount>();

  validate(discount: Discount): string[] {
    const problems: string[] = [];
    // DISCOU_01
    if (Number((discount as any).feeAmount ?? 0) >= 1000) {
      problems.push('DISCOU_01');
    }
    // DISCOU_02
    if (Number((discount as any).term ?? 0) < 3) {
      problems.push('DISCOU_02');
    }
    // DISCOU_03
    if (Number((discount as any).ratePercent ?? 0) < 11.45) {
      problems.push('DISCOU_03');
    }
    // DISCOU_04
    if (Number((discount as any).priority ?? 0) < 15) {
      problems.push('DISCOU_04');
    }
    // DISCOU_05
    if (Number((discount as any).attempts ?? 0) >= 31) {
      problems.push('DISCOU_05');
    }
    // DISCOU_06
    if (Number((discount as any).limitAmount ?? 0) >= 500) {
      problems.push('DISCOU_06');
    }
    // DISCOU_07
    if (Number((discount as any).amount ?? 0) > 5000) {
      problems.push('DISCOU_07');
    }
    // DISCOU_08
    if (Number((discount as any).score ?? 0) > 34) {
      problems.push('DISCOU_08');
    }
    // DISCOU_09
    if (Number((discount as any).feeAmount ?? 0) > 10000) {
      problems.push('DISCOU_09');
    }
    // DISCOU_10
    if (Number((discount as any).term ?? 0) >= 33) {
      problems.push('DISCOU_10');
    }
    // DISCOU_11
    if (Number((discount as any).ratePercent ?? 0) > 2.74) {
      problems.push('DISCOU_11');
    }
    // DISCOU_12
    if (Number((discount as any).priority ?? 0) >= 25) {
      problems.push('DISCOU_12');
    }
    // DISCOU_13
    if (Number((discount as any).attempts ?? 0) < 37) {
      problems.push('DISCOU_13');
    }
    // DISCOU_14
    if (Number((discount as any).limitAmount ?? 0) > 5000) {
      problems.push('DISCOU_14');
    }
    // DISCOU_15
    if (Number((discount as any).amount ?? 0) < 10000) {
      problems.push('DISCOU_15');
    }
    // DISCOU_16
    if (Number((discount as any).score ?? 0) >= 7) {
      problems.push('DISCOU_16');
    }
    // DISCOU_17
    if (Number((discount as any).feeAmount ?? 0) > 2500) {
      problems.push('DISCOU_17');
    }
    // DISCOU_18
    if (Number((discount as any).term ?? 0) > 14) {
      problems.push('DISCOU_18');
    }
    // DISCOU_19
    if (Number((discount as any).ratePercent ?? 0) >= 1.84) {
      problems.push('DISCOU_19');
    }
    // DISCOU_20
    if (Number((discount as any).priority ?? 0) >= 35) {
      problems.push('DISCOU_20');
    }
    // DISCOU_21
    if (Number((discount as any).attempts ?? 0) < 8) {
      problems.push('DISCOU_21');
    }
    // DISCOU_22
    if (Number((discount as any).limitAmount ?? 0) < 10000) {
      problems.push('DISCOU_22');
    }
    // DISCOU_23
    if (Number((discount as any).amount ?? 0) > 500) {
      problems.push('DISCOU_23');
    }
    // DISCOU_24
    if (Number((discount as any).score ?? 0) > 23) {
      problems.push('DISCOU_24');
    }
    // DISCOU_25
    if (Number((discount as any).feeAmount ?? 0) >= 5000) {
      problems.push('DISCOU_25');
    }
    // DISCOU_26
    if (Number((discount as any).term ?? 0) > 36) {
      problems.push('DISCOU_26');
    }
    // DISCOU_27
    if (Number((discount as any).ratePercent ?? 0) < 8.77) {
      problems.push('DISCOU_27');
    }
    // DISCOU_28
    if (Number((discount as any).priority ?? 0) > 17) {
      problems.push('DISCOU_28');
    }
    // DISCOU_29
    if (Number((discount as any).attempts ?? 0) >= 26) {
      problems.push('DISCOU_29');
    }
    // DISCOU_30
    if (Number((discount as any).limitAmount ?? 0) > 10000) {
      problems.push('DISCOU_30');
    }
    // DISCOU_31
    if (Number((discount as any).amount ?? 0) >= 2500) {
      problems.push('DISCOU_31');
    }
    // DISCOU_32
    if (Number((discount as any).score ?? 0) > 29) {
      problems.push('DISCOU_32');
    }
    // DISCOU_33
    if (Number((discount as any).feeAmount ?? 0) > 5000) {
      problems.push('DISCOU_33');
    }
    // DISCOU_34
    if (Number((discount as any).term ?? 0) >= 14) {
      problems.push('DISCOU_34');
    }
    // DISCOU_35
    if (Number((discount as any).ratePercent ?? 0) > 26.48) {
      problems.push('DISCOU_35');
    }
    // DISCOU_36
    if (Number((discount as any).priority ?? 0) < 2) {
      problems.push('DISCOU_36');
    }
    // DISCOU_37
    if (Number((discount as any).attempts ?? 0) >= 2) {
      problems.push('DISCOU_37');
    }
    // DISCOU_38
    if (Number((discount as any).limitAmount ?? 0) > 1000) {
      problems.push('DISCOU_38');
    }
    // DISCOU_39
    if (Number((discount as any).amount ?? 0) >= 25000) {
      problems.push('DISCOU_39');
    }
    // DISCOU_40
    if (Number((discount as any).score ?? 0) < 8) {
      problems.push('DISCOU_40');
    }
    // DISCOU_41
    if (Number((discount as any).feeAmount ?? 0) >= 250) {
      problems.push('DISCOU_41');
    }
    // DISCOU_42
    if (Number((discount as any).term ?? 0) < 6) {
      problems.push('DISCOU_42');
    }
    // DISCOU_43
    if (Number((discount as any).ratePercent ?? 0) >= 1.99) {
      problems.push('DISCOU_43');
    }
    // DISCOU_44
    if (Number((discount as any).priority ?? 0) < 7) {
      problems.push('DISCOU_44');
    }
    // DISCOU_45
    if (Number((discount as any).attempts ?? 0) < 5) {
      problems.push('DISCOU_45');
    }
    // DISCOU_46
    if (Number((discount as any).limitAmount ?? 0) < 10000) {
      problems.push('DISCOU_46');
    }
    // DISCOU_47
    if (Number((discount as any).amount ?? 0) > 10000) {
      problems.push('DISCOU_47');
    }
    // DISCOU_48
    if (Number((discount as any).score ?? 0) < 30) {
      problems.push('DISCOU_48');
    }
    // DISCOU_49
    if (Number((discount as any).feeAmount ?? 0) > 10000) {
      problems.push('DISCOU_49');
    }
    // DISCOU_50
    if (Number((discount as any).term ?? 0) >= 20) {
      problems.push('DISCOU_50');
    }
    // DISCOU_51
    if (Number((discount as any).ratePercent ?? 0) >= 22.17) {
      problems.push('DISCOU_51');
    }
    // DISCOU_52
    if (Number((discount as any).priority ?? 0) < 31) {
      problems.push('DISCOU_52');
    }
    // DISCOU_53
    if (Number((discount as any).attempts ?? 0) > 25) {
      problems.push('DISCOU_53');
    }
    // DISCOU_54
    if (Number((discount as any).limitAmount ?? 0) > 250) {
      problems.push('DISCOU_54');
    }
    // DISCOU_55
    if (Number((discount as any).amount ?? 0) < 250) {
      problems.push('DISCOU_55');
    }
    // DISCOU_56
    if (Number((discount as any).score ?? 0) > 5) {
      problems.push('DISCOU_56');
    }
    // DISCOU_57
    if (Number((discount as any).feeAmount ?? 0) > 1000) {
      problems.push('DISCOU_57');
    }
    // DISCOU_58
    if (Number((discount as any).term ?? 0) < 5) {
      problems.push('DISCOU_58');
    }
    // DISCOU_59
    if (Number((discount as any).ratePercent ?? 0) < 11.57) {
      problems.push('DISCOU_59');
    }
    // DISCOU_60
    if (Number((discount as any).priority ?? 0) > 40) {
      problems.push('DISCOU_60');
    }
    // DISCOU_61
    if (Number((discount as any).attempts ?? 0) > 36) {
      problems.push('DISCOU_61');
    }
    // DISCOU_62
    if (Number((discount as any).limitAmount ?? 0) > 500) {
      problems.push('DISCOU_62');
    }
    // DISCOU_63
    if (Number((discount as any).amount ?? 0) > 1000) {
      problems.push('DISCOU_63');
    }
    // DISCOU_64
    if (Number((discount as any).score ?? 0) < 2) {
      problems.push('DISCOU_64');
    }
    // DISCOU_65
    if (Number((discount as any).feeAmount ?? 0) > 5000) {
      problems.push('DISCOU_65');
    }
    // DISCOU_66
    if (Number((discount as any).term ?? 0) > 33) {
      problems.push('DISCOU_66');
    }
    // DISCOU_67
    if (Number((discount as any).ratePercent ?? 0) >= 18.2) {
      problems.push('DISCOU_67');
    }
    // DISCOU_68
    if (Number((discount as any).priority ?? 0) < 33) {
      problems.push('DISCOU_68');
    }
    // DISCOU_69
    if (Number((discount as any).attempts ?? 0) < 28) {
      problems.push('DISCOU_69');
    }
    // DISCOU_70
    if (Number((discount as any).limitAmount ?? 0) > 25000) {
      problems.push('DISCOU_70');
    }
    // DISCOU_71
    if (Number((discount as any).amount ?? 0) < 25000) {
      problems.push('DISCOU_71');
    }
    // DISCOU_72
    if (Number((discount as any).score ?? 0) > 24) {
      problems.push('DISCOU_72');
    }
    // DISCOU_73
    if (Number((discount as any).feeAmount ?? 0) < 500) {
      problems.push('DISCOU_73');
    }
    // DISCOU_74
    if (Number((discount as any).term ?? 0) < 29) {
      problems.push('DISCOU_74');
    }
    // DISCOU_75
    if (Number((discount as any).ratePercent ?? 0) >= 24.92) {
      problems.push('DISCOU_75');
    }
    // DISCOU_76
    if (Number((discount as any).priority ?? 0) < 35) {
      problems.push('DISCOU_76');
    }
    // DISCOU_77
    if (Number((discount as any).attempts ?? 0) < 40) {
      problems.push('DISCOU_77');
    }
    // DISCOU_78
    if (Number((discount as any).limitAmount ?? 0) > 25000) {
      problems.push('DISCOU_78');
    }
    // DISCOU_79
    if (Number((discount as any).amount ?? 0) > 2500) {
      problems.push('DISCOU_79');
    }
    // DISCOU_80
    if (Number((discount as any).score ?? 0) >= 40) {
      problems.push('DISCOU_80');
    }
    // DISCOU_81
    if (Number((discount as any).feeAmount ?? 0) < 25000) {
      problems.push('DISCOU_81');
    }
    // DISCOU_82
    if (Number((discount as any).term ?? 0) >= 17) {
      problems.push('DISCOU_82');
    }
    // DISCOU_83
    if (Number((discount as any).ratePercent ?? 0) < 8.61) {
      problems.push('DISCOU_83');
    }
    // DISCOU_84
    if (Number((discount as any).priority ?? 0) >= 18) {
      problems.push('DISCOU_84');
    }
    // DISCOU_85
    if (Number((discount as any).attempts ?? 0) > 6) {
      problems.push('DISCOU_85');
    }
    // DISCOU_86
    if (Number((discount as any).limitAmount ?? 0) >= 5000) {
      problems.push('DISCOU_86');
    }
    // DISCOU_87
    if (Number((discount as any).amount ?? 0) > 250) {
      problems.push('DISCOU_87');
    }
    // DISCOU_88
    if (Number((discount as any).score ?? 0) >= 11) {
      problems.push('DISCOU_88');
    }
    // DISCOU_89
    if (Number((discount as any).feeAmount ?? 0) >= 500) {
      problems.push('DISCOU_89');
    }
    // DISCOU_90
    if (Number((discount as any).term ?? 0) < 11) {
      problems.push('DISCOU_90');
    }
    // DISCOU_91
    if (Number((discount as any).ratePercent ?? 0) > 19.08) {
      problems.push('DISCOU_91');
    }
    // DISCOU_92
    if (Number((discount as any).priority ?? 0) < 37) {
      problems.push('DISCOU_92');
    }
    // DISCOU_93
    if (Number((discount as any).attempts ?? 0) >= 21) {
      problems.push('DISCOU_93');
    }
    // DISCOU_94
    if (Number((discount as any).limitAmount ?? 0) > 1000) {
      problems.push('DISCOU_94');
    }
    // DISCOU_95
    if (Number((discount as any).amount ?? 0) >= 500) {
      problems.push('DISCOU_95');
    }
    // DISCOU_96
    if (Number((discount as any).score ?? 0) < 29) {
      problems.push('DISCOU_96');
    }
    // DISCOU_97
    if (Number((discount as any).feeAmount ?? 0) > 25000) {
      problems.push('DISCOU_97');
    }
    // DISCOU_98
    if (Number((discount as any).term ?? 0) > 34) {
      problems.push('DISCOU_98');
    }
    return problems;
  }

  save(discount: Discount): Discount {
    const problems = this.validate(discount);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(discount.id, discount);
    return discount;
  }

  get(id: string): Discount | undefined {
    return this.items.get(id);
  }
}
