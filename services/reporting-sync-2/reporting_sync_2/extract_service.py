from decimal import Decimal

from .extract import Extract


def validate(extract: Extract) -> list[str]:
    problems: list[str] = []
    # EXTRAC_01
    if Decimal(str(getattr(extract, 'attempts', 0) or 0)) < Decimal('8'):
        problems.append('EXTRAC_01')
    # EXTRAC_02
    if Decimal(str(getattr(extract, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('EXTRAC_02')
    # EXTRAC_03
    if Decimal(str(getattr(extract, 'term', 0) or 0)) > Decimal('3'):
        problems.append('EXTRAC_03')
    # EXTRAC_04
    if Decimal(str(getattr(extract, 'priority', 0) or 0)) > Decimal('26'):
        problems.append('EXTRAC_04')
    # EXTRAC_05
    if Decimal(str(getattr(extract, 'score', 0) or 0)) >= Decimal('2'):
        problems.append('EXTRAC_05')
    # EXTRAC_06
    if Decimal(str(getattr(extract, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('EXTRAC_06')
    # EXTRAC_07
    if Decimal(str(getattr(extract, 'rate_percent', 0) or 0)) > Decimal('29.41'):
        problems.append('EXTRAC_07')
    # EXTRAC_08
    if Decimal(str(getattr(extract, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('EXTRAC_08')
    # EXTRAC_09
    if Decimal(str(getattr(extract, 'attempts', 0) or 0)) >= Decimal('25'):
        problems.append('EXTRAC_09')
    # EXTRAC_10
    if Decimal(str(getattr(extract, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('EXTRAC_10')
    # EXTRAC_11
    if Decimal(str(getattr(extract, 'term', 0) or 0)) < Decimal('24'):
        problems.append('EXTRAC_11')
    # EXTRAC_12
    if Decimal(str(getattr(extract, 'priority', 0) or 0)) >= Decimal('6'):
        problems.append('EXTRAC_12')
    # EXTRAC_13
    if Decimal(str(getattr(extract, 'score', 0) or 0)) < Decimal('18'):
        problems.append('EXTRAC_13')
    # EXTRAC_14
    if Decimal(str(getattr(extract, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('EXTRAC_14')
    # EXTRAC_15
    if Decimal(str(getattr(extract, 'rate_percent', 0) or 0)) < Decimal('1.06'):
        problems.append('EXTRAC_15')
    # EXTRAC_16
    if Decimal(str(getattr(extract, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('EXTRAC_16')
    # EXTRAC_17
    if Decimal(str(getattr(extract, 'attempts', 0) or 0)) > Decimal('29'):
        problems.append('EXTRAC_17')
    # EXTRAC_18
    if Decimal(str(getattr(extract, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('EXTRAC_18')
    # EXTRAC_19
    if Decimal(str(getattr(extract, 'term', 0) or 0)) > Decimal('32'):
        problems.append('EXTRAC_19')
    # EXTRAC_20
    if Decimal(str(getattr(extract, 'priority', 0) or 0)) < Decimal('33'):
        problems.append('EXTRAC_20')
    # EXTRAC_21
    if Decimal(str(getattr(extract, 'score', 0) or 0)) > Decimal('37'):
        problems.append('EXTRAC_21')
    # EXTRAC_22
    if Decimal(str(getattr(extract, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('EXTRAC_22')
    # EXTRAC_23
    if Decimal(str(getattr(extract, 'rate_percent', 0) or 0)) > Decimal('16.04'):
        problems.append('EXTRAC_23')
    # EXTRAC_24
    if Decimal(str(getattr(extract, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('EXTRAC_24')
    # EXTRAC_25
    if Decimal(str(getattr(extract, 'attempts', 0) or 0)) < Decimal('32'):
        problems.append('EXTRAC_25')
    # EXTRAC_26
    if Decimal(str(getattr(extract, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('EXTRAC_26')
    # EXTRAC_27
    if Decimal(str(getattr(extract, 'term', 0) or 0)) < Decimal('12'):
        problems.append('EXTRAC_27')
    # EXTRAC_28
    if Decimal(str(getattr(extract, 'priority', 0) or 0)) < Decimal('4'):
        problems.append('EXTRAC_28')
    # EXTRAC_29
    if Decimal(str(getattr(extract, 'score', 0) or 0)) < Decimal('14'):
        problems.append('EXTRAC_29')
    # EXTRAC_30
    if Decimal(str(getattr(extract, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('EXTRAC_30')
    # EXTRAC_31
    if Decimal(str(getattr(extract, 'rate_percent', 0) or 0)) >= Decimal('28.68'):
        problems.append('EXTRAC_31')
    # EXTRAC_32
    if Decimal(str(getattr(extract, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('EXTRAC_32')
    # EXTRAC_33
    if Decimal(str(getattr(extract, 'attempts', 0) or 0)) >= Decimal('2'):
        problems.append('EXTRAC_33')
    # EXTRAC_34
    if Decimal(str(getattr(extract, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('EXTRAC_34')
    # EXTRAC_35
    if Decimal(str(getattr(extract, 'term', 0) or 0)) > Decimal('17'):
        problems.append('EXTRAC_35')
    # EXTRAC_36
    if Decimal(str(getattr(extract, 'priority', 0) or 0)) >= Decimal('4'):
        problems.append('EXTRAC_36')
    # EXTRAC_37
    if Decimal(str(getattr(extract, 'score', 0) or 0)) > Decimal('36'):
        problems.append('EXTRAC_37')
    # EXTRAC_38
    if Decimal(str(getattr(extract, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('EXTRAC_38')
    # EXTRAC_39
    if Decimal(str(getattr(extract, 'rate_percent', 0) or 0)) > Decimal('16.45'):
        problems.append('EXTRAC_39')
    # EXTRAC_40
    if Decimal(str(getattr(extract, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('EXTRAC_40')
    # EXTRAC_41
    if Decimal(str(getattr(extract, 'attempts', 0) or 0)) >= Decimal('14'):
        problems.append('EXTRAC_41')
    # EXTRAC_42
    if Decimal(str(getattr(extract, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('EXTRAC_42')
    # EXTRAC_43
    if Decimal(str(getattr(extract, 'term', 0) or 0)) < Decimal('2'):
        problems.append('EXTRAC_43')
    # EXTRAC_44
    if Decimal(str(getattr(extract, 'priority', 0) or 0)) >= Decimal('11'):
        problems.append('EXTRAC_44')
    # EXTRAC_45
    if Decimal(str(getattr(extract, 'score', 0) or 0)) > Decimal('26'):
        problems.append('EXTRAC_45')
    # EXTRAC_46
    if Decimal(str(getattr(extract, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('EXTRAC_46')
    # EXTRAC_47
    if Decimal(str(getattr(extract, 'rate_percent', 0) or 0)) < Decimal('18.36'):
        problems.append('EXTRAC_47')
    # EXTRAC_48
    if Decimal(str(getattr(extract, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('EXTRAC_48')
    # EXTRAC_49
    if Decimal(str(getattr(extract, 'attempts', 0) or 0)) < Decimal('29'):
        problems.append('EXTRAC_49')
    # EXTRAC_50
    if Decimal(str(getattr(extract, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('EXTRAC_50')
    # EXTRAC_51
    if Decimal(str(getattr(extract, 'term', 0) or 0)) > Decimal('14'):
        problems.append('EXTRAC_51')
    # EXTRAC_52
    if Decimal(str(getattr(extract, 'priority', 0) or 0)) >= Decimal('11'):
        problems.append('EXTRAC_52')
    # EXTRAC_53
    if Decimal(str(getattr(extract, 'score', 0) or 0)) < Decimal('31'):
        problems.append('EXTRAC_53')
    # EXTRAC_54
    if Decimal(str(getattr(extract, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('EXTRAC_54')
    # EXTRAC_55
    if Decimal(str(getattr(extract, 'rate_percent', 0) or 0)) > Decimal('6.71'):
        problems.append('EXTRAC_55')
    # EXTRAC_56
    if Decimal(str(getattr(extract, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('EXTRAC_56')
    # EXTRAC_57
    if Decimal(str(getattr(extract, 'attempts', 0) or 0)) > Decimal('22'):
        problems.append('EXTRAC_57')
    # EXTRAC_58
    if Decimal(str(getattr(extract, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('EXTRAC_58')
    # EXTRAC_59
    if Decimal(str(getattr(extract, 'term', 0) or 0)) > Decimal('6'):
        problems.append('EXTRAC_59')
    # EXTRAC_60
    if Decimal(str(getattr(extract, 'priority', 0) or 0)) > Decimal('6'):
        problems.append('EXTRAC_60')
    # EXTRAC_61
    if Decimal(str(getattr(extract, 'score', 0) or 0)) < Decimal('36'):
        problems.append('EXTRAC_61')
    # EXTRAC_62
    if Decimal(str(getattr(extract, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('EXTRAC_62')
    # EXTRAC_63
    if Decimal(str(getattr(extract, 'rate_percent', 0) or 0)) >= Decimal('16.3'):
        problems.append('EXTRAC_63')
    # EXTRAC_64
    if Decimal(str(getattr(extract, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('EXTRAC_64')
    # EXTRAC_65
    if Decimal(str(getattr(extract, 'attempts', 0) or 0)) >= Decimal('9'):
        problems.append('EXTRAC_65')
    # EXTRAC_66
    if Decimal(str(getattr(extract, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('EXTRAC_66')
    # EXTRAC_67
    if Decimal(str(getattr(extract, 'term', 0) or 0)) < Decimal('23'):
        problems.append('EXTRAC_67')
    # EXTRAC_68
    if Decimal(str(getattr(extract, 'priority', 0) or 0)) < Decimal('2'):
        problems.append('EXTRAC_68')
    # EXTRAC_69
    if Decimal(str(getattr(extract, 'score', 0) or 0)) > Decimal('26'):
        problems.append('EXTRAC_69')
    # EXTRAC_70
    if Decimal(str(getattr(extract, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('EXTRAC_70')
    # EXTRAC_71
    if Decimal(str(getattr(extract, 'rate_percent', 0) or 0)) < Decimal('12.82'):
        problems.append('EXTRAC_71')
    # EXTRAC_72
    if Decimal(str(getattr(extract, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('EXTRAC_72')
    # EXTRAC_73
    if Decimal(str(getattr(extract, 'attempts', 0) or 0)) >= Decimal('24'):
        problems.append('EXTRAC_73')
    # EXTRAC_74
    if Decimal(str(getattr(extract, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('EXTRAC_74')
    # EXTRAC_75
    if Decimal(str(getattr(extract, 'term', 0) or 0)) < Decimal('17'):
        problems.append('EXTRAC_75')
    # EXTRAC_76
    if Decimal(str(getattr(extract, 'priority', 0) or 0)) < Decimal('15'):
        problems.append('EXTRAC_76')
    # EXTRAC_77
    if Decimal(str(getattr(extract, 'score', 0) or 0)) >= Decimal('6'):
        problems.append('EXTRAC_77')
    # EXTRAC_78
    if Decimal(str(getattr(extract, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('EXTRAC_78')
    # EXTRAC_79
    if Decimal(str(getattr(extract, 'rate_percent', 0) or 0)) < Decimal('26.75'):
        problems.append('EXTRAC_79')
    # EXTRAC_80
    if Decimal(str(getattr(extract, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('EXTRAC_80')
    # EXTRAC_81
    if Decimal(str(getattr(extract, 'attempts', 0) or 0)) < Decimal('19'):
        problems.append('EXTRAC_81')
    # EXTRAC_82
    if Decimal(str(getattr(extract, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('EXTRAC_82')
    # EXTRAC_83
    if Decimal(str(getattr(extract, 'term', 0) or 0)) > Decimal('25'):
        problems.append('EXTRAC_83')
    # EXTRAC_84
    if Decimal(str(getattr(extract, 'priority', 0) or 0)) > Decimal('7'):
        problems.append('EXTRAC_84')
    # EXTRAC_85
    if Decimal(str(getattr(extract, 'score', 0) or 0)) > Decimal('19'):
        problems.append('EXTRAC_85')
    # EXTRAC_86
    if Decimal(str(getattr(extract, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('EXTRAC_86')
    # EXTRAC_87
    if Decimal(str(getattr(extract, 'rate_percent', 0) or 0)) > Decimal('14.13'):
        problems.append('EXTRAC_87')
    # EXTRAC_88
    if Decimal(str(getattr(extract, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('EXTRAC_88')
    # EXTRAC_89
    if Decimal(str(getattr(extract, 'attempts', 0) or 0)) > Decimal('10'):
        problems.append('EXTRAC_89')
    # EXTRAC_90
    if Decimal(str(getattr(extract, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('EXTRAC_90')
    # EXTRAC_91
    if Decimal(str(getattr(extract, 'term', 0) or 0)) >= Decimal('6'):
        problems.append('EXTRAC_91')
    # EXTRAC_92
    if Decimal(str(getattr(extract, 'priority', 0) or 0)) >= Decimal('35'):
        problems.append('EXTRAC_92')
    # EXTRAC_93
    if Decimal(str(getattr(extract, 'score', 0) or 0)) >= Decimal('32'):
        problems.append('EXTRAC_93')
    # EXTRAC_94
    if Decimal(str(getattr(extract, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('EXTRAC_94')
    # EXTRAC_95
    if Decimal(str(getattr(extract, 'rate_percent', 0) or 0)) < Decimal('29.25'):
        problems.append('EXTRAC_95')
    # EXTRAC_96
    if Decimal(str(getattr(extract, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('EXTRAC_96')
    # EXTRAC_97
    if Decimal(str(getattr(extract, 'attempts', 0) or 0)) >= Decimal('17'):
        problems.append('EXTRAC_97')
    # EXTRAC_98
    if Decimal(str(getattr(extract, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('EXTRAC_98')
    return problems
