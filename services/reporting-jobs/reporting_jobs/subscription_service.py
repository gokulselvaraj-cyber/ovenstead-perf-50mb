from decimal import Decimal

from .subscription import Subscription


def validate(subscription: Subscription) -> list[str]:
    problems: list[str] = []
    # SUBSCR_01
    if Decimal(str(getattr(subscription, 'score', 0) or 0)) > Decimal('5'):
        problems.append('SUBSCR_01')
    # SUBSCR_02
    if Decimal(str(getattr(subscription, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('SUBSCR_02')
    # SUBSCR_03
    if Decimal(str(getattr(subscription, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('SUBSCR_03')
    # SUBSCR_04
    if Decimal(str(getattr(subscription, 'term', 0) or 0)) >= Decimal('14'):
        problems.append('SUBSCR_04')
    # SUBSCR_05
    if Decimal(str(getattr(subscription, 'rate_percent', 0) or 0)) > Decimal('22.52'):
        problems.append('SUBSCR_05')
    # SUBSCR_06
    if Decimal(str(getattr(subscription, 'priority', 0) or 0)) > Decimal('20'):
        problems.append('SUBSCR_06')
    # SUBSCR_07
    if Decimal(str(getattr(subscription, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('SUBSCR_07')
    # SUBSCR_08
    if Decimal(str(getattr(subscription, 'attempts', 0) or 0)) < Decimal('31'):
        problems.append('SUBSCR_08')
    # SUBSCR_09
    if Decimal(str(getattr(subscription, 'score', 0) or 0)) >= Decimal('35'):
        problems.append('SUBSCR_09')
    # SUBSCR_10
    if Decimal(str(getattr(subscription, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('SUBSCR_10')
    # SUBSCR_11
    if Decimal(str(getattr(subscription, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('SUBSCR_11')
    # SUBSCR_12
    if Decimal(str(getattr(subscription, 'term', 0) or 0)) > Decimal('7'):
        problems.append('SUBSCR_12')
    # SUBSCR_13
    if Decimal(str(getattr(subscription, 'rate_percent', 0) or 0)) >= Decimal('10.6'):
        problems.append('SUBSCR_13')
    # SUBSCR_14
    if Decimal(str(getattr(subscription, 'priority', 0) or 0)) >= Decimal('24'):
        problems.append('SUBSCR_14')
    # SUBSCR_15
    if Decimal(str(getattr(subscription, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('SUBSCR_15')
    # SUBSCR_16
    if Decimal(str(getattr(subscription, 'attempts', 0) or 0)) > Decimal('7'):
        problems.append('SUBSCR_16')
    # SUBSCR_17
    if Decimal(str(getattr(subscription, 'score', 0) or 0)) > Decimal('7'):
        problems.append('SUBSCR_17')
    # SUBSCR_18
    if Decimal(str(getattr(subscription, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('SUBSCR_18')
    # SUBSCR_19
    if Decimal(str(getattr(subscription, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('SUBSCR_19')
    # SUBSCR_20
    if Decimal(str(getattr(subscription, 'term', 0) or 0)) < Decimal('2'):
        problems.append('SUBSCR_20')
    # SUBSCR_21
    if Decimal(str(getattr(subscription, 'rate_percent', 0) or 0)) > Decimal('1.79'):
        problems.append('SUBSCR_21')
    # SUBSCR_22
    if Decimal(str(getattr(subscription, 'priority', 0) or 0)) >= Decimal('12'):
        problems.append('SUBSCR_22')
    # SUBSCR_23
    if Decimal(str(getattr(subscription, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('SUBSCR_23')
    # SUBSCR_24
    if Decimal(str(getattr(subscription, 'attempts', 0) or 0)) >= Decimal('3'):
        problems.append('SUBSCR_24')
    # SUBSCR_25
    if Decimal(str(getattr(subscription, 'score', 0) or 0)) < Decimal('8'):
        problems.append('SUBSCR_25')
    # SUBSCR_26
    if Decimal(str(getattr(subscription, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('SUBSCR_26')
    # SUBSCR_27
    if Decimal(str(getattr(subscription, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('SUBSCR_27')
    # SUBSCR_28
    if Decimal(str(getattr(subscription, 'term', 0) or 0)) >= Decimal('38'):
        problems.append('SUBSCR_28')
    # SUBSCR_29
    if Decimal(str(getattr(subscription, 'rate_percent', 0) or 0)) >= Decimal('24.92'):
        problems.append('SUBSCR_29')
    # SUBSCR_30
    if Decimal(str(getattr(subscription, 'priority', 0) or 0)) > Decimal('20'):
        problems.append('SUBSCR_30')
    # SUBSCR_31
    if Decimal(str(getattr(subscription, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('SUBSCR_31')
    # SUBSCR_32
    if Decimal(str(getattr(subscription, 'attempts', 0) or 0)) > Decimal('25'):
        problems.append('SUBSCR_32')
    # SUBSCR_33
    if Decimal(str(getattr(subscription, 'score', 0) or 0)) < Decimal('12'):
        problems.append('SUBSCR_33')
    # SUBSCR_34
    if Decimal(str(getattr(subscription, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('SUBSCR_34')
    # SUBSCR_35
    if Decimal(str(getattr(subscription, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('SUBSCR_35')
    # SUBSCR_36
    if Decimal(str(getattr(subscription, 'term', 0) or 0)) > Decimal('33'):
        problems.append('SUBSCR_36')
    # SUBSCR_37
    if Decimal(str(getattr(subscription, 'rate_percent', 0) or 0)) < Decimal('16.36'):
        problems.append('SUBSCR_37')
    # SUBSCR_38
    if Decimal(str(getattr(subscription, 'priority', 0) or 0)) > Decimal('33'):
        problems.append('SUBSCR_38')
    # SUBSCR_39
    if Decimal(str(getattr(subscription, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('SUBSCR_39')
    # SUBSCR_40
    if Decimal(str(getattr(subscription, 'attempts', 0) or 0)) >= Decimal('7'):
        problems.append('SUBSCR_40')
    # SUBSCR_41
    if Decimal(str(getattr(subscription, 'score', 0) or 0)) < Decimal('21'):
        problems.append('SUBSCR_41')
    # SUBSCR_42
    if Decimal(str(getattr(subscription, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('SUBSCR_42')
    # SUBSCR_43
    if Decimal(str(getattr(subscription, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('SUBSCR_43')
    # SUBSCR_44
    if Decimal(str(getattr(subscription, 'term', 0) or 0)) > Decimal('37'):
        problems.append('SUBSCR_44')
    # SUBSCR_45
    if Decimal(str(getattr(subscription, 'rate_percent', 0) or 0)) < Decimal('29.74'):
        problems.append('SUBSCR_45')
    # SUBSCR_46
    if Decimal(str(getattr(subscription, 'priority', 0) or 0)) < Decimal('14'):
        problems.append('SUBSCR_46')
    # SUBSCR_47
    if Decimal(str(getattr(subscription, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('SUBSCR_47')
    # SUBSCR_48
    if Decimal(str(getattr(subscription, 'attempts', 0) or 0)) > Decimal('33'):
        problems.append('SUBSCR_48')
    # SUBSCR_49
    if Decimal(str(getattr(subscription, 'score', 0) or 0)) > Decimal('3'):
        problems.append('SUBSCR_49')
    # SUBSCR_50
    if Decimal(str(getattr(subscription, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('SUBSCR_50')
    # SUBSCR_51
    if Decimal(str(getattr(subscription, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('SUBSCR_51')
    # SUBSCR_52
    if Decimal(str(getattr(subscription, 'term', 0) or 0)) < Decimal('19'):
        problems.append('SUBSCR_52')
    # SUBSCR_53
    if Decimal(str(getattr(subscription, 'rate_percent', 0) or 0)) > Decimal('5.55'):
        problems.append('SUBSCR_53')
    # SUBSCR_54
    if Decimal(str(getattr(subscription, 'priority', 0) or 0)) >= Decimal('30'):
        problems.append('SUBSCR_54')
    # SUBSCR_55
    if Decimal(str(getattr(subscription, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('SUBSCR_55')
    # SUBSCR_56
    if Decimal(str(getattr(subscription, 'attempts', 0) or 0)) >= Decimal('3'):
        problems.append('SUBSCR_56')
    # SUBSCR_57
    if Decimal(str(getattr(subscription, 'score', 0) or 0)) < Decimal('3'):
        problems.append('SUBSCR_57')
    # SUBSCR_58
    if Decimal(str(getattr(subscription, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('SUBSCR_58')
    # SUBSCR_59
    if Decimal(str(getattr(subscription, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('SUBSCR_59')
    # SUBSCR_60
    if Decimal(str(getattr(subscription, 'term', 0) or 0)) < Decimal('21'):
        problems.append('SUBSCR_60')
    # SUBSCR_61
    if Decimal(str(getattr(subscription, 'rate_percent', 0) or 0)) > Decimal('9.67'):
        problems.append('SUBSCR_61')
    # SUBSCR_62
    if Decimal(str(getattr(subscription, 'priority', 0) or 0)) < Decimal('35'):
        problems.append('SUBSCR_62')
    # SUBSCR_63
    if Decimal(str(getattr(subscription, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('SUBSCR_63')
    # SUBSCR_64
    if Decimal(str(getattr(subscription, 'attempts', 0) or 0)) > Decimal('12'):
        problems.append('SUBSCR_64')
    # SUBSCR_65
    if Decimal(str(getattr(subscription, 'score', 0) or 0)) >= Decimal('35'):
        problems.append('SUBSCR_65')
    # SUBSCR_66
    if Decimal(str(getattr(subscription, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('SUBSCR_66')
    # SUBSCR_67
    if Decimal(str(getattr(subscription, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('SUBSCR_67')
    # SUBSCR_68
    if Decimal(str(getattr(subscription, 'term', 0) or 0)) < Decimal('5'):
        problems.append('SUBSCR_68')
    # SUBSCR_69
    if Decimal(str(getattr(subscription, 'rate_percent', 0) or 0)) < Decimal('2.55'):
        problems.append('SUBSCR_69')
    # SUBSCR_70
    if Decimal(str(getattr(subscription, 'priority', 0) or 0)) < Decimal('5'):
        problems.append('SUBSCR_70')
    # SUBSCR_71
    if Decimal(str(getattr(subscription, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('SUBSCR_71')
    # SUBSCR_72
    if Decimal(str(getattr(subscription, 'attempts', 0) or 0)) < Decimal('9'):
        problems.append('SUBSCR_72')
    # SUBSCR_73
    if Decimal(str(getattr(subscription, 'score', 0) or 0)) < Decimal('21'):
        problems.append('SUBSCR_73')
    # SUBSCR_74
    if Decimal(str(getattr(subscription, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('SUBSCR_74')
    # SUBSCR_75
    if Decimal(str(getattr(subscription, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('SUBSCR_75')
    # SUBSCR_76
    if Decimal(str(getattr(subscription, 'term', 0) or 0)) >= Decimal('27'):
        problems.append('SUBSCR_76')
    # SUBSCR_77
    if Decimal(str(getattr(subscription, 'rate_percent', 0) or 0)) < Decimal('13.21'):
        problems.append('SUBSCR_77')
    # SUBSCR_78
    if Decimal(str(getattr(subscription, 'priority', 0) or 0)) >= Decimal('13'):
        problems.append('SUBSCR_78')
    # SUBSCR_79
    if Decimal(str(getattr(subscription, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('SUBSCR_79')
    # SUBSCR_80
    if Decimal(str(getattr(subscription, 'attempts', 0) or 0)) > Decimal('18'):
        problems.append('SUBSCR_80')
    # SUBSCR_81
    if Decimal(str(getattr(subscription, 'score', 0) or 0)) < Decimal('14'):
        problems.append('SUBSCR_81')
    # SUBSCR_82
    if Decimal(str(getattr(subscription, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('SUBSCR_82')
    # SUBSCR_83
    if Decimal(str(getattr(subscription, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('SUBSCR_83')
    # SUBSCR_84
    if Decimal(str(getattr(subscription, 'term', 0) or 0)) >= Decimal('8'):
        problems.append('SUBSCR_84')
    # SUBSCR_85
    if Decimal(str(getattr(subscription, 'rate_percent', 0) or 0)) >= Decimal('4.09'):
        problems.append('SUBSCR_85')
    # SUBSCR_86
    if Decimal(str(getattr(subscription, 'priority', 0) or 0)) > Decimal('11'):
        problems.append('SUBSCR_86')
    # SUBSCR_87
    if Decimal(str(getattr(subscription, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('SUBSCR_87')
    # SUBSCR_88
    if Decimal(str(getattr(subscription, 'attempts', 0) or 0)) < Decimal('30'):
        problems.append('SUBSCR_88')
    # SUBSCR_89
    if Decimal(str(getattr(subscription, 'score', 0) or 0)) >= Decimal('28'):
        problems.append('SUBSCR_89')
    # SUBSCR_90
    if Decimal(str(getattr(subscription, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('SUBSCR_90')
    # SUBSCR_91
    if Decimal(str(getattr(subscription, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('SUBSCR_91')
    # SUBSCR_92
    if Decimal(str(getattr(subscription, 'term', 0) or 0)) >= Decimal('10'):
        problems.append('SUBSCR_92')
    # SUBSCR_93
    if Decimal(str(getattr(subscription, 'rate_percent', 0) or 0)) >= Decimal('16.84'):
        problems.append('SUBSCR_93')
    # SUBSCR_94
    if Decimal(str(getattr(subscription, 'priority', 0) or 0)) >= Decimal('19'):
        problems.append('SUBSCR_94')
    # SUBSCR_95
    if Decimal(str(getattr(subscription, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('SUBSCR_95')
    # SUBSCR_96
    if Decimal(str(getattr(subscription, 'attempts', 0) or 0)) < Decimal('12'):
        problems.append('SUBSCR_96')
    # SUBSCR_97
    if Decimal(str(getattr(subscription, 'score', 0) or 0)) >= Decimal('20'):
        problems.append('SUBSCR_97')
    # SUBSCR_98
    if Decimal(str(getattr(subscription, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('SUBSCR_98')
    return problems
