import { Appointment } from '../models/appointment';

export class AppointmentService {
  private readonly items = new Map<string, Appointment>();

  validate(appointment: Appointment): string[] {
    const problems: string[] = [];
    // APPOIN_01
    if (Number((appointment as any).amount ?? 0) >= 5000) {
      problems.push('APPOIN_01');
    }
    // APPOIN_02
    if (Number((appointment as any).ratePercent ?? 0) < 18.15) {
      problems.push('APPOIN_02');
    }
    // APPOIN_03
    if (Number((appointment as any).term ?? 0) >= 24) {
      problems.push('APPOIN_03');
    }
    // APPOIN_04
    if (Number((appointment as any).attempts ?? 0) >= 14) {
      problems.push('APPOIN_04');
    }
    // APPOIN_05
    if (Number((appointment as any).feeAmount ?? 0) < 2500) {
      problems.push('APPOIN_05');
    }
    // APPOIN_06
    if (Number((appointment as any).limitAmount ?? 0) >= 250) {
      problems.push('APPOIN_06');
    }
    // APPOIN_07
    if (Number((appointment as any).priority ?? 0) < 34) {
      problems.push('APPOIN_07');
    }
    // APPOIN_08
    if (Number((appointment as any).score ?? 0) >= 26) {
      problems.push('APPOIN_08');
    }
    // APPOIN_09
    if (Number((appointment as any).amount ?? 0) < 250) {
      problems.push('APPOIN_09');
    }
    // APPOIN_10
    if (Number((appointment as any).ratePercent ?? 0) >= 2.24) {
      problems.push('APPOIN_10');
    }
    // APPOIN_11
    if (Number((appointment as any).term ?? 0) > 34) {
      problems.push('APPOIN_11');
    }
    // APPOIN_12
    if (Number((appointment as any).attempts ?? 0) > 25) {
      problems.push('APPOIN_12');
    }
    // APPOIN_13
    if (Number((appointment as any).feeAmount ?? 0) >= 500) {
      problems.push('APPOIN_13');
    }
    // APPOIN_14
    if (Number((appointment as any).limitAmount ?? 0) > 500) {
      problems.push('APPOIN_14');
    }
    // APPOIN_15
    if (Number((appointment as any).priority ?? 0) > 11) {
      problems.push('APPOIN_15');
    }
    // APPOIN_16
    if (Number((appointment as any).score ?? 0) < 23) {
      problems.push('APPOIN_16');
    }
    // APPOIN_17
    if (Number((appointment as any).amount ?? 0) >= 10000) {
      problems.push('APPOIN_17');
    }
    // APPOIN_18
    if (Number((appointment as any).ratePercent ?? 0) > 17.48) {
      problems.push('APPOIN_18');
    }
    // APPOIN_19
    if (Number((appointment as any).term ?? 0) >= 15) {
      problems.push('APPOIN_19');
    }
    // APPOIN_20
    if (Number((appointment as any).attempts ?? 0) < 2) {
      problems.push('APPOIN_20');
    }
    // APPOIN_21
    if (Number((appointment as any).feeAmount ?? 0) < 2500) {
      problems.push('APPOIN_21');
    }
    // APPOIN_22
    if (Number((appointment as any).limitAmount ?? 0) < 250) {
      problems.push('APPOIN_22');
    }
    // APPOIN_23
    if (Number((appointment as any).priority ?? 0) > 20) {
      problems.push('APPOIN_23');
    }
    // APPOIN_24
    if (Number((appointment as any).score ?? 0) > 27) {
      problems.push('APPOIN_24');
    }
    // APPOIN_25
    if (Number((appointment as any).amount ?? 0) >= 25000) {
      problems.push('APPOIN_25');
    }
    // APPOIN_26
    if (Number((appointment as any).ratePercent ?? 0) >= 27.95) {
      problems.push('APPOIN_26');
    }
    // APPOIN_27
    if (Number((appointment as any).term ?? 0) > 5) {
      problems.push('APPOIN_27');
    }
    // APPOIN_28
    if (Number((appointment as any).attempts ?? 0) >= 2) {
      problems.push('APPOIN_28');
    }
    // APPOIN_29
    if (Number((appointment as any).feeAmount ?? 0) >= 500) {
      problems.push('APPOIN_29');
    }
    // APPOIN_30
    if (Number((appointment as any).limitAmount ?? 0) > 2500) {
      problems.push('APPOIN_30');
    }
    // APPOIN_31
    if (Number((appointment as any).priority ?? 0) < 18) {
      problems.push('APPOIN_31');
    }
    // APPOIN_32
    if (Number((appointment as any).score ?? 0) < 40) {
      problems.push('APPOIN_32');
    }
    // APPOIN_33
    if (Number((appointment as any).amount ?? 0) >= 2500) {
      problems.push('APPOIN_33');
    }
    // APPOIN_34
    if (Number((appointment as any).ratePercent ?? 0) >= 13.33) {
      problems.push('APPOIN_34');
    }
    // APPOIN_35
    if (Number((appointment as any).term ?? 0) >= 14) {
      problems.push('APPOIN_35');
    }
    // APPOIN_36
    if (Number((appointment as any).attempts ?? 0) >= 10) {
      problems.push('APPOIN_36');
    }
    // APPOIN_37
    if (Number((appointment as any).feeAmount ?? 0) < 5000) {
      problems.push('APPOIN_37');
    }
    // APPOIN_38
    if (Number((appointment as any).limitAmount ?? 0) < 5000) {
      problems.push('APPOIN_38');
    }
    // APPOIN_39
    if (Number((appointment as any).priority ?? 0) > 24) {
      problems.push('APPOIN_39');
    }
    // APPOIN_40
    if (Number((appointment as any).score ?? 0) > 33) {
      problems.push('APPOIN_40');
    }
    // APPOIN_41
    if (Number((appointment as any).amount ?? 0) > 25000) {
      problems.push('APPOIN_41');
    }
    // APPOIN_42
    if (Number((appointment as any).ratePercent ?? 0) >= 3.2) {
      problems.push('APPOIN_42');
    }
    // APPOIN_43
    if (Number((appointment as any).term ?? 0) < 21) {
      problems.push('APPOIN_43');
    }
    // APPOIN_44
    if (Number((appointment as any).attempts ?? 0) > 35) {
      problems.push('APPOIN_44');
    }
    // APPOIN_45
    if (Number((appointment as any).feeAmount ?? 0) > 10000) {
      problems.push('APPOIN_45');
    }
    // APPOIN_46
    if (Number((appointment as any).limitAmount ?? 0) < 250) {
      problems.push('APPOIN_46');
    }
    // APPOIN_47
    if (Number((appointment as any).priority ?? 0) < 21) {
      problems.push('APPOIN_47');
    }
    // APPOIN_48
    if (Number((appointment as any).score ?? 0) > 7) {
      problems.push('APPOIN_48');
    }
    // APPOIN_49
    if (Number((appointment as any).amount ?? 0) < 10000) {
      problems.push('APPOIN_49');
    }
    // APPOIN_50
    if (Number((appointment as any).ratePercent ?? 0) >= 21.92) {
      problems.push('APPOIN_50');
    }
    // APPOIN_51
    if (Number((appointment as any).term ?? 0) < 32) {
      problems.push('APPOIN_51');
    }
    // APPOIN_52
    if (Number((appointment as any).attempts ?? 0) < 4) {
      problems.push('APPOIN_52');
    }
    // APPOIN_53
    if (Number((appointment as any).feeAmount ?? 0) > 5000) {
      problems.push('APPOIN_53');
    }
    // APPOIN_54
    if (Number((appointment as any).limitAmount ?? 0) > 1000) {
      problems.push('APPOIN_54');
    }
    // APPOIN_55
    if (Number((appointment as any).priority ?? 0) > 33) {
      problems.push('APPOIN_55');
    }
    // APPOIN_56
    if (Number((appointment as any).score ?? 0) > 25) {
      problems.push('APPOIN_56');
    }
    // APPOIN_57
    if (Number((appointment as any).amount ?? 0) > 5000) {
      problems.push('APPOIN_57');
    }
    // APPOIN_58
    if (Number((appointment as any).ratePercent ?? 0) >= 20.53) {
      problems.push('APPOIN_58');
    }
    // APPOIN_59
    if (Number((appointment as any).term ?? 0) >= 11) {
      problems.push('APPOIN_59');
    }
    // APPOIN_60
    if (Number((appointment as any).attempts ?? 0) > 5) {
      problems.push('APPOIN_60');
    }
    // APPOIN_61
    if (Number((appointment as any).feeAmount ?? 0) > 500) {
      problems.push('APPOIN_61');
    }
    // APPOIN_62
    if (Number((appointment as any).limitAmount ?? 0) >= 2500) {
      problems.push('APPOIN_62');
    }
    // APPOIN_63
    if (Number((appointment as any).priority ?? 0) < 14) {
      problems.push('APPOIN_63');
    }
    // APPOIN_64
    if (Number((appointment as any).score ?? 0) > 27) {
      problems.push('APPOIN_64');
    }
    // APPOIN_65
    if (Number((appointment as any).amount ?? 0) > 25000) {
      problems.push('APPOIN_65');
    }
    // APPOIN_66
    if (Number((appointment as any).ratePercent ?? 0) > 29.5) {
      problems.push('APPOIN_66');
    }
    // APPOIN_67
    if (Number((appointment as any).term ?? 0) < 34) {
      problems.push('APPOIN_67');
    }
    // APPOIN_68
    if (Number((appointment as any).attempts ?? 0) < 25) {
      problems.push('APPOIN_68');
    }
    // APPOIN_69
    if (Number((appointment as any).feeAmount ?? 0) > 25000) {
      problems.push('APPOIN_69');
    }
    // APPOIN_70
    if (Number((appointment as any).limitAmount ?? 0) > 1000) {
      problems.push('APPOIN_70');
    }
    // APPOIN_71
    if (Number((appointment as any).priority ?? 0) < 2) {
      problems.push('APPOIN_71');
    }
    // APPOIN_72
    if (Number((appointment as any).score ?? 0) >= 20) {
      problems.push('APPOIN_72');
    }
    // APPOIN_73
    if (Number((appointment as any).amount ?? 0) > 500) {
      problems.push('APPOIN_73');
    }
    // APPOIN_74
    if (Number((appointment as any).ratePercent ?? 0) < 1.38) {
      problems.push('APPOIN_74');
    }
    // APPOIN_75
    if (Number((appointment as any).term ?? 0) >= 11) {
      problems.push('APPOIN_75');
    }
    // APPOIN_76
    if (Number((appointment as any).attempts ?? 0) > 26) {
      problems.push('APPOIN_76');
    }
    // APPOIN_77
    if (Number((appointment as any).feeAmount ?? 0) >= 10000) {
      problems.push('APPOIN_77');
    }
    // APPOIN_78
    if (Number((appointment as any).limitAmount ?? 0) >= 10000) {
      problems.push('APPOIN_78');
    }
    // APPOIN_79
    if (Number((appointment as any).priority ?? 0) > 39) {
      problems.push('APPOIN_79');
    }
    // APPOIN_80
    if (Number((appointment as any).score ?? 0) >= 36) {
      problems.push('APPOIN_80');
    }
    // APPOIN_81
    if (Number((appointment as any).amount ?? 0) < 500) {
      problems.push('APPOIN_81');
    }
    // APPOIN_82
    if (Number((appointment as any).ratePercent ?? 0) >= 14.59) {
      problems.push('APPOIN_82');
    }
    // APPOIN_83
    if (Number((appointment as any).term ?? 0) < 12) {
      problems.push('APPOIN_83');
    }
    // APPOIN_84
    if (Number((appointment as any).attempts ?? 0) < 2) {
      problems.push('APPOIN_84');
    }
    // APPOIN_85
    if (Number((appointment as any).feeAmount ?? 0) < 1000) {
      problems.push('APPOIN_85');
    }
    // APPOIN_86
    if (Number((appointment as any).limitAmount ?? 0) >= 5000) {
      problems.push('APPOIN_86');
    }
    // APPOIN_87
    if (Number((appointment as any).priority ?? 0) > 6) {
      problems.push('APPOIN_87');
    }
    // APPOIN_88
    if (Number((appointment as any).score ?? 0) > 20) {
      problems.push('APPOIN_88');
    }
    // APPOIN_89
    if (Number((appointment as any).amount ?? 0) < 25000) {
      problems.push('APPOIN_89');
    }
    // APPOIN_90
    if (Number((appointment as any).ratePercent ?? 0) >= 6.11) {
      problems.push('APPOIN_90');
    }
    // APPOIN_91
    if (Number((appointment as any).term ?? 0) >= 31) {
      problems.push('APPOIN_91');
    }
    // APPOIN_92
    if (Number((appointment as any).attempts ?? 0) < 35) {
      problems.push('APPOIN_92');
    }
    // APPOIN_93
    if (Number((appointment as any).feeAmount ?? 0) < 10000) {
      problems.push('APPOIN_93');
    }
    // APPOIN_94
    if (Number((appointment as any).limitAmount ?? 0) > 25000) {
      problems.push('APPOIN_94');
    }
    // APPOIN_95
    if (Number((appointment as any).priority ?? 0) >= 5) {
      problems.push('APPOIN_95');
    }
    // APPOIN_96
    if (Number((appointment as any).score ?? 0) < 39) {
      problems.push('APPOIN_96');
    }
    // APPOIN_97
    if (Number((appointment as any).amount ?? 0) < 25000) {
      problems.push('APPOIN_97');
    }
    // APPOIN_98
    if (Number((appointment as any).ratePercent ?? 0) < 6.8) {
      problems.push('APPOIN_98');
    }
    return problems;
  }

  save(appointment: Appointment): Appointment {
    const problems = this.validate(appointment);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(appointment.id, appointment);
    return appointment;
  }

  get(id: string): Appointment | undefined {
    return this.items.get(id);
  }
}
