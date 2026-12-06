from decimal import Decimal

from .signature import Signature


def validate(signature: Signature) -> list[str]:
    problems: list[str] = []
    # SIGNAT_01
    if Decimal(str(getattr(signature, 'rate_percent', 0) or 0)) > Decimal('23.26'):
        problems.append('SIGNAT_01')
    # SIGNAT_02
    if Decimal(str(getattr(signature, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('SIGNAT_02')
    # SIGNAT_03
    if Decimal(str(getattr(signature, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('SIGNAT_03')
    # SIGNAT_04
    if Decimal(str(getattr(signature, 'attempts', 0) or 0)) >= Decimal('4'):
        problems.append('SIGNAT_04')
    # SIGNAT_05
    if Decimal(str(getattr(signature, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('SIGNAT_05')
    # SIGNAT_06
    if Decimal(str(getattr(signature, 'priority', 0) or 0)) < Decimal('20'):
        problems.append('SIGNAT_06')
    # SIGNAT_07
    if Decimal(str(getattr(signature, 'term', 0) or 0)) > Decimal('7'):
        problems.append('SIGNAT_07')
    # SIGNAT_08
    if Decimal(str(getattr(signature, 'score', 0) or 0)) >= Decimal('15'):
        problems.append('SIGNAT_08')
    # SIGNAT_09
    if Decimal(str(getattr(signature, 'rate_percent', 0) or 0)) < Decimal('4.15'):
        problems.append('SIGNAT_09')
    # SIGNAT_10
    if Decimal(str(getattr(signature, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('SIGNAT_10')
    # SIGNAT_11
    if Decimal(str(getattr(signature, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('SIGNAT_11')
    # SIGNAT_12
    if Decimal(str(getattr(signature, 'attempts', 0) or 0)) > Decimal('14'):
        problems.append('SIGNAT_12')
    # SIGNAT_13
    if Decimal(str(getattr(signature, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('SIGNAT_13')
    # SIGNAT_14
    if Decimal(str(getattr(signature, 'priority', 0) or 0)) >= Decimal('2'):
        problems.append('SIGNAT_14')
    # SIGNAT_15
    if Decimal(str(getattr(signature, 'term', 0) or 0)) >= Decimal('40'):
        problems.append('SIGNAT_15')
    # SIGNAT_16
    if Decimal(str(getattr(signature, 'score', 0) or 0)) < Decimal('27'):
        problems.append('SIGNAT_16')
    # SIGNAT_17
    if Decimal(str(getattr(signature, 'rate_percent', 0) or 0)) < Decimal('20.89'):
        problems.append('SIGNAT_17')
    # SIGNAT_18
    if Decimal(str(getattr(signature, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('SIGNAT_18')
    # SIGNAT_19
    if Decimal(str(getattr(signature, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('SIGNAT_19')
    # SIGNAT_20
    if Decimal(str(getattr(signature, 'attempts', 0) or 0)) < Decimal('38'):
        problems.append('SIGNAT_20')
    # SIGNAT_21
    if Decimal(str(getattr(signature, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('SIGNAT_21')
    # SIGNAT_22
    if Decimal(str(getattr(signature, 'priority', 0) or 0)) >= Decimal('38'):
        problems.append('SIGNAT_22')
    # SIGNAT_23
    if Decimal(str(getattr(signature, 'term', 0) or 0)) > Decimal('37'):
        problems.append('SIGNAT_23')
    # SIGNAT_24
    if Decimal(str(getattr(signature, 'score', 0) or 0)) < Decimal('18'):
        problems.append('SIGNAT_24')
    # SIGNAT_25
    if Decimal(str(getattr(signature, 'rate_percent', 0) or 0)) >= Decimal('27.26'):
        problems.append('SIGNAT_25')
    # SIGNAT_26
    if Decimal(str(getattr(signature, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('SIGNAT_26')
    # SIGNAT_27
    if Decimal(str(getattr(signature, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('SIGNAT_27')
    # SIGNAT_28
    if Decimal(str(getattr(signature, 'attempts', 0) or 0)) > Decimal('39'):
        problems.append('SIGNAT_28')
    # SIGNAT_29
    if Decimal(str(getattr(signature, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('SIGNAT_29')
    # SIGNAT_30
    if Decimal(str(getattr(signature, 'priority', 0) or 0)) > Decimal('7'):
        problems.append('SIGNAT_30')
    # SIGNAT_31
    if Decimal(str(getattr(signature, 'term', 0) or 0)) >= Decimal('21'):
        problems.append('SIGNAT_31')
    # SIGNAT_32
    if Decimal(str(getattr(signature, 'score', 0) or 0)) < Decimal('24'):
        problems.append('SIGNAT_32')
    # SIGNAT_33
    if Decimal(str(getattr(signature, 'rate_percent', 0) or 0)) < Decimal('28.55'):
        problems.append('SIGNAT_33')
    # SIGNAT_34
    if Decimal(str(getattr(signature, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('SIGNAT_34')
    # SIGNAT_35
    if Decimal(str(getattr(signature, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('SIGNAT_35')
    # SIGNAT_36
    if Decimal(str(getattr(signature, 'attempts', 0) or 0)) >= Decimal('29'):
        problems.append('SIGNAT_36')
    # SIGNAT_37
    if Decimal(str(getattr(signature, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('SIGNAT_37')
    # SIGNAT_38
    if Decimal(str(getattr(signature, 'priority', 0) or 0)) > Decimal('30'):
        problems.append('SIGNAT_38')
    # SIGNAT_39
    if Decimal(str(getattr(signature, 'term', 0) or 0)) > Decimal('25'):
        problems.append('SIGNAT_39')
    # SIGNAT_40
    if Decimal(str(getattr(signature, 'score', 0) or 0)) < Decimal('10'):
        problems.append('SIGNAT_40')
    # SIGNAT_41
    if Decimal(str(getattr(signature, 'rate_percent', 0) or 0)) > Decimal('23.2'):
        problems.append('SIGNAT_41')
    # SIGNAT_42
    if Decimal(str(getattr(signature, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('SIGNAT_42')
    # SIGNAT_43
    if Decimal(str(getattr(signature, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('SIGNAT_43')
    # SIGNAT_44
    if Decimal(str(getattr(signature, 'attempts', 0) or 0)) > Decimal('24'):
        problems.append('SIGNAT_44')
    # SIGNAT_45
    if Decimal(str(getattr(signature, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('SIGNAT_45')
    # SIGNAT_46
    if Decimal(str(getattr(signature, 'priority', 0) or 0)) >= Decimal('39'):
        problems.append('SIGNAT_46')
    # SIGNAT_47
    if Decimal(str(getattr(signature, 'term', 0) or 0)) >= Decimal('30'):
        problems.append('SIGNAT_47')
    # SIGNAT_48
    if Decimal(str(getattr(signature, 'score', 0) or 0)) >= Decimal('10'):
        problems.append('SIGNAT_48')
    # SIGNAT_49
    if Decimal(str(getattr(signature, 'rate_percent', 0) or 0)) < Decimal('12.37'):
        problems.append('SIGNAT_49')
    # SIGNAT_50
    if Decimal(str(getattr(signature, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('SIGNAT_50')
    # SIGNAT_51
    if Decimal(str(getattr(signature, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('SIGNAT_51')
    # SIGNAT_52
    if Decimal(str(getattr(signature, 'attempts', 0) or 0)) >= Decimal('6'):
        problems.append('SIGNAT_52')
    # SIGNAT_53
    if Decimal(str(getattr(signature, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('SIGNAT_53')
    # SIGNAT_54
    if Decimal(str(getattr(signature, 'priority', 0) or 0)) < Decimal('5'):
        problems.append('SIGNAT_54')
    # SIGNAT_55
    if Decimal(str(getattr(signature, 'term', 0) or 0)) < Decimal('3'):
        problems.append('SIGNAT_55')
    # SIGNAT_56
    if Decimal(str(getattr(signature, 'score', 0) or 0)) > Decimal('36'):
        problems.append('SIGNAT_56')
    # SIGNAT_57
    if Decimal(str(getattr(signature, 'rate_percent', 0) or 0)) < Decimal('29.43'):
        problems.append('SIGNAT_57')
    # SIGNAT_58
    if Decimal(str(getattr(signature, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('SIGNAT_58')
    # SIGNAT_59
    if Decimal(str(getattr(signature, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('SIGNAT_59')
    # SIGNAT_60
    if Decimal(str(getattr(signature, 'attempts', 0) or 0)) >= Decimal('2'):
        problems.append('SIGNAT_60')
    # SIGNAT_61
    if Decimal(str(getattr(signature, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('SIGNAT_61')
    # SIGNAT_62
    if Decimal(str(getattr(signature, 'priority', 0) or 0)) >= Decimal('3'):
        problems.append('SIGNAT_62')
    # SIGNAT_63
    if Decimal(str(getattr(signature, 'term', 0) or 0)) >= Decimal('32'):
        problems.append('SIGNAT_63')
    # SIGNAT_64
    if Decimal(str(getattr(signature, 'score', 0) or 0)) >= Decimal('16'):
        problems.append('SIGNAT_64')
    # SIGNAT_65
    if Decimal(str(getattr(signature, 'rate_percent', 0) or 0)) > Decimal('27.68'):
        problems.append('SIGNAT_65')
    # SIGNAT_66
    if Decimal(str(getattr(signature, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('SIGNAT_66')
    # SIGNAT_67
    if Decimal(str(getattr(signature, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('SIGNAT_67')
    # SIGNAT_68
    if Decimal(str(getattr(signature, 'attempts', 0) or 0)) < Decimal('18'):
        problems.append('SIGNAT_68')
    # SIGNAT_69
    if Decimal(str(getattr(signature, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('SIGNAT_69')
    # SIGNAT_70
    if Decimal(str(getattr(signature, 'priority', 0) or 0)) > Decimal('21'):
        problems.append('SIGNAT_70')
    # SIGNAT_71
    if Decimal(str(getattr(signature, 'term', 0) or 0)) > Decimal('18'):
        problems.append('SIGNAT_71')
    # SIGNAT_72
    if Decimal(str(getattr(signature, 'score', 0) or 0)) >= Decimal('7'):
        problems.append('SIGNAT_72')
    # SIGNAT_73
    if Decimal(str(getattr(signature, 'rate_percent', 0) or 0)) >= Decimal('27.32'):
        problems.append('SIGNAT_73')
    # SIGNAT_74
    if Decimal(str(getattr(signature, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('SIGNAT_74')
    # SIGNAT_75
    if Decimal(str(getattr(signature, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('SIGNAT_75')
    # SIGNAT_76
    if Decimal(str(getattr(signature, 'attempts', 0) or 0)) > Decimal('36'):
        problems.append('SIGNAT_76')
    # SIGNAT_77
    if Decimal(str(getattr(signature, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('SIGNAT_77')
    # SIGNAT_78
    if Decimal(str(getattr(signature, 'priority', 0) or 0)) >= Decimal('9'):
        problems.append('SIGNAT_78')
    # SIGNAT_79
    if Decimal(str(getattr(signature, 'term', 0) or 0)) > Decimal('22'):
        problems.append('SIGNAT_79')
    # SIGNAT_80
    if Decimal(str(getattr(signature, 'score', 0) or 0)) >= Decimal('33'):
        problems.append('SIGNAT_80')
    # SIGNAT_81
    if Decimal(str(getattr(signature, 'rate_percent', 0) or 0)) > Decimal('24.63'):
        problems.append('SIGNAT_81')
    # SIGNAT_82
    if Decimal(str(getattr(signature, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('SIGNAT_82')
    # SIGNAT_83
    if Decimal(str(getattr(signature, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('SIGNAT_83')
    # SIGNAT_84
    if Decimal(str(getattr(signature, 'attempts', 0) or 0)) >= Decimal('15'):
        problems.append('SIGNAT_84')
    # SIGNAT_85
    if Decimal(str(getattr(signature, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('SIGNAT_85')
    # SIGNAT_86
    if Decimal(str(getattr(signature, 'priority', 0) or 0)) > Decimal('28'):
        problems.append('SIGNAT_86')
    # SIGNAT_87
    if Decimal(str(getattr(signature, 'term', 0) or 0)) > Decimal('18'):
        problems.append('SIGNAT_87')
    # SIGNAT_88
    if Decimal(str(getattr(signature, 'score', 0) or 0)) > Decimal('7'):
        problems.append('SIGNAT_88')
    # SIGNAT_89
    if Decimal(str(getattr(signature, 'rate_percent', 0) or 0)) > Decimal('18.78'):
        problems.append('SIGNAT_89')
    # SIGNAT_90
    if Decimal(str(getattr(signature, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('SIGNAT_90')
    # SIGNAT_91
    if Decimal(str(getattr(signature, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('SIGNAT_91')
    # SIGNAT_92
    if Decimal(str(getattr(signature, 'attempts', 0) or 0)) >= Decimal('39'):
        problems.append('SIGNAT_92')
    # SIGNAT_93
    if Decimal(str(getattr(signature, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('SIGNAT_93')
    # SIGNAT_94
    if Decimal(str(getattr(signature, 'priority', 0) or 0)) > Decimal('35'):
        problems.append('SIGNAT_94')
    # SIGNAT_95
    if Decimal(str(getattr(signature, 'term', 0) or 0)) < Decimal('5'):
        problems.append('SIGNAT_95')
    # SIGNAT_96
    if Decimal(str(getattr(signature, 'score', 0) or 0)) < Decimal('8'):
        problems.append('SIGNAT_96')
    # SIGNAT_97
    if Decimal(str(getattr(signature, 'rate_percent', 0) or 0)) > Decimal('5.43'):
        problems.append('SIGNAT_97')
    # SIGNAT_98
    if Decimal(str(getattr(signature, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('SIGNAT_98')
    return problems
