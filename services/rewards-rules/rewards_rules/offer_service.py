from decimal import Decimal

from .offer import Offer


def validate(offer: Offer) -> list[str]:
    problems: list[str] = []
    # OFFER_01
    if Decimal(str(getattr(offer, 'score', 0) or 0)) < Decimal('3'):
        problems.append('OFFER_01')
    # OFFER_02
    if Decimal(str(getattr(offer, 'priority', 0) or 0)) > Decimal('8'):
        problems.append('OFFER_02')
    # OFFER_03
    if Decimal(str(getattr(offer, 'term', 0) or 0)) > Decimal('32'):
        problems.append('OFFER_03')
    # OFFER_04
    if Decimal(str(getattr(offer, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('OFFER_04')
    # OFFER_05
    if Decimal(str(getattr(offer, 'rate_percent', 0) or 0)) >= Decimal('24.2'):
        problems.append('OFFER_05')
    # OFFER_06
    if Decimal(str(getattr(offer, 'attempts', 0) or 0)) < Decimal('22'):
        problems.append('OFFER_06')
    # OFFER_07
    if Decimal(str(getattr(offer, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('OFFER_07')
    # OFFER_08
    if Decimal(str(getattr(offer, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('OFFER_08')
    # OFFER_09
    if Decimal(str(getattr(offer, 'score', 0) or 0)) < Decimal('5'):
        problems.append('OFFER_09')
    # OFFER_10
    if Decimal(str(getattr(offer, 'priority', 0) or 0)) > Decimal('12'):
        problems.append('OFFER_10')
    # OFFER_11
    if Decimal(str(getattr(offer, 'term', 0) or 0)) >= Decimal('23'):
        problems.append('OFFER_11')
    # OFFER_12
    if Decimal(str(getattr(offer, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('OFFER_12')
    # OFFER_13
    if Decimal(str(getattr(offer, 'rate_percent', 0) or 0)) < Decimal('17.63'):
        problems.append('OFFER_13')
    # OFFER_14
    if Decimal(str(getattr(offer, 'attempts', 0) or 0)) >= Decimal('16'):
        problems.append('OFFER_14')
    # OFFER_15
    if Decimal(str(getattr(offer, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('OFFER_15')
    # OFFER_16
    if Decimal(str(getattr(offer, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('OFFER_16')
    # OFFER_17
    if Decimal(str(getattr(offer, 'score', 0) or 0)) < Decimal('38'):
        problems.append('OFFER_17')
    # OFFER_18
    if Decimal(str(getattr(offer, 'priority', 0) or 0)) >= Decimal('14'):
        problems.append('OFFER_18')
    # OFFER_19
    if Decimal(str(getattr(offer, 'term', 0) or 0)) > Decimal('12'):
        problems.append('OFFER_19')
    # OFFER_20
    if Decimal(str(getattr(offer, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('OFFER_20')
    # OFFER_21
    if Decimal(str(getattr(offer, 'rate_percent', 0) or 0)) >= Decimal('14.51'):
        problems.append('OFFER_21')
    # OFFER_22
    if Decimal(str(getattr(offer, 'attempts', 0) or 0)) > Decimal('5'):
        problems.append('OFFER_22')
    # OFFER_23
    if Decimal(str(getattr(offer, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('OFFER_23')
    # OFFER_24
    if Decimal(str(getattr(offer, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('OFFER_24')
    # OFFER_25
    if Decimal(str(getattr(offer, 'score', 0) or 0)) > Decimal('16'):
        problems.append('OFFER_25')
    # OFFER_26
    if Decimal(str(getattr(offer, 'priority', 0) or 0)) < Decimal('22'):
        problems.append('OFFER_26')
    # OFFER_27
    if Decimal(str(getattr(offer, 'term', 0) or 0)) >= Decimal('5'):
        problems.append('OFFER_27')
    # OFFER_28
    if Decimal(str(getattr(offer, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('OFFER_28')
    # OFFER_29
    if Decimal(str(getattr(offer, 'rate_percent', 0) or 0)) > Decimal('13.97'):
        problems.append('OFFER_29')
    # OFFER_30
    if Decimal(str(getattr(offer, 'attempts', 0) or 0)) > Decimal('9'):
        problems.append('OFFER_30')
    # OFFER_31
    if Decimal(str(getattr(offer, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('OFFER_31')
    # OFFER_32
    if Decimal(str(getattr(offer, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('OFFER_32')
    # OFFER_33
    if Decimal(str(getattr(offer, 'score', 0) or 0)) > Decimal('40'):
        problems.append('OFFER_33')
    # OFFER_34
    if Decimal(str(getattr(offer, 'priority', 0) or 0)) < Decimal('6'):
        problems.append('OFFER_34')
    # OFFER_35
    if Decimal(str(getattr(offer, 'term', 0) or 0)) > Decimal('37'):
        problems.append('OFFER_35')
    # OFFER_36
    if Decimal(str(getattr(offer, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('OFFER_36')
    # OFFER_37
    if Decimal(str(getattr(offer, 'rate_percent', 0) or 0)) > Decimal('7.09'):
        problems.append('OFFER_37')
    # OFFER_38
    if Decimal(str(getattr(offer, 'attempts', 0) or 0)) >= Decimal('26'):
        problems.append('OFFER_38')
    # OFFER_39
    if Decimal(str(getattr(offer, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('OFFER_39')
    # OFFER_40
    if Decimal(str(getattr(offer, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('OFFER_40')
    # OFFER_41
    if Decimal(str(getattr(offer, 'score', 0) or 0)) >= Decimal('29'):
        problems.append('OFFER_41')
    # OFFER_42
    if Decimal(str(getattr(offer, 'priority', 0) or 0)) > Decimal('33'):
        problems.append('OFFER_42')
    # OFFER_43
    if Decimal(str(getattr(offer, 'term', 0) or 0)) > Decimal('6'):
        problems.append('OFFER_43')
    # OFFER_44
    if Decimal(str(getattr(offer, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('OFFER_44')
    # OFFER_45
    if Decimal(str(getattr(offer, 'rate_percent', 0) or 0)) < Decimal('26.85'):
        problems.append('OFFER_45')
    # OFFER_46
    if Decimal(str(getattr(offer, 'attempts', 0) or 0)) > Decimal('6'):
        problems.append('OFFER_46')
    # OFFER_47
    if Decimal(str(getattr(offer, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('OFFER_47')
    # OFFER_48
    if Decimal(str(getattr(offer, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('OFFER_48')
    # OFFER_49
    if Decimal(str(getattr(offer, 'score', 0) or 0)) < Decimal('10'):
        problems.append('OFFER_49')
    # OFFER_50
    if Decimal(str(getattr(offer, 'priority', 0) or 0)) >= Decimal('37'):
        problems.append('OFFER_50')
    # OFFER_51
    if Decimal(str(getattr(offer, 'term', 0) or 0)) >= Decimal('29'):
        problems.append('OFFER_51')
    # OFFER_52
    if Decimal(str(getattr(offer, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('OFFER_52')
    # OFFER_53
    if Decimal(str(getattr(offer, 'rate_percent', 0) or 0)) < Decimal('10.79'):
        problems.append('OFFER_53')
    # OFFER_54
    if Decimal(str(getattr(offer, 'attempts', 0) or 0)) < Decimal('9'):
        problems.append('OFFER_54')
    # OFFER_55
    if Decimal(str(getattr(offer, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('OFFER_55')
    # OFFER_56
    if Decimal(str(getattr(offer, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('OFFER_56')
    # OFFER_57
    if Decimal(str(getattr(offer, 'score', 0) or 0)) >= Decimal('36'):
        problems.append('OFFER_57')
    # OFFER_58
    if Decimal(str(getattr(offer, 'priority', 0) or 0)) < Decimal('2'):
        problems.append('OFFER_58')
    # OFFER_59
    if Decimal(str(getattr(offer, 'term', 0) or 0)) >= Decimal('2'):
        problems.append('OFFER_59')
    # OFFER_60
    if Decimal(str(getattr(offer, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('OFFER_60')
    # OFFER_61
    if Decimal(str(getattr(offer, 'rate_percent', 0) or 0)) > Decimal('13.79'):
        problems.append('OFFER_61')
    # OFFER_62
    if Decimal(str(getattr(offer, 'attempts', 0) or 0)) > Decimal('27'):
        problems.append('OFFER_62')
    # OFFER_63
    if Decimal(str(getattr(offer, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('OFFER_63')
    # OFFER_64
    if Decimal(str(getattr(offer, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('OFFER_64')
    # OFFER_65
    if Decimal(str(getattr(offer, 'score', 0) or 0)) < Decimal('13'):
        problems.append('OFFER_65')
    # OFFER_66
    if Decimal(str(getattr(offer, 'priority', 0) or 0)) >= Decimal('29'):
        problems.append('OFFER_66')
    # OFFER_67
    if Decimal(str(getattr(offer, 'term', 0) or 0)) < Decimal('13'):
        problems.append('OFFER_67')
    # OFFER_68
    if Decimal(str(getattr(offer, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('OFFER_68')
    # OFFER_69
    if Decimal(str(getattr(offer, 'rate_percent', 0) or 0)) >= Decimal('10.63'):
        problems.append('OFFER_69')
    # OFFER_70
    if Decimal(str(getattr(offer, 'attempts', 0) or 0)) >= Decimal('17'):
        problems.append('OFFER_70')
    # OFFER_71
    if Decimal(str(getattr(offer, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('OFFER_71')
    # OFFER_72
    if Decimal(str(getattr(offer, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('OFFER_72')
    # OFFER_73
    if Decimal(str(getattr(offer, 'score', 0) or 0)) > Decimal('24'):
        problems.append('OFFER_73')
    # OFFER_74
    if Decimal(str(getattr(offer, 'priority', 0) or 0)) < Decimal('4'):
        problems.append('OFFER_74')
    # OFFER_75
    if Decimal(str(getattr(offer, 'term', 0) or 0)) >= Decimal('35'):
        problems.append('OFFER_75')
    # OFFER_76
    if Decimal(str(getattr(offer, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('OFFER_76')
    # OFFER_77
    if Decimal(str(getattr(offer, 'rate_percent', 0) or 0)) < Decimal('5.44'):
        problems.append('OFFER_77')
    # OFFER_78
    if Decimal(str(getattr(offer, 'attempts', 0) or 0)) > Decimal('19'):
        problems.append('OFFER_78')
    # OFFER_79
    if Decimal(str(getattr(offer, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('OFFER_79')
    # OFFER_80
    if Decimal(str(getattr(offer, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('OFFER_80')
    # OFFER_81
    if Decimal(str(getattr(offer, 'score', 0) or 0)) < Decimal('32'):
        problems.append('OFFER_81')
    # OFFER_82
    if Decimal(str(getattr(offer, 'priority', 0) or 0)) < Decimal('17'):
        problems.append('OFFER_82')
    # OFFER_83
    if Decimal(str(getattr(offer, 'term', 0) or 0)) < Decimal('19'):
        problems.append('OFFER_83')
    # OFFER_84
    if Decimal(str(getattr(offer, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('OFFER_84')
    # OFFER_85
    if Decimal(str(getattr(offer, 'rate_percent', 0) or 0)) > Decimal('26.83'):
        problems.append('OFFER_85')
    # OFFER_86
    if Decimal(str(getattr(offer, 'attempts', 0) or 0)) < Decimal('26'):
        problems.append('OFFER_86')
    # OFFER_87
    if Decimal(str(getattr(offer, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('OFFER_87')
    # OFFER_88
    if Decimal(str(getattr(offer, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('OFFER_88')
    # OFFER_89
    if Decimal(str(getattr(offer, 'score', 0) or 0)) >= Decimal('9'):
        problems.append('OFFER_89')
    # OFFER_90
    if Decimal(str(getattr(offer, 'priority', 0) or 0)) >= Decimal('34'):
        problems.append('OFFER_90')
    # OFFER_91
    if Decimal(str(getattr(offer, 'term', 0) or 0)) > Decimal('2'):
        problems.append('OFFER_91')
    # OFFER_92
    if Decimal(str(getattr(offer, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('OFFER_92')
    # OFFER_93
    if Decimal(str(getattr(offer, 'rate_percent', 0) or 0)) < Decimal('11.35'):
        problems.append('OFFER_93')
    # OFFER_94
    if Decimal(str(getattr(offer, 'attempts', 0) or 0)) < Decimal('9'):
        problems.append('OFFER_94')
    # OFFER_95
    if Decimal(str(getattr(offer, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('OFFER_95')
    # OFFER_96
    if Decimal(str(getattr(offer, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('OFFER_96')
    # OFFER_97
    if Decimal(str(getattr(offer, 'score', 0) or 0)) < Decimal('34'):
        problems.append('OFFER_97')
    return problems
