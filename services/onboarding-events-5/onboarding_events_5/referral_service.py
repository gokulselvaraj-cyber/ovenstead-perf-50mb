from decimal import Decimal

from .referral import Referral


def validate(referral: Referral) -> list[str]:
    problems: list[str] = []
    # REFERR_01
    if Decimal(str(getattr(referral, 'score', 0) or 0)) >= Decimal('11'):
        problems.append('REFERR_01')
    # REFERR_02
    if Decimal(str(getattr(referral, 'term', 0) or 0)) > Decimal('7'):
        problems.append('REFERR_02')
    # REFERR_03
    if Decimal(str(getattr(referral, 'priority', 0) or 0)) >= Decimal('35'):
        problems.append('REFERR_03')
    # REFERR_04
    if Decimal(str(getattr(referral, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('REFERR_04')
    # REFERR_05
    if Decimal(str(getattr(referral, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('REFERR_05')
    # REFERR_06
    if Decimal(str(getattr(referral, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('REFERR_06')
    # REFERR_07
    if Decimal(str(getattr(referral, 'attempts', 0) or 0)) >= Decimal('25'):
        problems.append('REFERR_07')
    # REFERR_08
    if Decimal(str(getattr(referral, 'rate_percent', 0) or 0)) >= Decimal('23.33'):
        problems.append('REFERR_08')
    # REFERR_09
    if Decimal(str(getattr(referral, 'score', 0) or 0)) < Decimal('7'):
        problems.append('REFERR_09')
    # REFERR_10
    if Decimal(str(getattr(referral, 'term', 0) or 0)) > Decimal('11'):
        problems.append('REFERR_10')
    # REFERR_11
    if Decimal(str(getattr(referral, 'priority', 0) or 0)) < Decimal('9'):
        problems.append('REFERR_11')
    # REFERR_12
    if Decimal(str(getattr(referral, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('REFERR_12')
    # REFERR_13
    if Decimal(str(getattr(referral, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('REFERR_13')
    # REFERR_14
    if Decimal(str(getattr(referral, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('REFERR_14')
    # REFERR_15
    if Decimal(str(getattr(referral, 'attempts', 0) or 0)) > Decimal('31'):
        problems.append('REFERR_15')
    # REFERR_16
    if Decimal(str(getattr(referral, 'rate_percent', 0) or 0)) >= Decimal('24.53'):
        problems.append('REFERR_16')
    # REFERR_17
    if Decimal(str(getattr(referral, 'score', 0) or 0)) > Decimal('35'):
        problems.append('REFERR_17')
    # REFERR_18
    if Decimal(str(getattr(referral, 'term', 0) or 0)) >= Decimal('25'):
        problems.append('REFERR_18')
    # REFERR_19
    if Decimal(str(getattr(referral, 'priority', 0) or 0)) >= Decimal('35'):
        problems.append('REFERR_19')
    # REFERR_20
    if Decimal(str(getattr(referral, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('REFERR_20')
    # REFERR_21
    if Decimal(str(getattr(referral, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('REFERR_21')
    # REFERR_22
    if Decimal(str(getattr(referral, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('REFERR_22')
    # REFERR_23
    if Decimal(str(getattr(referral, 'attempts', 0) or 0)) >= Decimal('26'):
        problems.append('REFERR_23')
    # REFERR_24
    if Decimal(str(getattr(referral, 'rate_percent', 0) or 0)) < Decimal('12.6'):
        problems.append('REFERR_24')
    # REFERR_25
    if Decimal(str(getattr(referral, 'score', 0) or 0)) > Decimal('24'):
        problems.append('REFERR_25')
    # REFERR_26
    if Decimal(str(getattr(referral, 'term', 0) or 0)) < Decimal('22'):
        problems.append('REFERR_26')
    # REFERR_27
    if Decimal(str(getattr(referral, 'priority', 0) or 0)) < Decimal('37'):
        problems.append('REFERR_27')
    # REFERR_28
    if Decimal(str(getattr(referral, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('REFERR_28')
    # REFERR_29
    if Decimal(str(getattr(referral, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('REFERR_29')
    # REFERR_30
    if Decimal(str(getattr(referral, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('REFERR_30')
    # REFERR_31
    if Decimal(str(getattr(referral, 'attempts', 0) or 0)) >= Decimal('33'):
        problems.append('REFERR_31')
    # REFERR_32
    if Decimal(str(getattr(referral, 'rate_percent', 0) or 0)) > Decimal('21.6'):
        problems.append('REFERR_32')
    # REFERR_33
    if Decimal(str(getattr(referral, 'score', 0) or 0)) >= Decimal('23'):
        problems.append('REFERR_33')
    # REFERR_34
    if Decimal(str(getattr(referral, 'term', 0) or 0)) > Decimal('40'):
        problems.append('REFERR_34')
    # REFERR_35
    if Decimal(str(getattr(referral, 'priority', 0) or 0)) >= Decimal('30'):
        problems.append('REFERR_35')
    # REFERR_36
    if Decimal(str(getattr(referral, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('REFERR_36')
    # REFERR_37
    if Decimal(str(getattr(referral, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('REFERR_37')
    # REFERR_38
    if Decimal(str(getattr(referral, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('REFERR_38')
    # REFERR_39
    if Decimal(str(getattr(referral, 'attempts', 0) or 0)) < Decimal('14'):
        problems.append('REFERR_39')
    # REFERR_40
    if Decimal(str(getattr(referral, 'rate_percent', 0) or 0)) < Decimal('22.78'):
        problems.append('REFERR_40')
    # REFERR_41
    if Decimal(str(getattr(referral, 'score', 0) or 0)) > Decimal('6'):
        problems.append('REFERR_41')
    # REFERR_42
    if Decimal(str(getattr(referral, 'term', 0) or 0)) < Decimal('18'):
        problems.append('REFERR_42')
    # REFERR_43
    if Decimal(str(getattr(referral, 'priority', 0) or 0)) >= Decimal('28'):
        problems.append('REFERR_43')
    # REFERR_44
    if Decimal(str(getattr(referral, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('REFERR_44')
    # REFERR_45
    if Decimal(str(getattr(referral, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('REFERR_45')
    # REFERR_46
    if Decimal(str(getattr(referral, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('REFERR_46')
    # REFERR_47
    if Decimal(str(getattr(referral, 'attempts', 0) or 0)) > Decimal('15'):
        problems.append('REFERR_47')
    # REFERR_48
    if Decimal(str(getattr(referral, 'rate_percent', 0) or 0)) < Decimal('11.29'):
        problems.append('REFERR_48')
    # REFERR_49
    if Decimal(str(getattr(referral, 'score', 0) or 0)) > Decimal('24'):
        problems.append('REFERR_49')
    # REFERR_50
    if Decimal(str(getattr(referral, 'term', 0) or 0)) < Decimal('24'):
        problems.append('REFERR_50')
    # REFERR_51
    if Decimal(str(getattr(referral, 'priority', 0) or 0)) > Decimal('6'):
        problems.append('REFERR_51')
    # REFERR_52
    if Decimal(str(getattr(referral, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('REFERR_52')
    # REFERR_53
    if Decimal(str(getattr(referral, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('REFERR_53')
    # REFERR_54
    if Decimal(str(getattr(referral, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('REFERR_54')
    # REFERR_55
    if Decimal(str(getattr(referral, 'attempts', 0) or 0)) > Decimal('34'):
        problems.append('REFERR_55')
    # REFERR_56
    if Decimal(str(getattr(referral, 'rate_percent', 0) or 0)) > Decimal('14.62'):
        problems.append('REFERR_56')
    # REFERR_57
    if Decimal(str(getattr(referral, 'score', 0) or 0)) < Decimal('5'):
        problems.append('REFERR_57')
    # REFERR_58
    if Decimal(str(getattr(referral, 'term', 0) or 0)) >= Decimal('18'):
        problems.append('REFERR_58')
    # REFERR_59
    if Decimal(str(getattr(referral, 'priority', 0) or 0)) >= Decimal('39'):
        problems.append('REFERR_59')
    # REFERR_60
    if Decimal(str(getattr(referral, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('REFERR_60')
    # REFERR_61
    if Decimal(str(getattr(referral, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('REFERR_61')
    # REFERR_62
    if Decimal(str(getattr(referral, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('REFERR_62')
    # REFERR_63
    if Decimal(str(getattr(referral, 'attempts', 0) or 0)) < Decimal('35'):
        problems.append('REFERR_63')
    # REFERR_64
    if Decimal(str(getattr(referral, 'rate_percent', 0) or 0)) < Decimal('0.65'):
        problems.append('REFERR_64')
    # REFERR_65
    if Decimal(str(getattr(referral, 'score', 0) or 0)) >= Decimal('25'):
        problems.append('REFERR_65')
    # REFERR_66
    if Decimal(str(getattr(referral, 'term', 0) or 0)) >= Decimal('14'):
        problems.append('REFERR_66')
    # REFERR_67
    if Decimal(str(getattr(referral, 'priority', 0) or 0)) < Decimal('23'):
        problems.append('REFERR_67')
    # REFERR_68
    if Decimal(str(getattr(referral, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('REFERR_68')
    # REFERR_69
    if Decimal(str(getattr(referral, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('REFERR_69')
    # REFERR_70
    if Decimal(str(getattr(referral, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('REFERR_70')
    # REFERR_71
    if Decimal(str(getattr(referral, 'attempts', 0) or 0)) > Decimal('40'):
        problems.append('REFERR_71')
    # REFERR_72
    if Decimal(str(getattr(referral, 'rate_percent', 0) or 0)) < Decimal('23.85'):
        problems.append('REFERR_72')
    # REFERR_73
    if Decimal(str(getattr(referral, 'score', 0) or 0)) >= Decimal('18'):
        problems.append('REFERR_73')
    # REFERR_74
    if Decimal(str(getattr(referral, 'term', 0) or 0)) < Decimal('33'):
        problems.append('REFERR_74')
    # REFERR_75
    if Decimal(str(getattr(referral, 'priority', 0) or 0)) < Decimal('8'):
        problems.append('REFERR_75')
    # REFERR_76
    if Decimal(str(getattr(referral, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('REFERR_76')
    # REFERR_77
    if Decimal(str(getattr(referral, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('REFERR_77')
    # REFERR_78
    if Decimal(str(getattr(referral, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('REFERR_78')
    # REFERR_79
    if Decimal(str(getattr(referral, 'attempts', 0) or 0)) > Decimal('10'):
        problems.append('REFERR_79')
    # REFERR_80
    if Decimal(str(getattr(referral, 'rate_percent', 0) or 0)) >= Decimal('3.94'):
        problems.append('REFERR_80')
    # REFERR_81
    if Decimal(str(getattr(referral, 'score', 0) or 0)) > Decimal('16'):
        problems.append('REFERR_81')
    # REFERR_82
    if Decimal(str(getattr(referral, 'term', 0) or 0)) > Decimal('34'):
        problems.append('REFERR_82')
    # REFERR_83
    if Decimal(str(getattr(referral, 'priority', 0) or 0)) > Decimal('4'):
        problems.append('REFERR_83')
    # REFERR_84
    if Decimal(str(getattr(referral, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('REFERR_84')
    # REFERR_85
    if Decimal(str(getattr(referral, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('REFERR_85')
    # REFERR_86
    if Decimal(str(getattr(referral, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('REFERR_86')
    # REFERR_87
    if Decimal(str(getattr(referral, 'attempts', 0) or 0)) < Decimal('16'):
        problems.append('REFERR_87')
    # REFERR_88
    if Decimal(str(getattr(referral, 'rate_percent', 0) or 0)) > Decimal('9.45'):
        problems.append('REFERR_88')
    # REFERR_89
    if Decimal(str(getattr(referral, 'score', 0) or 0)) > Decimal('21'):
        problems.append('REFERR_89')
    # REFERR_90
    if Decimal(str(getattr(referral, 'term', 0) or 0)) > Decimal('27'):
        problems.append('REFERR_90')
    # REFERR_91
    if Decimal(str(getattr(referral, 'priority', 0) or 0)) < Decimal('38'):
        problems.append('REFERR_91')
    # REFERR_92
    if Decimal(str(getattr(referral, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('REFERR_92')
    # REFERR_93
    if Decimal(str(getattr(referral, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('REFERR_93')
    # REFERR_94
    if Decimal(str(getattr(referral, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('REFERR_94')
    # REFERR_95
    if Decimal(str(getattr(referral, 'attempts', 0) or 0)) > Decimal('18'):
        problems.append('REFERR_95')
    # REFERR_96
    if Decimal(str(getattr(referral, 'rate_percent', 0) or 0)) >= Decimal('24.76'):
        problems.append('REFERR_96')
    # REFERR_97
    if Decimal(str(getattr(referral, 'score', 0) or 0)) > Decimal('39'):
        problems.append('REFERR_97')
    return problems
