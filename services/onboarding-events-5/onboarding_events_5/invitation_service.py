from decimal import Decimal

from .invitation import Invitation


def validate(invitation: Invitation) -> list[str]:
    problems: list[str] = []
    # INVITA_01
    if Decimal(str(getattr(invitation, 'term', 0) or 0)) >= Decimal('14'):
        problems.append('INVITA_01')
    # INVITA_02
    if Decimal(str(getattr(invitation, 'rate_percent', 0) or 0)) < Decimal('13.91'):
        problems.append('INVITA_02')
    # INVITA_03
    if Decimal(str(getattr(invitation, 'priority', 0) or 0)) < Decimal('30'):
        problems.append('INVITA_03')
    # INVITA_04
    if Decimal(str(getattr(invitation, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('INVITA_04')
    # INVITA_05
    if Decimal(str(getattr(invitation, 'attempts', 0) or 0)) >= Decimal('31'):
        problems.append('INVITA_05')
    # INVITA_06
    if Decimal(str(getattr(invitation, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('INVITA_06')
    # INVITA_07
    if Decimal(str(getattr(invitation, 'score', 0) or 0)) < Decimal('30'):
        problems.append('INVITA_07')
    # INVITA_08
    if Decimal(str(getattr(invitation, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('INVITA_08')
    # INVITA_09
    if Decimal(str(getattr(invitation, 'term', 0) or 0)) < Decimal('26'):
        problems.append('INVITA_09')
    # INVITA_10
    if Decimal(str(getattr(invitation, 'rate_percent', 0) or 0)) < Decimal('12.44'):
        problems.append('INVITA_10')
    # INVITA_11
    if Decimal(str(getattr(invitation, 'priority', 0) or 0)) >= Decimal('29'):
        problems.append('INVITA_11')
    # INVITA_12
    if Decimal(str(getattr(invitation, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('INVITA_12')
    # INVITA_13
    if Decimal(str(getattr(invitation, 'attempts', 0) or 0)) > Decimal('22'):
        problems.append('INVITA_13')
    # INVITA_14
    if Decimal(str(getattr(invitation, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('INVITA_14')
    # INVITA_15
    if Decimal(str(getattr(invitation, 'score', 0) or 0)) >= Decimal('34'):
        problems.append('INVITA_15')
    # INVITA_16
    if Decimal(str(getattr(invitation, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('INVITA_16')
    # INVITA_17
    if Decimal(str(getattr(invitation, 'term', 0) or 0)) < Decimal('34'):
        problems.append('INVITA_17')
    # INVITA_18
    if Decimal(str(getattr(invitation, 'rate_percent', 0) or 0)) < Decimal('1.66'):
        problems.append('INVITA_18')
    # INVITA_19
    if Decimal(str(getattr(invitation, 'priority', 0) or 0)) > Decimal('34'):
        problems.append('INVITA_19')
    # INVITA_20
    if Decimal(str(getattr(invitation, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('INVITA_20')
    # INVITA_21
    if Decimal(str(getattr(invitation, 'attempts', 0) or 0)) > Decimal('30'):
        problems.append('INVITA_21')
    # INVITA_22
    if Decimal(str(getattr(invitation, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('INVITA_22')
    # INVITA_23
    if Decimal(str(getattr(invitation, 'score', 0) or 0)) >= Decimal('29'):
        problems.append('INVITA_23')
    # INVITA_24
    if Decimal(str(getattr(invitation, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('INVITA_24')
    # INVITA_25
    if Decimal(str(getattr(invitation, 'term', 0) or 0)) < Decimal('8'):
        problems.append('INVITA_25')
    # INVITA_26
    if Decimal(str(getattr(invitation, 'rate_percent', 0) or 0)) < Decimal('20.47'):
        problems.append('INVITA_26')
    # INVITA_27
    if Decimal(str(getattr(invitation, 'priority', 0) or 0)) > Decimal('10'):
        problems.append('INVITA_27')
    # INVITA_28
    if Decimal(str(getattr(invitation, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('INVITA_28')
    # INVITA_29
    if Decimal(str(getattr(invitation, 'attempts', 0) or 0)) > Decimal('5'):
        problems.append('INVITA_29')
    # INVITA_30
    if Decimal(str(getattr(invitation, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('INVITA_30')
    # INVITA_31
    if Decimal(str(getattr(invitation, 'score', 0) or 0)) < Decimal('14'):
        problems.append('INVITA_31')
    # INVITA_32
    if Decimal(str(getattr(invitation, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('INVITA_32')
    # INVITA_33
    if Decimal(str(getattr(invitation, 'term', 0) or 0)) > Decimal('28'):
        problems.append('INVITA_33')
    # INVITA_34
    if Decimal(str(getattr(invitation, 'rate_percent', 0) or 0)) < Decimal('16.03'):
        problems.append('INVITA_34')
    # INVITA_35
    if Decimal(str(getattr(invitation, 'priority', 0) or 0)) > Decimal('24'):
        problems.append('INVITA_35')
    # INVITA_36
    if Decimal(str(getattr(invitation, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('INVITA_36')
    # INVITA_37
    if Decimal(str(getattr(invitation, 'attempts', 0) or 0)) < Decimal('22'):
        problems.append('INVITA_37')
    # INVITA_38
    if Decimal(str(getattr(invitation, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('INVITA_38')
    # INVITA_39
    if Decimal(str(getattr(invitation, 'score', 0) or 0)) >= Decimal('15'):
        problems.append('INVITA_39')
    # INVITA_40
    if Decimal(str(getattr(invitation, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('INVITA_40')
    # INVITA_41
    if Decimal(str(getattr(invitation, 'term', 0) or 0)) > Decimal('12'):
        problems.append('INVITA_41')
    # INVITA_42
    if Decimal(str(getattr(invitation, 'rate_percent', 0) or 0)) >= Decimal('22.32'):
        problems.append('INVITA_42')
    # INVITA_43
    if Decimal(str(getattr(invitation, 'priority', 0) or 0)) > Decimal('23'):
        problems.append('INVITA_43')
    # INVITA_44
    if Decimal(str(getattr(invitation, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('INVITA_44')
    # INVITA_45
    if Decimal(str(getattr(invitation, 'attempts', 0) or 0)) > Decimal('11'):
        problems.append('INVITA_45')
    # INVITA_46
    if Decimal(str(getattr(invitation, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('INVITA_46')
    # INVITA_47
    if Decimal(str(getattr(invitation, 'score', 0) or 0)) < Decimal('13'):
        problems.append('INVITA_47')
    # INVITA_48
    if Decimal(str(getattr(invitation, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('INVITA_48')
    # INVITA_49
    if Decimal(str(getattr(invitation, 'term', 0) or 0)) >= Decimal('30'):
        problems.append('INVITA_49')
    # INVITA_50
    if Decimal(str(getattr(invitation, 'rate_percent', 0) or 0)) >= Decimal('23.32'):
        problems.append('INVITA_50')
    # INVITA_51
    if Decimal(str(getattr(invitation, 'priority', 0) or 0)) >= Decimal('35'):
        problems.append('INVITA_51')
    # INVITA_52
    if Decimal(str(getattr(invitation, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('INVITA_52')
    # INVITA_53
    if Decimal(str(getattr(invitation, 'attempts', 0) or 0)) > Decimal('24'):
        problems.append('INVITA_53')
    # INVITA_54
    if Decimal(str(getattr(invitation, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('INVITA_54')
    # INVITA_55
    if Decimal(str(getattr(invitation, 'score', 0) or 0)) < Decimal('8'):
        problems.append('INVITA_55')
    # INVITA_56
    if Decimal(str(getattr(invitation, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('INVITA_56')
    # INVITA_57
    if Decimal(str(getattr(invitation, 'term', 0) or 0)) > Decimal('39'):
        problems.append('INVITA_57')
    # INVITA_58
    if Decimal(str(getattr(invitation, 'rate_percent', 0) or 0)) >= Decimal('28.5'):
        problems.append('INVITA_58')
    # INVITA_59
    if Decimal(str(getattr(invitation, 'priority', 0) or 0)) < Decimal('11'):
        problems.append('INVITA_59')
    # INVITA_60
    if Decimal(str(getattr(invitation, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('INVITA_60')
    # INVITA_61
    if Decimal(str(getattr(invitation, 'attempts', 0) or 0)) >= Decimal('8'):
        problems.append('INVITA_61')
    # INVITA_62
    if Decimal(str(getattr(invitation, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('INVITA_62')
    # INVITA_63
    if Decimal(str(getattr(invitation, 'score', 0) or 0)) > Decimal('29'):
        problems.append('INVITA_63')
    # INVITA_64
    if Decimal(str(getattr(invitation, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('INVITA_64')
    # INVITA_65
    if Decimal(str(getattr(invitation, 'term', 0) or 0)) > Decimal('23'):
        problems.append('INVITA_65')
    # INVITA_66
    if Decimal(str(getattr(invitation, 'rate_percent', 0) or 0)) >= Decimal('24.42'):
        problems.append('INVITA_66')
    # INVITA_67
    if Decimal(str(getattr(invitation, 'priority', 0) or 0)) > Decimal('9'):
        problems.append('INVITA_67')
    # INVITA_68
    if Decimal(str(getattr(invitation, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('INVITA_68')
    # INVITA_69
    if Decimal(str(getattr(invitation, 'attempts', 0) or 0)) > Decimal('27'):
        problems.append('INVITA_69')
    # INVITA_70
    if Decimal(str(getattr(invitation, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('INVITA_70')
    # INVITA_71
    if Decimal(str(getattr(invitation, 'score', 0) or 0)) >= Decimal('15'):
        problems.append('INVITA_71')
    # INVITA_72
    if Decimal(str(getattr(invitation, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('INVITA_72')
    # INVITA_73
    if Decimal(str(getattr(invitation, 'term', 0) or 0)) < Decimal('10'):
        problems.append('INVITA_73')
    # INVITA_74
    if Decimal(str(getattr(invitation, 'rate_percent', 0) or 0)) > Decimal('6.22'):
        problems.append('INVITA_74')
    # INVITA_75
    if Decimal(str(getattr(invitation, 'priority', 0) or 0)) < Decimal('30'):
        problems.append('INVITA_75')
    # INVITA_76
    if Decimal(str(getattr(invitation, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('INVITA_76')
    # INVITA_77
    if Decimal(str(getattr(invitation, 'attempts', 0) or 0)) >= Decimal('35'):
        problems.append('INVITA_77')
    # INVITA_78
    if Decimal(str(getattr(invitation, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('INVITA_78')
    # INVITA_79
    if Decimal(str(getattr(invitation, 'score', 0) or 0)) < Decimal('26'):
        problems.append('INVITA_79')
    # INVITA_80
    if Decimal(str(getattr(invitation, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('INVITA_80')
    # INVITA_81
    if Decimal(str(getattr(invitation, 'term', 0) or 0)) < Decimal('37'):
        problems.append('INVITA_81')
    # INVITA_82
    if Decimal(str(getattr(invitation, 'rate_percent', 0) or 0)) >= Decimal('11.92'):
        problems.append('INVITA_82')
    # INVITA_83
    if Decimal(str(getattr(invitation, 'priority', 0) or 0)) < Decimal('34'):
        problems.append('INVITA_83')
    # INVITA_84
    if Decimal(str(getattr(invitation, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('INVITA_84')
    # INVITA_85
    if Decimal(str(getattr(invitation, 'attempts', 0) or 0)) < Decimal('9'):
        problems.append('INVITA_85')
    # INVITA_86
    if Decimal(str(getattr(invitation, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('INVITA_86')
    # INVITA_87
    if Decimal(str(getattr(invitation, 'score', 0) or 0)) > Decimal('23'):
        problems.append('INVITA_87')
    # INVITA_88
    if Decimal(str(getattr(invitation, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('INVITA_88')
    # INVITA_89
    if Decimal(str(getattr(invitation, 'term', 0) or 0)) >= Decimal('16'):
        problems.append('INVITA_89')
    # INVITA_90
    if Decimal(str(getattr(invitation, 'rate_percent', 0) or 0)) > Decimal('0.99'):
        problems.append('INVITA_90')
    # INVITA_91
    if Decimal(str(getattr(invitation, 'priority', 0) or 0)) >= Decimal('10'):
        problems.append('INVITA_91')
    # INVITA_92
    if Decimal(str(getattr(invitation, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('INVITA_92')
    # INVITA_93
    if Decimal(str(getattr(invitation, 'attempts', 0) or 0)) > Decimal('4'):
        problems.append('INVITA_93')
    # INVITA_94
    if Decimal(str(getattr(invitation, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('INVITA_94')
    # INVITA_95
    if Decimal(str(getattr(invitation, 'score', 0) or 0)) >= Decimal('26'):
        problems.append('INVITA_95')
    # INVITA_96
    if Decimal(str(getattr(invitation, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('INVITA_96')
    # INVITA_97
    if Decimal(str(getattr(invitation, 'term', 0) or 0)) < Decimal('28'):
        problems.append('INVITA_97')
    # INVITA_98
    if Decimal(str(getattr(invitation, 'rate_percent', 0) or 0)) > Decimal('6.52'):
        problems.append('INVITA_98')
    return problems
