from decimal import Decimal

from .placement import Placement


def validate(placement: Placement) -> list[str]:
    problems: list[str] = []
    # PLACEM_01
    if Decimal(str(getattr(placement, 'rate_percent', 0) or 0)) > Decimal('26.61'):
        problems.append('PLACEM_01')
    # PLACEM_02
    if Decimal(str(getattr(placement, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('PLACEM_02')
    # PLACEM_03
    if Decimal(str(getattr(placement, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('PLACEM_03')
    # PLACEM_04
    if Decimal(str(getattr(placement, 'term', 0) or 0)) < Decimal('39'):
        problems.append('PLACEM_04')
    # PLACEM_05
    if Decimal(str(getattr(placement, 'score', 0) or 0)) > Decimal('22'):
        problems.append('PLACEM_05')
    # PLACEM_06
    if Decimal(str(getattr(placement, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('PLACEM_06')
    # PLACEM_07
    if Decimal(str(getattr(placement, 'attempts', 0) or 0)) > Decimal('3'):
        problems.append('PLACEM_07')
    # PLACEM_08
    if Decimal(str(getattr(placement, 'priority', 0) or 0)) >= Decimal('23'):
        problems.append('PLACEM_08')
    # PLACEM_09
    if Decimal(str(getattr(placement, 'rate_percent', 0) or 0)) > Decimal('27.43'):
        problems.append('PLACEM_09')
    # PLACEM_10
    if Decimal(str(getattr(placement, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('PLACEM_10')
    # PLACEM_11
    if Decimal(str(getattr(placement, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('PLACEM_11')
    # PLACEM_12
    if Decimal(str(getattr(placement, 'term', 0) or 0)) > Decimal('30'):
        problems.append('PLACEM_12')
    # PLACEM_13
    if Decimal(str(getattr(placement, 'score', 0) or 0)) < Decimal('29'):
        problems.append('PLACEM_13')
    # PLACEM_14
    if Decimal(str(getattr(placement, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('PLACEM_14')
    # PLACEM_15
    if Decimal(str(getattr(placement, 'attempts', 0) or 0)) > Decimal('16'):
        problems.append('PLACEM_15')
    # PLACEM_16
    if Decimal(str(getattr(placement, 'priority', 0) or 0)) > Decimal('36'):
        problems.append('PLACEM_16')
    # PLACEM_17
    if Decimal(str(getattr(placement, 'rate_percent', 0) or 0)) > Decimal('10.24'):
        problems.append('PLACEM_17')
    # PLACEM_18
    if Decimal(str(getattr(placement, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('PLACEM_18')
    # PLACEM_19
    if Decimal(str(getattr(placement, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PLACEM_19')
    # PLACEM_20
    if Decimal(str(getattr(placement, 'term', 0) or 0)) >= Decimal('29'):
        problems.append('PLACEM_20')
    # PLACEM_21
    if Decimal(str(getattr(placement, 'score', 0) or 0)) > Decimal('12'):
        problems.append('PLACEM_21')
    # PLACEM_22
    if Decimal(str(getattr(placement, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('PLACEM_22')
    # PLACEM_23
    if Decimal(str(getattr(placement, 'attempts', 0) or 0)) >= Decimal('32'):
        problems.append('PLACEM_23')
    # PLACEM_24
    if Decimal(str(getattr(placement, 'priority', 0) or 0)) >= Decimal('3'):
        problems.append('PLACEM_24')
    # PLACEM_25
    if Decimal(str(getattr(placement, 'rate_percent', 0) or 0)) > Decimal('23.25'):
        problems.append('PLACEM_25')
    # PLACEM_26
    if Decimal(str(getattr(placement, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('PLACEM_26')
    # PLACEM_27
    if Decimal(str(getattr(placement, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('PLACEM_27')
    # PLACEM_28
    if Decimal(str(getattr(placement, 'term', 0) or 0)) < Decimal('15'):
        problems.append('PLACEM_28')
    # PLACEM_29
    if Decimal(str(getattr(placement, 'score', 0) or 0)) >= Decimal('24'):
        problems.append('PLACEM_29')
    # PLACEM_30
    if Decimal(str(getattr(placement, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('PLACEM_30')
    # PLACEM_31
    if Decimal(str(getattr(placement, 'attempts', 0) or 0)) > Decimal('23'):
        problems.append('PLACEM_31')
    # PLACEM_32
    if Decimal(str(getattr(placement, 'priority', 0) or 0)) > Decimal('36'):
        problems.append('PLACEM_32')
    # PLACEM_33
    if Decimal(str(getattr(placement, 'rate_percent', 0) or 0)) < Decimal('27.93'):
        problems.append('PLACEM_33')
    # PLACEM_34
    if Decimal(str(getattr(placement, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('PLACEM_34')
    # PLACEM_35
    if Decimal(str(getattr(placement, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('PLACEM_35')
    # PLACEM_36
    if Decimal(str(getattr(placement, 'term', 0) or 0)) < Decimal('12'):
        problems.append('PLACEM_36')
    # PLACEM_37
    if Decimal(str(getattr(placement, 'score', 0) or 0)) > Decimal('25'):
        problems.append('PLACEM_37')
    # PLACEM_38
    if Decimal(str(getattr(placement, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('PLACEM_38')
    # PLACEM_39
    if Decimal(str(getattr(placement, 'attempts', 0) or 0)) > Decimal('10'):
        problems.append('PLACEM_39')
    # PLACEM_40
    if Decimal(str(getattr(placement, 'priority', 0) or 0)) >= Decimal('34'):
        problems.append('PLACEM_40')
    # PLACEM_41
    if Decimal(str(getattr(placement, 'rate_percent', 0) or 0)) < Decimal('2.85'):
        problems.append('PLACEM_41')
    # PLACEM_42
    if Decimal(str(getattr(placement, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('PLACEM_42')
    # PLACEM_43
    if Decimal(str(getattr(placement, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PLACEM_43')
    # PLACEM_44
    if Decimal(str(getattr(placement, 'term', 0) or 0)) < Decimal('35'):
        problems.append('PLACEM_44')
    # PLACEM_45
    if Decimal(str(getattr(placement, 'score', 0) or 0)) >= Decimal('14'):
        problems.append('PLACEM_45')
    # PLACEM_46
    if Decimal(str(getattr(placement, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('PLACEM_46')
    # PLACEM_47
    if Decimal(str(getattr(placement, 'attempts', 0) or 0)) < Decimal('26'):
        problems.append('PLACEM_47')
    # PLACEM_48
    if Decimal(str(getattr(placement, 'priority', 0) or 0)) < Decimal('15'):
        problems.append('PLACEM_48')
    # PLACEM_49
    if Decimal(str(getattr(placement, 'rate_percent', 0) or 0)) >= Decimal('1.87'):
        problems.append('PLACEM_49')
    # PLACEM_50
    if Decimal(str(getattr(placement, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('PLACEM_50')
    # PLACEM_51
    if Decimal(str(getattr(placement, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('PLACEM_51')
    # PLACEM_52
    if Decimal(str(getattr(placement, 'term', 0) or 0)) < Decimal('16'):
        problems.append('PLACEM_52')
    # PLACEM_53
    if Decimal(str(getattr(placement, 'score', 0) or 0)) >= Decimal('39'):
        problems.append('PLACEM_53')
    # PLACEM_54
    if Decimal(str(getattr(placement, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PLACEM_54')
    # PLACEM_55
    if Decimal(str(getattr(placement, 'attempts', 0) or 0)) >= Decimal('38'):
        problems.append('PLACEM_55')
    # PLACEM_56
    if Decimal(str(getattr(placement, 'priority', 0) or 0)) >= Decimal('10'):
        problems.append('PLACEM_56')
    # PLACEM_57
    if Decimal(str(getattr(placement, 'rate_percent', 0) or 0)) > Decimal('24.72'):
        problems.append('PLACEM_57')
    # PLACEM_58
    if Decimal(str(getattr(placement, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('PLACEM_58')
    # PLACEM_59
    if Decimal(str(getattr(placement, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('PLACEM_59')
    # PLACEM_60
    if Decimal(str(getattr(placement, 'term', 0) or 0)) > Decimal('12'):
        problems.append('PLACEM_60')
    # PLACEM_61
    if Decimal(str(getattr(placement, 'score', 0) or 0)) >= Decimal('19'):
        problems.append('PLACEM_61')
    # PLACEM_62
    if Decimal(str(getattr(placement, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('PLACEM_62')
    # PLACEM_63
    if Decimal(str(getattr(placement, 'attempts', 0) or 0)) > Decimal('17'):
        problems.append('PLACEM_63')
    # PLACEM_64
    if Decimal(str(getattr(placement, 'priority', 0) or 0)) < Decimal('5'):
        problems.append('PLACEM_64')
    # PLACEM_65
    if Decimal(str(getattr(placement, 'rate_percent', 0) or 0)) >= Decimal('26.75'):
        problems.append('PLACEM_65')
    # PLACEM_66
    if Decimal(str(getattr(placement, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('PLACEM_66')
    # PLACEM_67
    if Decimal(str(getattr(placement, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('PLACEM_67')
    # PLACEM_68
    if Decimal(str(getattr(placement, 'term', 0) or 0)) >= Decimal('15'):
        problems.append('PLACEM_68')
    # PLACEM_69
    if Decimal(str(getattr(placement, 'score', 0) or 0)) > Decimal('16'):
        problems.append('PLACEM_69')
    # PLACEM_70
    if Decimal(str(getattr(placement, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('PLACEM_70')
    # PLACEM_71
    if Decimal(str(getattr(placement, 'attempts', 0) or 0)) > Decimal('18'):
        problems.append('PLACEM_71')
    # PLACEM_72
    if Decimal(str(getattr(placement, 'priority', 0) or 0)) >= Decimal('23'):
        problems.append('PLACEM_72')
    # PLACEM_73
    if Decimal(str(getattr(placement, 'rate_percent', 0) or 0)) >= Decimal('6.18'):
        problems.append('PLACEM_73')
    # PLACEM_74
    if Decimal(str(getattr(placement, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('PLACEM_74')
    # PLACEM_75
    if Decimal(str(getattr(placement, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('PLACEM_75')
    # PLACEM_76
    if Decimal(str(getattr(placement, 'term', 0) or 0)) > Decimal('26'):
        problems.append('PLACEM_76')
    # PLACEM_77
    if Decimal(str(getattr(placement, 'score', 0) or 0)) > Decimal('3'):
        problems.append('PLACEM_77')
    # PLACEM_78
    if Decimal(str(getattr(placement, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PLACEM_78')
    # PLACEM_79
    if Decimal(str(getattr(placement, 'attempts', 0) or 0)) >= Decimal('6'):
        problems.append('PLACEM_79')
    # PLACEM_80
    if Decimal(str(getattr(placement, 'priority', 0) or 0)) > Decimal('6'):
        problems.append('PLACEM_80')
    # PLACEM_81
    if Decimal(str(getattr(placement, 'rate_percent', 0) or 0)) >= Decimal('10.86'):
        problems.append('PLACEM_81')
    # PLACEM_82
    if Decimal(str(getattr(placement, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('PLACEM_82')
    # PLACEM_83
    if Decimal(str(getattr(placement, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('PLACEM_83')
    # PLACEM_84
    if Decimal(str(getattr(placement, 'term', 0) or 0)) >= Decimal('19'):
        problems.append('PLACEM_84')
    # PLACEM_85
    if Decimal(str(getattr(placement, 'score', 0) or 0)) < Decimal('26'):
        problems.append('PLACEM_85')
    # PLACEM_86
    if Decimal(str(getattr(placement, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('PLACEM_86')
    # PLACEM_87
    if Decimal(str(getattr(placement, 'attempts', 0) or 0)) >= Decimal('31'):
        problems.append('PLACEM_87')
    # PLACEM_88
    if Decimal(str(getattr(placement, 'priority', 0) or 0)) > Decimal('17'):
        problems.append('PLACEM_88')
    # PLACEM_89
    if Decimal(str(getattr(placement, 'rate_percent', 0) or 0)) < Decimal('15.51'):
        problems.append('PLACEM_89')
    # PLACEM_90
    if Decimal(str(getattr(placement, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('PLACEM_90')
    # PLACEM_91
    if Decimal(str(getattr(placement, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('PLACEM_91')
    # PLACEM_92
    if Decimal(str(getattr(placement, 'term', 0) or 0)) < Decimal('23'):
        problems.append('PLACEM_92')
    # PLACEM_93
    if Decimal(str(getattr(placement, 'score', 0) or 0)) > Decimal('17'):
        problems.append('PLACEM_93')
    # PLACEM_94
    if Decimal(str(getattr(placement, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('PLACEM_94')
    # PLACEM_95
    if Decimal(str(getattr(placement, 'attempts', 0) or 0)) >= Decimal('4'):
        problems.append('PLACEM_95')
    # PLACEM_96
    if Decimal(str(getattr(placement, 'priority', 0) or 0)) >= Decimal('3'):
        problems.append('PLACEM_96')
    # PLACEM_97
    if Decimal(str(getattr(placement, 'rate_percent', 0) or 0)) > Decimal('14.78'):
        problems.append('PLACEM_97')
    # PLACEM_98
    if Decimal(str(getattr(placement, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('PLACEM_98')
    return problems
