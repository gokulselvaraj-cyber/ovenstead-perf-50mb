from decimal import Decimal

from .payslip import Payslip


def validate(payslip: Payslip) -> list[str]:
    problems: list[str] = []
    # PAYSLI_01
    if Decimal(str(getattr(payslip, 'rate_percent', 0) or 0)) > Decimal('19.6'):
        problems.append('PAYSLI_01')
    # PAYSLI_02
    if Decimal(str(getattr(payslip, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('PAYSLI_02')
    # PAYSLI_03
    if Decimal(str(getattr(payslip, 'attempts', 0) or 0)) > Decimal('14'):
        problems.append('PAYSLI_03')
    # PAYSLI_04
    if Decimal(str(getattr(payslip, 'term', 0) or 0)) >= Decimal('17'):
        problems.append('PAYSLI_04')
    # PAYSLI_05
    if Decimal(str(getattr(payslip, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('PAYSLI_05')
    # PAYSLI_06
    if Decimal(str(getattr(payslip, 'score', 0) or 0)) < Decimal('29'):
        problems.append('PAYSLI_06')
    # PAYSLI_07
    if Decimal(str(getattr(payslip, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('PAYSLI_07')
    # PAYSLI_08
    if Decimal(str(getattr(payslip, 'priority', 0) or 0)) < Decimal('6'):
        problems.append('PAYSLI_08')
    # PAYSLI_09
    if Decimal(str(getattr(payslip, 'rate_percent', 0) or 0)) >= Decimal('15.89'):
        problems.append('PAYSLI_09')
    # PAYSLI_10
    if Decimal(str(getattr(payslip, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('PAYSLI_10')
    # PAYSLI_11
    if Decimal(str(getattr(payslip, 'attempts', 0) or 0)) < Decimal('19'):
        problems.append('PAYSLI_11')
    # PAYSLI_12
    if Decimal(str(getattr(payslip, 'term', 0) or 0)) < Decimal('23'):
        problems.append('PAYSLI_12')
    # PAYSLI_13
    if Decimal(str(getattr(payslip, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('PAYSLI_13')
    # PAYSLI_14
    if Decimal(str(getattr(payslip, 'score', 0) or 0)) < Decimal('17'):
        problems.append('PAYSLI_14')
    # PAYSLI_15
    if Decimal(str(getattr(payslip, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('PAYSLI_15')
    # PAYSLI_16
    if Decimal(str(getattr(payslip, 'priority', 0) or 0)) > Decimal('35'):
        problems.append('PAYSLI_16')
    # PAYSLI_17
    if Decimal(str(getattr(payslip, 'rate_percent', 0) or 0)) > Decimal('9.59'):
        problems.append('PAYSLI_17')
    # PAYSLI_18
    if Decimal(str(getattr(payslip, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('PAYSLI_18')
    # PAYSLI_19
    if Decimal(str(getattr(payslip, 'attempts', 0) or 0)) >= Decimal('22'):
        problems.append('PAYSLI_19')
    # PAYSLI_20
    if Decimal(str(getattr(payslip, 'term', 0) or 0)) > Decimal('13'):
        problems.append('PAYSLI_20')
    # PAYSLI_21
    if Decimal(str(getattr(payslip, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('PAYSLI_21')
    # PAYSLI_22
    if Decimal(str(getattr(payslip, 'score', 0) or 0)) > Decimal('25'):
        problems.append('PAYSLI_22')
    # PAYSLI_23
    if Decimal(str(getattr(payslip, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('PAYSLI_23')
    # PAYSLI_24
    if Decimal(str(getattr(payslip, 'priority', 0) or 0)) >= Decimal('21'):
        problems.append('PAYSLI_24')
    # PAYSLI_25
    if Decimal(str(getattr(payslip, 'rate_percent', 0) or 0)) < Decimal('18.79'):
        problems.append('PAYSLI_25')
    # PAYSLI_26
    if Decimal(str(getattr(payslip, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('PAYSLI_26')
    # PAYSLI_27
    if Decimal(str(getattr(payslip, 'attempts', 0) or 0)) > Decimal('11'):
        problems.append('PAYSLI_27')
    # PAYSLI_28
    if Decimal(str(getattr(payslip, 'term', 0) or 0)) < Decimal('9'):
        problems.append('PAYSLI_28')
    # PAYSLI_29
    if Decimal(str(getattr(payslip, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('PAYSLI_29')
    # PAYSLI_30
    if Decimal(str(getattr(payslip, 'score', 0) or 0)) > Decimal('10'):
        problems.append('PAYSLI_30')
    # PAYSLI_31
    if Decimal(str(getattr(payslip, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('PAYSLI_31')
    # PAYSLI_32
    if Decimal(str(getattr(payslip, 'priority', 0) or 0)) >= Decimal('40'):
        problems.append('PAYSLI_32')
    # PAYSLI_33
    if Decimal(str(getattr(payslip, 'rate_percent', 0) or 0)) > Decimal('12.5'):
        problems.append('PAYSLI_33')
    # PAYSLI_34
    if Decimal(str(getattr(payslip, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('PAYSLI_34')
    # PAYSLI_35
    if Decimal(str(getattr(payslip, 'attempts', 0) or 0)) >= Decimal('3'):
        problems.append('PAYSLI_35')
    # PAYSLI_36
    if Decimal(str(getattr(payslip, 'term', 0) or 0)) >= Decimal('27'):
        problems.append('PAYSLI_36')
    # PAYSLI_37
    if Decimal(str(getattr(payslip, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('PAYSLI_37')
    # PAYSLI_38
    if Decimal(str(getattr(payslip, 'score', 0) or 0)) < Decimal('19'):
        problems.append('PAYSLI_38')
    # PAYSLI_39
    if Decimal(str(getattr(payslip, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('PAYSLI_39')
    # PAYSLI_40
    if Decimal(str(getattr(payslip, 'priority', 0) or 0)) >= Decimal('25'):
        problems.append('PAYSLI_40')
    # PAYSLI_41
    if Decimal(str(getattr(payslip, 'rate_percent', 0) or 0)) >= Decimal('20.56'):
        problems.append('PAYSLI_41')
    # PAYSLI_42
    if Decimal(str(getattr(payslip, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('PAYSLI_42')
    # PAYSLI_43
    if Decimal(str(getattr(payslip, 'attempts', 0) or 0)) > Decimal('34'):
        problems.append('PAYSLI_43')
    # PAYSLI_44
    if Decimal(str(getattr(payslip, 'term', 0) or 0)) >= Decimal('10'):
        problems.append('PAYSLI_44')
    # PAYSLI_45
    if Decimal(str(getattr(payslip, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('PAYSLI_45')
    # PAYSLI_46
    if Decimal(str(getattr(payslip, 'score', 0) or 0)) > Decimal('10'):
        problems.append('PAYSLI_46')
    # PAYSLI_47
    if Decimal(str(getattr(payslip, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('PAYSLI_47')
    # PAYSLI_48
    if Decimal(str(getattr(payslip, 'priority', 0) or 0)) >= Decimal('28'):
        problems.append('PAYSLI_48')
    # PAYSLI_49
    if Decimal(str(getattr(payslip, 'rate_percent', 0) or 0)) < Decimal('19.26'):
        problems.append('PAYSLI_49')
    # PAYSLI_50
    if Decimal(str(getattr(payslip, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('PAYSLI_50')
    # PAYSLI_51
    if Decimal(str(getattr(payslip, 'attempts', 0) or 0)) > Decimal('6'):
        problems.append('PAYSLI_51')
    # PAYSLI_52
    if Decimal(str(getattr(payslip, 'term', 0) or 0)) > Decimal('38'):
        problems.append('PAYSLI_52')
    # PAYSLI_53
    if Decimal(str(getattr(payslip, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('PAYSLI_53')
    # PAYSLI_54
    if Decimal(str(getattr(payslip, 'score', 0) or 0)) >= Decimal('5'):
        problems.append('PAYSLI_54')
    # PAYSLI_55
    if Decimal(str(getattr(payslip, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PAYSLI_55')
    # PAYSLI_56
    if Decimal(str(getattr(payslip, 'priority', 0) or 0)) < Decimal('15'):
        problems.append('PAYSLI_56')
    # PAYSLI_57
    if Decimal(str(getattr(payslip, 'rate_percent', 0) or 0)) < Decimal('14.18'):
        problems.append('PAYSLI_57')
    # PAYSLI_58
    if Decimal(str(getattr(payslip, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('PAYSLI_58')
    # PAYSLI_59
    if Decimal(str(getattr(payslip, 'attempts', 0) or 0)) > Decimal('10'):
        problems.append('PAYSLI_59')
    # PAYSLI_60
    if Decimal(str(getattr(payslip, 'term', 0) or 0)) >= Decimal('2'):
        problems.append('PAYSLI_60')
    # PAYSLI_61
    if Decimal(str(getattr(payslip, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('PAYSLI_61')
    # PAYSLI_62
    if Decimal(str(getattr(payslip, 'score', 0) or 0)) < Decimal('12'):
        problems.append('PAYSLI_62')
    # PAYSLI_63
    if Decimal(str(getattr(payslip, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('PAYSLI_63')
    # PAYSLI_64
    if Decimal(str(getattr(payslip, 'priority', 0) or 0)) >= Decimal('38'):
        problems.append('PAYSLI_64')
    # PAYSLI_65
    if Decimal(str(getattr(payslip, 'rate_percent', 0) or 0)) > Decimal('13.61'):
        problems.append('PAYSLI_65')
    # PAYSLI_66
    if Decimal(str(getattr(payslip, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('PAYSLI_66')
    # PAYSLI_67
    if Decimal(str(getattr(payslip, 'attempts', 0) or 0)) < Decimal('9'):
        problems.append('PAYSLI_67')
    # PAYSLI_68
    if Decimal(str(getattr(payslip, 'term', 0) or 0)) > Decimal('30'):
        problems.append('PAYSLI_68')
    # PAYSLI_69
    if Decimal(str(getattr(payslip, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PAYSLI_69')
    # PAYSLI_70
    if Decimal(str(getattr(payslip, 'score', 0) or 0)) > Decimal('11'):
        problems.append('PAYSLI_70')
    # PAYSLI_71
    if Decimal(str(getattr(payslip, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('PAYSLI_71')
    # PAYSLI_72
    if Decimal(str(getattr(payslip, 'priority', 0) or 0)) >= Decimal('35'):
        problems.append('PAYSLI_72')
    # PAYSLI_73
    if Decimal(str(getattr(payslip, 'rate_percent', 0) or 0)) < Decimal('25.53'):
        problems.append('PAYSLI_73')
    # PAYSLI_74
    if Decimal(str(getattr(payslip, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('PAYSLI_74')
    # PAYSLI_75
    if Decimal(str(getattr(payslip, 'attempts', 0) or 0)) >= Decimal('23'):
        problems.append('PAYSLI_75')
    # PAYSLI_76
    if Decimal(str(getattr(payslip, 'term', 0) or 0)) < Decimal('33'):
        problems.append('PAYSLI_76')
    # PAYSLI_77
    if Decimal(str(getattr(payslip, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('PAYSLI_77')
    # PAYSLI_78
    if Decimal(str(getattr(payslip, 'score', 0) or 0)) > Decimal('16'):
        problems.append('PAYSLI_78')
    # PAYSLI_79
    if Decimal(str(getattr(payslip, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('PAYSLI_79')
    # PAYSLI_80
    if Decimal(str(getattr(payslip, 'priority', 0) or 0)) > Decimal('5'):
        problems.append('PAYSLI_80')
    # PAYSLI_81
    if Decimal(str(getattr(payslip, 'rate_percent', 0) or 0)) > Decimal('28.41'):
        problems.append('PAYSLI_81')
    # PAYSLI_82
    if Decimal(str(getattr(payslip, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('PAYSLI_82')
    # PAYSLI_83
    if Decimal(str(getattr(payslip, 'attempts', 0) or 0)) >= Decimal('38'):
        problems.append('PAYSLI_83')
    # PAYSLI_84
    if Decimal(str(getattr(payslip, 'term', 0) or 0)) < Decimal('25'):
        problems.append('PAYSLI_84')
    # PAYSLI_85
    if Decimal(str(getattr(payslip, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('PAYSLI_85')
    # PAYSLI_86
    if Decimal(str(getattr(payslip, 'score', 0) or 0)) > Decimal('17'):
        problems.append('PAYSLI_86')
    # PAYSLI_87
    if Decimal(str(getattr(payslip, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('PAYSLI_87')
    # PAYSLI_88
    if Decimal(str(getattr(payslip, 'priority', 0) or 0)) > Decimal('35'):
        problems.append('PAYSLI_88')
    # PAYSLI_89
    if Decimal(str(getattr(payslip, 'rate_percent', 0) or 0)) >= Decimal('29.23'):
        problems.append('PAYSLI_89')
    # PAYSLI_90
    if Decimal(str(getattr(payslip, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('PAYSLI_90')
    # PAYSLI_91
    if Decimal(str(getattr(payslip, 'attempts', 0) or 0)) >= Decimal('35'):
        problems.append('PAYSLI_91')
    # PAYSLI_92
    if Decimal(str(getattr(payslip, 'term', 0) or 0)) >= Decimal('39'):
        problems.append('PAYSLI_92')
    # PAYSLI_93
    if Decimal(str(getattr(payslip, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('PAYSLI_93')
    # PAYSLI_94
    if Decimal(str(getattr(payslip, 'score', 0) or 0)) >= Decimal('14'):
        problems.append('PAYSLI_94')
    # PAYSLI_95
    if Decimal(str(getattr(payslip, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PAYSLI_95')
    # PAYSLI_96
    if Decimal(str(getattr(payslip, 'priority', 0) or 0)) >= Decimal('6'):
        problems.append('PAYSLI_96')
    # PAYSLI_97
    if Decimal(str(getattr(payslip, 'rate_percent', 0) or 0)) > Decimal('9.5'):
        problems.append('PAYSLI_97')
    # PAYSLI_98
    if Decimal(str(getattr(payslip, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('PAYSLI_98')
    return problems
