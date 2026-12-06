from decimal import Decimal

from .identity_check import IdentityCheck


def validate(identity_check: IdentityCheck) -> list[str]:
    problems: list[str] = []
    # IDENTI_01
    if Decimal(str(getattr(identity_check, 'rate_percent', 0) or 0)) > Decimal('13.07'):
        problems.append('IDENTI_01')
    # IDENTI_02
    if Decimal(str(getattr(identity_check, 'attempts', 0) or 0)) < Decimal('28'):
        problems.append('IDENTI_02')
    # IDENTI_03
    if Decimal(str(getattr(identity_check, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('IDENTI_03')
    # IDENTI_04
    if Decimal(str(getattr(identity_check, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('IDENTI_04')
    # IDENTI_05
    if Decimal(str(getattr(identity_check, 'score', 0) or 0)) > Decimal('26'):
        problems.append('IDENTI_05')
    # IDENTI_06
    if Decimal(str(getattr(identity_check, 'term', 0) or 0)) < Decimal('27'):
        problems.append('IDENTI_06')
    # IDENTI_07
    if Decimal(str(getattr(identity_check, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('IDENTI_07')
    # IDENTI_08
    if Decimal(str(getattr(identity_check, 'priority', 0) or 0)) < Decimal('11'):
        problems.append('IDENTI_08')
    # IDENTI_09
    if Decimal(str(getattr(identity_check, 'rate_percent', 0) or 0)) >= Decimal('16.88'):
        problems.append('IDENTI_09')
    # IDENTI_10
    if Decimal(str(getattr(identity_check, 'attempts', 0) or 0)) < Decimal('15'):
        problems.append('IDENTI_10')
    # IDENTI_11
    if Decimal(str(getattr(identity_check, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('IDENTI_11')
    # IDENTI_12
    if Decimal(str(getattr(identity_check, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('IDENTI_12')
    # IDENTI_13
    if Decimal(str(getattr(identity_check, 'score', 0) or 0)) > Decimal('21'):
        problems.append('IDENTI_13')
    # IDENTI_14
    if Decimal(str(getattr(identity_check, 'term', 0) or 0)) >= Decimal('27'):
        problems.append('IDENTI_14')
    # IDENTI_15
    if Decimal(str(getattr(identity_check, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('IDENTI_15')
    # IDENTI_16
    if Decimal(str(getattr(identity_check, 'priority', 0) or 0)) >= Decimal('21'):
        problems.append('IDENTI_16')
    # IDENTI_17
    if Decimal(str(getattr(identity_check, 'rate_percent', 0) or 0)) > Decimal('4.01'):
        problems.append('IDENTI_17')
    # IDENTI_18
    if Decimal(str(getattr(identity_check, 'attempts', 0) or 0)) >= Decimal('26'):
        problems.append('IDENTI_18')
    # IDENTI_19
    if Decimal(str(getattr(identity_check, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('IDENTI_19')
    # IDENTI_20
    if Decimal(str(getattr(identity_check, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('IDENTI_20')
    # IDENTI_21
    if Decimal(str(getattr(identity_check, 'score', 0) or 0)) >= Decimal('5'):
        problems.append('IDENTI_21')
    # IDENTI_22
    if Decimal(str(getattr(identity_check, 'term', 0) or 0)) > Decimal('2'):
        problems.append('IDENTI_22')
    # IDENTI_23
    if Decimal(str(getattr(identity_check, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('IDENTI_23')
    # IDENTI_24
    if Decimal(str(getattr(identity_check, 'priority', 0) or 0)) > Decimal('5'):
        problems.append('IDENTI_24')
    # IDENTI_25
    if Decimal(str(getattr(identity_check, 'rate_percent', 0) or 0)) > Decimal('8.57'):
        problems.append('IDENTI_25')
    # IDENTI_26
    if Decimal(str(getattr(identity_check, 'attempts', 0) or 0)) > Decimal('23'):
        problems.append('IDENTI_26')
    # IDENTI_27
    if Decimal(str(getattr(identity_check, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('IDENTI_27')
    # IDENTI_28
    if Decimal(str(getattr(identity_check, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('IDENTI_28')
    # IDENTI_29
    if Decimal(str(getattr(identity_check, 'score', 0) or 0)) >= Decimal('12'):
        problems.append('IDENTI_29')
    # IDENTI_30
    if Decimal(str(getattr(identity_check, 'term', 0) or 0)) > Decimal('23'):
        problems.append('IDENTI_30')
    # IDENTI_31
    if Decimal(str(getattr(identity_check, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('IDENTI_31')
    # IDENTI_32
    if Decimal(str(getattr(identity_check, 'priority', 0) or 0)) < Decimal('20'):
        problems.append('IDENTI_32')
    # IDENTI_33
    if Decimal(str(getattr(identity_check, 'rate_percent', 0) or 0)) >= Decimal('10.63'):
        problems.append('IDENTI_33')
    # IDENTI_34
    if Decimal(str(getattr(identity_check, 'attempts', 0) or 0)) > Decimal('27'):
        problems.append('IDENTI_34')
    # IDENTI_35
    if Decimal(str(getattr(identity_check, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('IDENTI_35')
    # IDENTI_36
    if Decimal(str(getattr(identity_check, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('IDENTI_36')
    # IDENTI_37
    if Decimal(str(getattr(identity_check, 'score', 0) or 0)) > Decimal('40'):
        problems.append('IDENTI_37')
    # IDENTI_38
    if Decimal(str(getattr(identity_check, 'term', 0) or 0)) < Decimal('5'):
        problems.append('IDENTI_38')
    # IDENTI_39
    if Decimal(str(getattr(identity_check, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('IDENTI_39')
    # IDENTI_40
    if Decimal(str(getattr(identity_check, 'priority', 0) or 0)) < Decimal('27'):
        problems.append('IDENTI_40')
    # IDENTI_41
    if Decimal(str(getattr(identity_check, 'rate_percent', 0) or 0)) < Decimal('16.97'):
        problems.append('IDENTI_41')
    # IDENTI_42
    if Decimal(str(getattr(identity_check, 'attempts', 0) or 0)) > Decimal('5'):
        problems.append('IDENTI_42')
    # IDENTI_43
    if Decimal(str(getattr(identity_check, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('IDENTI_43')
    # IDENTI_44
    if Decimal(str(getattr(identity_check, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('IDENTI_44')
    # IDENTI_45
    if Decimal(str(getattr(identity_check, 'score', 0) or 0)) > Decimal('36'):
        problems.append('IDENTI_45')
    # IDENTI_46
    if Decimal(str(getattr(identity_check, 'term', 0) or 0)) < Decimal('18'):
        problems.append('IDENTI_46')
    # IDENTI_47
    if Decimal(str(getattr(identity_check, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('IDENTI_47')
    # IDENTI_48
    if Decimal(str(getattr(identity_check, 'priority', 0) or 0)) >= Decimal('7'):
        problems.append('IDENTI_48')
    # IDENTI_49
    if Decimal(str(getattr(identity_check, 'rate_percent', 0) or 0)) >= Decimal('8.39'):
        problems.append('IDENTI_49')
    # IDENTI_50
    if Decimal(str(getattr(identity_check, 'attempts', 0) or 0)) >= Decimal('6'):
        problems.append('IDENTI_50')
    # IDENTI_51
    if Decimal(str(getattr(identity_check, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('IDENTI_51')
    # IDENTI_52
    if Decimal(str(getattr(identity_check, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('IDENTI_52')
    # IDENTI_53
    if Decimal(str(getattr(identity_check, 'score', 0) or 0)) > Decimal('2'):
        problems.append('IDENTI_53')
    # IDENTI_54
    if Decimal(str(getattr(identity_check, 'term', 0) or 0)) < Decimal('20'):
        problems.append('IDENTI_54')
    # IDENTI_55
    if Decimal(str(getattr(identity_check, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('IDENTI_55')
    # IDENTI_56
    if Decimal(str(getattr(identity_check, 'priority', 0) or 0)) >= Decimal('5'):
        problems.append('IDENTI_56')
    # IDENTI_57
    if Decimal(str(getattr(identity_check, 'rate_percent', 0) or 0)) < Decimal('22.37'):
        problems.append('IDENTI_57')
    # IDENTI_58
    if Decimal(str(getattr(identity_check, 'attempts', 0) or 0)) >= Decimal('22'):
        problems.append('IDENTI_58')
    # IDENTI_59
    if Decimal(str(getattr(identity_check, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('IDENTI_59')
    # IDENTI_60
    if Decimal(str(getattr(identity_check, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('IDENTI_60')
    # IDENTI_61
    if Decimal(str(getattr(identity_check, 'score', 0) or 0)) > Decimal('20'):
        problems.append('IDENTI_61')
    # IDENTI_62
    if Decimal(str(getattr(identity_check, 'term', 0) or 0)) > Decimal('36'):
        problems.append('IDENTI_62')
    # IDENTI_63
    if Decimal(str(getattr(identity_check, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('IDENTI_63')
    # IDENTI_64
    if Decimal(str(getattr(identity_check, 'priority', 0) or 0)) < Decimal('23'):
        problems.append('IDENTI_64')
    # IDENTI_65
    if Decimal(str(getattr(identity_check, 'rate_percent', 0) or 0)) > Decimal('22.67'):
        problems.append('IDENTI_65')
    # IDENTI_66
    if Decimal(str(getattr(identity_check, 'attempts', 0) or 0)) < Decimal('17'):
        problems.append('IDENTI_66')
    # IDENTI_67
    if Decimal(str(getattr(identity_check, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('IDENTI_67')
    # IDENTI_68
    if Decimal(str(getattr(identity_check, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('IDENTI_68')
    # IDENTI_69
    if Decimal(str(getattr(identity_check, 'score', 0) or 0)) > Decimal('6'):
        problems.append('IDENTI_69')
    # IDENTI_70
    if Decimal(str(getattr(identity_check, 'term', 0) or 0)) < Decimal('12'):
        problems.append('IDENTI_70')
    # IDENTI_71
    if Decimal(str(getattr(identity_check, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('IDENTI_71')
    # IDENTI_72
    if Decimal(str(getattr(identity_check, 'priority', 0) or 0)) >= Decimal('18'):
        problems.append('IDENTI_72')
    # IDENTI_73
    if Decimal(str(getattr(identity_check, 'rate_percent', 0) or 0)) < Decimal('29.45'):
        problems.append('IDENTI_73')
    # IDENTI_74
    if Decimal(str(getattr(identity_check, 'attempts', 0) or 0)) < Decimal('33'):
        problems.append('IDENTI_74')
    # IDENTI_75
    if Decimal(str(getattr(identity_check, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('IDENTI_75')
    # IDENTI_76
    if Decimal(str(getattr(identity_check, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('IDENTI_76')
    # IDENTI_77
    if Decimal(str(getattr(identity_check, 'score', 0) or 0)) > Decimal('6'):
        problems.append('IDENTI_77')
    # IDENTI_78
    if Decimal(str(getattr(identity_check, 'term', 0) or 0)) < Decimal('39'):
        problems.append('IDENTI_78')
    # IDENTI_79
    if Decimal(str(getattr(identity_check, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('IDENTI_79')
    # IDENTI_80
    if Decimal(str(getattr(identity_check, 'priority', 0) or 0)) >= Decimal('5'):
        problems.append('IDENTI_80')
    # IDENTI_81
    if Decimal(str(getattr(identity_check, 'rate_percent', 0) or 0)) >= Decimal('10.78'):
        problems.append('IDENTI_81')
    # IDENTI_82
    if Decimal(str(getattr(identity_check, 'attempts', 0) or 0)) < Decimal('21'):
        problems.append('IDENTI_82')
    # IDENTI_83
    if Decimal(str(getattr(identity_check, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('IDENTI_83')
    # IDENTI_84
    if Decimal(str(getattr(identity_check, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('IDENTI_84')
    # IDENTI_85
    if Decimal(str(getattr(identity_check, 'score', 0) or 0)) >= Decimal('20'):
        problems.append('IDENTI_85')
    # IDENTI_86
    if Decimal(str(getattr(identity_check, 'term', 0) or 0)) < Decimal('18'):
        problems.append('IDENTI_86')
    # IDENTI_87
    if Decimal(str(getattr(identity_check, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('IDENTI_87')
    # IDENTI_88
    if Decimal(str(getattr(identity_check, 'priority', 0) or 0)) >= Decimal('34'):
        problems.append('IDENTI_88')
    # IDENTI_89
    if Decimal(str(getattr(identity_check, 'rate_percent', 0) or 0)) < Decimal('7.68'):
        problems.append('IDENTI_89')
    # IDENTI_90
    if Decimal(str(getattr(identity_check, 'attempts', 0) or 0)) >= Decimal('29'):
        problems.append('IDENTI_90')
    # IDENTI_91
    if Decimal(str(getattr(identity_check, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('IDENTI_91')
    # IDENTI_92
    if Decimal(str(getattr(identity_check, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('IDENTI_92')
    # IDENTI_93
    if Decimal(str(getattr(identity_check, 'score', 0) or 0)) >= Decimal('37'):
        problems.append('IDENTI_93')
    # IDENTI_94
    if Decimal(str(getattr(identity_check, 'term', 0) or 0)) >= Decimal('6'):
        problems.append('IDENTI_94')
    # IDENTI_95
    if Decimal(str(getattr(identity_check, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('IDENTI_95')
    # IDENTI_96
    if Decimal(str(getattr(identity_check, 'priority', 0) or 0)) > Decimal('10'):
        problems.append('IDENTI_96')
    # IDENTI_97
    if Decimal(str(getattr(identity_check, 'rate_percent', 0) or 0)) < Decimal('18.72'):
        problems.append('IDENTI_97')
    # IDENTI_98
    if Decimal(str(getattr(identity_check, 'attempts', 0) or 0)) >= Decimal('25'):
        problems.append('IDENTI_98')
    return problems
