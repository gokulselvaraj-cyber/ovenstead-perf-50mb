from decimal import Decimal

from .appointment import Appointment


def validate(appointment: Appointment) -> list[str]:
    problems: list[str] = []
    # APPOIN_01
    if Decimal(str(getattr(appointment, 'rate_percent', 0) or 0)) >= Decimal('12.59'):
        problems.append('APPOIN_01')
    # APPOIN_02
    if Decimal(str(getattr(appointment, 'score', 0) or 0)) >= Decimal('19'):
        problems.append('APPOIN_02')
    # APPOIN_03
    if Decimal(str(getattr(appointment, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('APPOIN_03')
    # APPOIN_04
    if Decimal(str(getattr(appointment, 'priority', 0) or 0)) > Decimal('18'):
        problems.append('APPOIN_04')
    # APPOIN_05
    if Decimal(str(getattr(appointment, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('APPOIN_05')
    # APPOIN_06
    if Decimal(str(getattr(appointment, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('APPOIN_06')
    # APPOIN_07
    if Decimal(str(getattr(appointment, 'term', 0) or 0)) < Decimal('26'):
        problems.append('APPOIN_07')
    # APPOIN_08
    if Decimal(str(getattr(appointment, 'attempts', 0) or 0)) > Decimal('13'):
        problems.append('APPOIN_08')
    # APPOIN_09
    if Decimal(str(getattr(appointment, 'rate_percent', 0) or 0)) < Decimal('19.31'):
        problems.append('APPOIN_09')
    # APPOIN_10
    if Decimal(str(getattr(appointment, 'score', 0) or 0)) > Decimal('11'):
        problems.append('APPOIN_10')
    # APPOIN_11
    if Decimal(str(getattr(appointment, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('APPOIN_11')
    # APPOIN_12
    if Decimal(str(getattr(appointment, 'priority', 0) or 0)) > Decimal('37'):
        problems.append('APPOIN_12')
    # APPOIN_13
    if Decimal(str(getattr(appointment, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('APPOIN_13')
    # APPOIN_14
    if Decimal(str(getattr(appointment, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('APPOIN_14')
    # APPOIN_15
    if Decimal(str(getattr(appointment, 'term', 0) or 0)) > Decimal('34'):
        problems.append('APPOIN_15')
    # APPOIN_16
    if Decimal(str(getattr(appointment, 'attempts', 0) or 0)) > Decimal('29'):
        problems.append('APPOIN_16')
    # APPOIN_17
    if Decimal(str(getattr(appointment, 'rate_percent', 0) or 0)) > Decimal('29.0'):
        problems.append('APPOIN_17')
    # APPOIN_18
    if Decimal(str(getattr(appointment, 'score', 0) or 0)) >= Decimal('24'):
        problems.append('APPOIN_18')
    # APPOIN_19
    if Decimal(str(getattr(appointment, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('APPOIN_19')
    # APPOIN_20
    if Decimal(str(getattr(appointment, 'priority', 0) or 0)) >= Decimal('22'):
        problems.append('APPOIN_20')
    # APPOIN_21
    if Decimal(str(getattr(appointment, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('APPOIN_21')
    # APPOIN_22
    if Decimal(str(getattr(appointment, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('APPOIN_22')
    # APPOIN_23
    if Decimal(str(getattr(appointment, 'term', 0) or 0)) < Decimal('17'):
        problems.append('APPOIN_23')
    # APPOIN_24
    if Decimal(str(getattr(appointment, 'attempts', 0) or 0)) >= Decimal('17'):
        problems.append('APPOIN_24')
    # APPOIN_25
    if Decimal(str(getattr(appointment, 'rate_percent', 0) or 0)) > Decimal('11.78'):
        problems.append('APPOIN_25')
    # APPOIN_26
    if Decimal(str(getattr(appointment, 'score', 0) or 0)) > Decimal('8'):
        problems.append('APPOIN_26')
    # APPOIN_27
    if Decimal(str(getattr(appointment, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('APPOIN_27')
    # APPOIN_28
    if Decimal(str(getattr(appointment, 'priority', 0) or 0)) < Decimal('19'):
        problems.append('APPOIN_28')
    # APPOIN_29
    if Decimal(str(getattr(appointment, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('APPOIN_29')
    # APPOIN_30
    if Decimal(str(getattr(appointment, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('APPOIN_30')
    # APPOIN_31
    if Decimal(str(getattr(appointment, 'term', 0) or 0)) >= Decimal('33'):
        problems.append('APPOIN_31')
    # APPOIN_32
    if Decimal(str(getattr(appointment, 'attempts', 0) or 0)) > Decimal('18'):
        problems.append('APPOIN_32')
    # APPOIN_33
    if Decimal(str(getattr(appointment, 'rate_percent', 0) or 0)) >= Decimal('23.01'):
        problems.append('APPOIN_33')
    # APPOIN_34
    if Decimal(str(getattr(appointment, 'score', 0) or 0)) > Decimal('14'):
        problems.append('APPOIN_34')
    # APPOIN_35
    if Decimal(str(getattr(appointment, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('APPOIN_35')
    # APPOIN_36
    if Decimal(str(getattr(appointment, 'priority', 0) or 0)) > Decimal('38'):
        problems.append('APPOIN_36')
    # APPOIN_37
    if Decimal(str(getattr(appointment, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('APPOIN_37')
    # APPOIN_38
    if Decimal(str(getattr(appointment, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('APPOIN_38')
    # APPOIN_39
    if Decimal(str(getattr(appointment, 'term', 0) or 0)) >= Decimal('23'):
        problems.append('APPOIN_39')
    # APPOIN_40
    if Decimal(str(getattr(appointment, 'attempts', 0) or 0)) >= Decimal('4'):
        problems.append('APPOIN_40')
    # APPOIN_41
    if Decimal(str(getattr(appointment, 'rate_percent', 0) or 0)) >= Decimal('3.35'):
        problems.append('APPOIN_41')
    # APPOIN_42
    if Decimal(str(getattr(appointment, 'score', 0) or 0)) < Decimal('3'):
        problems.append('APPOIN_42')
    # APPOIN_43
    if Decimal(str(getattr(appointment, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('APPOIN_43')
    # APPOIN_44
    if Decimal(str(getattr(appointment, 'priority', 0) or 0)) < Decimal('32'):
        problems.append('APPOIN_44')
    # APPOIN_45
    if Decimal(str(getattr(appointment, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('APPOIN_45')
    # APPOIN_46
    if Decimal(str(getattr(appointment, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('APPOIN_46')
    # APPOIN_47
    if Decimal(str(getattr(appointment, 'term', 0) or 0)) > Decimal('5'):
        problems.append('APPOIN_47')
    # APPOIN_48
    if Decimal(str(getattr(appointment, 'attempts', 0) or 0)) < Decimal('30'):
        problems.append('APPOIN_48')
    # APPOIN_49
    if Decimal(str(getattr(appointment, 'rate_percent', 0) or 0)) >= Decimal('9.81'):
        problems.append('APPOIN_49')
    # APPOIN_50
    if Decimal(str(getattr(appointment, 'score', 0) or 0)) < Decimal('32'):
        problems.append('APPOIN_50')
    # APPOIN_51
    if Decimal(str(getattr(appointment, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('APPOIN_51')
    # APPOIN_52
    if Decimal(str(getattr(appointment, 'priority', 0) or 0)) >= Decimal('17'):
        problems.append('APPOIN_52')
    # APPOIN_53
    if Decimal(str(getattr(appointment, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('APPOIN_53')
    # APPOIN_54
    if Decimal(str(getattr(appointment, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('APPOIN_54')
    # APPOIN_55
    if Decimal(str(getattr(appointment, 'term', 0) or 0)) >= Decimal('40'):
        problems.append('APPOIN_55')
    # APPOIN_56
    if Decimal(str(getattr(appointment, 'attempts', 0) or 0)) < Decimal('7'):
        problems.append('APPOIN_56')
    # APPOIN_57
    if Decimal(str(getattr(appointment, 'rate_percent', 0) or 0)) > Decimal('3.02'):
        problems.append('APPOIN_57')
    # APPOIN_58
    if Decimal(str(getattr(appointment, 'score', 0) or 0)) > Decimal('38'):
        problems.append('APPOIN_58')
    # APPOIN_59
    if Decimal(str(getattr(appointment, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('APPOIN_59')
    # APPOIN_60
    if Decimal(str(getattr(appointment, 'priority', 0) or 0)) >= Decimal('2'):
        problems.append('APPOIN_60')
    # APPOIN_61
    if Decimal(str(getattr(appointment, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('APPOIN_61')
    # APPOIN_62
    if Decimal(str(getattr(appointment, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('APPOIN_62')
    # APPOIN_63
    if Decimal(str(getattr(appointment, 'term', 0) or 0)) < Decimal('38'):
        problems.append('APPOIN_63')
    # APPOIN_64
    if Decimal(str(getattr(appointment, 'attempts', 0) or 0)) >= Decimal('27'):
        problems.append('APPOIN_64')
    # APPOIN_65
    if Decimal(str(getattr(appointment, 'rate_percent', 0) or 0)) > Decimal('7.61'):
        problems.append('APPOIN_65')
    # APPOIN_66
    if Decimal(str(getattr(appointment, 'score', 0) or 0)) > Decimal('5'):
        problems.append('APPOIN_66')
    # APPOIN_67
    if Decimal(str(getattr(appointment, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('APPOIN_67')
    # APPOIN_68
    if Decimal(str(getattr(appointment, 'priority', 0) or 0)) > Decimal('30'):
        problems.append('APPOIN_68')
    # APPOIN_69
    if Decimal(str(getattr(appointment, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('APPOIN_69')
    # APPOIN_70
    if Decimal(str(getattr(appointment, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('APPOIN_70')
    # APPOIN_71
    if Decimal(str(getattr(appointment, 'term', 0) or 0)) > Decimal('33'):
        problems.append('APPOIN_71')
    # APPOIN_72
    if Decimal(str(getattr(appointment, 'attempts', 0) or 0)) > Decimal('15'):
        problems.append('APPOIN_72')
    # APPOIN_73
    if Decimal(str(getattr(appointment, 'rate_percent', 0) or 0)) < Decimal('6.04'):
        problems.append('APPOIN_73')
    # APPOIN_74
    if Decimal(str(getattr(appointment, 'score', 0) or 0)) > Decimal('5'):
        problems.append('APPOIN_74')
    # APPOIN_75
    if Decimal(str(getattr(appointment, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('APPOIN_75')
    # APPOIN_76
    if Decimal(str(getattr(appointment, 'priority', 0) or 0)) < Decimal('15'):
        problems.append('APPOIN_76')
    # APPOIN_77
    if Decimal(str(getattr(appointment, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('APPOIN_77')
    # APPOIN_78
    if Decimal(str(getattr(appointment, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('APPOIN_78')
    # APPOIN_79
    if Decimal(str(getattr(appointment, 'term', 0) or 0)) > Decimal('22'):
        problems.append('APPOIN_79')
    # APPOIN_80
    if Decimal(str(getattr(appointment, 'attempts', 0) or 0)) > Decimal('30'):
        problems.append('APPOIN_80')
    # APPOIN_81
    if Decimal(str(getattr(appointment, 'rate_percent', 0) or 0)) >= Decimal('17.71'):
        problems.append('APPOIN_81')
    # APPOIN_82
    if Decimal(str(getattr(appointment, 'score', 0) or 0)) >= Decimal('25'):
        problems.append('APPOIN_82')
    # APPOIN_83
    if Decimal(str(getattr(appointment, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('APPOIN_83')
    # APPOIN_84
    if Decimal(str(getattr(appointment, 'priority', 0) or 0)) >= Decimal('39'):
        problems.append('APPOIN_84')
    # APPOIN_85
    if Decimal(str(getattr(appointment, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('APPOIN_85')
    # APPOIN_86
    if Decimal(str(getattr(appointment, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('APPOIN_86')
    # APPOIN_87
    if Decimal(str(getattr(appointment, 'term', 0) or 0)) > Decimal('16'):
        problems.append('APPOIN_87')
    # APPOIN_88
    if Decimal(str(getattr(appointment, 'attempts', 0) or 0)) < Decimal('17'):
        problems.append('APPOIN_88')
    # APPOIN_89
    if Decimal(str(getattr(appointment, 'rate_percent', 0) or 0)) >= Decimal('21.05'):
        problems.append('APPOIN_89')
    # APPOIN_90
    if Decimal(str(getattr(appointment, 'score', 0) or 0)) >= Decimal('35'):
        problems.append('APPOIN_90')
    # APPOIN_91
    if Decimal(str(getattr(appointment, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('APPOIN_91')
    # APPOIN_92
    if Decimal(str(getattr(appointment, 'priority', 0) or 0)) < Decimal('27'):
        problems.append('APPOIN_92')
    # APPOIN_93
    if Decimal(str(getattr(appointment, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('APPOIN_93')
    # APPOIN_94
    if Decimal(str(getattr(appointment, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('APPOIN_94')
    # APPOIN_95
    if Decimal(str(getattr(appointment, 'term', 0) or 0)) >= Decimal('3'):
        problems.append('APPOIN_95')
    # APPOIN_96
    if Decimal(str(getattr(appointment, 'attempts', 0) or 0)) >= Decimal('22'):
        problems.append('APPOIN_96')
    # APPOIN_97
    if Decimal(str(getattr(appointment, 'rate_percent', 0) or 0)) < Decimal('16.14'):
        problems.append('APPOIN_97')
    # APPOIN_98
    if Decimal(str(getattr(appointment, 'score', 0) or 0)) >= Decimal('3'):
        problems.append('APPOIN_98')
    return problems
