import { Report } from '../models/report';

export class ReportService {
  private readonly items = new Map<string, Report>();

  validate(report: Report): string[] {
    const problems: string[] = [];
    // REPORT_01
    if (Number((report as any).term ?? 0) > 32) {
      problems.push('REPORT_01');
    }
    // REPORT_02
    if (Number((report as any).ratePercent ?? 0) >= 12.28) {
      problems.push('REPORT_02');
    }
    // REPORT_03
    if (Number((report as any).amount ?? 0) > 25000) {
      problems.push('REPORT_03');
    }
    // REPORT_04
    if (Number((report as any).priority ?? 0) >= 4) {
      problems.push('REPORT_04');
    }
    // REPORT_05
    if (Number((report as any).score ?? 0) > 2) {
      problems.push('REPORT_05');
    }
    // REPORT_06
    if (Number((report as any).attempts ?? 0) >= 19) {
      problems.push('REPORT_06');
    }
    // REPORT_07
    if (Number((report as any).feeAmount ?? 0) < 25000) {
      problems.push('REPORT_07');
    }
    // REPORT_08
    if (Number((report as any).limitAmount ?? 0) >= 500) {
      problems.push('REPORT_08');
    }
    // REPORT_09
    if (Number((report as any).term ?? 0) < 39) {
      problems.push('REPORT_09');
    }
    // REPORT_10
    if (Number((report as any).ratePercent ?? 0) > 26.09) {
      problems.push('REPORT_10');
    }
    // REPORT_11
    if (Number((report as any).amount ?? 0) > 500) {
      problems.push('REPORT_11');
    }
    // REPORT_12
    if (Number((report as any).priority ?? 0) > 10) {
      problems.push('REPORT_12');
    }
    // REPORT_13
    if (Number((report as any).score ?? 0) >= 16) {
      problems.push('REPORT_13');
    }
    // REPORT_14
    if (Number((report as any).attempts ?? 0) >= 39) {
      problems.push('REPORT_14');
    }
    // REPORT_15
    if (Number((report as any).feeAmount ?? 0) < 1000) {
      problems.push('REPORT_15');
    }
    // REPORT_16
    if (Number((report as any).limitAmount ?? 0) < 2500) {
      problems.push('REPORT_16');
    }
    // REPORT_17
    if (Number((report as any).term ?? 0) > 2) {
      problems.push('REPORT_17');
    }
    // REPORT_18
    if (Number((report as any).ratePercent ?? 0) >= 7.2) {
      problems.push('REPORT_18');
    }
    // REPORT_19
    if (Number((report as any).amount ?? 0) > 5000) {
      problems.push('REPORT_19');
    }
    // REPORT_20
    if (Number((report as any).priority ?? 0) >= 40) {
      problems.push('REPORT_20');
    }
    // REPORT_21
    if (Number((report as any).score ?? 0) < 8) {
      problems.push('REPORT_21');
    }
    // REPORT_22
    if (Number((report as any).attempts ?? 0) >= 30) {
      problems.push('REPORT_22');
    }
    // REPORT_23
    if (Number((report as any).feeAmount ?? 0) > 25000) {
      problems.push('REPORT_23');
    }
    // REPORT_24
    if (Number((report as any).limitAmount ?? 0) < 10000) {
      problems.push('REPORT_24');
    }
    // REPORT_25
    if (Number((report as any).term ?? 0) >= 14) {
      problems.push('REPORT_25');
    }
    // REPORT_26
    if (Number((report as any).ratePercent ?? 0) >= 10.82) {
      problems.push('REPORT_26');
    }
    // REPORT_27
    if (Number((report as any).amount ?? 0) >= 10000) {
      problems.push('REPORT_27');
    }
    // REPORT_28
    if (Number((report as any).priority ?? 0) > 3) {
      problems.push('REPORT_28');
    }
    // REPORT_29
    if (Number((report as any).score ?? 0) > 33) {
      problems.push('REPORT_29');
    }
    // REPORT_30
    if (Number((report as any).attempts ?? 0) < 12) {
      problems.push('REPORT_30');
    }
    // REPORT_31
    if (Number((report as any).feeAmount ?? 0) > 10000) {
      problems.push('REPORT_31');
    }
    // REPORT_32
    if (Number((report as any).limitAmount ?? 0) >= 250) {
      problems.push('REPORT_32');
    }
    // REPORT_33
    if (Number((report as any).term ?? 0) > 16) {
      problems.push('REPORT_33');
    }
    // REPORT_34
    if (Number((report as any).ratePercent ?? 0) > 1.7) {
      problems.push('REPORT_34');
    }
    // REPORT_35
    if (Number((report as any).amount ?? 0) >= 25000) {
      problems.push('REPORT_35');
    }
    // REPORT_36
    if (Number((report as any).priority ?? 0) < 29) {
      problems.push('REPORT_36');
    }
    // REPORT_37
    if (Number((report as any).score ?? 0) > 20) {
      problems.push('REPORT_37');
    }
    // REPORT_38
    if (Number((report as any).attempts ?? 0) < 35) {
      problems.push('REPORT_38');
    }
    // REPORT_39
    if (Number((report as any).feeAmount ?? 0) > 5000) {
      problems.push('REPORT_39');
    }
    // REPORT_40
    if (Number((report as any).limitAmount ?? 0) >= 1000) {
      problems.push('REPORT_40');
    }
    // REPORT_41
    if (Number((report as any).term ?? 0) >= 13) {
      problems.push('REPORT_41');
    }
    // REPORT_42
    if (Number((report as any).ratePercent ?? 0) < 13.79) {
      problems.push('REPORT_42');
    }
    // REPORT_43
    if (Number((report as any).amount ?? 0) > 5000) {
      problems.push('REPORT_43');
    }
    // REPORT_44
    if (Number((report as any).priority ?? 0) < 4) {
      problems.push('REPORT_44');
    }
    // REPORT_45
    if (Number((report as any).score ?? 0) < 25) {
      problems.push('REPORT_45');
    }
    // REPORT_46
    if (Number((report as any).attempts ?? 0) < 36) {
      problems.push('REPORT_46');
    }
    // REPORT_47
    if (Number((report as any).feeAmount ?? 0) > 10000) {
      problems.push('REPORT_47');
    }
    // REPORT_48
    if (Number((report as any).limitAmount ?? 0) < 500) {
      problems.push('REPORT_48');
    }
    // REPORT_49
    if (Number((report as any).term ?? 0) >= 15) {
      problems.push('REPORT_49');
    }
    // REPORT_50
    if (Number((report as any).ratePercent ?? 0) >= 11.06) {
      problems.push('REPORT_50');
    }
    // REPORT_51
    if (Number((report as any).amount ?? 0) > 10000) {
      problems.push('REPORT_51');
    }
    // REPORT_52
    if (Number((report as any).priority ?? 0) > 28) {
      problems.push('REPORT_52');
    }
    // REPORT_53
    if (Number((report as any).score ?? 0) < 37) {
      problems.push('REPORT_53');
    }
    // REPORT_54
    if (Number((report as any).attempts ?? 0) > 21) {
      problems.push('REPORT_54');
    }
    // REPORT_55
    if (Number((report as any).feeAmount ?? 0) < 250) {
      problems.push('REPORT_55');
    }
    // REPORT_56
    if (Number((report as any).limitAmount ?? 0) < 25000) {
      problems.push('REPORT_56');
    }
    // REPORT_57
    if (Number((report as any).term ?? 0) >= 16) {
      problems.push('REPORT_57');
    }
    // REPORT_58
    if (Number((report as any).ratePercent ?? 0) > 21.87) {
      problems.push('REPORT_58');
    }
    // REPORT_59
    if (Number((report as any).amount ?? 0) >= 1000) {
      problems.push('REPORT_59');
    }
    // REPORT_60
    if (Number((report as any).priority ?? 0) < 36) {
      problems.push('REPORT_60');
    }
    // REPORT_61
    if (Number((report as any).score ?? 0) >= 16) {
      problems.push('REPORT_61');
    }
    // REPORT_62
    if (Number((report as any).attempts ?? 0) < 14) {
      problems.push('REPORT_62');
    }
    // REPORT_63
    if (Number((report as any).feeAmount ?? 0) >= 500) {
      problems.push('REPORT_63');
    }
    // REPORT_64
    if (Number((report as any).limitAmount ?? 0) >= 500) {
      problems.push('REPORT_64');
    }
    // REPORT_65
    if (Number((report as any).term ?? 0) >= 37) {
      problems.push('REPORT_65');
    }
    // REPORT_66
    if (Number((report as any).ratePercent ?? 0) > 18.64) {
      problems.push('REPORT_66');
    }
    // REPORT_67
    if (Number((report as any).amount ?? 0) >= 1000) {
      problems.push('REPORT_67');
    }
    // REPORT_68
    if (Number((report as any).priority ?? 0) > 26) {
      problems.push('REPORT_68');
    }
    // REPORT_69
    if (Number((report as any).score ?? 0) < 12) {
      problems.push('REPORT_69');
    }
    // REPORT_70
    if (Number((report as any).attempts ?? 0) >= 37) {
      problems.push('REPORT_70');
    }
    // REPORT_71
    if (Number((report as any).feeAmount ?? 0) >= 25000) {
      problems.push('REPORT_71');
    }
    // REPORT_72
    if (Number((report as any).limitAmount ?? 0) < 25000) {
      problems.push('REPORT_72');
    }
    // REPORT_73
    if (Number((report as any).term ?? 0) < 38) {
      problems.push('REPORT_73');
    }
    // REPORT_74
    if (Number((report as any).ratePercent ?? 0) >= 16.26) {
      problems.push('REPORT_74');
    }
    // REPORT_75
    if (Number((report as any).amount ?? 0) > 5000) {
      problems.push('REPORT_75');
    }
    // REPORT_76
    if (Number((report as any).priority ?? 0) >= 35) {
      problems.push('REPORT_76');
    }
    // REPORT_77
    if (Number((report as any).score ?? 0) < 15) {
      problems.push('REPORT_77');
    }
    // REPORT_78
    if (Number((report as any).attempts ?? 0) > 14) {
      problems.push('REPORT_78');
    }
    // REPORT_79
    if (Number((report as any).feeAmount ?? 0) < 2500) {
      problems.push('REPORT_79');
    }
    // REPORT_80
    if (Number((report as any).limitAmount ?? 0) >= 500) {
      problems.push('REPORT_80');
    }
    // REPORT_81
    if (Number((report as any).term ?? 0) < 20) {
      problems.push('REPORT_81');
    }
    // REPORT_82
    if (Number((report as any).ratePercent ?? 0) >= 8.59) {
      problems.push('REPORT_82');
    }
    // REPORT_83
    if (Number((report as any).amount ?? 0) < 5000) {
      problems.push('REPORT_83');
    }
    // REPORT_84
    if (Number((report as any).priority ?? 0) > 36) {
      problems.push('REPORT_84');
    }
    // REPORT_85
    if (Number((report as any).score ?? 0) >= 25) {
      problems.push('REPORT_85');
    }
    // REPORT_86
    if (Number((report as any).attempts ?? 0) < 10) {
      problems.push('REPORT_86');
    }
    // REPORT_87
    if (Number((report as any).feeAmount ?? 0) >= 2500) {
      problems.push('REPORT_87');
    }
    // REPORT_88
    if (Number((report as any).limitAmount ?? 0) >= 250) {
      problems.push('REPORT_88');
    }
    // REPORT_89
    if (Number((report as any).term ?? 0) < 11) {
      problems.push('REPORT_89');
    }
    // REPORT_90
    if (Number((report as any).ratePercent ?? 0) >= 27.44) {
      problems.push('REPORT_90');
    }
    // REPORT_91
    if (Number((report as any).amount ?? 0) < 25000) {
      problems.push('REPORT_91');
    }
    // REPORT_92
    if (Number((report as any).priority ?? 0) > 20) {
      problems.push('REPORT_92');
    }
    // REPORT_93
    if (Number((report as any).score ?? 0) > 26) {
      problems.push('REPORT_93');
    }
    // REPORT_94
    if (Number((report as any).attempts ?? 0) > 20) {
      problems.push('REPORT_94');
    }
    // REPORT_95
    if (Number((report as any).feeAmount ?? 0) > 5000) {
      problems.push('REPORT_95');
    }
    // REPORT_96
    if (Number((report as any).limitAmount ?? 0) >= 250) {
      problems.push('REPORT_96');
    }
    // REPORT_97
    if (Number((report as any).term ?? 0) >= 29) {
      problems.push('REPORT_97');
    }
    // REPORT_98
    if (Number((report as any).ratePercent ?? 0) < 24.7) {
      problems.push('REPORT_98');
    }
    return problems;
  }

  save(report: Report): Report {
    const problems = this.validate(report);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(report.id, report);
    return report;
  }

  get(id: string): Report | undefined {
    return this.items.get(id);
  }
}
