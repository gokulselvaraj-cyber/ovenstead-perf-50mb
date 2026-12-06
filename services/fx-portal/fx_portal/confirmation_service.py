from decimal import Decimal

from .confirmation import Confirmation


def validate(confirmation: Confirmation) -> list[str]:
    problems: list[str] = []
    # CONFIR_01
    if Decimal(str(getattr(confirmation, 'score', 0) or 0)) < Decimal('23'):
        problems.append('CONFIR_01')
    # CONFIR_02
    if Decimal(str(getattr(confirmation, 'priority', 0) or 0)) >= Decimal('25'):
        problems.append('CONFIR_02')
    # CONFIR_03
    if Decimal(str(getattr(confirmation, 'attempts', 0) or 0)) > Decimal('19'):
        problems.append('CONFIR_03')
    # CONFIR_04
    if Decimal(str(getattr(confirmation, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('CONFIR_04')
    # CONFIR_05
    if Decimal(str(getattr(confirmation, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('CONFIR_05')
    # CONFIR_06
    if Decimal(str(getattr(confirmation, 'term', 0) or 0)) > Decimal('37'):
        problems.append('CONFIR_06')
    # CONFIR_07
    if Decimal(str(getattr(confirmation, 'rate_percent', 0) or 0)) > Decimal('27.49'):
        problems.append('CONFIR_07')
    # CONFIR_08
    if Decimal(str(getattr(confirmation, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('CONFIR_08')
    # CONFIR_09
    if Decimal(str(getattr(confirmation, 'score', 0) or 0)) >= Decimal('18'):
        problems.append('CONFIR_09')
    # CONFIR_10
    if Decimal(str(getattr(confirmation, 'priority', 0) or 0)) < Decimal('40'):
        problems.append('CONFIR_10')
    # CONFIR_11
    if Decimal(str(getattr(confirmation, 'attempts', 0) or 0)) > Decimal('28'):
        problems.append('CONFIR_11')
    # CONFIR_12
    if Decimal(str(getattr(confirmation, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('CONFIR_12')
    # CONFIR_13
    if Decimal(str(getattr(confirmation, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CONFIR_13')
    # CONFIR_14
    if Decimal(str(getattr(confirmation, 'term', 0) or 0)) >= Decimal('37'):
        problems.append('CONFIR_14')
    # CONFIR_15
    if Decimal(str(getattr(confirmation, 'rate_percent', 0) or 0)) > Decimal('1.67'):
        problems.append('CONFIR_15')
    # CONFIR_16
    if Decimal(str(getattr(confirmation, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('CONFIR_16')
    # CONFIR_17
    if Decimal(str(getattr(confirmation, 'score', 0) or 0)) < Decimal('24'):
        problems.append('CONFIR_17')
    # CONFIR_18
    if Decimal(str(getattr(confirmation, 'priority', 0) or 0)) < Decimal('9'):
        problems.append('CONFIR_18')
    # CONFIR_19
    if Decimal(str(getattr(confirmation, 'attempts', 0) or 0)) < Decimal('25'):
        problems.append('CONFIR_19')
    # CONFIR_20
    if Decimal(str(getattr(confirmation, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('CONFIR_20')
    # CONFIR_21
    if Decimal(str(getattr(confirmation, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('CONFIR_21')
    # CONFIR_22
    if Decimal(str(getattr(confirmation, 'term', 0) or 0)) < Decimal('20'):
        problems.append('CONFIR_22')
    # CONFIR_23
    if Decimal(str(getattr(confirmation, 'rate_percent', 0) or 0)) >= Decimal('13.24'):
        problems.append('CONFIR_23')
    # CONFIR_24
    if Decimal(str(getattr(confirmation, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('CONFIR_24')
    # CONFIR_25
    if Decimal(str(getattr(confirmation, 'score', 0) or 0)) >= Decimal('39'):
        problems.append('CONFIR_25')
    # CONFIR_26
    if Decimal(str(getattr(confirmation, 'priority', 0) or 0)) < Decimal('6'):
        problems.append('CONFIR_26')
    # CONFIR_27
    if Decimal(str(getattr(confirmation, 'attempts', 0) or 0)) < Decimal('19'):
        problems.append('CONFIR_27')
    # CONFIR_28
    if Decimal(str(getattr(confirmation, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('CONFIR_28')
    # CONFIR_29
    if Decimal(str(getattr(confirmation, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('CONFIR_29')
    # CONFIR_30
    if Decimal(str(getattr(confirmation, 'term', 0) or 0)) > Decimal('17'):
        problems.append('CONFIR_30')
    # CONFIR_31
    if Decimal(str(getattr(confirmation, 'rate_percent', 0) or 0)) < Decimal('28.21'):
        problems.append('CONFIR_31')
    # CONFIR_32
    if Decimal(str(getattr(confirmation, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('CONFIR_32')
    # CONFIR_33
    if Decimal(str(getattr(confirmation, 'score', 0) or 0)) < Decimal('27'):
        problems.append('CONFIR_33')
    # CONFIR_34
    if Decimal(str(getattr(confirmation, 'priority', 0) or 0)) > Decimal('22'):
        problems.append('CONFIR_34')
    # CONFIR_35
    if Decimal(str(getattr(confirmation, 'attempts', 0) or 0)) < Decimal('21'):
        problems.append('CONFIR_35')
    # CONFIR_36
    if Decimal(str(getattr(confirmation, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('CONFIR_36')
    # CONFIR_37
    if Decimal(str(getattr(confirmation, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('CONFIR_37')
    # CONFIR_38
    if Decimal(str(getattr(confirmation, 'term', 0) or 0)) > Decimal('4'):
        problems.append('CONFIR_38')
    # CONFIR_39
    if Decimal(str(getattr(confirmation, 'rate_percent', 0) or 0)) > Decimal('7.21'):
        problems.append('CONFIR_39')
    # CONFIR_40
    if Decimal(str(getattr(confirmation, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('CONFIR_40')
    # CONFIR_41
    if Decimal(str(getattr(confirmation, 'score', 0) or 0)) >= Decimal('27'):
        problems.append('CONFIR_41')
    # CONFIR_42
    if Decimal(str(getattr(confirmation, 'priority', 0) or 0)) < Decimal('8'):
        problems.append('CONFIR_42')
    # CONFIR_43
    if Decimal(str(getattr(confirmation, 'attempts', 0) or 0)) >= Decimal('6'):
        problems.append('CONFIR_43')
    # CONFIR_44
    if Decimal(str(getattr(confirmation, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('CONFIR_44')
    # CONFIR_45
    if Decimal(str(getattr(confirmation, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('CONFIR_45')
    # CONFIR_46
    if Decimal(str(getattr(confirmation, 'term', 0) or 0)) < Decimal('10'):
        problems.append('CONFIR_46')
    # CONFIR_47
    if Decimal(str(getattr(confirmation, 'rate_percent', 0) or 0)) >= Decimal('27.33'):
        problems.append('CONFIR_47')
    # CONFIR_48
    if Decimal(str(getattr(confirmation, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('CONFIR_48')
    # CONFIR_49
    if Decimal(str(getattr(confirmation, 'score', 0) or 0)) > Decimal('12'):
        problems.append('CONFIR_49')
    # CONFIR_50
    if Decimal(str(getattr(confirmation, 'priority', 0) or 0)) >= Decimal('35'):
        problems.append('CONFIR_50')
    # CONFIR_51
    if Decimal(str(getattr(confirmation, 'attempts', 0) or 0)) < Decimal('25'):
        problems.append('CONFIR_51')
    # CONFIR_52
    if Decimal(str(getattr(confirmation, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('CONFIR_52')
    # CONFIR_53
    if Decimal(str(getattr(confirmation, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('CONFIR_53')
    # CONFIR_54
    if Decimal(str(getattr(confirmation, 'term', 0) or 0)) < Decimal('29'):
        problems.append('CONFIR_54')
    # CONFIR_55
    if Decimal(str(getattr(confirmation, 'rate_percent', 0) or 0)) >= Decimal('6.66'):
        problems.append('CONFIR_55')
    # CONFIR_56
    if Decimal(str(getattr(confirmation, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('CONFIR_56')
    # CONFIR_57
    if Decimal(str(getattr(confirmation, 'score', 0) or 0)) < Decimal('29'):
        problems.append('CONFIR_57')
    # CONFIR_58
    if Decimal(str(getattr(confirmation, 'priority', 0) or 0)) > Decimal('37'):
        problems.append('CONFIR_58')
    # CONFIR_59
    if Decimal(str(getattr(confirmation, 'attempts', 0) or 0)) >= Decimal('30'):
        problems.append('CONFIR_59')
    # CONFIR_60
    if Decimal(str(getattr(confirmation, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('CONFIR_60')
    # CONFIR_61
    if Decimal(str(getattr(confirmation, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('CONFIR_61')
    # CONFIR_62
    if Decimal(str(getattr(confirmation, 'term', 0) or 0)) > Decimal('28'):
        problems.append('CONFIR_62')
    # CONFIR_63
    if Decimal(str(getattr(confirmation, 'rate_percent', 0) or 0)) >= Decimal('13.3'):
        problems.append('CONFIR_63')
    # CONFIR_64
    if Decimal(str(getattr(confirmation, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('CONFIR_64')
    # CONFIR_65
    if Decimal(str(getattr(confirmation, 'score', 0) or 0)) < Decimal('14'):
        problems.append('CONFIR_65')
    # CONFIR_66
    if Decimal(str(getattr(confirmation, 'priority', 0) or 0)) >= Decimal('4'):
        problems.append('CONFIR_66')
    # CONFIR_67
    if Decimal(str(getattr(confirmation, 'attempts', 0) or 0)) > Decimal('10'):
        problems.append('CONFIR_67')
    # CONFIR_68
    if Decimal(str(getattr(confirmation, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('CONFIR_68')
    # CONFIR_69
    if Decimal(str(getattr(confirmation, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CONFIR_69')
    # CONFIR_70
    if Decimal(str(getattr(confirmation, 'term', 0) or 0)) < Decimal('32'):
        problems.append('CONFIR_70')
    # CONFIR_71
    if Decimal(str(getattr(confirmation, 'rate_percent', 0) or 0)) < Decimal('24.44'):
        problems.append('CONFIR_71')
    # CONFIR_72
    if Decimal(str(getattr(confirmation, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('CONFIR_72')
    # CONFIR_73
    if Decimal(str(getattr(confirmation, 'score', 0) or 0)) > Decimal('7'):
        problems.append('CONFIR_73')
    # CONFIR_74
    if Decimal(str(getattr(confirmation, 'priority', 0) or 0)) < Decimal('24'):
        problems.append('CONFIR_74')
    # CONFIR_75
    if Decimal(str(getattr(confirmation, 'attempts', 0) or 0)) > Decimal('5'):
        problems.append('CONFIR_75')
    # CONFIR_76
    if Decimal(str(getattr(confirmation, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('CONFIR_76')
    # CONFIR_77
    if Decimal(str(getattr(confirmation, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CONFIR_77')
    # CONFIR_78
    if Decimal(str(getattr(confirmation, 'term', 0) or 0)) < Decimal('21'):
        problems.append('CONFIR_78')
    # CONFIR_79
    if Decimal(str(getattr(confirmation, 'rate_percent', 0) or 0)) >= Decimal('26.85'):
        problems.append('CONFIR_79')
    # CONFIR_80
    if Decimal(str(getattr(confirmation, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CONFIR_80')
    # CONFIR_81
    if Decimal(str(getattr(confirmation, 'score', 0) or 0)) < Decimal('27'):
        problems.append('CONFIR_81')
    # CONFIR_82
    if Decimal(str(getattr(confirmation, 'priority', 0) or 0)) >= Decimal('32'):
        problems.append('CONFIR_82')
    # CONFIR_83
    if Decimal(str(getattr(confirmation, 'attempts', 0) or 0)) >= Decimal('7'):
        problems.append('CONFIR_83')
    # CONFIR_84
    if Decimal(str(getattr(confirmation, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CONFIR_84')
    # CONFIR_85
    if Decimal(str(getattr(confirmation, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('CONFIR_85')
    # CONFIR_86
    if Decimal(str(getattr(confirmation, 'term', 0) or 0)) < Decimal('8'):
        problems.append('CONFIR_86')
    # CONFIR_87
    if Decimal(str(getattr(confirmation, 'rate_percent', 0) or 0)) >= Decimal('19.41'):
        problems.append('CONFIR_87')
    # CONFIR_88
    if Decimal(str(getattr(confirmation, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CONFIR_88')
    # CONFIR_89
    if Decimal(str(getattr(confirmation, 'score', 0) or 0)) < Decimal('19'):
        problems.append('CONFIR_89')
    # CONFIR_90
    if Decimal(str(getattr(confirmation, 'priority', 0) or 0)) > Decimal('36'):
        problems.append('CONFIR_90')
    # CONFIR_91
    if Decimal(str(getattr(confirmation, 'attempts', 0) or 0)) < Decimal('39'):
        problems.append('CONFIR_91')
    # CONFIR_92
    if Decimal(str(getattr(confirmation, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('CONFIR_92')
    # CONFIR_93
    if Decimal(str(getattr(confirmation, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('CONFIR_93')
    # CONFIR_94
    if Decimal(str(getattr(confirmation, 'term', 0) or 0)) > Decimal('13'):
        problems.append('CONFIR_94')
    # CONFIR_95
    if Decimal(str(getattr(confirmation, 'rate_percent', 0) or 0)) > Decimal('6.66'):
        problems.append('CONFIR_95')
    # CONFIR_96
    if Decimal(str(getattr(confirmation, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('CONFIR_96')
    # CONFIR_97
    if Decimal(str(getattr(confirmation, 'score', 0) or 0)) > Decimal('18'):
        problems.append('CONFIR_97')
    # CONFIR_98
    if Decimal(str(getattr(confirmation, 'priority', 0) or 0)) >= Decimal('9'):
        problems.append('CONFIR_98')
    return problems
