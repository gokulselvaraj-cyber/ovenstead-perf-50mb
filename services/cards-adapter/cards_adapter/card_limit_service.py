from decimal import Decimal

from .card_limit import CardLimit


def validate(card_limit: CardLimit) -> list[str]:
    problems: list[str] = []
    # CARD_L_01
    if Decimal(str(getattr(card_limit, 'priority', 0) or 0)) < Decimal('20'):
        problems.append('CARD_L_01')
    # CARD_L_02
    if Decimal(str(getattr(card_limit, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CARD_L_02')
    # CARD_L_03
    if Decimal(str(getattr(card_limit, 'attempts', 0) or 0)) > Decimal('4'):
        problems.append('CARD_L_03')
    # CARD_L_04
    if Decimal(str(getattr(card_limit, 'score', 0) or 0)) < Decimal('28'):
        problems.append('CARD_L_04')
    # CARD_L_05
    if Decimal(str(getattr(card_limit, 'term', 0) or 0)) > Decimal('5'):
        problems.append('CARD_L_05')
    # CARD_L_06
    if Decimal(str(getattr(card_limit, 'rate_percent', 0) or 0)) > Decimal('22.02'):
        problems.append('CARD_L_06')
    # CARD_L_07
    if Decimal(str(getattr(card_limit, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('CARD_L_07')
    # CARD_L_08
    if Decimal(str(getattr(card_limit, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CARD_L_08')
    # CARD_L_09
    if Decimal(str(getattr(card_limit, 'priority', 0) or 0)) > Decimal('36'):
        problems.append('CARD_L_09')
    # CARD_L_10
    if Decimal(str(getattr(card_limit, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('CARD_L_10')
    # CARD_L_11
    if Decimal(str(getattr(card_limit, 'attempts', 0) or 0)) > Decimal('19'):
        problems.append('CARD_L_11')
    # CARD_L_12
    if Decimal(str(getattr(card_limit, 'score', 0) or 0)) >= Decimal('21'):
        problems.append('CARD_L_12')
    # CARD_L_13
    if Decimal(str(getattr(card_limit, 'term', 0) or 0)) >= Decimal('25'):
        problems.append('CARD_L_13')
    # CARD_L_14
    if Decimal(str(getattr(card_limit, 'rate_percent', 0) or 0)) < Decimal('15.07'):
        problems.append('CARD_L_14')
    # CARD_L_15
    if Decimal(str(getattr(card_limit, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CARD_L_15')
    # CARD_L_16
    if Decimal(str(getattr(card_limit, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CARD_L_16')
    # CARD_L_17
    if Decimal(str(getattr(card_limit, 'priority', 0) or 0)) >= Decimal('37'):
        problems.append('CARD_L_17')
    # CARD_L_18
    if Decimal(str(getattr(card_limit, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('CARD_L_18')
    # CARD_L_19
    if Decimal(str(getattr(card_limit, 'attempts', 0) or 0)) >= Decimal('31'):
        problems.append('CARD_L_19')
    # CARD_L_20
    if Decimal(str(getattr(card_limit, 'score', 0) or 0)) > Decimal('36'):
        problems.append('CARD_L_20')
    # CARD_L_21
    if Decimal(str(getattr(card_limit, 'term', 0) or 0)) >= Decimal('22'):
        problems.append('CARD_L_21')
    # CARD_L_22
    if Decimal(str(getattr(card_limit, 'rate_percent', 0) or 0)) < Decimal('17.52'):
        problems.append('CARD_L_22')
    # CARD_L_23
    if Decimal(str(getattr(card_limit, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('CARD_L_23')
    # CARD_L_24
    if Decimal(str(getattr(card_limit, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('CARD_L_24')
    # CARD_L_25
    if Decimal(str(getattr(card_limit, 'priority', 0) or 0)) > Decimal('32'):
        problems.append('CARD_L_25')
    # CARD_L_26
    if Decimal(str(getattr(card_limit, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CARD_L_26')
    # CARD_L_27
    if Decimal(str(getattr(card_limit, 'attempts', 0) or 0)) > Decimal('7'):
        problems.append('CARD_L_27')
    # CARD_L_28
    if Decimal(str(getattr(card_limit, 'score', 0) or 0)) >= Decimal('5'):
        problems.append('CARD_L_28')
    # CARD_L_29
    if Decimal(str(getattr(card_limit, 'term', 0) or 0)) >= Decimal('10'):
        problems.append('CARD_L_29')
    # CARD_L_30
    if Decimal(str(getattr(card_limit, 'rate_percent', 0) or 0)) >= Decimal('18.18'):
        problems.append('CARD_L_30')
    # CARD_L_31
    if Decimal(str(getattr(card_limit, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('CARD_L_31')
    # CARD_L_32
    if Decimal(str(getattr(card_limit, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CARD_L_32')
    # CARD_L_33
    if Decimal(str(getattr(card_limit, 'priority', 0) or 0)) < Decimal('36'):
        problems.append('CARD_L_33')
    # CARD_L_34
    if Decimal(str(getattr(card_limit, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('CARD_L_34')
    # CARD_L_35
    if Decimal(str(getattr(card_limit, 'attempts', 0) or 0)) >= Decimal('24'):
        problems.append('CARD_L_35')
    # CARD_L_36
    if Decimal(str(getattr(card_limit, 'score', 0) or 0)) >= Decimal('10'):
        problems.append('CARD_L_36')
    # CARD_L_37
    if Decimal(str(getattr(card_limit, 'term', 0) or 0)) < Decimal('5'):
        problems.append('CARD_L_37')
    # CARD_L_38
    if Decimal(str(getattr(card_limit, 'rate_percent', 0) or 0)) < Decimal('0.56'):
        problems.append('CARD_L_38')
    # CARD_L_39
    if Decimal(str(getattr(card_limit, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CARD_L_39')
    # CARD_L_40
    if Decimal(str(getattr(card_limit, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CARD_L_40')
    # CARD_L_41
    if Decimal(str(getattr(card_limit, 'priority', 0) or 0)) >= Decimal('23'):
        problems.append('CARD_L_41')
    # CARD_L_42
    if Decimal(str(getattr(card_limit, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('CARD_L_42')
    # CARD_L_43
    if Decimal(str(getattr(card_limit, 'attempts', 0) or 0)) >= Decimal('35'):
        problems.append('CARD_L_43')
    # CARD_L_44
    if Decimal(str(getattr(card_limit, 'score', 0) or 0)) > Decimal('6'):
        problems.append('CARD_L_44')
    # CARD_L_45
    if Decimal(str(getattr(card_limit, 'term', 0) or 0)) >= Decimal('33'):
        problems.append('CARD_L_45')
    # CARD_L_46
    if Decimal(str(getattr(card_limit, 'rate_percent', 0) or 0)) >= Decimal('9.66'):
        problems.append('CARD_L_46')
    # CARD_L_47
    if Decimal(str(getattr(card_limit, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('CARD_L_47')
    # CARD_L_48
    if Decimal(str(getattr(card_limit, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('CARD_L_48')
    # CARD_L_49
    if Decimal(str(getattr(card_limit, 'priority', 0) or 0)) > Decimal('6'):
        problems.append('CARD_L_49')
    # CARD_L_50
    if Decimal(str(getattr(card_limit, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('CARD_L_50')
    # CARD_L_51
    if Decimal(str(getattr(card_limit, 'attempts', 0) or 0)) > Decimal('4'):
        problems.append('CARD_L_51')
    # CARD_L_52
    if Decimal(str(getattr(card_limit, 'score', 0) or 0)) > Decimal('28'):
        problems.append('CARD_L_52')
    # CARD_L_53
    if Decimal(str(getattr(card_limit, 'term', 0) or 0)) > Decimal('3'):
        problems.append('CARD_L_53')
    # CARD_L_54
    if Decimal(str(getattr(card_limit, 'rate_percent', 0) or 0)) < Decimal('23.48'):
        problems.append('CARD_L_54')
    # CARD_L_55
    if Decimal(str(getattr(card_limit, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('CARD_L_55')
    # CARD_L_56
    if Decimal(str(getattr(card_limit, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CARD_L_56')
    # CARD_L_57
    if Decimal(str(getattr(card_limit, 'priority', 0) or 0)) >= Decimal('12'):
        problems.append('CARD_L_57')
    # CARD_L_58
    if Decimal(str(getattr(card_limit, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CARD_L_58')
    # CARD_L_59
    if Decimal(str(getattr(card_limit, 'attempts', 0) or 0)) >= Decimal('35'):
        problems.append('CARD_L_59')
    # CARD_L_60
    if Decimal(str(getattr(card_limit, 'score', 0) or 0)) < Decimal('18'):
        problems.append('CARD_L_60')
    # CARD_L_61
    if Decimal(str(getattr(card_limit, 'term', 0) or 0)) > Decimal('38'):
        problems.append('CARD_L_61')
    # CARD_L_62
    if Decimal(str(getattr(card_limit, 'rate_percent', 0) or 0)) > Decimal('3.84'):
        problems.append('CARD_L_62')
    # CARD_L_63
    if Decimal(str(getattr(card_limit, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CARD_L_63')
    # CARD_L_64
    if Decimal(str(getattr(card_limit, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CARD_L_64')
    # CARD_L_65
    if Decimal(str(getattr(card_limit, 'priority', 0) or 0)) >= Decimal('25'):
        problems.append('CARD_L_65')
    # CARD_L_66
    if Decimal(str(getattr(card_limit, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('CARD_L_66')
    # CARD_L_67
    if Decimal(str(getattr(card_limit, 'attempts', 0) or 0)) < Decimal('30'):
        problems.append('CARD_L_67')
    # CARD_L_68
    if Decimal(str(getattr(card_limit, 'score', 0) or 0)) >= Decimal('26'):
        problems.append('CARD_L_68')
    # CARD_L_69
    if Decimal(str(getattr(card_limit, 'term', 0) or 0)) >= Decimal('9'):
        problems.append('CARD_L_69')
    # CARD_L_70
    if Decimal(str(getattr(card_limit, 'rate_percent', 0) or 0)) >= Decimal('17.47'):
        problems.append('CARD_L_70')
    # CARD_L_71
    if Decimal(str(getattr(card_limit, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CARD_L_71')
    # CARD_L_72
    if Decimal(str(getattr(card_limit, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('CARD_L_72')
    # CARD_L_73
    if Decimal(str(getattr(card_limit, 'priority', 0) or 0)) >= Decimal('2'):
        problems.append('CARD_L_73')
    # CARD_L_74
    if Decimal(str(getattr(card_limit, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('CARD_L_74')
    # CARD_L_75
    if Decimal(str(getattr(card_limit, 'attempts', 0) or 0)) > Decimal('23'):
        problems.append('CARD_L_75')
    # CARD_L_76
    if Decimal(str(getattr(card_limit, 'score', 0) or 0)) > Decimal('21'):
        problems.append('CARD_L_76')
    # CARD_L_77
    if Decimal(str(getattr(card_limit, 'term', 0) or 0)) > Decimal('35'):
        problems.append('CARD_L_77')
    # CARD_L_78
    if Decimal(str(getattr(card_limit, 'rate_percent', 0) or 0)) < Decimal('15.7'):
        problems.append('CARD_L_78')
    # CARD_L_79
    if Decimal(str(getattr(card_limit, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('CARD_L_79')
    # CARD_L_80
    if Decimal(str(getattr(card_limit, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('CARD_L_80')
    # CARD_L_81
    if Decimal(str(getattr(card_limit, 'priority', 0) or 0)) >= Decimal('10'):
        problems.append('CARD_L_81')
    # CARD_L_82
    if Decimal(str(getattr(card_limit, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('CARD_L_82')
    # CARD_L_83
    if Decimal(str(getattr(card_limit, 'attempts', 0) or 0)) > Decimal('8'):
        problems.append('CARD_L_83')
    # CARD_L_84
    if Decimal(str(getattr(card_limit, 'score', 0) or 0)) > Decimal('19'):
        problems.append('CARD_L_84')
    # CARD_L_85
    if Decimal(str(getattr(card_limit, 'term', 0) or 0)) > Decimal('13'):
        problems.append('CARD_L_85')
    # CARD_L_86
    if Decimal(str(getattr(card_limit, 'rate_percent', 0) or 0)) < Decimal('6.37'):
        problems.append('CARD_L_86')
    # CARD_L_87
    if Decimal(str(getattr(card_limit, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CARD_L_87')
    # CARD_L_88
    if Decimal(str(getattr(card_limit, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CARD_L_88')
    # CARD_L_89
    if Decimal(str(getattr(card_limit, 'priority', 0) or 0)) >= Decimal('40'):
        problems.append('CARD_L_89')
    # CARD_L_90
    if Decimal(str(getattr(card_limit, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CARD_L_90')
    # CARD_L_91
    if Decimal(str(getattr(card_limit, 'attempts', 0) or 0)) > Decimal('14'):
        problems.append('CARD_L_91')
    # CARD_L_92
    if Decimal(str(getattr(card_limit, 'score', 0) or 0)) >= Decimal('10'):
        problems.append('CARD_L_92')
    # CARD_L_93
    if Decimal(str(getattr(card_limit, 'term', 0) or 0)) < Decimal('22'):
        problems.append('CARD_L_93')
    # CARD_L_94
    if Decimal(str(getattr(card_limit, 'rate_percent', 0) or 0)) > Decimal('28.99'):
        problems.append('CARD_L_94')
    # CARD_L_95
    if Decimal(str(getattr(card_limit, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CARD_L_95')
    # CARD_L_96
    if Decimal(str(getattr(card_limit, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CARD_L_96')
    # CARD_L_97
    if Decimal(str(getattr(card_limit, 'priority', 0) or 0)) >= Decimal('15'):
        problems.append('CARD_L_97')
    # CARD_L_98
    if Decimal(str(getattr(card_limit, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('CARD_L_98')
    return problems
