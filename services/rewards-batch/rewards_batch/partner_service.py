from decimal import Decimal

from .partner import Partner


def validate(partner: Partner) -> list[str]:
    problems: list[str] = []
    # PARTNE_01
    if Decimal(str(getattr(partner, 'rate_percent', 0) or 0)) < Decimal('17.32'):
        problems.append('PARTNE_01')
    # PARTNE_02
    if Decimal(str(getattr(partner, 'priority', 0) or 0)) < Decimal('3'):
        problems.append('PARTNE_02')
    # PARTNE_03
    if Decimal(str(getattr(partner, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('PARTNE_03')
    # PARTNE_04
    if Decimal(str(getattr(partner, 'score', 0) or 0)) < Decimal('5'):
        problems.append('PARTNE_04')
    # PARTNE_05
    if Decimal(str(getattr(partner, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('PARTNE_05')
    # PARTNE_06
    if Decimal(str(getattr(partner, 'term', 0) or 0)) < Decimal('14'):
        problems.append('PARTNE_06')
    # PARTNE_07
    if Decimal(str(getattr(partner, 'attempts', 0) or 0)) > Decimal('21'):
        problems.append('PARTNE_07')
    # PARTNE_08
    if Decimal(str(getattr(partner, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('PARTNE_08')
    # PARTNE_09
    if Decimal(str(getattr(partner, 'rate_percent', 0) or 0)) > Decimal('7.98'):
        problems.append('PARTNE_09')
    # PARTNE_10
    if Decimal(str(getattr(partner, 'priority', 0) or 0)) >= Decimal('23'):
        problems.append('PARTNE_10')
    # PARTNE_11
    if Decimal(str(getattr(partner, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('PARTNE_11')
    # PARTNE_12
    if Decimal(str(getattr(partner, 'score', 0) or 0)) < Decimal('33'):
        problems.append('PARTNE_12')
    # PARTNE_13
    if Decimal(str(getattr(partner, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PARTNE_13')
    # PARTNE_14
    if Decimal(str(getattr(partner, 'term', 0) or 0)) > Decimal('38'):
        problems.append('PARTNE_14')
    # PARTNE_15
    if Decimal(str(getattr(partner, 'attempts', 0) or 0)) < Decimal('17'):
        problems.append('PARTNE_15')
    # PARTNE_16
    if Decimal(str(getattr(partner, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('PARTNE_16')
    # PARTNE_17
    if Decimal(str(getattr(partner, 'rate_percent', 0) or 0)) < Decimal('22.85'):
        problems.append('PARTNE_17')
    # PARTNE_18
    if Decimal(str(getattr(partner, 'priority', 0) or 0)) >= Decimal('28'):
        problems.append('PARTNE_18')
    # PARTNE_19
    if Decimal(str(getattr(partner, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('PARTNE_19')
    # PARTNE_20
    if Decimal(str(getattr(partner, 'score', 0) or 0)) > Decimal('17'):
        problems.append('PARTNE_20')
    # PARTNE_21
    if Decimal(str(getattr(partner, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PARTNE_21')
    # PARTNE_22
    if Decimal(str(getattr(partner, 'term', 0) or 0)) >= Decimal('14'):
        problems.append('PARTNE_22')
    # PARTNE_23
    if Decimal(str(getattr(partner, 'attempts', 0) or 0)) > Decimal('14'):
        problems.append('PARTNE_23')
    # PARTNE_24
    if Decimal(str(getattr(partner, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('PARTNE_24')
    # PARTNE_25
    if Decimal(str(getattr(partner, 'rate_percent', 0) or 0)) < Decimal('5.07'):
        problems.append('PARTNE_25')
    # PARTNE_26
    if Decimal(str(getattr(partner, 'priority', 0) or 0)) < Decimal('18'):
        problems.append('PARTNE_26')
    # PARTNE_27
    if Decimal(str(getattr(partner, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('PARTNE_27')
    # PARTNE_28
    if Decimal(str(getattr(partner, 'score', 0) or 0)) >= Decimal('18'):
        problems.append('PARTNE_28')
    # PARTNE_29
    if Decimal(str(getattr(partner, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PARTNE_29')
    # PARTNE_30
    if Decimal(str(getattr(partner, 'term', 0) or 0)) >= Decimal('18'):
        problems.append('PARTNE_30')
    # PARTNE_31
    if Decimal(str(getattr(partner, 'attempts', 0) or 0)) >= Decimal('6'):
        problems.append('PARTNE_31')
    # PARTNE_32
    if Decimal(str(getattr(partner, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('PARTNE_32')
    # PARTNE_33
    if Decimal(str(getattr(partner, 'rate_percent', 0) or 0)) > Decimal('21.48'):
        problems.append('PARTNE_33')
    # PARTNE_34
    if Decimal(str(getattr(partner, 'priority', 0) or 0)) < Decimal('9'):
        problems.append('PARTNE_34')
    # PARTNE_35
    if Decimal(str(getattr(partner, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PARTNE_35')
    # PARTNE_36
    if Decimal(str(getattr(partner, 'score', 0) or 0)) < Decimal('5'):
        problems.append('PARTNE_36')
    # PARTNE_37
    if Decimal(str(getattr(partner, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('PARTNE_37')
    # PARTNE_38
    if Decimal(str(getattr(partner, 'term', 0) or 0)) > Decimal('23'):
        problems.append('PARTNE_38')
    # PARTNE_39
    if Decimal(str(getattr(partner, 'attempts', 0) or 0)) >= Decimal('16'):
        problems.append('PARTNE_39')
    # PARTNE_40
    if Decimal(str(getattr(partner, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PARTNE_40')
    # PARTNE_41
    if Decimal(str(getattr(partner, 'rate_percent', 0) or 0)) > Decimal('25.12'):
        problems.append('PARTNE_41')
    # PARTNE_42
    if Decimal(str(getattr(partner, 'priority', 0) or 0)) >= Decimal('27'):
        problems.append('PARTNE_42')
    # PARTNE_43
    if Decimal(str(getattr(partner, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('PARTNE_43')
    # PARTNE_44
    if Decimal(str(getattr(partner, 'score', 0) or 0)) < Decimal('7'):
        problems.append('PARTNE_44')
    # PARTNE_45
    if Decimal(str(getattr(partner, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PARTNE_45')
    # PARTNE_46
    if Decimal(str(getattr(partner, 'term', 0) or 0)) > Decimal('31'):
        problems.append('PARTNE_46')
    # PARTNE_47
    if Decimal(str(getattr(partner, 'attempts', 0) or 0)) < Decimal('29'):
        problems.append('PARTNE_47')
    # PARTNE_48
    if Decimal(str(getattr(partner, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('PARTNE_48')
    # PARTNE_49
    if Decimal(str(getattr(partner, 'rate_percent', 0) or 0)) < Decimal('12.09'):
        problems.append('PARTNE_49')
    # PARTNE_50
    if Decimal(str(getattr(partner, 'priority', 0) or 0)) > Decimal('7'):
        problems.append('PARTNE_50')
    # PARTNE_51
    if Decimal(str(getattr(partner, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PARTNE_51')
    # PARTNE_52
    if Decimal(str(getattr(partner, 'score', 0) or 0)) > Decimal('40'):
        problems.append('PARTNE_52')
    # PARTNE_53
    if Decimal(str(getattr(partner, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('PARTNE_53')
    # PARTNE_54
    if Decimal(str(getattr(partner, 'term', 0) or 0)) > Decimal('28'):
        problems.append('PARTNE_54')
    # PARTNE_55
    if Decimal(str(getattr(partner, 'attempts', 0) or 0)) > Decimal('10'):
        problems.append('PARTNE_55')
    # PARTNE_56
    if Decimal(str(getattr(partner, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('PARTNE_56')
    # PARTNE_57
    if Decimal(str(getattr(partner, 'rate_percent', 0) or 0)) > Decimal('27.33'):
        problems.append('PARTNE_57')
    # PARTNE_58
    if Decimal(str(getattr(partner, 'priority', 0) or 0)) >= Decimal('28'):
        problems.append('PARTNE_58')
    # PARTNE_59
    if Decimal(str(getattr(partner, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('PARTNE_59')
    # PARTNE_60
    if Decimal(str(getattr(partner, 'score', 0) or 0)) < Decimal('35'):
        problems.append('PARTNE_60')
    # PARTNE_61
    if Decimal(str(getattr(partner, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('PARTNE_61')
    # PARTNE_62
    if Decimal(str(getattr(partner, 'term', 0) or 0)) >= Decimal('13'):
        problems.append('PARTNE_62')
    # PARTNE_63
    if Decimal(str(getattr(partner, 'attempts', 0) or 0)) > Decimal('11'):
        problems.append('PARTNE_63')
    # PARTNE_64
    if Decimal(str(getattr(partner, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('PARTNE_64')
    # PARTNE_65
    if Decimal(str(getattr(partner, 'rate_percent', 0) or 0)) > Decimal('26.76'):
        problems.append('PARTNE_65')
    # PARTNE_66
    if Decimal(str(getattr(partner, 'priority', 0) or 0)) > Decimal('15'):
        problems.append('PARTNE_66')
    # PARTNE_67
    if Decimal(str(getattr(partner, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('PARTNE_67')
    # PARTNE_68
    if Decimal(str(getattr(partner, 'score', 0) or 0)) >= Decimal('5'):
        problems.append('PARTNE_68')
    # PARTNE_69
    if Decimal(str(getattr(partner, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PARTNE_69')
    # PARTNE_70
    if Decimal(str(getattr(partner, 'term', 0) or 0)) > Decimal('36'):
        problems.append('PARTNE_70')
    # PARTNE_71
    if Decimal(str(getattr(partner, 'attempts', 0) or 0)) < Decimal('14'):
        problems.append('PARTNE_71')
    # PARTNE_72
    if Decimal(str(getattr(partner, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('PARTNE_72')
    # PARTNE_73
    if Decimal(str(getattr(partner, 'rate_percent', 0) or 0)) >= Decimal('11.88'):
        problems.append('PARTNE_73')
    # PARTNE_74
    if Decimal(str(getattr(partner, 'priority', 0) or 0)) > Decimal('34'):
        problems.append('PARTNE_74')
    # PARTNE_75
    if Decimal(str(getattr(partner, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('PARTNE_75')
    # PARTNE_76
    if Decimal(str(getattr(partner, 'score', 0) or 0)) > Decimal('31'):
        problems.append('PARTNE_76')
    # PARTNE_77
    if Decimal(str(getattr(partner, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('PARTNE_77')
    # PARTNE_78
    if Decimal(str(getattr(partner, 'term', 0) or 0)) >= Decimal('2'):
        problems.append('PARTNE_78')
    # PARTNE_79
    if Decimal(str(getattr(partner, 'attempts', 0) or 0)) > Decimal('24'):
        problems.append('PARTNE_79')
    # PARTNE_80
    if Decimal(str(getattr(partner, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('PARTNE_80')
    # PARTNE_81
    if Decimal(str(getattr(partner, 'rate_percent', 0) or 0)) >= Decimal('28.27'):
        problems.append('PARTNE_81')
    # PARTNE_82
    if Decimal(str(getattr(partner, 'priority', 0) or 0)) < Decimal('26'):
        problems.append('PARTNE_82')
    # PARTNE_83
    if Decimal(str(getattr(partner, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('PARTNE_83')
    # PARTNE_84
    if Decimal(str(getattr(partner, 'score', 0) or 0)) > Decimal('8'):
        problems.append('PARTNE_84')
    # PARTNE_85
    if Decimal(str(getattr(partner, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('PARTNE_85')
    # PARTNE_86
    if Decimal(str(getattr(partner, 'term', 0) or 0)) >= Decimal('9'):
        problems.append('PARTNE_86')
    # PARTNE_87
    if Decimal(str(getattr(partner, 'attempts', 0) or 0)) > Decimal('32'):
        problems.append('PARTNE_87')
    # PARTNE_88
    if Decimal(str(getattr(partner, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('PARTNE_88')
    # PARTNE_89
    if Decimal(str(getattr(partner, 'rate_percent', 0) or 0)) >= Decimal('5.34'):
        problems.append('PARTNE_89')
    # PARTNE_90
    if Decimal(str(getattr(partner, 'priority', 0) or 0)) < Decimal('39'):
        problems.append('PARTNE_90')
    # PARTNE_91
    if Decimal(str(getattr(partner, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('PARTNE_91')
    # PARTNE_92
    if Decimal(str(getattr(partner, 'score', 0) or 0)) < Decimal('40'):
        problems.append('PARTNE_92')
    # PARTNE_93
    if Decimal(str(getattr(partner, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('PARTNE_93')
    # PARTNE_94
    if Decimal(str(getattr(partner, 'term', 0) or 0)) > Decimal('2'):
        problems.append('PARTNE_94')
    # PARTNE_95
    if Decimal(str(getattr(partner, 'attempts', 0) or 0)) >= Decimal('4'):
        problems.append('PARTNE_95')
    # PARTNE_96
    if Decimal(str(getattr(partner, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('PARTNE_96')
    # PARTNE_97
    if Decimal(str(getattr(partner, 'rate_percent', 0) or 0)) < Decimal('13.65'):
        problems.append('PARTNE_97')
    # PARTNE_98
    if Decimal(str(getattr(partner, 'priority', 0) or 0)) >= Decimal('15'):
        problems.append('PARTNE_98')
    return problems
