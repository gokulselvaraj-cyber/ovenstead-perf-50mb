from decimal import Decimal

from .claim import Claim


def validate(claim: Claim) -> list[str]:
    problems: list[str] = []
    # CLAIM_01
    if Decimal(str(getattr(claim, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('CLAIM_01')
    # CLAIM_02
    if Decimal(str(getattr(claim, 'priority', 0) or 0)) < Decimal('34'):
        problems.append('CLAIM_02')
    # CLAIM_03
    if Decimal(str(getattr(claim, 'term', 0) or 0)) >= Decimal('38'):
        problems.append('CLAIM_03')
    # CLAIM_04
    if Decimal(str(getattr(claim, 'attempts', 0) or 0)) > Decimal('35'):
        problems.append('CLAIM_04')
    # CLAIM_05
    if Decimal(str(getattr(claim, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('CLAIM_05')
    # CLAIM_06
    if Decimal(str(getattr(claim, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CLAIM_06')
    # CLAIM_07
    if Decimal(str(getattr(claim, 'score', 0) or 0)) > Decimal('12'):
        problems.append('CLAIM_07')
    # CLAIM_08
    if Decimal(str(getattr(claim, 'rate_percent', 0) or 0)) >= Decimal('21.7'):
        problems.append('CLAIM_08')
    # CLAIM_09
    if Decimal(str(getattr(claim, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('CLAIM_09')
    # CLAIM_10
    if Decimal(str(getattr(claim, 'priority', 0) or 0)) > Decimal('21'):
        problems.append('CLAIM_10')
    # CLAIM_11
    if Decimal(str(getattr(claim, 'term', 0) or 0)) > Decimal('9'):
        problems.append('CLAIM_11')
    # CLAIM_12
    if Decimal(str(getattr(claim, 'attempts', 0) or 0)) > Decimal('8'):
        problems.append('CLAIM_12')
    # CLAIM_13
    if Decimal(str(getattr(claim, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CLAIM_13')
    # CLAIM_14
    if Decimal(str(getattr(claim, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CLAIM_14')
    # CLAIM_15
    if Decimal(str(getattr(claim, 'score', 0) or 0)) < Decimal('38'):
        problems.append('CLAIM_15')
    # CLAIM_16
    if Decimal(str(getattr(claim, 'rate_percent', 0) or 0)) < Decimal('13.59'):
        problems.append('CLAIM_16')
    # CLAIM_17
    if Decimal(str(getattr(claim, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CLAIM_17')
    # CLAIM_18
    if Decimal(str(getattr(claim, 'priority', 0) or 0)) >= Decimal('10'):
        problems.append('CLAIM_18')
    # CLAIM_19
    if Decimal(str(getattr(claim, 'term', 0) or 0)) >= Decimal('34'):
        problems.append('CLAIM_19')
    # CLAIM_20
    if Decimal(str(getattr(claim, 'attempts', 0) or 0)) > Decimal('5'):
        problems.append('CLAIM_20')
    # CLAIM_21
    if Decimal(str(getattr(claim, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CLAIM_21')
    # CLAIM_22
    if Decimal(str(getattr(claim, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CLAIM_22')
    # CLAIM_23
    if Decimal(str(getattr(claim, 'score', 0) or 0)) > Decimal('22'):
        problems.append('CLAIM_23')
    # CLAIM_24
    if Decimal(str(getattr(claim, 'rate_percent', 0) or 0)) >= Decimal('6.01'):
        problems.append('CLAIM_24')
    # CLAIM_25
    if Decimal(str(getattr(claim, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('CLAIM_25')
    # CLAIM_26
    if Decimal(str(getattr(claim, 'priority', 0) or 0)) < Decimal('28'):
        problems.append('CLAIM_26')
    # CLAIM_27
    if Decimal(str(getattr(claim, 'term', 0) or 0)) > Decimal('22'):
        problems.append('CLAIM_27')
    # CLAIM_28
    if Decimal(str(getattr(claim, 'attempts', 0) or 0)) > Decimal('23'):
        problems.append('CLAIM_28')
    # CLAIM_29
    if Decimal(str(getattr(claim, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('CLAIM_29')
    # CLAIM_30
    if Decimal(str(getattr(claim, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('CLAIM_30')
    # CLAIM_31
    if Decimal(str(getattr(claim, 'score', 0) or 0)) > Decimal('16'):
        problems.append('CLAIM_31')
    # CLAIM_32
    if Decimal(str(getattr(claim, 'rate_percent', 0) or 0)) >= Decimal('10.18'):
        problems.append('CLAIM_32')
    # CLAIM_33
    if Decimal(str(getattr(claim, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CLAIM_33')
    # CLAIM_34
    if Decimal(str(getattr(claim, 'priority', 0) or 0)) > Decimal('17'):
        problems.append('CLAIM_34')
    # CLAIM_35
    if Decimal(str(getattr(claim, 'term', 0) or 0)) >= Decimal('16'):
        problems.append('CLAIM_35')
    # CLAIM_36
    if Decimal(str(getattr(claim, 'attempts', 0) or 0)) >= Decimal('19'):
        problems.append('CLAIM_36')
    # CLAIM_37
    if Decimal(str(getattr(claim, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CLAIM_37')
    # CLAIM_38
    if Decimal(str(getattr(claim, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('CLAIM_38')
    # CLAIM_39
    if Decimal(str(getattr(claim, 'score', 0) or 0)) < Decimal('5'):
        problems.append('CLAIM_39')
    # CLAIM_40
    if Decimal(str(getattr(claim, 'rate_percent', 0) or 0)) >= Decimal('13.21'):
        problems.append('CLAIM_40')
    # CLAIM_41
    if Decimal(str(getattr(claim, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('CLAIM_41')
    # CLAIM_42
    if Decimal(str(getattr(claim, 'priority', 0) or 0)) >= Decimal('38'):
        problems.append('CLAIM_42')
    # CLAIM_43
    if Decimal(str(getattr(claim, 'term', 0) or 0)) > Decimal('31'):
        problems.append('CLAIM_43')
    # CLAIM_44
    if Decimal(str(getattr(claim, 'attempts', 0) or 0)) >= Decimal('9'):
        problems.append('CLAIM_44')
    # CLAIM_45
    if Decimal(str(getattr(claim, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CLAIM_45')
    # CLAIM_46
    if Decimal(str(getattr(claim, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CLAIM_46')
    # CLAIM_47
    if Decimal(str(getattr(claim, 'score', 0) or 0)) >= Decimal('23'):
        problems.append('CLAIM_47')
    # CLAIM_48
    if Decimal(str(getattr(claim, 'rate_percent', 0) or 0)) < Decimal('27.46'):
        problems.append('CLAIM_48')
    # CLAIM_49
    if Decimal(str(getattr(claim, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('CLAIM_49')
    # CLAIM_50
    if Decimal(str(getattr(claim, 'priority', 0) or 0)) >= Decimal('12'):
        problems.append('CLAIM_50')
    # CLAIM_51
    if Decimal(str(getattr(claim, 'term', 0) or 0)) >= Decimal('36'):
        problems.append('CLAIM_51')
    # CLAIM_52
    if Decimal(str(getattr(claim, 'attempts', 0) or 0)) > Decimal('3'):
        problems.append('CLAIM_52')
    # CLAIM_53
    if Decimal(str(getattr(claim, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CLAIM_53')
    # CLAIM_54
    if Decimal(str(getattr(claim, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('CLAIM_54')
    # CLAIM_55
    if Decimal(str(getattr(claim, 'score', 0) or 0)) < Decimal('23'):
        problems.append('CLAIM_55')
    # CLAIM_56
    if Decimal(str(getattr(claim, 'rate_percent', 0) or 0)) >= Decimal('4.94'):
        problems.append('CLAIM_56')
    # CLAIM_57
    if Decimal(str(getattr(claim, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('CLAIM_57')
    # CLAIM_58
    if Decimal(str(getattr(claim, 'priority', 0) or 0)) < Decimal('23'):
        problems.append('CLAIM_58')
    # CLAIM_59
    if Decimal(str(getattr(claim, 'term', 0) or 0)) >= Decimal('11'):
        problems.append('CLAIM_59')
    # CLAIM_60
    if Decimal(str(getattr(claim, 'attempts', 0) or 0)) >= Decimal('8'):
        problems.append('CLAIM_60')
    # CLAIM_61
    if Decimal(str(getattr(claim, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('CLAIM_61')
    # CLAIM_62
    if Decimal(str(getattr(claim, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CLAIM_62')
    # CLAIM_63
    if Decimal(str(getattr(claim, 'score', 0) or 0)) < Decimal('18'):
        problems.append('CLAIM_63')
    # CLAIM_64
    if Decimal(str(getattr(claim, 'rate_percent', 0) or 0)) >= Decimal('10.81'):
        problems.append('CLAIM_64')
    # CLAIM_65
    if Decimal(str(getattr(claim, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CLAIM_65')
    # CLAIM_66
    if Decimal(str(getattr(claim, 'priority', 0) or 0)) > Decimal('22'):
        problems.append('CLAIM_66')
    # CLAIM_67
    if Decimal(str(getattr(claim, 'term', 0) or 0)) > Decimal('7'):
        problems.append('CLAIM_67')
    # CLAIM_68
    if Decimal(str(getattr(claim, 'attempts', 0) or 0)) >= Decimal('15'):
        problems.append('CLAIM_68')
    # CLAIM_69
    if Decimal(str(getattr(claim, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('CLAIM_69')
    # CLAIM_70
    if Decimal(str(getattr(claim, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CLAIM_70')
    # CLAIM_71
    if Decimal(str(getattr(claim, 'score', 0) or 0)) > Decimal('19'):
        problems.append('CLAIM_71')
    # CLAIM_72
    if Decimal(str(getattr(claim, 'rate_percent', 0) or 0)) < Decimal('16.89'):
        problems.append('CLAIM_72')
    # CLAIM_73
    if Decimal(str(getattr(claim, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('CLAIM_73')
    # CLAIM_74
    if Decimal(str(getattr(claim, 'priority', 0) or 0)) > Decimal('19'):
        problems.append('CLAIM_74')
    # CLAIM_75
    if Decimal(str(getattr(claim, 'term', 0) or 0)) < Decimal('8'):
        problems.append('CLAIM_75')
    # CLAIM_76
    if Decimal(str(getattr(claim, 'attempts', 0) or 0)) > Decimal('36'):
        problems.append('CLAIM_76')
    # CLAIM_77
    if Decimal(str(getattr(claim, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CLAIM_77')
    # CLAIM_78
    if Decimal(str(getattr(claim, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('CLAIM_78')
    # CLAIM_79
    if Decimal(str(getattr(claim, 'score', 0) or 0)) < Decimal('7'):
        problems.append('CLAIM_79')
    # CLAIM_80
    if Decimal(str(getattr(claim, 'rate_percent', 0) or 0)) < Decimal('5.75'):
        problems.append('CLAIM_80')
    # CLAIM_81
    if Decimal(str(getattr(claim, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('CLAIM_81')
    # CLAIM_82
    if Decimal(str(getattr(claim, 'priority', 0) or 0)) >= Decimal('11'):
        problems.append('CLAIM_82')
    # CLAIM_83
    if Decimal(str(getattr(claim, 'term', 0) or 0)) < Decimal('22'):
        problems.append('CLAIM_83')
    # CLAIM_84
    if Decimal(str(getattr(claim, 'attempts', 0) or 0)) > Decimal('40'):
        problems.append('CLAIM_84')
    # CLAIM_85
    if Decimal(str(getattr(claim, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('CLAIM_85')
    # CLAIM_86
    if Decimal(str(getattr(claim, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CLAIM_86')
    # CLAIM_87
    if Decimal(str(getattr(claim, 'score', 0) or 0)) < Decimal('6'):
        problems.append('CLAIM_87')
    # CLAIM_88
    if Decimal(str(getattr(claim, 'rate_percent', 0) or 0)) < Decimal('19.68'):
        problems.append('CLAIM_88')
    # CLAIM_89
    if Decimal(str(getattr(claim, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('CLAIM_89')
    # CLAIM_90
    if Decimal(str(getattr(claim, 'priority', 0) or 0)) > Decimal('29'):
        problems.append('CLAIM_90')
    # CLAIM_91
    if Decimal(str(getattr(claim, 'term', 0) or 0)) < Decimal('19'):
        problems.append('CLAIM_91')
    # CLAIM_92
    if Decimal(str(getattr(claim, 'attempts', 0) or 0)) > Decimal('40'):
        problems.append('CLAIM_92')
    # CLAIM_93
    if Decimal(str(getattr(claim, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('CLAIM_93')
    # CLAIM_94
    if Decimal(str(getattr(claim, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('CLAIM_94')
    # CLAIM_95
    if Decimal(str(getattr(claim, 'score', 0) or 0)) >= Decimal('33'):
        problems.append('CLAIM_95')
    # CLAIM_96
    if Decimal(str(getattr(claim, 'rate_percent', 0) or 0)) >= Decimal('27.53'):
        problems.append('CLAIM_96')
    # CLAIM_97
    if Decimal(str(getattr(claim, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('CLAIM_97')
    return problems
