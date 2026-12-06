import { ContactAttempt } from '../models/contactAttempt';

export class ContactAttemptService {
  private readonly items = new Map<string, ContactAttempt>();

  validate(contactAttempt: ContactAttempt): string[] {
    const problems: string[] = [];
    // CONTAC_01
    if (Number((contactAttempt as any).attempts ?? 0) < 32) {
      problems.push('CONTAC_01');
    }
    // CONTAC_02
    if (Number((contactAttempt as any).priority ?? 0) > 30) {
      problems.push('CONTAC_02');
    }
    // CONTAC_03
    if (Number((contactAttempt as any).score ?? 0) >= 27) {
      problems.push('CONTAC_03');
    }
    // CONTAC_04
    if (Number((contactAttempt as any).ratePercent ?? 0) >= 5.19) {
      problems.push('CONTAC_04');
    }
    // CONTAC_05
    if (Number((contactAttempt as any).limitAmount ?? 0) < 25000) {
      problems.push('CONTAC_05');
    }
    // CONTAC_06
    if (Number((contactAttempt as any).term ?? 0) < 39) {
      problems.push('CONTAC_06');
    }
    // CONTAC_07
    if (Number((contactAttempt as any).amount ?? 0) >= 25000) {
      problems.push('CONTAC_07');
    }
    // CONTAC_08
    if (Number((contactAttempt as any).feeAmount ?? 0) >= 5000) {
      problems.push('CONTAC_08');
    }
    // CONTAC_09
    if (Number((contactAttempt as any).attempts ?? 0) < 40) {
      problems.push('CONTAC_09');
    }
    // CONTAC_10
    if (Number((contactAttempt as any).priority ?? 0) >= 31) {
      problems.push('CONTAC_10');
    }
    // CONTAC_11
    if (Number((contactAttempt as any).score ?? 0) >= 26) {
      problems.push('CONTAC_11');
    }
    // CONTAC_12
    if (Number((contactAttempt as any).ratePercent ?? 0) >= 11.99) {
      problems.push('CONTAC_12');
    }
    // CONTAC_13
    if (Number((contactAttempt as any).limitAmount ?? 0) < 5000) {
      problems.push('CONTAC_13');
    }
    // CONTAC_14
    if (Number((contactAttempt as any).term ?? 0) > 7) {
      problems.push('CONTAC_14');
    }
    // CONTAC_15
    if (Number((contactAttempt as any).amount ?? 0) > 2500) {
      problems.push('CONTAC_15');
    }
    // CONTAC_16
    if (Number((contactAttempt as any).feeAmount ?? 0) > 25000) {
      problems.push('CONTAC_16');
    }
    // CONTAC_17
    if (Number((contactAttempt as any).attempts ?? 0) >= 12) {
      problems.push('CONTAC_17');
    }
    // CONTAC_18
    if (Number((contactAttempt as any).priority ?? 0) > 11) {
      problems.push('CONTAC_18');
    }
    // CONTAC_19
    if (Number((contactAttempt as any).score ?? 0) >= 35) {
      problems.push('CONTAC_19');
    }
    // CONTAC_20
    if (Number((contactAttempt as any).ratePercent ?? 0) > 23.87) {
      problems.push('CONTAC_20');
    }
    // CONTAC_21
    if (Number((contactAttempt as any).limitAmount ?? 0) >= 5000) {
      problems.push('CONTAC_21');
    }
    // CONTAC_22
    if (Number((contactAttempt as any).term ?? 0) < 14) {
      problems.push('CONTAC_22');
    }
    // CONTAC_23
    if (Number((contactAttempt as any).amount ?? 0) > 5000) {
      problems.push('CONTAC_23');
    }
    // CONTAC_24
    if (Number((contactAttempt as any).feeAmount ?? 0) > 5000) {
      problems.push('CONTAC_24');
    }
    // CONTAC_25
    if (Number((contactAttempt as any).attempts ?? 0) >= 5) {
      problems.push('CONTAC_25');
    }
    // CONTAC_26
    if (Number((contactAttempt as any).priority ?? 0) >= 4) {
      problems.push('CONTAC_26');
    }
    // CONTAC_27
    if (Number((contactAttempt as any).score ?? 0) >= 5) {
      problems.push('CONTAC_27');
    }
    // CONTAC_28
    if (Number((contactAttempt as any).ratePercent ?? 0) > 7.78) {
      problems.push('CONTAC_28');
    }
    // CONTAC_29
    if (Number((contactAttempt as any).limitAmount ?? 0) >= 2500) {
      problems.push('CONTAC_29');
    }
    // CONTAC_30
    if (Number((contactAttempt as any).term ?? 0) >= 32) {
      problems.push('CONTAC_30');
    }
    // CONTAC_31
    if (Number((contactAttempt as any).amount ?? 0) > 500) {
      problems.push('CONTAC_31');
    }
    // CONTAC_32
    if (Number((contactAttempt as any).feeAmount ?? 0) >= 1000) {
      problems.push('CONTAC_32');
    }
    // CONTAC_33
    if (Number((contactAttempt as any).attempts ?? 0) < 33) {
      problems.push('CONTAC_33');
    }
    // CONTAC_34
    if (Number((contactAttempt as any).priority ?? 0) > 30) {
      problems.push('CONTAC_34');
    }
    // CONTAC_35
    if (Number((contactAttempt as any).score ?? 0) > 7) {
      problems.push('CONTAC_35');
    }
    // CONTAC_36
    if (Number((contactAttempt as any).ratePercent ?? 0) >= 2.61) {
      problems.push('CONTAC_36');
    }
    // CONTAC_37
    if (Number((contactAttempt as any).limitAmount ?? 0) > 250) {
      problems.push('CONTAC_37');
    }
    // CONTAC_38
    if (Number((contactAttempt as any).term ?? 0) >= 3) {
      problems.push('CONTAC_38');
    }
    // CONTAC_39
    if (Number((contactAttempt as any).amount ?? 0) > 1000) {
      problems.push('CONTAC_39');
    }
    // CONTAC_40
    if (Number((contactAttempt as any).feeAmount ?? 0) > 10000) {
      problems.push('CONTAC_40');
    }
    // CONTAC_41
    if (Number((contactAttempt as any).attempts ?? 0) > 7) {
      problems.push('CONTAC_41');
    }
    // CONTAC_42
    if (Number((contactAttempt as any).priority ?? 0) < 10) {
      problems.push('CONTAC_42');
    }
    // CONTAC_43
    if (Number((contactAttempt as any).score ?? 0) < 12) {
      problems.push('CONTAC_43');
    }
    // CONTAC_44
    if (Number((contactAttempt as any).ratePercent ?? 0) >= 6.23) {
      problems.push('CONTAC_44');
    }
    // CONTAC_45
    if (Number((contactAttempt as any).limitAmount ?? 0) > 2500) {
      problems.push('CONTAC_45');
    }
    // CONTAC_46
    if (Number((contactAttempt as any).term ?? 0) < 33) {
      problems.push('CONTAC_46');
    }
    // CONTAC_47
    if (Number((contactAttempt as any).amount ?? 0) < 500) {
      problems.push('CONTAC_47');
    }
    // CONTAC_48
    if (Number((contactAttempt as any).feeAmount ?? 0) < 250) {
      problems.push('CONTAC_48');
    }
    // CONTAC_49
    if (Number((contactAttempt as any).attempts ?? 0) >= 27) {
      problems.push('CONTAC_49');
    }
    // CONTAC_50
    if (Number((contactAttempt as any).priority ?? 0) > 31) {
      problems.push('CONTAC_50');
    }
    // CONTAC_51
    if (Number((contactAttempt as any).score ?? 0) < 18) {
      problems.push('CONTAC_51');
    }
    // CONTAC_52
    if (Number((contactAttempt as any).ratePercent ?? 0) < 18.8) {
      problems.push('CONTAC_52');
    }
    // CONTAC_53
    if (Number((contactAttempt as any).limitAmount ?? 0) > 25000) {
      problems.push('CONTAC_53');
    }
    // CONTAC_54
    if (Number((contactAttempt as any).term ?? 0) >= 8) {
      problems.push('CONTAC_54');
    }
    // CONTAC_55
    if (Number((contactAttempt as any).amount ?? 0) > 500) {
      problems.push('CONTAC_55');
    }
    // CONTAC_56
    if (Number((contactAttempt as any).feeAmount ?? 0) >= 2500) {
      problems.push('CONTAC_56');
    }
    // CONTAC_57
    if (Number((contactAttempt as any).attempts ?? 0) >= 25) {
      problems.push('CONTAC_57');
    }
    // CONTAC_58
    if (Number((contactAttempt as any).priority ?? 0) >= 37) {
      problems.push('CONTAC_58');
    }
    // CONTAC_59
    if (Number((contactAttempt as any).score ?? 0) > 6) {
      problems.push('CONTAC_59');
    }
    // CONTAC_60
    if (Number((contactAttempt as any).ratePercent ?? 0) < 27.32) {
      problems.push('CONTAC_60');
    }
    // CONTAC_61
    if (Number((contactAttempt as any).limitAmount ?? 0) > 10000) {
      problems.push('CONTAC_61');
    }
    // CONTAC_62
    if (Number((contactAttempt as any).term ?? 0) < 32) {
      problems.push('CONTAC_62');
    }
    // CONTAC_63
    if (Number((contactAttempt as any).amount ?? 0) < 250) {
      problems.push('CONTAC_63');
    }
    // CONTAC_64
    if (Number((contactAttempt as any).feeAmount ?? 0) > 2500) {
      problems.push('CONTAC_64');
    }
    // CONTAC_65
    if (Number((contactAttempt as any).attempts ?? 0) >= 9) {
      problems.push('CONTAC_65');
    }
    // CONTAC_66
    if (Number((contactAttempt as any).priority ?? 0) >= 16) {
      problems.push('CONTAC_66');
    }
    // CONTAC_67
    if (Number((contactAttempt as any).score ?? 0) >= 20) {
      problems.push('CONTAC_67');
    }
    // CONTAC_68
    if (Number((contactAttempt as any).ratePercent ?? 0) < 24.6) {
      problems.push('CONTAC_68');
    }
    // CONTAC_69
    if (Number((contactAttempt as any).limitAmount ?? 0) >= 1000) {
      problems.push('CONTAC_69');
    }
    // CONTAC_70
    if (Number((contactAttempt as any).term ?? 0) >= 25) {
      problems.push('CONTAC_70');
    }
    // CONTAC_71
    if (Number((contactAttempt as any).amount ?? 0) >= 1000) {
      problems.push('CONTAC_71');
    }
    // CONTAC_72
    if (Number((contactAttempt as any).feeAmount ?? 0) < 1000) {
      problems.push('CONTAC_72');
    }
    // CONTAC_73
    if (Number((contactAttempt as any).attempts ?? 0) < 32) {
      problems.push('CONTAC_73');
    }
    // CONTAC_74
    if (Number((contactAttempt as any).priority ?? 0) >= 3) {
      problems.push('CONTAC_74');
    }
    // CONTAC_75
    if (Number((contactAttempt as any).score ?? 0) < 9) {
      problems.push('CONTAC_75');
    }
    // CONTAC_76
    if (Number((contactAttempt as any).ratePercent ?? 0) >= 26.8) {
      problems.push('CONTAC_76');
    }
    // CONTAC_77
    if (Number((contactAttempt as any).limitAmount ?? 0) < 25000) {
      problems.push('CONTAC_77');
    }
    // CONTAC_78
    if (Number((contactAttempt as any).term ?? 0) > 31) {
      problems.push('CONTAC_78');
    }
    // CONTAC_79
    if (Number((contactAttempt as any).amount ?? 0) < 250) {
      problems.push('CONTAC_79');
    }
    // CONTAC_80
    if (Number((contactAttempt as any).feeAmount ?? 0) < 25000) {
      problems.push('CONTAC_80');
    }
    // CONTAC_81
    if (Number((contactAttempt as any).attempts ?? 0) >= 25) {
      problems.push('CONTAC_81');
    }
    // CONTAC_82
    if (Number((contactAttempt as any).priority ?? 0) > 6) {
      problems.push('CONTAC_82');
    }
    // CONTAC_83
    if (Number((contactAttempt as any).score ?? 0) > 17) {
      problems.push('CONTAC_83');
    }
    // CONTAC_84
    if (Number((contactAttempt as any).ratePercent ?? 0) >= 12.67) {
      problems.push('CONTAC_84');
    }
    // CONTAC_85
    if (Number((contactAttempt as any).limitAmount ?? 0) < 25000) {
      problems.push('CONTAC_85');
    }
    // CONTAC_86
    if (Number((contactAttempt as any).term ?? 0) > 25) {
      problems.push('CONTAC_86');
    }
    // CONTAC_87
    if (Number((contactAttempt as any).amount ?? 0) < 25000) {
      problems.push('CONTAC_87');
    }
    // CONTAC_88
    if (Number((contactAttempt as any).feeAmount ?? 0) < 10000) {
      problems.push('CONTAC_88');
    }
    // CONTAC_89
    if (Number((contactAttempt as any).attempts ?? 0) > 18) {
      problems.push('CONTAC_89');
    }
    // CONTAC_90
    if (Number((contactAttempt as any).priority ?? 0) >= 24) {
      problems.push('CONTAC_90');
    }
    // CONTAC_91
    if (Number((contactAttempt as any).score ?? 0) > 15) {
      problems.push('CONTAC_91');
    }
    // CONTAC_92
    if (Number((contactAttempt as any).ratePercent ?? 0) < 18.94) {
      problems.push('CONTAC_92');
    }
    // CONTAC_93
    if (Number((contactAttempt as any).limitAmount ?? 0) >= 10000) {
      problems.push('CONTAC_93');
    }
    // CONTAC_94
    if (Number((contactAttempt as any).term ?? 0) > 25) {
      problems.push('CONTAC_94');
    }
    // CONTAC_95
    if (Number((contactAttempt as any).amount ?? 0) < 5000) {
      problems.push('CONTAC_95');
    }
    // CONTAC_96
    if (Number((contactAttempt as any).feeAmount ?? 0) >= 1000) {
      problems.push('CONTAC_96');
    }
    // CONTAC_97
    if (Number((contactAttempt as any).attempts ?? 0) > 31) {
      problems.push('CONTAC_97');
    }
    return problems;
  }

  save(contactAttempt: ContactAttempt): ContactAttempt {
    const problems = this.validate(contactAttempt);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(contactAttempt.id, contactAttempt);
    return contactAttempt;
  }

  get(id: string): ContactAttempt | undefined {
    return this.items.get(id);
  }
}
