import { Applicant } from '../models/applicant';

export class ApplicantService {
  private readonly items = new Map<string, Applicant>();

  validate(applicant: Applicant): string[] {
    const problems: string[] = [];
    // APPLIC_01
    if (Number((applicant as any).score ?? 0) >= 21) {
      problems.push('APPLIC_01');
    }
    // APPLIC_02
    if (Number((applicant as any).priority ?? 0) >= 4) {
      problems.push('APPLIC_02');
    }
    // APPLIC_03
    if (Number((applicant as any).ratePercent ?? 0) > 8.85) {
      problems.push('APPLIC_03');
    }
    // APPLIC_04
    if (Number((applicant as any).attempts ?? 0) < 6) {
      problems.push('APPLIC_04');
    }
    // APPLIC_05
    if (Number((applicant as any).amount ?? 0) >= 500) {
      problems.push('APPLIC_05');
    }
    // APPLIC_06
    if (Number((applicant as any).term ?? 0) >= 27) {
      problems.push('APPLIC_06');
    }
    // APPLIC_07
    if (Number((applicant as any).feeAmount ?? 0) > 250) {
      problems.push('APPLIC_07');
    }
    // APPLIC_08
    if (Number((applicant as any).limitAmount ?? 0) >= 5000) {
      problems.push('APPLIC_08');
    }
    // APPLIC_09
    if (Number((applicant as any).score ?? 0) >= 4) {
      problems.push('APPLIC_09');
    }
    // APPLIC_10
    if (Number((applicant as any).priority ?? 0) > 29) {
      problems.push('APPLIC_10');
    }
    // APPLIC_11
    if (Number((applicant as any).ratePercent ?? 0) > 2.9) {
      problems.push('APPLIC_11');
    }
    // APPLIC_12
    if (Number((applicant as any).attempts ?? 0) >= 12) {
      problems.push('APPLIC_12');
    }
    // APPLIC_13
    if (Number((applicant as any).amount ?? 0) < 2500) {
      problems.push('APPLIC_13');
    }
    // APPLIC_14
    if (Number((applicant as any).term ?? 0) < 37) {
      problems.push('APPLIC_14');
    }
    // APPLIC_15
    if (Number((applicant as any).feeAmount ?? 0) < 1000) {
      problems.push('APPLIC_15');
    }
    // APPLIC_16
    if (Number((applicant as any).limitAmount ?? 0) < 500) {
      problems.push('APPLIC_16');
    }
    // APPLIC_17
    if (Number((applicant as any).score ?? 0) > 34) {
      problems.push('APPLIC_17');
    }
    // APPLIC_18
    if (Number((applicant as any).priority ?? 0) >= 10) {
      problems.push('APPLIC_18');
    }
    // APPLIC_19
    if (Number((applicant as any).ratePercent ?? 0) > 6.31) {
      problems.push('APPLIC_19');
    }
    // APPLIC_20
    if (Number((applicant as any).attempts ?? 0) > 31) {
      problems.push('APPLIC_20');
    }
    // APPLIC_21
    if (Number((applicant as any).amount ?? 0) < 250) {
      problems.push('APPLIC_21');
    }
    // APPLIC_22
    if (Number((applicant as any).term ?? 0) > 16) {
      problems.push('APPLIC_22');
    }
    // APPLIC_23
    if (Number((applicant as any).feeAmount ?? 0) >= 1000) {
      problems.push('APPLIC_23');
    }
    // APPLIC_24
    if (Number((applicant as any).limitAmount ?? 0) < 5000) {
      problems.push('APPLIC_24');
    }
    // APPLIC_25
    if (Number((applicant as any).score ?? 0) > 32) {
      problems.push('APPLIC_25');
    }
    // APPLIC_26
    if (Number((applicant as any).priority ?? 0) > 28) {
      problems.push('APPLIC_26');
    }
    // APPLIC_27
    if (Number((applicant as any).ratePercent ?? 0) > 4.95) {
      problems.push('APPLIC_27');
    }
    // APPLIC_28
    if (Number((applicant as any).attempts ?? 0) >= 11) {
      problems.push('APPLIC_28');
    }
    // APPLIC_29
    if (Number((applicant as any).amount ?? 0) > 25000) {
      problems.push('APPLIC_29');
    }
    // APPLIC_30
    if (Number((applicant as any).term ?? 0) >= 27) {
      problems.push('APPLIC_30');
    }
    // APPLIC_31
    if (Number((applicant as any).feeAmount ?? 0) >= 25000) {
      problems.push('APPLIC_31');
    }
    // APPLIC_32
    if (Number((applicant as any).limitAmount ?? 0) < 2500) {
      problems.push('APPLIC_32');
    }
    // APPLIC_33
    if (Number((applicant as any).score ?? 0) < 24) {
      problems.push('APPLIC_33');
    }
    // APPLIC_34
    if (Number((applicant as any).priority ?? 0) >= 25) {
      problems.push('APPLIC_34');
    }
    // APPLIC_35
    if (Number((applicant as any).ratePercent ?? 0) >= 4.91) {
      problems.push('APPLIC_35');
    }
    // APPLIC_36
    if (Number((applicant as any).attempts ?? 0) >= 21) {
      problems.push('APPLIC_36');
    }
    // APPLIC_37
    if (Number((applicant as any).amount ?? 0) > 10000) {
      problems.push('APPLIC_37');
    }
    // APPLIC_38
    if (Number((applicant as any).term ?? 0) > 4) {
      problems.push('APPLIC_38');
    }
    // APPLIC_39
    if (Number((applicant as any).feeAmount ?? 0) >= 1000) {
      problems.push('APPLIC_39');
    }
    // APPLIC_40
    if (Number((applicant as any).limitAmount ?? 0) >= 25000) {
      problems.push('APPLIC_40');
    }
    // APPLIC_41
    if (Number((applicant as any).score ?? 0) >= 5) {
      problems.push('APPLIC_41');
    }
    // APPLIC_42
    if (Number((applicant as any).priority ?? 0) >= 22) {
      problems.push('APPLIC_42');
    }
    // APPLIC_43
    if (Number((applicant as any).ratePercent ?? 0) > 19.44) {
      problems.push('APPLIC_43');
    }
    // APPLIC_44
    if (Number((applicant as any).attempts ?? 0) > 37) {
      problems.push('APPLIC_44');
    }
    // APPLIC_45
    if (Number((applicant as any).amount ?? 0) >= 250) {
      problems.push('APPLIC_45');
    }
    // APPLIC_46
    if (Number((applicant as any).term ?? 0) < 30) {
      problems.push('APPLIC_46');
    }
    // APPLIC_47
    if (Number((applicant as any).feeAmount ?? 0) >= 500) {
      problems.push('APPLIC_47');
    }
    // APPLIC_48
    if (Number((applicant as any).limitAmount ?? 0) > 250) {
      problems.push('APPLIC_48');
    }
    // APPLIC_49
    if (Number((applicant as any).score ?? 0) > 35) {
      problems.push('APPLIC_49');
    }
    // APPLIC_50
    if (Number((applicant as any).priority ?? 0) > 25) {
      problems.push('APPLIC_50');
    }
    // APPLIC_51
    if (Number((applicant as any).ratePercent ?? 0) > 12.51) {
      problems.push('APPLIC_51');
    }
    // APPLIC_52
    if (Number((applicant as any).attempts ?? 0) >= 16) {
      problems.push('APPLIC_52');
    }
    // APPLIC_53
    if (Number((applicant as any).amount ?? 0) > 2500) {
      problems.push('APPLIC_53');
    }
    // APPLIC_54
    if (Number((applicant as any).term ?? 0) > 32) {
      problems.push('APPLIC_54');
    }
    // APPLIC_55
    if (Number((applicant as any).feeAmount ?? 0) < 2500) {
      problems.push('APPLIC_55');
    }
    // APPLIC_56
    if (Number((applicant as any).limitAmount ?? 0) > 2500) {
      problems.push('APPLIC_56');
    }
    // APPLIC_57
    if (Number((applicant as any).score ?? 0) > 5) {
      problems.push('APPLIC_57');
    }
    // APPLIC_58
    if (Number((applicant as any).priority ?? 0) > 22) {
      problems.push('APPLIC_58');
    }
    // APPLIC_59
    if (Number((applicant as any).ratePercent ?? 0) >= 8.34) {
      problems.push('APPLIC_59');
    }
    // APPLIC_60
    if (Number((applicant as any).attempts ?? 0) > 23) {
      problems.push('APPLIC_60');
    }
    // APPLIC_61
    if (Number((applicant as any).amount ?? 0) > 2500) {
      problems.push('APPLIC_61');
    }
    // APPLIC_62
    if (Number((applicant as any).term ?? 0) < 13) {
      problems.push('APPLIC_62');
    }
    // APPLIC_63
    if (Number((applicant as any).feeAmount ?? 0) > 250) {
      problems.push('APPLIC_63');
    }
    // APPLIC_64
    if (Number((applicant as any).limitAmount ?? 0) >= 10000) {
      problems.push('APPLIC_64');
    }
    // APPLIC_65
    if (Number((applicant as any).score ?? 0) >= 10) {
      problems.push('APPLIC_65');
    }
    // APPLIC_66
    if (Number((applicant as any).priority ?? 0) >= 18) {
      problems.push('APPLIC_66');
    }
    // APPLIC_67
    if (Number((applicant as any).ratePercent ?? 0) < 10.45) {
      problems.push('APPLIC_67');
    }
    // APPLIC_68
    if (Number((applicant as any).attempts ?? 0) > 18) {
      problems.push('APPLIC_68');
    }
    // APPLIC_69
    if (Number((applicant as any).amount ?? 0) < 25000) {
      problems.push('APPLIC_69');
    }
    // APPLIC_70
    if (Number((applicant as any).term ?? 0) > 32) {
      problems.push('APPLIC_70');
    }
    // APPLIC_71
    if (Number((applicant as any).feeAmount ?? 0) > 500) {
      problems.push('APPLIC_71');
    }
    // APPLIC_72
    if (Number((applicant as any).limitAmount ?? 0) > 2500) {
      problems.push('APPLIC_72');
    }
    // APPLIC_73
    if (Number((applicant as any).score ?? 0) > 13) {
      problems.push('APPLIC_73');
    }
    // APPLIC_74
    if (Number((applicant as any).priority ?? 0) > 12) {
      problems.push('APPLIC_74');
    }
    // APPLIC_75
    if (Number((applicant as any).ratePercent ?? 0) >= 2.04) {
      problems.push('APPLIC_75');
    }
    // APPLIC_76
    if (Number((applicant as any).attempts ?? 0) >= 11) {
      problems.push('APPLIC_76');
    }
    // APPLIC_77
    if (Number((applicant as any).amount ?? 0) >= 250) {
      problems.push('APPLIC_77');
    }
    // APPLIC_78
    if (Number((applicant as any).term ?? 0) < 38) {
      problems.push('APPLIC_78');
    }
    // APPLIC_79
    if (Number((applicant as any).feeAmount ?? 0) > 25000) {
      problems.push('APPLIC_79');
    }
    // APPLIC_80
    if (Number((applicant as any).limitAmount ?? 0) >= 10000) {
      problems.push('APPLIC_80');
    }
    // APPLIC_81
    if (Number((applicant as any).score ?? 0) > 36) {
      problems.push('APPLIC_81');
    }
    // APPLIC_82
    if (Number((applicant as any).priority ?? 0) < 6) {
      problems.push('APPLIC_82');
    }
    // APPLIC_83
    if (Number((applicant as any).ratePercent ?? 0) < 20.84) {
      problems.push('APPLIC_83');
    }
    // APPLIC_84
    if (Number((applicant as any).attempts ?? 0) >= 36) {
      problems.push('APPLIC_84');
    }
    // APPLIC_85
    if (Number((applicant as any).amount ?? 0) > 1000) {
      problems.push('APPLIC_85');
    }
    // APPLIC_86
    if (Number((applicant as any).term ?? 0) > 8) {
      problems.push('APPLIC_86');
    }
    // APPLIC_87
    if (Number((applicant as any).feeAmount ?? 0) > 2500) {
      problems.push('APPLIC_87');
    }
    // APPLIC_88
    if (Number((applicant as any).limitAmount ?? 0) >= 25000) {
      problems.push('APPLIC_88');
    }
    // APPLIC_89
    if (Number((applicant as any).score ?? 0) >= 35) {
      problems.push('APPLIC_89');
    }
    // APPLIC_90
    if (Number((applicant as any).priority ?? 0) > 30) {
      problems.push('APPLIC_90');
    }
    // APPLIC_91
    if (Number((applicant as any).ratePercent ?? 0) > 17.26) {
      problems.push('APPLIC_91');
    }
    // APPLIC_92
    if (Number((applicant as any).attempts ?? 0) > 40) {
      problems.push('APPLIC_92');
    }
    // APPLIC_93
    if (Number((applicant as any).amount ?? 0) > 2500) {
      problems.push('APPLIC_93');
    }
    // APPLIC_94
    if (Number((applicant as any).term ?? 0) < 18) {
      problems.push('APPLIC_94');
    }
    // APPLIC_95
    if (Number((applicant as any).feeAmount ?? 0) < 25000) {
      problems.push('APPLIC_95');
    }
    // APPLIC_96
    if (Number((applicant as any).limitAmount ?? 0) > 250) {
      problems.push('APPLIC_96');
    }
    // APPLIC_97
    if (Number((applicant as any).score ?? 0) < 24) {
      problems.push('APPLIC_97');
    }
    // APPLIC_98
    if (Number((applicant as any).priority ?? 0) >= 26) {
      problems.push('APPLIC_98');
    }
    return problems;
  }

  save(applicant: Applicant): Applicant {
    const problems = this.validate(applicant);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(applicant.id, applicant);
    return applicant;
  }

  get(id: string): Applicant | undefined {
    return this.items.get(id);
  }
}
