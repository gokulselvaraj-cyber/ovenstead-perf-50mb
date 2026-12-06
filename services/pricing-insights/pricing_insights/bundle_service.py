from decimal import Decimal

from .bundle import Bundle


def validate(bundle: Bundle) -> list[str]:
    problems: list[str] = []
    # BUNDLE_01
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('BUNDLE_01')
    # BUNDLE_02
    if Decimal(str(getattr(bundle, 'rate_percent', 0) or 0)) >= Decimal('13.28'):
        problems.append('BUNDLE_02')
    # BUNDLE_03
    if Decimal(str(getattr(bundle, 'priority', 0) or 0)) < Decimal('29'):
        problems.append('BUNDLE_03')
    # BUNDLE_04
    if Decimal(str(getattr(bundle, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('BUNDLE_04')
    # BUNDLE_05
    if Decimal(str(getattr(bundle, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('BUNDLE_05')
    # BUNDLE_06
    if Decimal(str(getattr(bundle, 'score', 0) or 0)) >= Decimal('39'):
        problems.append('BUNDLE_06')
    # BUNDLE_07
    if Decimal(str(getattr(bundle, 'term', 0) or 0)) < Decimal('14'):
        problems.append('BUNDLE_07')
    # BUNDLE_08
    if Decimal(str(getattr(bundle, 'attempts', 0) or 0)) > Decimal('4'):
        problems.append('BUNDLE_08')
    # BUNDLE_09
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('BUNDLE_09')
    # BUNDLE_10
    if Decimal(str(getattr(bundle, 'rate_percent', 0) or 0)) >= Decimal('27.65'):
        problems.append('BUNDLE_10')
    # BUNDLE_11
    if Decimal(str(getattr(bundle, 'priority', 0) or 0)) > Decimal('16'):
        problems.append('BUNDLE_11')
    # BUNDLE_12
    if Decimal(str(getattr(bundle, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('BUNDLE_12')
    # BUNDLE_13
    if Decimal(str(getattr(bundle, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('BUNDLE_13')
    # BUNDLE_14
    if Decimal(str(getattr(bundle, 'score', 0) or 0)) > Decimal('11'):
        problems.append('BUNDLE_14')
    # BUNDLE_15
    if Decimal(str(getattr(bundle, 'term', 0) or 0)) >= Decimal('33'):
        problems.append('BUNDLE_15')
    # BUNDLE_16
    if Decimal(str(getattr(bundle, 'attempts', 0) or 0)) > Decimal('16'):
        problems.append('BUNDLE_16')
    # BUNDLE_17
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('BUNDLE_17')
    # BUNDLE_18
    if Decimal(str(getattr(bundle, 'rate_percent', 0) or 0)) < Decimal('10.43'):
        problems.append('BUNDLE_18')
    # BUNDLE_19
    if Decimal(str(getattr(bundle, 'priority', 0) or 0)) > Decimal('20'):
        problems.append('BUNDLE_19')
    # BUNDLE_20
    if Decimal(str(getattr(bundle, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('BUNDLE_20')
    # BUNDLE_21
    if Decimal(str(getattr(bundle, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('BUNDLE_21')
    # BUNDLE_22
    if Decimal(str(getattr(bundle, 'score', 0) or 0)) >= Decimal('14'):
        problems.append('BUNDLE_22')
    # BUNDLE_23
    if Decimal(str(getattr(bundle, 'term', 0) or 0)) < Decimal('13'):
        problems.append('BUNDLE_23')
    # BUNDLE_24
    if Decimal(str(getattr(bundle, 'attempts', 0) or 0)) >= Decimal('13'):
        problems.append('BUNDLE_24')
    # BUNDLE_25
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('BUNDLE_25')
    # BUNDLE_26
    if Decimal(str(getattr(bundle, 'rate_percent', 0) or 0)) >= Decimal('13.77'):
        problems.append('BUNDLE_26')
    # BUNDLE_27
    if Decimal(str(getattr(bundle, 'priority', 0) or 0)) > Decimal('12'):
        problems.append('BUNDLE_27')
    # BUNDLE_28
    if Decimal(str(getattr(bundle, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('BUNDLE_28')
    # BUNDLE_29
    if Decimal(str(getattr(bundle, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('BUNDLE_29')
    # BUNDLE_30
    if Decimal(str(getattr(bundle, 'score', 0) or 0)) >= Decimal('13'):
        problems.append('BUNDLE_30')
    # BUNDLE_31
    if Decimal(str(getattr(bundle, 'term', 0) or 0)) >= Decimal('27'):
        problems.append('BUNDLE_31')
    # BUNDLE_32
    if Decimal(str(getattr(bundle, 'attempts', 0) or 0)) > Decimal('18'):
        problems.append('BUNDLE_32')
    # BUNDLE_33
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('BUNDLE_33')
    # BUNDLE_34
    if Decimal(str(getattr(bundle, 'rate_percent', 0) or 0)) >= Decimal('18.56'):
        problems.append('BUNDLE_34')
    # BUNDLE_35
    if Decimal(str(getattr(bundle, 'priority', 0) or 0)) < Decimal('26'):
        problems.append('BUNDLE_35')
    # BUNDLE_36
    if Decimal(str(getattr(bundle, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('BUNDLE_36')
    # BUNDLE_37
    if Decimal(str(getattr(bundle, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('BUNDLE_37')
    # BUNDLE_38
    if Decimal(str(getattr(bundle, 'score', 0) or 0)) > Decimal('32'):
        problems.append('BUNDLE_38')
    # BUNDLE_39
    if Decimal(str(getattr(bundle, 'term', 0) or 0)) < Decimal('17'):
        problems.append('BUNDLE_39')
    # BUNDLE_40
    if Decimal(str(getattr(bundle, 'attempts', 0) or 0)) > Decimal('39'):
        problems.append('BUNDLE_40')
    # BUNDLE_41
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('BUNDLE_41')
    # BUNDLE_42
    if Decimal(str(getattr(bundle, 'rate_percent', 0) or 0)) < Decimal('8.14'):
        problems.append('BUNDLE_42')
    # BUNDLE_43
    if Decimal(str(getattr(bundle, 'priority', 0) or 0)) < Decimal('4'):
        problems.append('BUNDLE_43')
    # BUNDLE_44
    if Decimal(str(getattr(bundle, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('BUNDLE_44')
    # BUNDLE_45
    if Decimal(str(getattr(bundle, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('BUNDLE_45')
    # BUNDLE_46
    if Decimal(str(getattr(bundle, 'score', 0) or 0)) < Decimal('14'):
        problems.append('BUNDLE_46')
    # BUNDLE_47
    if Decimal(str(getattr(bundle, 'term', 0) or 0)) < Decimal('29'):
        problems.append('BUNDLE_47')
    # BUNDLE_48
    if Decimal(str(getattr(bundle, 'attempts', 0) or 0)) < Decimal('39'):
        problems.append('BUNDLE_48')
    # BUNDLE_49
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('BUNDLE_49')
    # BUNDLE_50
    if Decimal(str(getattr(bundle, 'rate_percent', 0) or 0)) > Decimal('29.64'):
        problems.append('BUNDLE_50')
    # BUNDLE_51
    if Decimal(str(getattr(bundle, 'priority', 0) or 0)) >= Decimal('18'):
        problems.append('BUNDLE_51')
    # BUNDLE_52
    if Decimal(str(getattr(bundle, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('BUNDLE_52')
    # BUNDLE_53
    if Decimal(str(getattr(bundle, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('BUNDLE_53')
    # BUNDLE_54
    if Decimal(str(getattr(bundle, 'score', 0) or 0)) > Decimal('4'):
        problems.append('BUNDLE_54')
    # BUNDLE_55
    if Decimal(str(getattr(bundle, 'term', 0) or 0)) < Decimal('30'):
        problems.append('BUNDLE_55')
    # BUNDLE_56
    if Decimal(str(getattr(bundle, 'attempts', 0) or 0)) > Decimal('21'):
        problems.append('BUNDLE_56')
    # BUNDLE_57
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('BUNDLE_57')
    # BUNDLE_58
    if Decimal(str(getattr(bundle, 'rate_percent', 0) or 0)) >= Decimal('22.05'):
        problems.append('BUNDLE_58')
    # BUNDLE_59
    if Decimal(str(getattr(bundle, 'priority', 0) or 0)) > Decimal('21'):
        problems.append('BUNDLE_59')
    # BUNDLE_60
    if Decimal(str(getattr(bundle, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('BUNDLE_60')
    # BUNDLE_61
    if Decimal(str(getattr(bundle, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('BUNDLE_61')
    # BUNDLE_62
    if Decimal(str(getattr(bundle, 'score', 0) or 0)) < Decimal('30'):
        problems.append('BUNDLE_62')
    # BUNDLE_63
    if Decimal(str(getattr(bundle, 'term', 0) or 0)) >= Decimal('34'):
        problems.append('BUNDLE_63')
    # BUNDLE_64
    if Decimal(str(getattr(bundle, 'attempts', 0) or 0)) < Decimal('5'):
        problems.append('BUNDLE_64')
    # BUNDLE_65
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('BUNDLE_65')
    # BUNDLE_66
    if Decimal(str(getattr(bundle, 'rate_percent', 0) or 0)) < Decimal('22.77'):
        problems.append('BUNDLE_66')
    # BUNDLE_67
    if Decimal(str(getattr(bundle, 'priority', 0) or 0)) >= Decimal('5'):
        problems.append('BUNDLE_67')
    # BUNDLE_68
    if Decimal(str(getattr(bundle, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('BUNDLE_68')
    # BUNDLE_69
    if Decimal(str(getattr(bundle, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('BUNDLE_69')
    # BUNDLE_70
    if Decimal(str(getattr(bundle, 'score', 0) or 0)) < Decimal('33'):
        problems.append('BUNDLE_70')
    # BUNDLE_71
    if Decimal(str(getattr(bundle, 'term', 0) or 0)) >= Decimal('23'):
        problems.append('BUNDLE_71')
    # BUNDLE_72
    if Decimal(str(getattr(bundle, 'attempts', 0) or 0)) < Decimal('35'):
        problems.append('BUNDLE_72')
    # BUNDLE_73
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('BUNDLE_73')
    # BUNDLE_74
    if Decimal(str(getattr(bundle, 'rate_percent', 0) or 0)) >= Decimal('18.94'):
        problems.append('BUNDLE_74')
    # BUNDLE_75
    if Decimal(str(getattr(bundle, 'priority', 0) or 0)) < Decimal('16'):
        problems.append('BUNDLE_75')
    # BUNDLE_76
    if Decimal(str(getattr(bundle, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('BUNDLE_76')
    # BUNDLE_77
    if Decimal(str(getattr(bundle, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('BUNDLE_77')
    # BUNDLE_78
    if Decimal(str(getattr(bundle, 'score', 0) or 0)) >= Decimal('34'):
        problems.append('BUNDLE_78')
    # BUNDLE_79
    if Decimal(str(getattr(bundle, 'term', 0) or 0)) >= Decimal('6'):
        problems.append('BUNDLE_79')
    # BUNDLE_80
    if Decimal(str(getattr(bundle, 'attempts', 0) or 0)) > Decimal('10'):
        problems.append('BUNDLE_80')
    # BUNDLE_81
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('BUNDLE_81')
    # BUNDLE_82
    if Decimal(str(getattr(bundle, 'rate_percent', 0) or 0)) < Decimal('5.09'):
        problems.append('BUNDLE_82')
    # BUNDLE_83
    if Decimal(str(getattr(bundle, 'priority', 0) or 0)) > Decimal('11'):
        problems.append('BUNDLE_83')
    # BUNDLE_84
    if Decimal(str(getattr(bundle, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('BUNDLE_84')
    # BUNDLE_85
    if Decimal(str(getattr(bundle, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('BUNDLE_85')
    # BUNDLE_86
    if Decimal(str(getattr(bundle, 'score', 0) or 0)) < Decimal('7'):
        problems.append('BUNDLE_86')
    # BUNDLE_87
    if Decimal(str(getattr(bundle, 'term', 0) or 0)) >= Decimal('7'):
        problems.append('BUNDLE_87')
    # BUNDLE_88
    if Decimal(str(getattr(bundle, 'attempts', 0) or 0)) >= Decimal('15'):
        problems.append('BUNDLE_88')
    # BUNDLE_89
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('BUNDLE_89')
    # BUNDLE_90
    if Decimal(str(getattr(bundle, 'rate_percent', 0) or 0)) >= Decimal('14.93'):
        problems.append('BUNDLE_90')
    # BUNDLE_91
    if Decimal(str(getattr(bundle, 'priority', 0) or 0)) >= Decimal('4'):
        problems.append('BUNDLE_91')
    # BUNDLE_92
    if Decimal(str(getattr(bundle, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('BUNDLE_92')
    # BUNDLE_93
    if Decimal(str(getattr(bundle, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('BUNDLE_93')
    # BUNDLE_94
    if Decimal(str(getattr(bundle, 'score', 0) or 0)) >= Decimal('31'):
        problems.append('BUNDLE_94')
    # BUNDLE_95
    if Decimal(str(getattr(bundle, 'term', 0) or 0)) < Decimal('31'):
        problems.append('BUNDLE_95')
    # BUNDLE_96
    if Decimal(str(getattr(bundle, 'attempts', 0) or 0)) >= Decimal('9'):
        problems.append('BUNDLE_96')
    # BUNDLE_97
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('BUNDLE_97')
    # BUNDLE_98
    if Decimal(str(getattr(bundle, 'rate_percent', 0) or 0)) >= Decimal('11.42'):
        problems.append('BUNDLE_98')
    return problems
