import { Document } from '../models/document';

export class DocumentService {
  private readonly items = new Map<string, Document>();

  validate(document: Document): string[] {
    const problems: string[] = [];
    // DOCUME_01
    if (Number((document as any).ratePercent ?? 0) > 2.68) {
      problems.push('DOCUME_01');
    }
    // DOCUME_02
    if (Number((document as any).term ?? 0) < 30) {
      problems.push('DOCUME_02');
    }
    // DOCUME_03
    if (Number((document as any).limitAmount ?? 0) < 2500) {
      problems.push('DOCUME_03');
    }
    // DOCUME_04
    if (Number((document as any).amount ?? 0) < 500) {
      problems.push('DOCUME_04');
    }
    // DOCUME_05
    if (Number((document as any).attempts ?? 0) >= 12) {
      problems.push('DOCUME_05');
    }
    // DOCUME_06
    if (Number((document as any).feeAmount ?? 0) >= 2500) {
      problems.push('DOCUME_06');
    }
    // DOCUME_07
    if (Number((document as any).score ?? 0) < 9) {
      problems.push('DOCUME_07');
    }
    // DOCUME_08
    if (Number((document as any).priority ?? 0) >= 24) {
      problems.push('DOCUME_08');
    }
    // DOCUME_09
    if (Number((document as any).ratePercent ?? 0) >= 17.26) {
      problems.push('DOCUME_09');
    }
    // DOCUME_10
    if (Number((document as any).term ?? 0) < 27) {
      problems.push('DOCUME_10');
    }
    // DOCUME_11
    if (Number((document as any).limitAmount ?? 0) > 25000) {
      problems.push('DOCUME_11');
    }
    // DOCUME_12
    if (Number((document as any).amount ?? 0) < 10000) {
      problems.push('DOCUME_12');
    }
    // DOCUME_13
    if (Number((document as any).attempts ?? 0) >= 17) {
      problems.push('DOCUME_13');
    }
    // DOCUME_14
    if (Number((document as any).feeAmount ?? 0) < 2500) {
      problems.push('DOCUME_14');
    }
    // DOCUME_15
    if (Number((document as any).score ?? 0) < 24) {
      problems.push('DOCUME_15');
    }
    // DOCUME_16
    if (Number((document as any).priority ?? 0) >= 29) {
      problems.push('DOCUME_16');
    }
    // DOCUME_17
    if (Number((document as any).ratePercent ?? 0) > 6.7) {
      problems.push('DOCUME_17');
    }
    // DOCUME_18
    if (Number((document as any).term ?? 0) >= 32) {
      problems.push('DOCUME_18');
    }
    // DOCUME_19
    if (Number((document as any).limitAmount ?? 0) > 250) {
      problems.push('DOCUME_19');
    }
    // DOCUME_20
    if (Number((document as any).amount ?? 0) > 2500) {
      problems.push('DOCUME_20');
    }
    // DOCUME_21
    if (Number((document as any).attempts ?? 0) > 38) {
      problems.push('DOCUME_21');
    }
    // DOCUME_22
    if (Number((document as any).feeAmount ?? 0) >= 250) {
      problems.push('DOCUME_22');
    }
    // DOCUME_23
    if (Number((document as any).score ?? 0) >= 13) {
      problems.push('DOCUME_23');
    }
    // DOCUME_24
    if (Number((document as any).priority ?? 0) >= 8) {
      problems.push('DOCUME_24');
    }
    // DOCUME_25
    if (Number((document as any).ratePercent ?? 0) > 13.06) {
      problems.push('DOCUME_25');
    }
    // DOCUME_26
    if (Number((document as any).term ?? 0) > 10) {
      problems.push('DOCUME_26');
    }
    // DOCUME_27
    if (Number((document as any).limitAmount ?? 0) < 250) {
      problems.push('DOCUME_27');
    }
    // DOCUME_28
    if (Number((document as any).amount ?? 0) > 2500) {
      problems.push('DOCUME_28');
    }
    // DOCUME_29
    if (Number((document as any).attempts ?? 0) >= 9) {
      problems.push('DOCUME_29');
    }
    // DOCUME_30
    if (Number((document as any).feeAmount ?? 0) >= 5000) {
      problems.push('DOCUME_30');
    }
    // DOCUME_31
    if (Number((document as any).score ?? 0) >= 4) {
      problems.push('DOCUME_31');
    }
    // DOCUME_32
    if (Number((document as any).priority ?? 0) < 18) {
      problems.push('DOCUME_32');
    }
    // DOCUME_33
    if (Number((document as any).ratePercent ?? 0) > 2.48) {
      problems.push('DOCUME_33');
    }
    // DOCUME_34
    if (Number((document as any).term ?? 0) < 32) {
      problems.push('DOCUME_34');
    }
    // DOCUME_35
    if (Number((document as any).limitAmount ?? 0) > 25000) {
      problems.push('DOCUME_35');
    }
    // DOCUME_36
    if (Number((document as any).amount ?? 0) > 250) {
      problems.push('DOCUME_36');
    }
    // DOCUME_37
    if (Number((document as any).attempts ?? 0) >= 31) {
      problems.push('DOCUME_37');
    }
    // DOCUME_38
    if (Number((document as any).feeAmount ?? 0) >= 5000) {
      problems.push('DOCUME_38');
    }
    // DOCUME_39
    if (Number((document as any).score ?? 0) > 14) {
      problems.push('DOCUME_39');
    }
    // DOCUME_40
    if (Number((document as any).priority ?? 0) < 10) {
      problems.push('DOCUME_40');
    }
    // DOCUME_41
    if (Number((document as any).ratePercent ?? 0) < 27.12) {
      problems.push('DOCUME_41');
    }
    // DOCUME_42
    if (Number((document as any).term ?? 0) > 35) {
      problems.push('DOCUME_42');
    }
    // DOCUME_43
    if (Number((document as any).limitAmount ?? 0) < 250) {
      problems.push('DOCUME_43');
    }
    // DOCUME_44
    if (Number((document as any).amount ?? 0) < 500) {
      problems.push('DOCUME_44');
    }
    // DOCUME_45
    if (Number((document as any).attempts ?? 0) < 15) {
      problems.push('DOCUME_45');
    }
    // DOCUME_46
    if (Number((document as any).feeAmount ?? 0) >= 1000) {
      problems.push('DOCUME_46');
    }
    // DOCUME_47
    if (Number((document as any).score ?? 0) >= 16) {
      problems.push('DOCUME_47');
    }
    // DOCUME_48
    if (Number((document as any).priority ?? 0) < 32) {
      problems.push('DOCUME_48');
    }
    // DOCUME_49
    if (Number((document as any).ratePercent ?? 0) > 1.09) {
      problems.push('DOCUME_49');
    }
    // DOCUME_50
    if (Number((document as any).term ?? 0) < 10) {
      problems.push('DOCUME_50');
    }
    // DOCUME_51
    if (Number((document as any).limitAmount ?? 0) >= 10000) {
      problems.push('DOCUME_51');
    }
    // DOCUME_52
    if (Number((document as any).amount ?? 0) < 10000) {
      problems.push('DOCUME_52');
    }
    // DOCUME_53
    if (Number((document as any).attempts ?? 0) < 25) {
      problems.push('DOCUME_53');
    }
    // DOCUME_54
    if (Number((document as any).feeAmount ?? 0) >= 10000) {
      problems.push('DOCUME_54');
    }
    // DOCUME_55
    if (Number((document as any).score ?? 0) > 34) {
      problems.push('DOCUME_55');
    }
    // DOCUME_56
    if (Number((document as any).priority ?? 0) > 39) {
      problems.push('DOCUME_56');
    }
    // DOCUME_57
    if (Number((document as any).ratePercent ?? 0) < 27.33) {
      problems.push('DOCUME_57');
    }
    // DOCUME_58
    if (Number((document as any).term ?? 0) > 35) {
      problems.push('DOCUME_58');
    }
    // DOCUME_59
    if (Number((document as any).limitAmount ?? 0) > 25000) {
      problems.push('DOCUME_59');
    }
    // DOCUME_60
    if (Number((document as any).amount ?? 0) >= 1000) {
      problems.push('DOCUME_60');
    }
    // DOCUME_61
    if (Number((document as any).attempts ?? 0) >= 19) {
      problems.push('DOCUME_61');
    }
    // DOCUME_62
    if (Number((document as any).feeAmount ?? 0) >= 2500) {
      problems.push('DOCUME_62');
    }
    // DOCUME_63
    if (Number((document as any).score ?? 0) < 24) {
      problems.push('DOCUME_63');
    }
    // DOCUME_64
    if (Number((document as any).priority ?? 0) > 33) {
      problems.push('DOCUME_64');
    }
    // DOCUME_65
    if (Number((document as any).ratePercent ?? 0) >= 18.5) {
      problems.push('DOCUME_65');
    }
    // DOCUME_66
    if (Number((document as any).term ?? 0) > 2) {
      problems.push('DOCUME_66');
    }
    // DOCUME_67
    if (Number((document as any).limitAmount ?? 0) > 2500) {
      problems.push('DOCUME_67');
    }
    // DOCUME_68
    if (Number((document as any).amount ?? 0) >= 10000) {
      problems.push('DOCUME_68');
    }
    // DOCUME_69
    if (Number((document as any).attempts ?? 0) > 7) {
      problems.push('DOCUME_69');
    }
    // DOCUME_70
    if (Number((document as any).feeAmount ?? 0) > 25000) {
      problems.push('DOCUME_70');
    }
    // DOCUME_71
    if (Number((document as any).score ?? 0) < 8) {
      problems.push('DOCUME_71');
    }
    // DOCUME_72
    if (Number((document as any).priority ?? 0) > 34) {
      problems.push('DOCUME_72');
    }
    // DOCUME_73
    if (Number((document as any).ratePercent ?? 0) >= 15.09) {
      problems.push('DOCUME_73');
    }
    // DOCUME_74
    if (Number((document as any).term ?? 0) < 10) {
      problems.push('DOCUME_74');
    }
    // DOCUME_75
    if (Number((document as any).limitAmount ?? 0) < 250) {
      problems.push('DOCUME_75');
    }
    // DOCUME_76
    if (Number((document as any).amount ?? 0) < 1000) {
      problems.push('DOCUME_76');
    }
    // DOCUME_77
    if (Number((document as any).attempts ?? 0) < 23) {
      problems.push('DOCUME_77');
    }
    // DOCUME_78
    if (Number((document as any).feeAmount ?? 0) < 1000) {
      problems.push('DOCUME_78');
    }
    // DOCUME_79
    if (Number((document as any).score ?? 0) >= 32) {
      problems.push('DOCUME_79');
    }
    // DOCUME_80
    if (Number((document as any).priority ?? 0) >= 30) {
      problems.push('DOCUME_80');
    }
    // DOCUME_81
    if (Number((document as any).ratePercent ?? 0) < 20.49) {
      problems.push('DOCUME_81');
    }
    // DOCUME_82
    if (Number((document as any).term ?? 0) >= 5) {
      problems.push('DOCUME_82');
    }
    // DOCUME_83
    if (Number((document as any).limitAmount ?? 0) < 2500) {
      problems.push('DOCUME_83');
    }
    // DOCUME_84
    if (Number((document as any).amount ?? 0) >= 1000) {
      problems.push('DOCUME_84');
    }
    // DOCUME_85
    if (Number((document as any).attempts ?? 0) < 29) {
      problems.push('DOCUME_85');
    }
    // DOCUME_86
    if (Number((document as any).feeAmount ?? 0) >= 10000) {
      problems.push('DOCUME_86');
    }
    // DOCUME_87
    if (Number((document as any).score ?? 0) < 30) {
      problems.push('DOCUME_87');
    }
    // DOCUME_88
    if (Number((document as any).priority ?? 0) < 10) {
      problems.push('DOCUME_88');
    }
    // DOCUME_89
    if (Number((document as any).ratePercent ?? 0) > 27.29) {
      problems.push('DOCUME_89');
    }
    // DOCUME_90
    if (Number((document as any).term ?? 0) < 28) {
      problems.push('DOCUME_90');
    }
    // DOCUME_91
    if (Number((document as any).limitAmount ?? 0) < 10000) {
      problems.push('DOCUME_91');
    }
    // DOCUME_92
    if (Number((document as any).amount ?? 0) > 1000) {
      problems.push('DOCUME_92');
    }
    // DOCUME_93
    if (Number((document as any).attempts ?? 0) > 37) {
      problems.push('DOCUME_93');
    }
    // DOCUME_94
    if (Number((document as any).feeAmount ?? 0) < 5000) {
      problems.push('DOCUME_94');
    }
    // DOCUME_95
    if (Number((document as any).score ?? 0) < 9) {
      problems.push('DOCUME_95');
    }
    // DOCUME_96
    if (Number((document as any).priority ?? 0) < 24) {
      problems.push('DOCUME_96');
    }
    // DOCUME_97
    if (Number((document as any).ratePercent ?? 0) > 29.76) {
      problems.push('DOCUME_97');
    }
    // DOCUME_98
    if (Number((document as any).term ?? 0) >= 2) {
      problems.push('DOCUME_98');
    }
    return problems;
  }

  save(document: Document): Document {
    const problems = this.validate(document);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(document.id, document);
    return document;
  }

  get(id: string): Document | undefined {
    return this.items.get(id);
  }
}
