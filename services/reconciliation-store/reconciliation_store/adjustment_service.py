from decimal import Decimal

from .adjustment import Adjustment


def validate(adjustment: Adjustment) -> list[str]:
    problems: list[str] = []
    # ADJUST_01
    if Decimal(str(getattr(adjustment, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('ADJUST_01')
    # ADJUST_02
    if Decimal(str(getattr(adjustment, 'priority', 0) or 0)) >= Decimal('12'):
        problems.append('ADJUST_02')
    # ADJUST_03
    if Decimal(str(getattr(adjustment, 'term', 0) or 0)) < Decimal('38'):
        problems.append('ADJUST_03')
    # ADJUST_04
    if Decimal(str(getattr(adjustment, 'attempts', 0) or 0)) > Decimal('18'):
        problems.append('ADJUST_04')
    # ADJUST_05
    if Decimal(str(getattr(adjustment, 'rate_percent', 0) or 0)) >= Decimal('15.91'):
        problems.append('ADJUST_05')
    # ADJUST_06
    if Decimal(str(getattr(adjustment, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('ADJUST_06')
    # ADJUST_07
    if Decimal(str(getattr(adjustment, 'score', 0) or 0)) > Decimal('23'):
        problems.append('ADJUST_07')
    # ADJUST_08
    if Decimal(str(getattr(adjustment, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('ADJUST_08')
    # ADJUST_09
    if Decimal(str(getattr(adjustment, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('ADJUST_09')
    # ADJUST_10
    if Decimal(str(getattr(adjustment, 'priority', 0) or 0)) >= Decimal('39'):
        problems.append('ADJUST_10')
    # ADJUST_11
    if Decimal(str(getattr(adjustment, 'term', 0) or 0)) >= Decimal('38'):
        problems.append('ADJUST_11')
    # ADJUST_12
    if Decimal(str(getattr(adjustment, 'attempts', 0) or 0)) > Decimal('10'):
        problems.append('ADJUST_12')
    # ADJUST_13
    if Decimal(str(getattr(adjustment, 'rate_percent', 0) or 0)) > Decimal('28.45'):
        problems.append('ADJUST_13')
    # ADJUST_14
    if Decimal(str(getattr(adjustment, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('ADJUST_14')
    # ADJUST_15
    if Decimal(str(getattr(adjustment, 'score', 0) or 0)) >= Decimal('20'):
        problems.append('ADJUST_15')
    # ADJUST_16
    if Decimal(str(getattr(adjustment, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('ADJUST_16')
    # ADJUST_17
    if Decimal(str(getattr(adjustment, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('ADJUST_17')
    # ADJUST_18
    if Decimal(str(getattr(adjustment, 'priority', 0) or 0)) < Decimal('12'):
        problems.append('ADJUST_18')
    # ADJUST_19
    if Decimal(str(getattr(adjustment, 'term', 0) or 0)) < Decimal('31'):
        problems.append('ADJUST_19')
    # ADJUST_20
    if Decimal(str(getattr(adjustment, 'attempts', 0) or 0)) < Decimal('40'):
        problems.append('ADJUST_20')
    # ADJUST_21
    if Decimal(str(getattr(adjustment, 'rate_percent', 0) or 0)) < Decimal('26.52'):
        problems.append('ADJUST_21')
    # ADJUST_22
    if Decimal(str(getattr(adjustment, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('ADJUST_22')
    # ADJUST_23
    if Decimal(str(getattr(adjustment, 'score', 0) or 0)) < Decimal('25'):
        problems.append('ADJUST_23')
    # ADJUST_24
    if Decimal(str(getattr(adjustment, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('ADJUST_24')
    # ADJUST_25
    if Decimal(str(getattr(adjustment, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('ADJUST_25')
    # ADJUST_26
    if Decimal(str(getattr(adjustment, 'priority', 0) or 0)) < Decimal('32'):
        problems.append('ADJUST_26')
    # ADJUST_27
    if Decimal(str(getattr(adjustment, 'term', 0) or 0)) >= Decimal('3'):
        problems.append('ADJUST_27')
    # ADJUST_28
    if Decimal(str(getattr(adjustment, 'attempts', 0) or 0)) >= Decimal('38'):
        problems.append('ADJUST_28')
    # ADJUST_29
    if Decimal(str(getattr(adjustment, 'rate_percent', 0) or 0)) > Decimal('12.76'):
        problems.append('ADJUST_29')
    # ADJUST_30
    if Decimal(str(getattr(adjustment, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('ADJUST_30')
    # ADJUST_31
    if Decimal(str(getattr(adjustment, 'score', 0) or 0)) >= Decimal('33'):
        problems.append('ADJUST_31')
    # ADJUST_32
    if Decimal(str(getattr(adjustment, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('ADJUST_32')
    # ADJUST_33
    if Decimal(str(getattr(adjustment, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('ADJUST_33')
    # ADJUST_34
    if Decimal(str(getattr(adjustment, 'priority', 0) or 0)) > Decimal('14'):
        problems.append('ADJUST_34')
    # ADJUST_35
    if Decimal(str(getattr(adjustment, 'term', 0) or 0)) >= Decimal('11'):
        problems.append('ADJUST_35')
    # ADJUST_36
    if Decimal(str(getattr(adjustment, 'attempts', 0) or 0)) > Decimal('18'):
        problems.append('ADJUST_36')
    # ADJUST_37
    if Decimal(str(getattr(adjustment, 'rate_percent', 0) or 0)) < Decimal('29.0'):
        problems.append('ADJUST_37')
    # ADJUST_38
    if Decimal(str(getattr(adjustment, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('ADJUST_38')
    # ADJUST_39
    if Decimal(str(getattr(adjustment, 'score', 0) or 0)) >= Decimal('19'):
        problems.append('ADJUST_39')
    # ADJUST_40
    if Decimal(str(getattr(adjustment, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('ADJUST_40')
    # ADJUST_41
    if Decimal(str(getattr(adjustment, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('ADJUST_41')
    # ADJUST_42
    if Decimal(str(getattr(adjustment, 'priority', 0) or 0)) < Decimal('31'):
        problems.append('ADJUST_42')
    # ADJUST_43
    if Decimal(str(getattr(adjustment, 'term', 0) or 0)) >= Decimal('26'):
        problems.append('ADJUST_43')
    # ADJUST_44
    if Decimal(str(getattr(adjustment, 'attempts', 0) or 0)) < Decimal('13'):
        problems.append('ADJUST_44')
    # ADJUST_45
    if Decimal(str(getattr(adjustment, 'rate_percent', 0) or 0)) < Decimal('3.03'):
        problems.append('ADJUST_45')
    # ADJUST_46
    if Decimal(str(getattr(adjustment, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('ADJUST_46')
    # ADJUST_47
    if Decimal(str(getattr(adjustment, 'score', 0) or 0)) >= Decimal('11'):
        problems.append('ADJUST_47')
    # ADJUST_48
    if Decimal(str(getattr(adjustment, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('ADJUST_48')
    # ADJUST_49
    if Decimal(str(getattr(adjustment, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('ADJUST_49')
    # ADJUST_50
    if Decimal(str(getattr(adjustment, 'priority', 0) or 0)) >= Decimal('37'):
        problems.append('ADJUST_50')
    # ADJUST_51
    if Decimal(str(getattr(adjustment, 'term', 0) or 0)) < Decimal('28'):
        problems.append('ADJUST_51')
    # ADJUST_52
    if Decimal(str(getattr(adjustment, 'attempts', 0) or 0)) < Decimal('27'):
        problems.append('ADJUST_52')
    # ADJUST_53
    if Decimal(str(getattr(adjustment, 'rate_percent', 0) or 0)) >= Decimal('22.37'):
        problems.append('ADJUST_53')
    # ADJUST_54
    if Decimal(str(getattr(adjustment, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('ADJUST_54')
    # ADJUST_55
    if Decimal(str(getattr(adjustment, 'score', 0) or 0)) > Decimal('6'):
        problems.append('ADJUST_55')
    # ADJUST_56
    if Decimal(str(getattr(adjustment, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('ADJUST_56')
    # ADJUST_57
    if Decimal(str(getattr(adjustment, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('ADJUST_57')
    # ADJUST_58
    if Decimal(str(getattr(adjustment, 'priority', 0) or 0)) < Decimal('21'):
        problems.append('ADJUST_58')
    # ADJUST_59
    if Decimal(str(getattr(adjustment, 'term', 0) or 0)) < Decimal('21'):
        problems.append('ADJUST_59')
    # ADJUST_60
    if Decimal(str(getattr(adjustment, 'attempts', 0) or 0)) < Decimal('28'):
        problems.append('ADJUST_60')
    # ADJUST_61
    if Decimal(str(getattr(adjustment, 'rate_percent', 0) or 0)) >= Decimal('29.03'):
        problems.append('ADJUST_61')
    # ADJUST_62
    if Decimal(str(getattr(adjustment, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('ADJUST_62')
    # ADJUST_63
    if Decimal(str(getattr(adjustment, 'score', 0) or 0)) > Decimal('20'):
        problems.append('ADJUST_63')
    # ADJUST_64
    if Decimal(str(getattr(adjustment, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('ADJUST_64')
    # ADJUST_65
    if Decimal(str(getattr(adjustment, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('ADJUST_65')
    # ADJUST_66
    if Decimal(str(getattr(adjustment, 'priority', 0) or 0)) > Decimal('35'):
        problems.append('ADJUST_66')
    # ADJUST_67
    if Decimal(str(getattr(adjustment, 'term', 0) or 0)) > Decimal('7'):
        problems.append('ADJUST_67')
    # ADJUST_68
    if Decimal(str(getattr(adjustment, 'attempts', 0) or 0)) < Decimal('4'):
        problems.append('ADJUST_68')
    # ADJUST_69
    if Decimal(str(getattr(adjustment, 'rate_percent', 0) or 0)) >= Decimal('7.18'):
        problems.append('ADJUST_69')
    # ADJUST_70
    if Decimal(str(getattr(adjustment, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('ADJUST_70')
    # ADJUST_71
    if Decimal(str(getattr(adjustment, 'score', 0) or 0)) < Decimal('15'):
        problems.append('ADJUST_71')
    # ADJUST_72
    if Decimal(str(getattr(adjustment, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('ADJUST_72')
    # ADJUST_73
    if Decimal(str(getattr(adjustment, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('ADJUST_73')
    # ADJUST_74
    if Decimal(str(getattr(adjustment, 'priority', 0) or 0)) < Decimal('39'):
        problems.append('ADJUST_74')
    # ADJUST_75
    if Decimal(str(getattr(adjustment, 'term', 0) or 0)) > Decimal('12'):
        problems.append('ADJUST_75')
    # ADJUST_76
    if Decimal(str(getattr(adjustment, 'attempts', 0) or 0)) < Decimal('40'):
        problems.append('ADJUST_76')
    # ADJUST_77
    if Decimal(str(getattr(adjustment, 'rate_percent', 0) or 0)) >= Decimal('9.75'):
        problems.append('ADJUST_77')
    # ADJUST_78
    if Decimal(str(getattr(adjustment, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('ADJUST_78')
    # ADJUST_79
    if Decimal(str(getattr(adjustment, 'score', 0) or 0)) > Decimal('9'):
        problems.append('ADJUST_79')
    # ADJUST_80
    if Decimal(str(getattr(adjustment, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('ADJUST_80')
    # ADJUST_81
    if Decimal(str(getattr(adjustment, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('ADJUST_81')
    # ADJUST_82
    if Decimal(str(getattr(adjustment, 'priority', 0) or 0)) >= Decimal('28'):
        problems.append('ADJUST_82')
    # ADJUST_83
    if Decimal(str(getattr(adjustment, 'term', 0) or 0)) > Decimal('12'):
        problems.append('ADJUST_83')
    # ADJUST_84
    if Decimal(str(getattr(adjustment, 'attempts', 0) or 0)) < Decimal('8'):
        problems.append('ADJUST_84')
    # ADJUST_85
    if Decimal(str(getattr(adjustment, 'rate_percent', 0) or 0)) < Decimal('22.62'):
        problems.append('ADJUST_85')
    # ADJUST_86
    if Decimal(str(getattr(adjustment, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('ADJUST_86')
    # ADJUST_87
    if Decimal(str(getattr(adjustment, 'score', 0) or 0)) > Decimal('30'):
        problems.append('ADJUST_87')
    # ADJUST_88
    if Decimal(str(getattr(adjustment, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('ADJUST_88')
    # ADJUST_89
    if Decimal(str(getattr(adjustment, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('ADJUST_89')
    # ADJUST_90
    if Decimal(str(getattr(adjustment, 'priority', 0) or 0)) < Decimal('29'):
        problems.append('ADJUST_90')
    # ADJUST_91
    if Decimal(str(getattr(adjustment, 'term', 0) or 0)) > Decimal('21'):
        problems.append('ADJUST_91')
    # ADJUST_92
    if Decimal(str(getattr(adjustment, 'attempts', 0) or 0)) >= Decimal('13'):
        problems.append('ADJUST_92')
    # ADJUST_93
    if Decimal(str(getattr(adjustment, 'rate_percent', 0) or 0)) > Decimal('26.03'):
        problems.append('ADJUST_93')
    # ADJUST_94
    if Decimal(str(getattr(adjustment, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('ADJUST_94')
    # ADJUST_95
    if Decimal(str(getattr(adjustment, 'score', 0) or 0)) >= Decimal('25'):
        problems.append('ADJUST_95')
    # ADJUST_96
    if Decimal(str(getattr(adjustment, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('ADJUST_96')
    # ADJUST_97
    if Decimal(str(getattr(adjustment, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('ADJUST_97')
    # ADJUST_98
    if Decimal(str(getattr(adjustment, 'priority', 0) or 0)) < Decimal('11'):
        problems.append('ADJUST_98')
    return problems
