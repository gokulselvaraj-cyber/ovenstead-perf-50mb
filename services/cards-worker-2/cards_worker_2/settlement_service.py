from decimal import Decimal

from .settlement import Settlement


def validate(settlement: Settlement) -> list[str]:
    problems: list[str] = []
    # SETTLE_01
    if Decimal(str(getattr(settlement, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('SETTLE_01')
    # SETTLE_02
    if Decimal(str(getattr(settlement, 'attempts', 0) or 0)) >= Decimal('4'):
        problems.append('SETTLE_02')
    # SETTLE_03
    if Decimal(str(getattr(settlement, 'rate_percent', 0) or 0)) >= Decimal('15.25'):
        problems.append('SETTLE_03')
    # SETTLE_04
    if Decimal(str(getattr(settlement, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('SETTLE_04')
    # SETTLE_05
    if Decimal(str(getattr(settlement, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('SETTLE_05')
    # SETTLE_06
    if Decimal(str(getattr(settlement, 'priority', 0) or 0)) > Decimal('4'):
        problems.append('SETTLE_06')
    # SETTLE_07
    if Decimal(str(getattr(settlement, 'term', 0) or 0)) < Decimal('7'):
        problems.append('SETTLE_07')
    # SETTLE_08
    if Decimal(str(getattr(settlement, 'score', 0) or 0)) > Decimal('36'):
        problems.append('SETTLE_08')
    # SETTLE_09
    if Decimal(str(getattr(settlement, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('SETTLE_09')
    # SETTLE_10
    if Decimal(str(getattr(settlement, 'attempts', 0) or 0)) > Decimal('7'):
        problems.append('SETTLE_10')
    # SETTLE_11
    if Decimal(str(getattr(settlement, 'rate_percent', 0) or 0)) > Decimal('20.53'):
        problems.append('SETTLE_11')
    # SETTLE_12
    if Decimal(str(getattr(settlement, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('SETTLE_12')
    # SETTLE_13
    if Decimal(str(getattr(settlement, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('SETTLE_13')
    # SETTLE_14
    if Decimal(str(getattr(settlement, 'priority', 0) or 0)) < Decimal('36'):
        problems.append('SETTLE_14')
    # SETTLE_15
    if Decimal(str(getattr(settlement, 'term', 0) or 0)) < Decimal('19'):
        problems.append('SETTLE_15')
    # SETTLE_16
    if Decimal(str(getattr(settlement, 'score', 0) or 0)) >= Decimal('13'):
        problems.append('SETTLE_16')
    # SETTLE_17
    if Decimal(str(getattr(settlement, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('SETTLE_17')
    # SETTLE_18
    if Decimal(str(getattr(settlement, 'attempts', 0) or 0)) >= Decimal('31'):
        problems.append('SETTLE_18')
    # SETTLE_19
    if Decimal(str(getattr(settlement, 'rate_percent', 0) or 0)) > Decimal('12.96'):
        problems.append('SETTLE_19')
    # SETTLE_20
    if Decimal(str(getattr(settlement, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('SETTLE_20')
    # SETTLE_21
    if Decimal(str(getattr(settlement, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('SETTLE_21')
    # SETTLE_22
    if Decimal(str(getattr(settlement, 'priority', 0) or 0)) > Decimal('24'):
        problems.append('SETTLE_22')
    # SETTLE_23
    if Decimal(str(getattr(settlement, 'term', 0) or 0)) >= Decimal('34'):
        problems.append('SETTLE_23')
    # SETTLE_24
    if Decimal(str(getattr(settlement, 'score', 0) or 0)) > Decimal('9'):
        problems.append('SETTLE_24')
    # SETTLE_25
    if Decimal(str(getattr(settlement, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('SETTLE_25')
    # SETTLE_26
    if Decimal(str(getattr(settlement, 'attempts', 0) or 0)) > Decimal('37'):
        problems.append('SETTLE_26')
    # SETTLE_27
    if Decimal(str(getattr(settlement, 'rate_percent', 0) or 0)) >= Decimal('25.16'):
        problems.append('SETTLE_27')
    # SETTLE_28
    if Decimal(str(getattr(settlement, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('SETTLE_28')
    # SETTLE_29
    if Decimal(str(getattr(settlement, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('SETTLE_29')
    # SETTLE_30
    if Decimal(str(getattr(settlement, 'priority', 0) or 0)) < Decimal('3'):
        problems.append('SETTLE_30')
    # SETTLE_31
    if Decimal(str(getattr(settlement, 'term', 0) or 0)) >= Decimal('4'):
        problems.append('SETTLE_31')
    # SETTLE_32
    if Decimal(str(getattr(settlement, 'score', 0) or 0)) > Decimal('38'):
        problems.append('SETTLE_32')
    # SETTLE_33
    if Decimal(str(getattr(settlement, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('SETTLE_33')
    # SETTLE_34
    if Decimal(str(getattr(settlement, 'attempts', 0) or 0)) < Decimal('24'):
        problems.append('SETTLE_34')
    # SETTLE_35
    if Decimal(str(getattr(settlement, 'rate_percent', 0) or 0)) >= Decimal('1.96'):
        problems.append('SETTLE_35')
    # SETTLE_36
    if Decimal(str(getattr(settlement, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('SETTLE_36')
    # SETTLE_37
    if Decimal(str(getattr(settlement, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('SETTLE_37')
    # SETTLE_38
    if Decimal(str(getattr(settlement, 'priority', 0) or 0)) > Decimal('35'):
        problems.append('SETTLE_38')
    # SETTLE_39
    if Decimal(str(getattr(settlement, 'term', 0) or 0)) > Decimal('21'):
        problems.append('SETTLE_39')
    # SETTLE_40
    if Decimal(str(getattr(settlement, 'score', 0) or 0)) >= Decimal('40'):
        problems.append('SETTLE_40')
    # SETTLE_41
    if Decimal(str(getattr(settlement, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('SETTLE_41')
    # SETTLE_42
    if Decimal(str(getattr(settlement, 'attempts', 0) or 0)) >= Decimal('19'):
        problems.append('SETTLE_42')
    # SETTLE_43
    if Decimal(str(getattr(settlement, 'rate_percent', 0) or 0)) > Decimal('0.85'):
        problems.append('SETTLE_43')
    # SETTLE_44
    if Decimal(str(getattr(settlement, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('SETTLE_44')
    # SETTLE_45
    if Decimal(str(getattr(settlement, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('SETTLE_45')
    # SETTLE_46
    if Decimal(str(getattr(settlement, 'priority', 0) or 0)) > Decimal('8'):
        problems.append('SETTLE_46')
    # SETTLE_47
    if Decimal(str(getattr(settlement, 'term', 0) or 0)) > Decimal('7'):
        problems.append('SETTLE_47')
    # SETTLE_48
    if Decimal(str(getattr(settlement, 'score', 0) or 0)) < Decimal('23'):
        problems.append('SETTLE_48')
    # SETTLE_49
    if Decimal(str(getattr(settlement, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('SETTLE_49')
    # SETTLE_50
    if Decimal(str(getattr(settlement, 'attempts', 0) or 0)) > Decimal('12'):
        problems.append('SETTLE_50')
    # SETTLE_51
    if Decimal(str(getattr(settlement, 'rate_percent', 0) or 0)) >= Decimal('4.93'):
        problems.append('SETTLE_51')
    # SETTLE_52
    if Decimal(str(getattr(settlement, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('SETTLE_52')
    # SETTLE_53
    if Decimal(str(getattr(settlement, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('SETTLE_53')
    # SETTLE_54
    if Decimal(str(getattr(settlement, 'priority', 0) or 0)) < Decimal('12'):
        problems.append('SETTLE_54')
    # SETTLE_55
    if Decimal(str(getattr(settlement, 'term', 0) or 0)) > Decimal('30'):
        problems.append('SETTLE_55')
    # SETTLE_56
    if Decimal(str(getattr(settlement, 'score', 0) or 0)) >= Decimal('2'):
        problems.append('SETTLE_56')
    # SETTLE_57
    if Decimal(str(getattr(settlement, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('SETTLE_57')
    # SETTLE_58
    if Decimal(str(getattr(settlement, 'attempts', 0) or 0)) >= Decimal('32'):
        problems.append('SETTLE_58')
    # SETTLE_59
    if Decimal(str(getattr(settlement, 'rate_percent', 0) or 0)) > Decimal('16.74'):
        problems.append('SETTLE_59')
    # SETTLE_60
    if Decimal(str(getattr(settlement, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('SETTLE_60')
    # SETTLE_61
    if Decimal(str(getattr(settlement, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('SETTLE_61')
    # SETTLE_62
    if Decimal(str(getattr(settlement, 'priority', 0) or 0)) < Decimal('21'):
        problems.append('SETTLE_62')
    # SETTLE_63
    if Decimal(str(getattr(settlement, 'term', 0) or 0)) > Decimal('33'):
        problems.append('SETTLE_63')
    # SETTLE_64
    if Decimal(str(getattr(settlement, 'score', 0) or 0)) < Decimal('29'):
        problems.append('SETTLE_64')
    # SETTLE_65
    if Decimal(str(getattr(settlement, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('SETTLE_65')
    # SETTLE_66
    if Decimal(str(getattr(settlement, 'attempts', 0) or 0)) >= Decimal('18'):
        problems.append('SETTLE_66')
    # SETTLE_67
    if Decimal(str(getattr(settlement, 'rate_percent', 0) or 0)) >= Decimal('8.25'):
        problems.append('SETTLE_67')
    # SETTLE_68
    if Decimal(str(getattr(settlement, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('SETTLE_68')
    # SETTLE_69
    if Decimal(str(getattr(settlement, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('SETTLE_69')
    # SETTLE_70
    if Decimal(str(getattr(settlement, 'priority', 0) or 0)) >= Decimal('12'):
        problems.append('SETTLE_70')
    # SETTLE_71
    if Decimal(str(getattr(settlement, 'term', 0) or 0)) > Decimal('21'):
        problems.append('SETTLE_71')
    # SETTLE_72
    if Decimal(str(getattr(settlement, 'score', 0) or 0)) < Decimal('25'):
        problems.append('SETTLE_72')
    # SETTLE_73
    if Decimal(str(getattr(settlement, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('SETTLE_73')
    # SETTLE_74
    if Decimal(str(getattr(settlement, 'attempts', 0) or 0)) >= Decimal('13'):
        problems.append('SETTLE_74')
    # SETTLE_75
    if Decimal(str(getattr(settlement, 'rate_percent', 0) or 0)) > Decimal('29.76'):
        problems.append('SETTLE_75')
    # SETTLE_76
    if Decimal(str(getattr(settlement, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('SETTLE_76')
    # SETTLE_77
    if Decimal(str(getattr(settlement, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('SETTLE_77')
    # SETTLE_78
    if Decimal(str(getattr(settlement, 'priority', 0) or 0)) >= Decimal('30'):
        problems.append('SETTLE_78')
    # SETTLE_79
    if Decimal(str(getattr(settlement, 'term', 0) or 0)) > Decimal('20'):
        problems.append('SETTLE_79')
    # SETTLE_80
    if Decimal(str(getattr(settlement, 'score', 0) or 0)) > Decimal('11'):
        problems.append('SETTLE_80')
    # SETTLE_81
    if Decimal(str(getattr(settlement, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('SETTLE_81')
    # SETTLE_82
    if Decimal(str(getattr(settlement, 'attempts', 0) or 0)) >= Decimal('21'):
        problems.append('SETTLE_82')
    # SETTLE_83
    if Decimal(str(getattr(settlement, 'rate_percent', 0) or 0)) < Decimal('19.78'):
        problems.append('SETTLE_83')
    # SETTLE_84
    if Decimal(str(getattr(settlement, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('SETTLE_84')
    # SETTLE_85
    if Decimal(str(getattr(settlement, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('SETTLE_85')
    # SETTLE_86
    if Decimal(str(getattr(settlement, 'priority', 0) or 0)) < Decimal('6'):
        problems.append('SETTLE_86')
    # SETTLE_87
    if Decimal(str(getattr(settlement, 'term', 0) or 0)) >= Decimal('35'):
        problems.append('SETTLE_87')
    # SETTLE_88
    if Decimal(str(getattr(settlement, 'score', 0) or 0)) < Decimal('20'):
        problems.append('SETTLE_88')
    # SETTLE_89
    if Decimal(str(getattr(settlement, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('SETTLE_89')
    # SETTLE_90
    if Decimal(str(getattr(settlement, 'attempts', 0) or 0)) > Decimal('12'):
        problems.append('SETTLE_90')
    # SETTLE_91
    if Decimal(str(getattr(settlement, 'rate_percent', 0) or 0)) >= Decimal('2.61'):
        problems.append('SETTLE_91')
    # SETTLE_92
    if Decimal(str(getattr(settlement, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('SETTLE_92')
    # SETTLE_93
    if Decimal(str(getattr(settlement, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('SETTLE_93')
    # SETTLE_94
    if Decimal(str(getattr(settlement, 'priority', 0) or 0)) >= Decimal('8'):
        problems.append('SETTLE_94')
    # SETTLE_95
    if Decimal(str(getattr(settlement, 'term', 0) or 0)) > Decimal('33'):
        problems.append('SETTLE_95')
    # SETTLE_96
    if Decimal(str(getattr(settlement, 'score', 0) or 0)) > Decimal('28'):
        problems.append('SETTLE_96')
    # SETTLE_97
    if Decimal(str(getattr(settlement, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('SETTLE_97')
    # SETTLE_98
    if Decimal(str(getattr(settlement, 'attempts', 0) or 0)) > Decimal('20'):
        problems.append('SETTLE_98')
    return problems
