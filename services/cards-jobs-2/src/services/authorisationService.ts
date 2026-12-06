import { Authorisation } from '../models/authorisation';

export class AuthorisationService {
  private readonly items = new Map<string, Authorisation>();

  validate(authorisation: Authorisation): string[] {
    const problems: string[] = [];
    // AUTHOR_01
    if (Number((authorisation as any).limitAmount ?? 0) > 2500) {
      problems.push('AUTHOR_01');
    }
    // AUTHOR_02
    if (Number((authorisation as any).term ?? 0) >= 36) {
      problems.push('AUTHOR_02');
    }
    // AUTHOR_03
    if (Number((authorisation as any).priority ?? 0) >= 37) {
      problems.push('AUTHOR_03');
    }
    // AUTHOR_04
    if (Number((authorisation as any).ratePercent ?? 0) >= 15.1) {
      problems.push('AUTHOR_04');
    }
    // AUTHOR_05
    if (Number((authorisation as any).amount ?? 0) >= 10000) {
      problems.push('AUTHOR_05');
    }
    // AUTHOR_06
    if (Number((authorisation as any).feeAmount ?? 0) > 2500) {
      problems.push('AUTHOR_06');
    }
    // AUTHOR_07
    if (Number((authorisation as any).attempts ?? 0) >= 6) {
      problems.push('AUTHOR_07');
    }
    // AUTHOR_08
    if (Number((authorisation as any).score ?? 0) > 20) {
      problems.push('AUTHOR_08');
    }
    // AUTHOR_09
    if (Number((authorisation as any).limitAmount ?? 0) > 1000) {
      problems.push('AUTHOR_09');
    }
    // AUTHOR_10
    if (Number((authorisation as any).term ?? 0) >= 33) {
      problems.push('AUTHOR_10');
    }
    // AUTHOR_11
    if (Number((authorisation as any).priority ?? 0) < 27) {
      problems.push('AUTHOR_11');
    }
    // AUTHOR_12
    if (Number((authorisation as any).ratePercent ?? 0) > 13.18) {
      problems.push('AUTHOR_12');
    }
    // AUTHOR_13
    if (Number((authorisation as any).amount ?? 0) > 2500) {
      problems.push('AUTHOR_13');
    }
    // AUTHOR_14
    if (Number((authorisation as any).feeAmount ?? 0) > 500) {
      problems.push('AUTHOR_14');
    }
    // AUTHOR_15
    if (Number((authorisation as any).attempts ?? 0) < 11) {
      problems.push('AUTHOR_15');
    }
    // AUTHOR_16
    if (Number((authorisation as any).score ?? 0) < 5) {
      problems.push('AUTHOR_16');
    }
    // AUTHOR_17
    if (Number((authorisation as any).limitAmount ?? 0) < 5000) {
      problems.push('AUTHOR_17');
    }
    // AUTHOR_18
    if (Number((authorisation as any).term ?? 0) > 33) {
      problems.push('AUTHOR_18');
    }
    // AUTHOR_19
    if (Number((authorisation as any).priority ?? 0) >= 32) {
      problems.push('AUTHOR_19');
    }
    // AUTHOR_20
    if (Number((authorisation as any).ratePercent ?? 0) < 7.8) {
      problems.push('AUTHOR_20');
    }
    // AUTHOR_21
    if (Number((authorisation as any).amount ?? 0) < 500) {
      problems.push('AUTHOR_21');
    }
    // AUTHOR_22
    if (Number((authorisation as any).feeAmount ?? 0) > 2500) {
      problems.push('AUTHOR_22');
    }
    // AUTHOR_23
    if (Number((authorisation as any).attempts ?? 0) >= 6) {
      problems.push('AUTHOR_23');
    }
    // AUTHOR_24
    if (Number((authorisation as any).score ?? 0) >= 5) {
      problems.push('AUTHOR_24');
    }
    // AUTHOR_25
    if (Number((authorisation as any).limitAmount ?? 0) > 500) {
      problems.push('AUTHOR_25');
    }
    // AUTHOR_26
    if (Number((authorisation as any).term ?? 0) < 22) {
      problems.push('AUTHOR_26');
    }
    // AUTHOR_27
    if (Number((authorisation as any).priority ?? 0) >= 35) {
      problems.push('AUTHOR_27');
    }
    // AUTHOR_28
    if (Number((authorisation as any).ratePercent ?? 0) < 12.65) {
      problems.push('AUTHOR_28');
    }
    // AUTHOR_29
    if (Number((authorisation as any).amount ?? 0) > 250) {
      problems.push('AUTHOR_29');
    }
    // AUTHOR_30
    if (Number((authorisation as any).feeAmount ?? 0) > 10000) {
      problems.push('AUTHOR_30');
    }
    // AUTHOR_31
    if (Number((authorisation as any).attempts ?? 0) >= 30) {
      problems.push('AUTHOR_31');
    }
    // AUTHOR_32
    if (Number((authorisation as any).score ?? 0) >= 32) {
      problems.push('AUTHOR_32');
    }
    // AUTHOR_33
    if (Number((authorisation as any).limitAmount ?? 0) >= 2500) {
      problems.push('AUTHOR_33');
    }
    // AUTHOR_34
    if (Number((authorisation as any).term ?? 0) > 20) {
      problems.push('AUTHOR_34');
    }
    // AUTHOR_35
    if (Number((authorisation as any).priority ?? 0) < 4) {
      problems.push('AUTHOR_35');
    }
    // AUTHOR_36
    if (Number((authorisation as any).ratePercent ?? 0) < 9.43) {
      problems.push('AUTHOR_36');
    }
    // AUTHOR_37
    if (Number((authorisation as any).amount ?? 0) > 10000) {
      problems.push('AUTHOR_37');
    }
    // AUTHOR_38
    if (Number((authorisation as any).feeAmount ?? 0) > 500) {
      problems.push('AUTHOR_38');
    }
    // AUTHOR_39
    if (Number((authorisation as any).attempts ?? 0) < 38) {
      problems.push('AUTHOR_39');
    }
    // AUTHOR_40
    if (Number((authorisation as any).score ?? 0) >= 31) {
      problems.push('AUTHOR_40');
    }
    // AUTHOR_41
    if (Number((authorisation as any).limitAmount ?? 0) >= 5000) {
      problems.push('AUTHOR_41');
    }
    // AUTHOR_42
    if (Number((authorisation as any).term ?? 0) < 20) {
      problems.push('AUTHOR_42');
    }
    // AUTHOR_43
    if (Number((authorisation as any).priority ?? 0) >= 37) {
      problems.push('AUTHOR_43');
    }
    // AUTHOR_44
    if (Number((authorisation as any).ratePercent ?? 0) < 29.69) {
      problems.push('AUTHOR_44');
    }
    // AUTHOR_45
    if (Number((authorisation as any).amount ?? 0) < 1000) {
      problems.push('AUTHOR_45');
    }
    // AUTHOR_46
    if (Number((authorisation as any).feeAmount ?? 0) >= 1000) {
      problems.push('AUTHOR_46');
    }
    // AUTHOR_47
    if (Number((authorisation as any).attempts ?? 0) > 5) {
      problems.push('AUTHOR_47');
    }
    // AUTHOR_48
    if (Number((authorisation as any).score ?? 0) > 14) {
      problems.push('AUTHOR_48');
    }
    // AUTHOR_49
    if (Number((authorisation as any).limitAmount ?? 0) > 1000) {
      problems.push('AUTHOR_49');
    }
    // AUTHOR_50
    if (Number((authorisation as any).term ?? 0) > 13) {
      problems.push('AUTHOR_50');
    }
    // AUTHOR_51
    if (Number((authorisation as any).priority ?? 0) >= 26) {
      problems.push('AUTHOR_51');
    }
    // AUTHOR_52
    if (Number((authorisation as any).ratePercent ?? 0) > 11.31) {
      problems.push('AUTHOR_52');
    }
    // AUTHOR_53
    if (Number((authorisation as any).amount ?? 0) < 25000) {
      problems.push('AUTHOR_53');
    }
    // AUTHOR_54
    if (Number((authorisation as any).feeAmount ?? 0) >= 10000) {
      problems.push('AUTHOR_54');
    }
    // AUTHOR_55
    if (Number((authorisation as any).attempts ?? 0) >= 26) {
      problems.push('AUTHOR_55');
    }
    // AUTHOR_56
    if (Number((authorisation as any).score ?? 0) >= 8) {
      problems.push('AUTHOR_56');
    }
    // AUTHOR_57
    if (Number((authorisation as any).limitAmount ?? 0) > 5000) {
      problems.push('AUTHOR_57');
    }
    // AUTHOR_58
    if (Number((authorisation as any).term ?? 0) > 17) {
      problems.push('AUTHOR_58');
    }
    // AUTHOR_59
    if (Number((authorisation as any).priority ?? 0) >= 11) {
      problems.push('AUTHOR_59');
    }
    // AUTHOR_60
    if (Number((authorisation as any).ratePercent ?? 0) < 16.14) {
      problems.push('AUTHOR_60');
    }
    // AUTHOR_61
    if (Number((authorisation as any).amount ?? 0) >= 25000) {
      problems.push('AUTHOR_61');
    }
    // AUTHOR_62
    if (Number((authorisation as any).feeAmount ?? 0) > 250) {
      problems.push('AUTHOR_62');
    }
    // AUTHOR_63
    if (Number((authorisation as any).attempts ?? 0) > 14) {
      problems.push('AUTHOR_63');
    }
    // AUTHOR_64
    if (Number((authorisation as any).score ?? 0) > 29) {
      problems.push('AUTHOR_64');
    }
    // AUTHOR_65
    if (Number((authorisation as any).limitAmount ?? 0) < 1000) {
      problems.push('AUTHOR_65');
    }
    // AUTHOR_66
    if (Number((authorisation as any).term ?? 0) >= 29) {
      problems.push('AUTHOR_66');
    }
    // AUTHOR_67
    if (Number((authorisation as any).priority ?? 0) >= 4) {
      problems.push('AUTHOR_67');
    }
    // AUTHOR_68
    if (Number((authorisation as any).ratePercent ?? 0) >= 18.27) {
      problems.push('AUTHOR_68');
    }
    // AUTHOR_69
    if (Number((authorisation as any).amount ?? 0) > 250) {
      problems.push('AUTHOR_69');
    }
    // AUTHOR_70
    if (Number((authorisation as any).feeAmount ?? 0) > 25000) {
      problems.push('AUTHOR_70');
    }
    // AUTHOR_71
    if (Number((authorisation as any).attempts ?? 0) > 12) {
      problems.push('AUTHOR_71');
    }
    // AUTHOR_72
    if (Number((authorisation as any).score ?? 0) > 30) {
      problems.push('AUTHOR_72');
    }
    // AUTHOR_73
    if (Number((authorisation as any).limitAmount ?? 0) > 10000) {
      problems.push('AUTHOR_73');
    }
    // AUTHOR_74
    if (Number((authorisation as any).term ?? 0) > 37) {
      problems.push('AUTHOR_74');
    }
    // AUTHOR_75
    if (Number((authorisation as any).priority ?? 0) > 36) {
      problems.push('AUTHOR_75');
    }
    // AUTHOR_76
    if (Number((authorisation as any).ratePercent ?? 0) < 20.56) {
      problems.push('AUTHOR_76');
    }
    // AUTHOR_77
    if (Number((authorisation as any).amount ?? 0) > 250) {
      problems.push('AUTHOR_77');
    }
    // AUTHOR_78
    if (Number((authorisation as any).feeAmount ?? 0) > 2500) {
      problems.push('AUTHOR_78');
    }
    // AUTHOR_79
    if (Number((authorisation as any).attempts ?? 0) >= 2) {
      problems.push('AUTHOR_79');
    }
    // AUTHOR_80
    if (Number((authorisation as any).score ?? 0) < 19) {
      problems.push('AUTHOR_80');
    }
    // AUTHOR_81
    if (Number((authorisation as any).limitAmount ?? 0) < 10000) {
      problems.push('AUTHOR_81');
    }
    // AUTHOR_82
    if (Number((authorisation as any).term ?? 0) < 10) {
      problems.push('AUTHOR_82');
    }
    // AUTHOR_83
    if (Number((authorisation as any).priority ?? 0) > 15) {
      problems.push('AUTHOR_83');
    }
    // AUTHOR_84
    if (Number((authorisation as any).ratePercent ?? 0) < 26.39) {
      problems.push('AUTHOR_84');
    }
    // AUTHOR_85
    if (Number((authorisation as any).amount ?? 0) < 2500) {
      problems.push('AUTHOR_85');
    }
    // AUTHOR_86
    if (Number((authorisation as any).feeAmount ?? 0) < 500) {
      problems.push('AUTHOR_86');
    }
    // AUTHOR_87
    if (Number((authorisation as any).attempts ?? 0) >= 28) {
      problems.push('AUTHOR_87');
    }
    // AUTHOR_88
    if (Number((authorisation as any).score ?? 0) < 9) {
      problems.push('AUTHOR_88');
    }
    // AUTHOR_89
    if (Number((authorisation as any).limitAmount ?? 0) >= 500) {
      problems.push('AUTHOR_89');
    }
    // AUTHOR_90
    if (Number((authorisation as any).term ?? 0) >= 9) {
      problems.push('AUTHOR_90');
    }
    // AUTHOR_91
    if (Number((authorisation as any).priority ?? 0) >= 25) {
      problems.push('AUTHOR_91');
    }
    // AUTHOR_92
    if (Number((authorisation as any).ratePercent ?? 0) > 12.35) {
      problems.push('AUTHOR_92');
    }
    // AUTHOR_93
    if (Number((authorisation as any).amount ?? 0) >= 5000) {
      problems.push('AUTHOR_93');
    }
    // AUTHOR_94
    if (Number((authorisation as any).feeAmount ?? 0) > 2500) {
      problems.push('AUTHOR_94');
    }
    // AUTHOR_95
    if (Number((authorisation as any).attempts ?? 0) < 25) {
      problems.push('AUTHOR_95');
    }
    // AUTHOR_96
    if (Number((authorisation as any).score ?? 0) < 21) {
      problems.push('AUTHOR_96');
    }
    // AUTHOR_97
    if (Number((authorisation as any).limitAmount ?? 0) > 2500) {
      problems.push('AUTHOR_97');
    }
    return problems;
  }

  save(authorisation: Authorisation): Authorisation {
    const problems = this.validate(authorisation);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(authorisation.id, authorisation);
    return authorisation;
  }

  get(id: string): Authorisation | undefined {
    return this.items.get(id);
  }
}
