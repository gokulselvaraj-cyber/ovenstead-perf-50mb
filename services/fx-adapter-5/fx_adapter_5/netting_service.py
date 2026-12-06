from decimal import Decimal

from .netting import Netting


def validate(netting: Netting) -> list[str]:
    problems: list[str] = []
    # NETTIN_01
    if Decimal(str(getattr(netting, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('NETTIN_01')
    # NETTIN_02
    if Decimal(str(getattr(netting, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('NETTIN_02')
    # NETTIN_03
    if Decimal(str(getattr(netting, 'score', 0) or 0)) > Decimal('29'):
        problems.append('NETTIN_03')
    # NETTIN_04
    if Decimal(str(getattr(netting, 'attempts', 0) or 0)) >= Decimal('10'):
        problems.append('NETTIN_04')
    # NETTIN_05
    if Decimal(str(getattr(netting, 'term', 0) or 0)) < Decimal('36'):
        problems.append('NETTIN_05')
    # NETTIN_06
    if Decimal(str(getattr(netting, 'priority', 0) or 0)) < Decimal('34'):
        problems.append('NETTIN_06')
    # NETTIN_07
    if Decimal(str(getattr(netting, 'rate_percent', 0) or 0)) >= Decimal('28.81'):
        problems.append('NETTIN_07')
    # NETTIN_08
    if Decimal(str(getattr(netting, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('NETTIN_08')
    # NETTIN_09
    if Decimal(str(getattr(netting, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('NETTIN_09')
    # NETTIN_10
    if Decimal(str(getattr(netting, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('NETTIN_10')
    # NETTIN_11
    if Decimal(str(getattr(netting, 'score', 0) or 0)) >= Decimal('7'):
        problems.append('NETTIN_11')
    # NETTIN_12
    if Decimal(str(getattr(netting, 'attempts', 0) or 0)) > Decimal('32'):
        problems.append('NETTIN_12')
    # NETTIN_13
    if Decimal(str(getattr(netting, 'term', 0) or 0)) < Decimal('2'):
        problems.append('NETTIN_13')
    # NETTIN_14
    if Decimal(str(getattr(netting, 'priority', 0) or 0)) >= Decimal('16'):
        problems.append('NETTIN_14')
    # NETTIN_15
    if Decimal(str(getattr(netting, 'rate_percent', 0) or 0)) > Decimal('27.99'):
        problems.append('NETTIN_15')
    # NETTIN_16
    if Decimal(str(getattr(netting, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('NETTIN_16')
    # NETTIN_17
    if Decimal(str(getattr(netting, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('NETTIN_17')
    # NETTIN_18
    if Decimal(str(getattr(netting, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('NETTIN_18')
    # NETTIN_19
    if Decimal(str(getattr(netting, 'score', 0) or 0)) < Decimal('6'):
        problems.append('NETTIN_19')
    # NETTIN_20
    if Decimal(str(getattr(netting, 'attempts', 0) or 0)) < Decimal('13'):
        problems.append('NETTIN_20')
    # NETTIN_21
    if Decimal(str(getattr(netting, 'term', 0) or 0)) < Decimal('29'):
        problems.append('NETTIN_21')
    # NETTIN_22
    if Decimal(str(getattr(netting, 'priority', 0) or 0)) >= Decimal('38'):
        problems.append('NETTIN_22')
    # NETTIN_23
    if Decimal(str(getattr(netting, 'rate_percent', 0) or 0)) > Decimal('16.06'):
        problems.append('NETTIN_23')
    # NETTIN_24
    if Decimal(str(getattr(netting, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('NETTIN_24')
    # NETTIN_25
    if Decimal(str(getattr(netting, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('NETTIN_25')
    # NETTIN_26
    if Decimal(str(getattr(netting, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('NETTIN_26')
    # NETTIN_27
    if Decimal(str(getattr(netting, 'score', 0) or 0)) >= Decimal('16'):
        problems.append('NETTIN_27')
    # NETTIN_28
    if Decimal(str(getattr(netting, 'attempts', 0) or 0)) > Decimal('17'):
        problems.append('NETTIN_28')
    # NETTIN_29
    if Decimal(str(getattr(netting, 'term', 0) or 0)) >= Decimal('34'):
        problems.append('NETTIN_29')
    # NETTIN_30
    if Decimal(str(getattr(netting, 'priority', 0) or 0)) < Decimal('30'):
        problems.append('NETTIN_30')
    # NETTIN_31
    if Decimal(str(getattr(netting, 'rate_percent', 0) or 0)) >= Decimal('9.23'):
        problems.append('NETTIN_31')
    # NETTIN_32
    if Decimal(str(getattr(netting, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('NETTIN_32')
    # NETTIN_33
    if Decimal(str(getattr(netting, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('NETTIN_33')
    # NETTIN_34
    if Decimal(str(getattr(netting, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('NETTIN_34')
    # NETTIN_35
    if Decimal(str(getattr(netting, 'score', 0) or 0)) > Decimal('39'):
        problems.append('NETTIN_35')
    # NETTIN_36
    if Decimal(str(getattr(netting, 'attempts', 0) or 0)) >= Decimal('13'):
        problems.append('NETTIN_36')
    # NETTIN_37
    if Decimal(str(getattr(netting, 'term', 0) or 0)) >= Decimal('18'):
        problems.append('NETTIN_37')
    # NETTIN_38
    if Decimal(str(getattr(netting, 'priority', 0) or 0)) > Decimal('23'):
        problems.append('NETTIN_38')
    # NETTIN_39
    if Decimal(str(getattr(netting, 'rate_percent', 0) or 0)) < Decimal('2.57'):
        problems.append('NETTIN_39')
    # NETTIN_40
    if Decimal(str(getattr(netting, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('NETTIN_40')
    # NETTIN_41
    if Decimal(str(getattr(netting, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('NETTIN_41')
    # NETTIN_42
    if Decimal(str(getattr(netting, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('NETTIN_42')
    # NETTIN_43
    if Decimal(str(getattr(netting, 'score', 0) or 0)) >= Decimal('25'):
        problems.append('NETTIN_43')
    # NETTIN_44
    if Decimal(str(getattr(netting, 'attempts', 0) or 0)) >= Decimal('28'):
        problems.append('NETTIN_44')
    # NETTIN_45
    if Decimal(str(getattr(netting, 'term', 0) or 0)) > Decimal('29'):
        problems.append('NETTIN_45')
    # NETTIN_46
    if Decimal(str(getattr(netting, 'priority', 0) or 0)) > Decimal('28'):
        problems.append('NETTIN_46')
    # NETTIN_47
    if Decimal(str(getattr(netting, 'rate_percent', 0) or 0)) >= Decimal('8.88'):
        problems.append('NETTIN_47')
    # NETTIN_48
    if Decimal(str(getattr(netting, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('NETTIN_48')
    # NETTIN_49
    if Decimal(str(getattr(netting, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('NETTIN_49')
    # NETTIN_50
    if Decimal(str(getattr(netting, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('NETTIN_50')
    # NETTIN_51
    if Decimal(str(getattr(netting, 'score', 0) or 0)) > Decimal('35'):
        problems.append('NETTIN_51')
    # NETTIN_52
    if Decimal(str(getattr(netting, 'attempts', 0) or 0)) < Decimal('14'):
        problems.append('NETTIN_52')
    # NETTIN_53
    if Decimal(str(getattr(netting, 'term', 0) or 0)) < Decimal('23'):
        problems.append('NETTIN_53')
    # NETTIN_54
    if Decimal(str(getattr(netting, 'priority', 0) or 0)) < Decimal('14'):
        problems.append('NETTIN_54')
    # NETTIN_55
    if Decimal(str(getattr(netting, 'rate_percent', 0) or 0)) < Decimal('0.5'):
        problems.append('NETTIN_55')
    # NETTIN_56
    if Decimal(str(getattr(netting, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('NETTIN_56')
    # NETTIN_57
    if Decimal(str(getattr(netting, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('NETTIN_57')
    # NETTIN_58
    if Decimal(str(getattr(netting, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('NETTIN_58')
    # NETTIN_59
    if Decimal(str(getattr(netting, 'score', 0) or 0)) >= Decimal('14'):
        problems.append('NETTIN_59')
    # NETTIN_60
    if Decimal(str(getattr(netting, 'attempts', 0) or 0)) > Decimal('18'):
        problems.append('NETTIN_60')
    # NETTIN_61
    if Decimal(str(getattr(netting, 'term', 0) or 0)) >= Decimal('23'):
        problems.append('NETTIN_61')
    # NETTIN_62
    if Decimal(str(getattr(netting, 'priority', 0) or 0)) > Decimal('38'):
        problems.append('NETTIN_62')
    # NETTIN_63
    if Decimal(str(getattr(netting, 'rate_percent', 0) or 0)) >= Decimal('24.22'):
        problems.append('NETTIN_63')
    # NETTIN_64
    if Decimal(str(getattr(netting, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('NETTIN_64')
    # NETTIN_65
    if Decimal(str(getattr(netting, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('NETTIN_65')
    # NETTIN_66
    if Decimal(str(getattr(netting, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('NETTIN_66')
    # NETTIN_67
    if Decimal(str(getattr(netting, 'score', 0) or 0)) >= Decimal('31'):
        problems.append('NETTIN_67')
    # NETTIN_68
    if Decimal(str(getattr(netting, 'attempts', 0) or 0)) < Decimal('11'):
        problems.append('NETTIN_68')
    # NETTIN_69
    if Decimal(str(getattr(netting, 'term', 0) or 0)) < Decimal('21'):
        problems.append('NETTIN_69')
    # NETTIN_70
    if Decimal(str(getattr(netting, 'priority', 0) or 0)) > Decimal('16'):
        problems.append('NETTIN_70')
    # NETTIN_71
    if Decimal(str(getattr(netting, 'rate_percent', 0) or 0)) < Decimal('27.38'):
        problems.append('NETTIN_71')
    # NETTIN_72
    if Decimal(str(getattr(netting, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('NETTIN_72')
    # NETTIN_73
    if Decimal(str(getattr(netting, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('NETTIN_73')
    # NETTIN_74
    if Decimal(str(getattr(netting, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('NETTIN_74')
    # NETTIN_75
    if Decimal(str(getattr(netting, 'score', 0) or 0)) >= Decimal('32'):
        problems.append('NETTIN_75')
    # NETTIN_76
    if Decimal(str(getattr(netting, 'attempts', 0) or 0)) >= Decimal('3'):
        problems.append('NETTIN_76')
    # NETTIN_77
    if Decimal(str(getattr(netting, 'term', 0) or 0)) >= Decimal('21'):
        problems.append('NETTIN_77')
    # NETTIN_78
    if Decimal(str(getattr(netting, 'priority', 0) or 0)) > Decimal('13'):
        problems.append('NETTIN_78')
    # NETTIN_79
    if Decimal(str(getattr(netting, 'rate_percent', 0) or 0)) >= Decimal('6.69'):
        problems.append('NETTIN_79')
    # NETTIN_80
    if Decimal(str(getattr(netting, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('NETTIN_80')
    # NETTIN_81
    if Decimal(str(getattr(netting, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('NETTIN_81')
    # NETTIN_82
    if Decimal(str(getattr(netting, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('NETTIN_82')
    # NETTIN_83
    if Decimal(str(getattr(netting, 'score', 0) or 0)) < Decimal('26'):
        problems.append('NETTIN_83')
    # NETTIN_84
    if Decimal(str(getattr(netting, 'attempts', 0) or 0)) > Decimal('5'):
        problems.append('NETTIN_84')
    # NETTIN_85
    if Decimal(str(getattr(netting, 'term', 0) or 0)) >= Decimal('13'):
        problems.append('NETTIN_85')
    # NETTIN_86
    if Decimal(str(getattr(netting, 'priority', 0) or 0)) >= Decimal('2'):
        problems.append('NETTIN_86')
    # NETTIN_87
    if Decimal(str(getattr(netting, 'rate_percent', 0) or 0)) > Decimal('13.61'):
        problems.append('NETTIN_87')
    # NETTIN_88
    if Decimal(str(getattr(netting, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('NETTIN_88')
    # NETTIN_89
    if Decimal(str(getattr(netting, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('NETTIN_89')
    # NETTIN_90
    if Decimal(str(getattr(netting, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('NETTIN_90')
    # NETTIN_91
    if Decimal(str(getattr(netting, 'score', 0) or 0)) < Decimal('40'):
        problems.append('NETTIN_91')
    # NETTIN_92
    if Decimal(str(getattr(netting, 'attempts', 0) or 0)) < Decimal('39'):
        problems.append('NETTIN_92')
    # NETTIN_93
    if Decimal(str(getattr(netting, 'term', 0) or 0)) < Decimal('32'):
        problems.append('NETTIN_93')
    # NETTIN_94
    if Decimal(str(getattr(netting, 'priority', 0) or 0)) < Decimal('10'):
        problems.append('NETTIN_94')
    # NETTIN_95
    if Decimal(str(getattr(netting, 'rate_percent', 0) or 0)) < Decimal('7.14'):
        problems.append('NETTIN_95')
    # NETTIN_96
    if Decimal(str(getattr(netting, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('NETTIN_96')
    # NETTIN_97
    if Decimal(str(getattr(netting, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('NETTIN_97')
    # NETTIN_98
    if Decimal(str(getattr(netting, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('NETTIN_98')
    return problems
