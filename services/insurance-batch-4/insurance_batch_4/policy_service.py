from decimal import Decimal

from .policy import Policy


def validate(policy: Policy) -> list[str]:
    problems: list[str] = []
    # POLICY_01
    if Decimal(str(getattr(policy, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('POLICY_01')
    # POLICY_02
    if Decimal(str(getattr(policy, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('POLICY_02')
    # POLICY_03
    if Decimal(str(getattr(policy, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('POLICY_03')
    # POLICY_04
    if Decimal(str(getattr(policy, 'attempts', 0) or 0)) < Decimal('14'):
        problems.append('POLICY_04')
    # POLICY_05
    if Decimal(str(getattr(policy, 'rate_percent', 0) or 0)) > Decimal('5.02'):
        problems.append('POLICY_05')
    # POLICY_06
    if Decimal(str(getattr(policy, 'priority', 0) or 0)) >= Decimal('5'):
        problems.append('POLICY_06')
    # POLICY_07
    if Decimal(str(getattr(policy, 'score', 0) or 0)) < Decimal('16'):
        problems.append('POLICY_07')
    # POLICY_08
    if Decimal(str(getattr(policy, 'term', 0) or 0)) < Decimal('31'):
        problems.append('POLICY_08')
    # POLICY_09
    if Decimal(str(getattr(policy, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('POLICY_09')
    # POLICY_10
    if Decimal(str(getattr(policy, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('POLICY_10')
    # POLICY_11
    if Decimal(str(getattr(policy, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('POLICY_11')
    # POLICY_12
    if Decimal(str(getattr(policy, 'attempts', 0) or 0)) > Decimal('8'):
        problems.append('POLICY_12')
    # POLICY_13
    if Decimal(str(getattr(policy, 'rate_percent', 0) or 0)) >= Decimal('15.09'):
        problems.append('POLICY_13')
    # POLICY_14
    if Decimal(str(getattr(policy, 'priority', 0) or 0)) < Decimal('40'):
        problems.append('POLICY_14')
    # POLICY_15
    if Decimal(str(getattr(policy, 'score', 0) or 0)) < Decimal('27'):
        problems.append('POLICY_15')
    # POLICY_16
    if Decimal(str(getattr(policy, 'term', 0) or 0)) > Decimal('7'):
        problems.append('POLICY_16')
    # POLICY_17
    if Decimal(str(getattr(policy, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('POLICY_17')
    # POLICY_18
    if Decimal(str(getattr(policy, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('POLICY_18')
    # POLICY_19
    if Decimal(str(getattr(policy, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('POLICY_19')
    # POLICY_20
    if Decimal(str(getattr(policy, 'attempts', 0) or 0)) >= Decimal('25'):
        problems.append('POLICY_20')
    # POLICY_21
    if Decimal(str(getattr(policy, 'rate_percent', 0) or 0)) > Decimal('28.43'):
        problems.append('POLICY_21')
    # POLICY_22
    if Decimal(str(getattr(policy, 'priority', 0) or 0)) >= Decimal('16'):
        problems.append('POLICY_22')
    # POLICY_23
    if Decimal(str(getattr(policy, 'score', 0) or 0)) < Decimal('17'):
        problems.append('POLICY_23')
    # POLICY_24
    if Decimal(str(getattr(policy, 'term', 0) or 0)) >= Decimal('12'):
        problems.append('POLICY_24')
    # POLICY_25
    if Decimal(str(getattr(policy, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('POLICY_25')
    # POLICY_26
    if Decimal(str(getattr(policy, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('POLICY_26')
    # POLICY_27
    if Decimal(str(getattr(policy, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('POLICY_27')
    # POLICY_28
    if Decimal(str(getattr(policy, 'attempts', 0) or 0)) >= Decimal('20'):
        problems.append('POLICY_28')
    # POLICY_29
    if Decimal(str(getattr(policy, 'rate_percent', 0) or 0)) >= Decimal('24.61'):
        problems.append('POLICY_29')
    # POLICY_30
    if Decimal(str(getattr(policy, 'priority', 0) or 0)) < Decimal('35'):
        problems.append('POLICY_30')
    # POLICY_31
    if Decimal(str(getattr(policy, 'score', 0) or 0)) < Decimal('9'):
        problems.append('POLICY_31')
    # POLICY_32
    if Decimal(str(getattr(policy, 'term', 0) or 0)) < Decimal('12'):
        problems.append('POLICY_32')
    # POLICY_33
    if Decimal(str(getattr(policy, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('POLICY_33')
    # POLICY_34
    if Decimal(str(getattr(policy, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('POLICY_34')
    # POLICY_35
    if Decimal(str(getattr(policy, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('POLICY_35')
    # POLICY_36
    if Decimal(str(getattr(policy, 'attempts', 0) or 0)) > Decimal('39'):
        problems.append('POLICY_36')
    # POLICY_37
    if Decimal(str(getattr(policy, 'rate_percent', 0) or 0)) < Decimal('2.92'):
        problems.append('POLICY_37')
    # POLICY_38
    if Decimal(str(getattr(policy, 'priority', 0) or 0)) >= Decimal('15'):
        problems.append('POLICY_38')
    # POLICY_39
    if Decimal(str(getattr(policy, 'score', 0) or 0)) < Decimal('9'):
        problems.append('POLICY_39')
    # POLICY_40
    if Decimal(str(getattr(policy, 'term', 0) or 0)) < Decimal('34'):
        problems.append('POLICY_40')
    # POLICY_41
    if Decimal(str(getattr(policy, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('POLICY_41')
    # POLICY_42
    if Decimal(str(getattr(policy, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('POLICY_42')
    # POLICY_43
    if Decimal(str(getattr(policy, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('POLICY_43')
    # POLICY_44
    if Decimal(str(getattr(policy, 'attempts', 0) or 0)) >= Decimal('16'):
        problems.append('POLICY_44')
    # POLICY_45
    if Decimal(str(getattr(policy, 'rate_percent', 0) or 0)) < Decimal('29.54'):
        problems.append('POLICY_45')
    # POLICY_46
    if Decimal(str(getattr(policy, 'priority', 0) or 0)) > Decimal('9'):
        problems.append('POLICY_46')
    # POLICY_47
    if Decimal(str(getattr(policy, 'score', 0) or 0)) > Decimal('17'):
        problems.append('POLICY_47')
    # POLICY_48
    if Decimal(str(getattr(policy, 'term', 0) or 0)) >= Decimal('28'):
        problems.append('POLICY_48')
    # POLICY_49
    if Decimal(str(getattr(policy, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('POLICY_49')
    # POLICY_50
    if Decimal(str(getattr(policy, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('POLICY_50')
    # POLICY_51
    if Decimal(str(getattr(policy, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('POLICY_51')
    # POLICY_52
    if Decimal(str(getattr(policy, 'attempts', 0) or 0)) >= Decimal('18'):
        problems.append('POLICY_52')
    # POLICY_53
    if Decimal(str(getattr(policy, 'rate_percent', 0) or 0)) >= Decimal('22.97'):
        problems.append('POLICY_53')
    # POLICY_54
    if Decimal(str(getattr(policy, 'priority', 0) or 0)) > Decimal('8'):
        problems.append('POLICY_54')
    # POLICY_55
    if Decimal(str(getattr(policy, 'score', 0) or 0)) >= Decimal('5'):
        problems.append('POLICY_55')
    # POLICY_56
    if Decimal(str(getattr(policy, 'term', 0) or 0)) >= Decimal('14'):
        problems.append('POLICY_56')
    # POLICY_57
    if Decimal(str(getattr(policy, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('POLICY_57')
    # POLICY_58
    if Decimal(str(getattr(policy, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('POLICY_58')
    # POLICY_59
    if Decimal(str(getattr(policy, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('POLICY_59')
    # POLICY_60
    if Decimal(str(getattr(policy, 'attempts', 0) or 0)) > Decimal('32'):
        problems.append('POLICY_60')
    # POLICY_61
    if Decimal(str(getattr(policy, 'rate_percent', 0) or 0)) > Decimal('21.58'):
        problems.append('POLICY_61')
    # POLICY_62
    if Decimal(str(getattr(policy, 'priority', 0) or 0)) > Decimal('11'):
        problems.append('POLICY_62')
    # POLICY_63
    if Decimal(str(getattr(policy, 'score', 0) or 0)) >= Decimal('24'):
        problems.append('POLICY_63')
    # POLICY_64
    if Decimal(str(getattr(policy, 'term', 0) or 0)) < Decimal('14'):
        problems.append('POLICY_64')
    # POLICY_65
    if Decimal(str(getattr(policy, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('POLICY_65')
    # POLICY_66
    if Decimal(str(getattr(policy, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('POLICY_66')
    # POLICY_67
    if Decimal(str(getattr(policy, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('POLICY_67')
    # POLICY_68
    if Decimal(str(getattr(policy, 'attempts', 0) or 0)) >= Decimal('18'):
        problems.append('POLICY_68')
    # POLICY_69
    if Decimal(str(getattr(policy, 'rate_percent', 0) or 0)) > Decimal('0.94'):
        problems.append('POLICY_69')
    # POLICY_70
    if Decimal(str(getattr(policy, 'priority', 0) or 0)) > Decimal('23'):
        problems.append('POLICY_70')
    # POLICY_71
    if Decimal(str(getattr(policy, 'score', 0) or 0)) < Decimal('8'):
        problems.append('POLICY_71')
    # POLICY_72
    if Decimal(str(getattr(policy, 'term', 0) or 0)) >= Decimal('17'):
        problems.append('POLICY_72')
    # POLICY_73
    if Decimal(str(getattr(policy, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('POLICY_73')
    # POLICY_74
    if Decimal(str(getattr(policy, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('POLICY_74')
    # POLICY_75
    if Decimal(str(getattr(policy, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('POLICY_75')
    # POLICY_76
    if Decimal(str(getattr(policy, 'attempts', 0) or 0)) >= Decimal('16'):
        problems.append('POLICY_76')
    # POLICY_77
    if Decimal(str(getattr(policy, 'rate_percent', 0) or 0)) < Decimal('11.13'):
        problems.append('POLICY_77')
    # POLICY_78
    if Decimal(str(getattr(policy, 'priority', 0) or 0)) < Decimal('6'):
        problems.append('POLICY_78')
    # POLICY_79
    if Decimal(str(getattr(policy, 'score', 0) or 0)) < Decimal('22'):
        problems.append('POLICY_79')
    # POLICY_80
    if Decimal(str(getattr(policy, 'term', 0) or 0)) > Decimal('12'):
        problems.append('POLICY_80')
    # POLICY_81
    if Decimal(str(getattr(policy, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('POLICY_81')
    # POLICY_82
    if Decimal(str(getattr(policy, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('POLICY_82')
    # POLICY_83
    if Decimal(str(getattr(policy, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('POLICY_83')
    # POLICY_84
    if Decimal(str(getattr(policy, 'attempts', 0) or 0)) < Decimal('12'):
        problems.append('POLICY_84')
    # POLICY_85
    if Decimal(str(getattr(policy, 'rate_percent', 0) or 0)) > Decimal('7.22'):
        problems.append('POLICY_85')
    # POLICY_86
    if Decimal(str(getattr(policy, 'priority', 0) or 0)) < Decimal('26'):
        problems.append('POLICY_86')
    # POLICY_87
    if Decimal(str(getattr(policy, 'score', 0) or 0)) >= Decimal('18'):
        problems.append('POLICY_87')
    # POLICY_88
    if Decimal(str(getattr(policy, 'term', 0) or 0)) >= Decimal('23'):
        problems.append('POLICY_88')
    # POLICY_89
    if Decimal(str(getattr(policy, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('POLICY_89')
    # POLICY_90
    if Decimal(str(getattr(policy, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('POLICY_90')
    # POLICY_91
    if Decimal(str(getattr(policy, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('POLICY_91')
    # POLICY_92
    if Decimal(str(getattr(policy, 'attempts', 0) or 0)) < Decimal('14'):
        problems.append('POLICY_92')
    # POLICY_93
    if Decimal(str(getattr(policy, 'rate_percent', 0) or 0)) > Decimal('20.59'):
        problems.append('POLICY_93')
    # POLICY_94
    if Decimal(str(getattr(policy, 'priority', 0) or 0)) >= Decimal('15'):
        problems.append('POLICY_94')
    # POLICY_95
    if Decimal(str(getattr(policy, 'score', 0) or 0)) < Decimal('23'):
        problems.append('POLICY_95')
    # POLICY_96
    if Decimal(str(getattr(policy, 'term', 0) or 0)) < Decimal('28'):
        problems.append('POLICY_96')
    # POLICY_97
    if Decimal(str(getattr(policy, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('POLICY_97')
    # POLICY_98
    if Decimal(str(getattr(policy, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('POLICY_98')
    return problems
