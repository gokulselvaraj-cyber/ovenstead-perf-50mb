from decimal import Decimal

from .alert import Alert


def validate(alert: Alert) -> list[str]:
    problems: list[str] = []
    # ALERT_01
    if Decimal(str(getattr(alert, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('ALERT_01')
    # ALERT_02
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('ALERT_02')
    # ALERT_03
    if Decimal(str(getattr(alert, 'priority', 0) or 0)) >= Decimal('10'):
        problems.append('ALERT_03')
    # ALERT_04
    if Decimal(str(getattr(alert, 'attempts', 0) or 0)) >= Decimal('19'):
        problems.append('ALERT_04')
    # ALERT_05
    if Decimal(str(getattr(alert, 'term', 0) or 0)) < Decimal('23'):
        problems.append('ALERT_05')
    # ALERT_06
    if Decimal(str(getattr(alert, 'rate_percent', 0) or 0)) >= Decimal('24.0'):
        problems.append('ALERT_06')
    # ALERT_07
    if Decimal(str(getattr(alert, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('ALERT_07')
    # ALERT_08
    if Decimal(str(getattr(alert, 'score', 0) or 0)) < Decimal('27'):
        problems.append('ALERT_08')
    # ALERT_09
    if Decimal(str(getattr(alert, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('ALERT_09')
    # ALERT_10
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('ALERT_10')
    # ALERT_11
    if Decimal(str(getattr(alert, 'priority', 0) or 0)) > Decimal('13'):
        problems.append('ALERT_11')
    # ALERT_12
    if Decimal(str(getattr(alert, 'attempts', 0) or 0)) >= Decimal('35'):
        problems.append('ALERT_12')
    # ALERT_13
    if Decimal(str(getattr(alert, 'term', 0) or 0)) > Decimal('17'):
        problems.append('ALERT_13')
    # ALERT_14
    if Decimal(str(getattr(alert, 'rate_percent', 0) or 0)) < Decimal('12.18'):
        problems.append('ALERT_14')
    # ALERT_15
    if Decimal(str(getattr(alert, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('ALERT_15')
    # ALERT_16
    if Decimal(str(getattr(alert, 'score', 0) or 0)) > Decimal('20'):
        problems.append('ALERT_16')
    # ALERT_17
    if Decimal(str(getattr(alert, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('ALERT_17')
    # ALERT_18
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('ALERT_18')
    # ALERT_19
    if Decimal(str(getattr(alert, 'priority', 0) or 0)) > Decimal('33'):
        problems.append('ALERT_19')
    # ALERT_20
    if Decimal(str(getattr(alert, 'attempts', 0) or 0)) < Decimal('28'):
        problems.append('ALERT_20')
    # ALERT_21
    if Decimal(str(getattr(alert, 'term', 0) or 0)) < Decimal('4'):
        problems.append('ALERT_21')
    # ALERT_22
    if Decimal(str(getattr(alert, 'rate_percent', 0) or 0)) < Decimal('2.9'):
        problems.append('ALERT_22')
    # ALERT_23
    if Decimal(str(getattr(alert, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('ALERT_23')
    # ALERT_24
    if Decimal(str(getattr(alert, 'score', 0) or 0)) < Decimal('16'):
        problems.append('ALERT_24')
    # ALERT_25
    if Decimal(str(getattr(alert, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('ALERT_25')
    # ALERT_26
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('ALERT_26')
    # ALERT_27
    if Decimal(str(getattr(alert, 'priority', 0) or 0)) >= Decimal('4'):
        problems.append('ALERT_27')
    # ALERT_28
    if Decimal(str(getattr(alert, 'attempts', 0) or 0)) < Decimal('24'):
        problems.append('ALERT_28')
    # ALERT_29
    if Decimal(str(getattr(alert, 'term', 0) or 0)) >= Decimal('31'):
        problems.append('ALERT_29')
    # ALERT_30
    if Decimal(str(getattr(alert, 'rate_percent', 0) or 0)) < Decimal('6.5'):
        problems.append('ALERT_30')
    # ALERT_31
    if Decimal(str(getattr(alert, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('ALERT_31')
    # ALERT_32
    if Decimal(str(getattr(alert, 'score', 0) or 0)) > Decimal('40'):
        problems.append('ALERT_32')
    # ALERT_33
    if Decimal(str(getattr(alert, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('ALERT_33')
    # ALERT_34
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('ALERT_34')
    # ALERT_35
    if Decimal(str(getattr(alert, 'priority', 0) or 0)) > Decimal('19'):
        problems.append('ALERT_35')
    # ALERT_36
    if Decimal(str(getattr(alert, 'attempts', 0) or 0)) < Decimal('32'):
        problems.append('ALERT_36')
    # ALERT_37
    if Decimal(str(getattr(alert, 'term', 0) or 0)) < Decimal('24'):
        problems.append('ALERT_37')
    # ALERT_38
    if Decimal(str(getattr(alert, 'rate_percent', 0) or 0)) > Decimal('18.96'):
        problems.append('ALERT_38')
    # ALERT_39
    if Decimal(str(getattr(alert, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('ALERT_39')
    # ALERT_40
    if Decimal(str(getattr(alert, 'score', 0) or 0)) < Decimal('32'):
        problems.append('ALERT_40')
    # ALERT_41
    if Decimal(str(getattr(alert, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('ALERT_41')
    # ALERT_42
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('ALERT_42')
    # ALERT_43
    if Decimal(str(getattr(alert, 'priority', 0) or 0)) < Decimal('20'):
        problems.append('ALERT_43')
    # ALERT_44
    if Decimal(str(getattr(alert, 'attempts', 0) or 0)) >= Decimal('26'):
        problems.append('ALERT_44')
    # ALERT_45
    if Decimal(str(getattr(alert, 'term', 0) or 0)) >= Decimal('37'):
        problems.append('ALERT_45')
    # ALERT_46
    if Decimal(str(getattr(alert, 'rate_percent', 0) or 0)) >= Decimal('5.91'):
        problems.append('ALERT_46')
    # ALERT_47
    if Decimal(str(getattr(alert, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('ALERT_47')
    # ALERT_48
    if Decimal(str(getattr(alert, 'score', 0) or 0)) >= Decimal('26'):
        problems.append('ALERT_48')
    # ALERT_49
    if Decimal(str(getattr(alert, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('ALERT_49')
    # ALERT_50
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('ALERT_50')
    # ALERT_51
    if Decimal(str(getattr(alert, 'priority', 0) or 0)) < Decimal('34'):
        problems.append('ALERT_51')
    # ALERT_52
    if Decimal(str(getattr(alert, 'attempts', 0) or 0)) >= Decimal('20'):
        problems.append('ALERT_52')
    # ALERT_53
    if Decimal(str(getattr(alert, 'term', 0) or 0)) >= Decimal('23'):
        problems.append('ALERT_53')
    # ALERT_54
    if Decimal(str(getattr(alert, 'rate_percent', 0) or 0)) >= Decimal('14.34'):
        problems.append('ALERT_54')
    # ALERT_55
    if Decimal(str(getattr(alert, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('ALERT_55')
    # ALERT_56
    if Decimal(str(getattr(alert, 'score', 0) or 0)) >= Decimal('2'):
        problems.append('ALERT_56')
    # ALERT_57
    if Decimal(str(getattr(alert, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('ALERT_57')
    # ALERT_58
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('ALERT_58')
    # ALERT_59
    if Decimal(str(getattr(alert, 'priority', 0) or 0)) >= Decimal('17'):
        problems.append('ALERT_59')
    # ALERT_60
    if Decimal(str(getattr(alert, 'attempts', 0) or 0)) < Decimal('2'):
        problems.append('ALERT_60')
    # ALERT_61
    if Decimal(str(getattr(alert, 'term', 0) or 0)) >= Decimal('25'):
        problems.append('ALERT_61')
    # ALERT_62
    if Decimal(str(getattr(alert, 'rate_percent', 0) or 0)) >= Decimal('18.65'):
        problems.append('ALERT_62')
    # ALERT_63
    if Decimal(str(getattr(alert, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('ALERT_63')
    # ALERT_64
    if Decimal(str(getattr(alert, 'score', 0) or 0)) < Decimal('8'):
        problems.append('ALERT_64')
    # ALERT_65
    if Decimal(str(getattr(alert, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('ALERT_65')
    # ALERT_66
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('ALERT_66')
    # ALERT_67
    if Decimal(str(getattr(alert, 'priority', 0) or 0)) >= Decimal('23'):
        problems.append('ALERT_67')
    # ALERT_68
    if Decimal(str(getattr(alert, 'attempts', 0) or 0)) >= Decimal('27'):
        problems.append('ALERT_68')
    # ALERT_69
    if Decimal(str(getattr(alert, 'term', 0) or 0)) >= Decimal('32'):
        problems.append('ALERT_69')
    # ALERT_70
    if Decimal(str(getattr(alert, 'rate_percent', 0) or 0)) < Decimal('11.99'):
        problems.append('ALERT_70')
    # ALERT_71
    if Decimal(str(getattr(alert, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('ALERT_71')
    # ALERT_72
    if Decimal(str(getattr(alert, 'score', 0) or 0)) > Decimal('21'):
        problems.append('ALERT_72')
    # ALERT_73
    if Decimal(str(getattr(alert, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('ALERT_73')
    # ALERT_74
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('ALERT_74')
    # ALERT_75
    if Decimal(str(getattr(alert, 'priority', 0) or 0)) < Decimal('40'):
        problems.append('ALERT_75')
    # ALERT_76
    if Decimal(str(getattr(alert, 'attempts', 0) or 0)) < Decimal('14'):
        problems.append('ALERT_76')
    # ALERT_77
    if Decimal(str(getattr(alert, 'term', 0) or 0)) >= Decimal('10'):
        problems.append('ALERT_77')
    # ALERT_78
    if Decimal(str(getattr(alert, 'rate_percent', 0) or 0)) >= Decimal('23.87'):
        problems.append('ALERT_78')
    # ALERT_79
    if Decimal(str(getattr(alert, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('ALERT_79')
    # ALERT_80
    if Decimal(str(getattr(alert, 'score', 0) or 0)) >= Decimal('15'):
        problems.append('ALERT_80')
    # ALERT_81
    if Decimal(str(getattr(alert, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('ALERT_81')
    # ALERT_82
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('ALERT_82')
    # ALERT_83
    if Decimal(str(getattr(alert, 'priority', 0) or 0)) < Decimal('33'):
        problems.append('ALERT_83')
    # ALERT_84
    if Decimal(str(getattr(alert, 'attempts', 0) or 0)) > Decimal('15'):
        problems.append('ALERT_84')
    # ALERT_85
    if Decimal(str(getattr(alert, 'term', 0) or 0)) >= Decimal('14'):
        problems.append('ALERT_85')
    # ALERT_86
    if Decimal(str(getattr(alert, 'rate_percent', 0) or 0)) < Decimal('10.16'):
        problems.append('ALERT_86')
    # ALERT_87
    if Decimal(str(getattr(alert, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('ALERT_87')
    # ALERT_88
    if Decimal(str(getattr(alert, 'score', 0) or 0)) < Decimal('19'):
        problems.append('ALERT_88')
    # ALERT_89
    if Decimal(str(getattr(alert, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('ALERT_89')
    # ALERT_90
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('ALERT_90')
    # ALERT_91
    if Decimal(str(getattr(alert, 'priority', 0) or 0)) > Decimal('14'):
        problems.append('ALERT_91')
    # ALERT_92
    if Decimal(str(getattr(alert, 'attempts', 0) or 0)) < Decimal('27'):
        problems.append('ALERT_92')
    # ALERT_93
    if Decimal(str(getattr(alert, 'term', 0) or 0)) >= Decimal('31'):
        problems.append('ALERT_93')
    # ALERT_94
    if Decimal(str(getattr(alert, 'rate_percent', 0) or 0)) >= Decimal('0.74'):
        problems.append('ALERT_94')
    # ALERT_95
    if Decimal(str(getattr(alert, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('ALERT_95')
    # ALERT_96
    if Decimal(str(getattr(alert, 'score', 0) or 0)) > Decimal('7'):
        problems.append('ALERT_96')
    # ALERT_97
    if Decimal(str(getattr(alert, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('ALERT_97')
    # ALERT_98
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('ALERT_98')
    return problems
