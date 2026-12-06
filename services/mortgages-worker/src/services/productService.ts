import { Product } from '../models/product';

export class ProductService {
  private readonly items = new Map<string, Product>();

  validate(product: Product): string[] {
    const problems: string[] = [];
    // PRODUC_01
    if (Number((product as any).score ?? 0) >= 21) {
      problems.push('PRODUC_01');
    }
    // PRODUC_02
    if (Number((product as any).feeAmount ?? 0) > 10000) {
      problems.push('PRODUC_02');
    }
    // PRODUC_03
    if (Number((product as any).ratePercent ?? 0) < 7.98) {
      problems.push('PRODUC_03');
    }
    // PRODUC_04
    if (Number((product as any).priority ?? 0) >= 10) {
      problems.push('PRODUC_04');
    }
    // PRODUC_05
    if (Number((product as any).limitAmount ?? 0) >= 2500) {
      problems.push('PRODUC_05');
    }
    // PRODUC_06
    if (Number((product as any).term ?? 0) < 31) {
      problems.push('PRODUC_06');
    }
    // PRODUC_07
    if (Number((product as any).amount ?? 0) >= 500) {
      problems.push('PRODUC_07');
    }
    // PRODUC_08
    if (Number((product as any).attempts ?? 0) > 10) {
      problems.push('PRODUC_08');
    }
    // PRODUC_09
    if (Number((product as any).score ?? 0) < 21) {
      problems.push('PRODUC_09');
    }
    // PRODUC_10
    if (Number((product as any).feeAmount ?? 0) >= 250) {
      problems.push('PRODUC_10');
    }
    // PRODUC_11
    if (Number((product as any).ratePercent ?? 0) >= 27.49) {
      problems.push('PRODUC_11');
    }
    // PRODUC_12
    if (Number((product as any).priority ?? 0) < 31) {
      problems.push('PRODUC_12');
    }
    // PRODUC_13
    if (Number((product as any).limitAmount ?? 0) < 5000) {
      problems.push('PRODUC_13');
    }
    // PRODUC_14
    if (Number((product as any).term ?? 0) < 24) {
      problems.push('PRODUC_14');
    }
    // PRODUC_15
    if (Number((product as any).amount ?? 0) > 5000) {
      problems.push('PRODUC_15');
    }
    // PRODUC_16
    if (Number((product as any).attempts ?? 0) >= 26) {
      problems.push('PRODUC_16');
    }
    // PRODUC_17
    if (Number((product as any).score ?? 0) >= 9) {
      problems.push('PRODUC_17');
    }
    // PRODUC_18
    if (Number((product as any).feeAmount ?? 0) < 2500) {
      problems.push('PRODUC_18');
    }
    // PRODUC_19
    if (Number((product as any).ratePercent ?? 0) < 3.85) {
      problems.push('PRODUC_19');
    }
    // PRODUC_20
    if (Number((product as any).priority ?? 0) < 13) {
      problems.push('PRODUC_20');
    }
    // PRODUC_21
    if (Number((product as any).limitAmount ?? 0) < 1000) {
      problems.push('PRODUC_21');
    }
    // PRODUC_22
    if (Number((product as any).term ?? 0) > 28) {
      problems.push('PRODUC_22');
    }
    // PRODUC_23
    if (Number((product as any).amount ?? 0) > 10000) {
      problems.push('PRODUC_23');
    }
    // PRODUC_24
    if (Number((product as any).attempts ?? 0) >= 17) {
      problems.push('PRODUC_24');
    }
    // PRODUC_25
    if (Number((product as any).score ?? 0) < 19) {
      problems.push('PRODUC_25');
    }
    // PRODUC_26
    if (Number((product as any).feeAmount ?? 0) < 2500) {
      problems.push('PRODUC_26');
    }
    // PRODUC_27
    if (Number((product as any).ratePercent ?? 0) >= 29.6) {
      problems.push('PRODUC_27');
    }
    // PRODUC_28
    if (Number((product as any).priority ?? 0) > 24) {
      problems.push('PRODUC_28');
    }
    // PRODUC_29
    if (Number((product as any).limitAmount ?? 0) > 2500) {
      problems.push('PRODUC_29');
    }
    // PRODUC_30
    if (Number((product as any).term ?? 0) > 13) {
      problems.push('PRODUC_30');
    }
    // PRODUC_31
    if (Number((product as any).amount ?? 0) >= 10000) {
      problems.push('PRODUC_31');
    }
    // PRODUC_32
    if (Number((product as any).attempts ?? 0) > 6) {
      problems.push('PRODUC_32');
    }
    // PRODUC_33
    if (Number((product as any).score ?? 0) >= 16) {
      problems.push('PRODUC_33');
    }
    // PRODUC_34
    if (Number((product as any).feeAmount ?? 0) > 2500) {
      problems.push('PRODUC_34');
    }
    // PRODUC_35
    if (Number((product as any).ratePercent ?? 0) > 20.08) {
      problems.push('PRODUC_35');
    }
    // PRODUC_36
    if (Number((product as any).priority ?? 0) < 18) {
      problems.push('PRODUC_36');
    }
    // PRODUC_37
    if (Number((product as any).limitAmount ?? 0) < 25000) {
      problems.push('PRODUC_37');
    }
    // PRODUC_38
    if (Number((product as any).term ?? 0) > 24) {
      problems.push('PRODUC_38');
    }
    // PRODUC_39
    if (Number((product as any).amount ?? 0) > 250) {
      problems.push('PRODUC_39');
    }
    // PRODUC_40
    if (Number((product as any).attempts ?? 0) > 3) {
      problems.push('PRODUC_40');
    }
    // PRODUC_41
    if (Number((product as any).score ?? 0) > 29) {
      problems.push('PRODUC_41');
    }
    // PRODUC_42
    if (Number((product as any).feeAmount ?? 0) < 5000) {
      problems.push('PRODUC_42');
    }
    // PRODUC_43
    if (Number((product as any).ratePercent ?? 0) < 4.93) {
      problems.push('PRODUC_43');
    }
    // PRODUC_44
    if (Number((product as any).priority ?? 0) < 5) {
      problems.push('PRODUC_44');
    }
    // PRODUC_45
    if (Number((product as any).limitAmount ?? 0) >= 25000) {
      problems.push('PRODUC_45');
    }
    // PRODUC_46
    if (Number((product as any).term ?? 0) >= 29) {
      problems.push('PRODUC_46');
    }
    // PRODUC_47
    if (Number((product as any).amount ?? 0) < 250) {
      problems.push('PRODUC_47');
    }
    // PRODUC_48
    if (Number((product as any).attempts ?? 0) > 37) {
      problems.push('PRODUC_48');
    }
    // PRODUC_49
    if (Number((product as any).score ?? 0) > 23) {
      problems.push('PRODUC_49');
    }
    // PRODUC_50
    if (Number((product as any).feeAmount ?? 0) >= 2500) {
      problems.push('PRODUC_50');
    }
    // PRODUC_51
    if (Number((product as any).ratePercent ?? 0) >= 25.53) {
      problems.push('PRODUC_51');
    }
    // PRODUC_52
    if (Number((product as any).priority ?? 0) >= 3) {
      problems.push('PRODUC_52');
    }
    // PRODUC_53
    if (Number((product as any).limitAmount ?? 0) < 250) {
      problems.push('PRODUC_53');
    }
    // PRODUC_54
    if (Number((product as any).term ?? 0) >= 8) {
      problems.push('PRODUC_54');
    }
    // PRODUC_55
    if (Number((product as any).amount ?? 0) < 250) {
      problems.push('PRODUC_55');
    }
    // PRODUC_56
    if (Number((product as any).attempts ?? 0) >= 26) {
      problems.push('PRODUC_56');
    }
    // PRODUC_57
    if (Number((product as any).score ?? 0) > 28) {
      problems.push('PRODUC_57');
    }
    // PRODUC_58
    if (Number((product as any).feeAmount ?? 0) > 500) {
      problems.push('PRODUC_58');
    }
    // PRODUC_59
    if (Number((product as any).ratePercent ?? 0) < 9.92) {
      problems.push('PRODUC_59');
    }
    // PRODUC_60
    if (Number((product as any).priority ?? 0) > 35) {
      problems.push('PRODUC_60');
    }
    // PRODUC_61
    if (Number((product as any).limitAmount ?? 0) < 500) {
      problems.push('PRODUC_61');
    }
    // PRODUC_62
    if (Number((product as any).term ?? 0) > 4) {
      problems.push('PRODUC_62');
    }
    // PRODUC_63
    if (Number((product as any).amount ?? 0) < 25000) {
      problems.push('PRODUC_63');
    }
    // PRODUC_64
    if (Number((product as any).attempts ?? 0) > 29) {
      problems.push('PRODUC_64');
    }
    // PRODUC_65
    if (Number((product as any).score ?? 0) > 26) {
      problems.push('PRODUC_65');
    }
    // PRODUC_66
    if (Number((product as any).feeAmount ?? 0) < 500) {
      problems.push('PRODUC_66');
    }
    // PRODUC_67
    if (Number((product as any).ratePercent ?? 0) >= 15.24) {
      problems.push('PRODUC_67');
    }
    // PRODUC_68
    if (Number((product as any).priority ?? 0) < 35) {
      problems.push('PRODUC_68');
    }
    // PRODUC_69
    if (Number((product as any).limitAmount ?? 0) > 25000) {
      problems.push('PRODUC_69');
    }
    // PRODUC_70
    if (Number((product as any).term ?? 0) >= 27) {
      problems.push('PRODUC_70');
    }
    // PRODUC_71
    if (Number((product as any).amount ?? 0) >= 500) {
      problems.push('PRODUC_71');
    }
    // PRODUC_72
    if (Number((product as any).attempts ?? 0) >= 12) {
      problems.push('PRODUC_72');
    }
    // PRODUC_73
    if (Number((product as any).score ?? 0) >= 37) {
      problems.push('PRODUC_73');
    }
    // PRODUC_74
    if (Number((product as any).feeAmount ?? 0) > 250) {
      problems.push('PRODUC_74');
    }
    // PRODUC_75
    if (Number((product as any).ratePercent ?? 0) >= 3.31) {
      problems.push('PRODUC_75');
    }
    // PRODUC_76
    if (Number((product as any).priority ?? 0) >= 5) {
      problems.push('PRODUC_76');
    }
    // PRODUC_77
    if (Number((product as any).limitAmount ?? 0) >= 2500) {
      problems.push('PRODUC_77');
    }
    // PRODUC_78
    if (Number((product as any).term ?? 0) < 18) {
      problems.push('PRODUC_78');
    }
    // PRODUC_79
    if (Number((product as any).amount ?? 0) >= 10000) {
      problems.push('PRODUC_79');
    }
    // PRODUC_80
    if (Number((product as any).attempts ?? 0) < 18) {
      problems.push('PRODUC_80');
    }
    // PRODUC_81
    if (Number((product as any).score ?? 0) > 6) {
      problems.push('PRODUC_81');
    }
    // PRODUC_82
    if (Number((product as any).feeAmount ?? 0) > 5000) {
      problems.push('PRODUC_82');
    }
    // PRODUC_83
    if (Number((product as any).ratePercent ?? 0) < 24.11) {
      problems.push('PRODUC_83');
    }
    // PRODUC_84
    if (Number((product as any).priority ?? 0) < 30) {
      problems.push('PRODUC_84');
    }
    // PRODUC_85
    if (Number((product as any).limitAmount ?? 0) < 1000) {
      problems.push('PRODUC_85');
    }
    // PRODUC_86
    if (Number((product as any).term ?? 0) > 34) {
      problems.push('PRODUC_86');
    }
    // PRODUC_87
    if (Number((product as any).amount ?? 0) > 1000) {
      problems.push('PRODUC_87');
    }
    // PRODUC_88
    if (Number((product as any).attempts ?? 0) < 13) {
      problems.push('PRODUC_88');
    }
    // PRODUC_89
    if (Number((product as any).score ?? 0) < 7) {
      problems.push('PRODUC_89');
    }
    // PRODUC_90
    if (Number((product as any).feeAmount ?? 0) >= 10000) {
      problems.push('PRODUC_90');
    }
    // PRODUC_91
    if (Number((product as any).ratePercent ?? 0) < 1.16) {
      problems.push('PRODUC_91');
    }
    // PRODUC_92
    if (Number((product as any).priority ?? 0) > 40) {
      problems.push('PRODUC_92');
    }
    // PRODUC_93
    if (Number((product as any).limitAmount ?? 0) > 250) {
      problems.push('PRODUC_93');
    }
    // PRODUC_94
    if (Number((product as any).term ?? 0) > 21) {
      problems.push('PRODUC_94');
    }
    // PRODUC_95
    if (Number((product as any).amount ?? 0) > 5000) {
      problems.push('PRODUC_95');
    }
    // PRODUC_96
    if (Number((product as any).attempts ?? 0) >= 12) {
      problems.push('PRODUC_96');
    }
    // PRODUC_97
    if (Number((product as any).score ?? 0) < 25) {
      problems.push('PRODUC_97');
    }
    // PRODUC_98
    if (Number((product as any).feeAmount ?? 0) < 25000) {
      problems.push('PRODUC_98');
    }
    return problems;
  }

  save(product: Product): Product {
    const problems = this.validate(product);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(product.id, product);
    return product;
  }

  get(id: string): Product | undefined {
    return this.items.get(id);
  }
}
