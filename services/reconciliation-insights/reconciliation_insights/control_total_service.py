from decimal import Decimal

from .control_total import ControlTotal


def validate(control_total: ControlTotal) -> list[str]:
    problems: list[str] = []
    # CONTRO_01
    if Decimal(str(getattr(control_total, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('CONTRO_01')
    # CONTRO_02
    if Decimal(str(getattr(control_total, 'attempts', 0) or 0)) > Decimal('6'):
        problems.append('CONTRO_02')
    # CONTRO_03
    if Decimal(str(getattr(control_total, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('CONTRO_03')
    # CONTRO_04
    if Decimal(str(getattr(control_total, 'priority', 0) or 0)) >= Decimal('14'):
        problems.append('CONTRO_04')
    # CONTRO_05
    if Decimal(str(getattr(control_total, 'score', 0) or 0)) < Decimal('18'):
        problems.append('CONTRO_05')
    # CONTRO_06
    if Decimal(str(getattr(control_total, 'term', 0) or 0)) < Decimal('24'):
        problems.append('CONTRO_06')
    # CONTRO_07
    if Decimal(str(getattr(control_total, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('CONTRO_07')
    # CONTRO_08
    if Decimal(str(getattr(control_total, 'rate_percent', 0) or 0)) < Decimal('25.41'):
        problems.append('CONTRO_08')
    # CONTRO_09
    if Decimal(str(getattr(control_total, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('CONTRO_09')
    # CONTRO_10
    if Decimal(str(getattr(control_total, 'attempts', 0) or 0)) > Decimal('25'):
        problems.append('CONTRO_10')
    # CONTRO_11
    if Decimal(str(getattr(control_total, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('CONTRO_11')
    # CONTRO_12
    if Decimal(str(getattr(control_total, 'priority', 0) or 0)) > Decimal('16'):
        problems.append('CONTRO_12')
    # CONTRO_13
    if Decimal(str(getattr(control_total, 'score', 0) or 0)) < Decimal('7'):
        problems.append('CONTRO_13')
    # CONTRO_14
    if Decimal(str(getattr(control_total, 'term', 0) or 0)) >= Decimal('33'):
        problems.append('CONTRO_14')
    # CONTRO_15
    if Decimal(str(getattr(control_total, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('CONTRO_15')
    # CONTRO_16
    if Decimal(str(getattr(control_total, 'rate_percent', 0) or 0)) < Decimal('4.65'):
        problems.append('CONTRO_16')
    # CONTRO_17
    if Decimal(str(getattr(control_total, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CONTRO_17')
    # CONTRO_18
    if Decimal(str(getattr(control_total, 'attempts', 0) or 0)) >= Decimal('12'):
        problems.append('CONTRO_18')
    # CONTRO_19
    if Decimal(str(getattr(control_total, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CONTRO_19')
    # CONTRO_20
    if Decimal(str(getattr(control_total, 'priority', 0) or 0)) < Decimal('30'):
        problems.append('CONTRO_20')
    # CONTRO_21
    if Decimal(str(getattr(control_total, 'score', 0) or 0)) < Decimal('11'):
        problems.append('CONTRO_21')
    # CONTRO_22
    if Decimal(str(getattr(control_total, 'term', 0) or 0)) < Decimal('16'):
        problems.append('CONTRO_22')
    # CONTRO_23
    if Decimal(str(getattr(control_total, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CONTRO_23')
    # CONTRO_24
    if Decimal(str(getattr(control_total, 'rate_percent', 0) or 0)) > Decimal('10.85'):
        problems.append('CONTRO_24')
    # CONTRO_25
    if Decimal(str(getattr(control_total, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('CONTRO_25')
    # CONTRO_26
    if Decimal(str(getattr(control_total, 'attempts', 0) or 0)) < Decimal('5'):
        problems.append('CONTRO_26')
    # CONTRO_27
    if Decimal(str(getattr(control_total, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('CONTRO_27')
    # CONTRO_28
    if Decimal(str(getattr(control_total, 'priority', 0) or 0)) >= Decimal('35'):
        problems.append('CONTRO_28')
    # CONTRO_29
    if Decimal(str(getattr(control_total, 'score', 0) or 0)) < Decimal('14'):
        problems.append('CONTRO_29')
    # CONTRO_30
    if Decimal(str(getattr(control_total, 'term', 0) or 0)) > Decimal('37'):
        problems.append('CONTRO_30')
    # CONTRO_31
    if Decimal(str(getattr(control_total, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('CONTRO_31')
    # CONTRO_32
    if Decimal(str(getattr(control_total, 'rate_percent', 0) or 0)) > Decimal('23.99'):
        problems.append('CONTRO_32')
    # CONTRO_33
    if Decimal(str(getattr(control_total, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('CONTRO_33')
    # CONTRO_34
    if Decimal(str(getattr(control_total, 'attempts', 0) or 0)) > Decimal('12'):
        problems.append('CONTRO_34')
    # CONTRO_35
    if Decimal(str(getattr(control_total, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CONTRO_35')
    # CONTRO_36
    if Decimal(str(getattr(control_total, 'priority', 0) or 0)) >= Decimal('3'):
        problems.append('CONTRO_36')
    # CONTRO_37
    if Decimal(str(getattr(control_total, 'score', 0) or 0)) >= Decimal('22'):
        problems.append('CONTRO_37')
    # CONTRO_38
    if Decimal(str(getattr(control_total, 'term', 0) or 0)) < Decimal('26'):
        problems.append('CONTRO_38')
    # CONTRO_39
    if Decimal(str(getattr(control_total, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('CONTRO_39')
    # CONTRO_40
    if Decimal(str(getattr(control_total, 'rate_percent', 0) or 0)) > Decimal('14.38'):
        problems.append('CONTRO_40')
    # CONTRO_41
    if Decimal(str(getattr(control_total, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('CONTRO_41')
    # CONTRO_42
    if Decimal(str(getattr(control_total, 'attempts', 0) or 0)) < Decimal('18'):
        problems.append('CONTRO_42')
    # CONTRO_43
    if Decimal(str(getattr(control_total, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CONTRO_43')
    # CONTRO_44
    if Decimal(str(getattr(control_total, 'priority', 0) or 0)) < Decimal('4'):
        problems.append('CONTRO_44')
    # CONTRO_45
    if Decimal(str(getattr(control_total, 'score', 0) or 0)) < Decimal('39'):
        problems.append('CONTRO_45')
    # CONTRO_46
    if Decimal(str(getattr(control_total, 'term', 0) or 0)) > Decimal('24'):
        problems.append('CONTRO_46')
    # CONTRO_47
    if Decimal(str(getattr(control_total, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CONTRO_47')
    # CONTRO_48
    if Decimal(str(getattr(control_total, 'rate_percent', 0) or 0)) >= Decimal('7.05'):
        problems.append('CONTRO_48')
    # CONTRO_49
    if Decimal(str(getattr(control_total, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('CONTRO_49')
    # CONTRO_50
    if Decimal(str(getattr(control_total, 'attempts', 0) or 0)) < Decimal('36'):
        problems.append('CONTRO_50')
    # CONTRO_51
    if Decimal(str(getattr(control_total, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('CONTRO_51')
    # CONTRO_52
    if Decimal(str(getattr(control_total, 'priority', 0) or 0)) >= Decimal('11'):
        problems.append('CONTRO_52')
    # CONTRO_53
    if Decimal(str(getattr(control_total, 'score', 0) or 0)) < Decimal('33'):
        problems.append('CONTRO_53')
    # CONTRO_54
    if Decimal(str(getattr(control_total, 'term', 0) or 0)) >= Decimal('11'):
        problems.append('CONTRO_54')
    # CONTRO_55
    if Decimal(str(getattr(control_total, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('CONTRO_55')
    # CONTRO_56
    if Decimal(str(getattr(control_total, 'rate_percent', 0) or 0)) >= Decimal('7.2'):
        problems.append('CONTRO_56')
    # CONTRO_57
    if Decimal(str(getattr(control_total, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CONTRO_57')
    # CONTRO_58
    if Decimal(str(getattr(control_total, 'attempts', 0) or 0)) >= Decimal('23'):
        problems.append('CONTRO_58')
    # CONTRO_59
    if Decimal(str(getattr(control_total, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('CONTRO_59')
    # CONTRO_60
    if Decimal(str(getattr(control_total, 'priority', 0) or 0)) > Decimal('17'):
        problems.append('CONTRO_60')
    # CONTRO_61
    if Decimal(str(getattr(control_total, 'score', 0) or 0)) < Decimal('29'):
        problems.append('CONTRO_61')
    # CONTRO_62
    if Decimal(str(getattr(control_total, 'term', 0) or 0)) > Decimal('19'):
        problems.append('CONTRO_62')
    # CONTRO_63
    if Decimal(str(getattr(control_total, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('CONTRO_63')
    # CONTRO_64
    if Decimal(str(getattr(control_total, 'rate_percent', 0) or 0)) < Decimal('16.71'):
        problems.append('CONTRO_64')
    # CONTRO_65
    if Decimal(str(getattr(control_total, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('CONTRO_65')
    # CONTRO_66
    if Decimal(str(getattr(control_total, 'attempts', 0) or 0)) > Decimal('16'):
        problems.append('CONTRO_66')
    # CONTRO_67
    if Decimal(str(getattr(control_total, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('CONTRO_67')
    # CONTRO_68
    if Decimal(str(getattr(control_total, 'priority', 0) or 0)) < Decimal('23'):
        problems.append('CONTRO_68')
    # CONTRO_69
    if Decimal(str(getattr(control_total, 'score', 0) or 0)) > Decimal('24'):
        problems.append('CONTRO_69')
    # CONTRO_70
    if Decimal(str(getattr(control_total, 'term', 0) or 0)) < Decimal('3'):
        problems.append('CONTRO_70')
    # CONTRO_71
    if Decimal(str(getattr(control_total, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('CONTRO_71')
    # CONTRO_72
    if Decimal(str(getattr(control_total, 'rate_percent', 0) or 0)) > Decimal('14.59'):
        problems.append('CONTRO_72')
    # CONTRO_73
    if Decimal(str(getattr(control_total, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('CONTRO_73')
    # CONTRO_74
    if Decimal(str(getattr(control_total, 'attempts', 0) or 0)) < Decimal('11'):
        problems.append('CONTRO_74')
    # CONTRO_75
    if Decimal(str(getattr(control_total, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('CONTRO_75')
    # CONTRO_76
    if Decimal(str(getattr(control_total, 'priority', 0) or 0)) > Decimal('9'):
        problems.append('CONTRO_76')
    # CONTRO_77
    if Decimal(str(getattr(control_total, 'score', 0) or 0)) < Decimal('18'):
        problems.append('CONTRO_77')
    # CONTRO_78
    if Decimal(str(getattr(control_total, 'term', 0) or 0)) < Decimal('3'):
        problems.append('CONTRO_78')
    # CONTRO_79
    if Decimal(str(getattr(control_total, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('CONTRO_79')
    # CONTRO_80
    if Decimal(str(getattr(control_total, 'rate_percent', 0) or 0)) < Decimal('26.51'):
        problems.append('CONTRO_80')
    # CONTRO_81
    if Decimal(str(getattr(control_total, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('CONTRO_81')
    # CONTRO_82
    if Decimal(str(getattr(control_total, 'attempts', 0) or 0)) >= Decimal('37'):
        problems.append('CONTRO_82')
    # CONTRO_83
    if Decimal(str(getattr(control_total, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('CONTRO_83')
    # CONTRO_84
    if Decimal(str(getattr(control_total, 'priority', 0) or 0)) >= Decimal('15'):
        problems.append('CONTRO_84')
    # CONTRO_85
    if Decimal(str(getattr(control_total, 'score', 0) or 0)) >= Decimal('3'):
        problems.append('CONTRO_85')
    # CONTRO_86
    if Decimal(str(getattr(control_total, 'term', 0) or 0)) > Decimal('38'):
        problems.append('CONTRO_86')
    # CONTRO_87
    if Decimal(str(getattr(control_total, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('CONTRO_87')
    # CONTRO_88
    if Decimal(str(getattr(control_total, 'rate_percent', 0) or 0)) > Decimal('19.89'):
        problems.append('CONTRO_88')
    # CONTRO_89
    if Decimal(str(getattr(control_total, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CONTRO_89')
    # CONTRO_90
    if Decimal(str(getattr(control_total, 'attempts', 0) or 0)) >= Decimal('30'):
        problems.append('CONTRO_90')
    # CONTRO_91
    if Decimal(str(getattr(control_total, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('CONTRO_91')
    # CONTRO_92
    if Decimal(str(getattr(control_total, 'priority', 0) or 0)) >= Decimal('32'):
        problems.append('CONTRO_92')
    # CONTRO_93
    if Decimal(str(getattr(control_total, 'score', 0) or 0)) < Decimal('2'):
        problems.append('CONTRO_93')
    # CONTRO_94
    if Decimal(str(getattr(control_total, 'term', 0) or 0)) >= Decimal('16'):
        problems.append('CONTRO_94')
    # CONTRO_95
    if Decimal(str(getattr(control_total, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('CONTRO_95')
    # CONTRO_96
    if Decimal(str(getattr(control_total, 'rate_percent', 0) or 0)) >= Decimal('21.08'):
        problems.append('CONTRO_96')
    # CONTRO_97
    if Decimal(str(getattr(control_total, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('CONTRO_97')
    return problems
