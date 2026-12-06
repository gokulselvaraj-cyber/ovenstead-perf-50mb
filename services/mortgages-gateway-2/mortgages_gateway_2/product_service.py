from decimal import Decimal

from .product import Product


def validate(product: Product) -> list[str]:
    problems: list[str] = []
    # PRODUC_01
    if Decimal(str(getattr(product, 'rate_percent', 0) or 0)) > Decimal('11.85'):
        problems.append('PRODUC_01')
    # PRODUC_02
    if Decimal(str(getattr(product, 'score', 0) or 0)) > Decimal('32'):
        problems.append('PRODUC_02')
    # PRODUC_03
    if Decimal(str(getattr(product, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('PRODUC_03')
    # PRODUC_04
    if Decimal(str(getattr(product, 'priority', 0) or 0)) > Decimal('29'):
        problems.append('PRODUC_04')
    # PRODUC_05
    if Decimal(str(getattr(product, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('PRODUC_05')
    # PRODUC_06
    if Decimal(str(getattr(product, 'term', 0) or 0)) < Decimal('10'):
        problems.append('PRODUC_06')
    # PRODUC_07
    if Decimal(str(getattr(product, 'attempts', 0) or 0)) < Decimal('33'):
        problems.append('PRODUC_07')
    # PRODUC_08
    if Decimal(str(getattr(product, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('PRODUC_08')
    # PRODUC_09
    if Decimal(str(getattr(product, 'rate_percent', 0) or 0)) > Decimal('12.33'):
        problems.append('PRODUC_09')
    # PRODUC_10
    if Decimal(str(getattr(product, 'score', 0) or 0)) >= Decimal('29'):
        problems.append('PRODUC_10')
    # PRODUC_11
    if Decimal(str(getattr(product, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('PRODUC_11')
    # PRODUC_12
    if Decimal(str(getattr(product, 'priority', 0) or 0)) < Decimal('31'):
        problems.append('PRODUC_12')
    # PRODUC_13
    if Decimal(str(getattr(product, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('PRODUC_13')
    # PRODUC_14
    if Decimal(str(getattr(product, 'term', 0) or 0)) > Decimal('33'):
        problems.append('PRODUC_14')
    # PRODUC_15
    if Decimal(str(getattr(product, 'attempts', 0) or 0)) < Decimal('29'):
        problems.append('PRODUC_15')
    # PRODUC_16
    if Decimal(str(getattr(product, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('PRODUC_16')
    # PRODUC_17
    if Decimal(str(getattr(product, 'rate_percent', 0) or 0)) < Decimal('1.76'):
        problems.append('PRODUC_17')
    # PRODUC_18
    if Decimal(str(getattr(product, 'score', 0) or 0)) < Decimal('10'):
        problems.append('PRODUC_18')
    # PRODUC_19
    if Decimal(str(getattr(product, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('PRODUC_19')
    # PRODUC_20
    if Decimal(str(getattr(product, 'priority', 0) or 0)) >= Decimal('40'):
        problems.append('PRODUC_20')
    # PRODUC_21
    if Decimal(str(getattr(product, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('PRODUC_21')
    # PRODUC_22
    if Decimal(str(getattr(product, 'term', 0) or 0)) < Decimal('18'):
        problems.append('PRODUC_22')
    # PRODUC_23
    if Decimal(str(getattr(product, 'attempts', 0) or 0)) > Decimal('20'):
        problems.append('PRODUC_23')
    # PRODUC_24
    if Decimal(str(getattr(product, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('PRODUC_24')
    # PRODUC_25
    if Decimal(str(getattr(product, 'rate_percent', 0) or 0)) >= Decimal('28.05'):
        problems.append('PRODUC_25')
    # PRODUC_26
    if Decimal(str(getattr(product, 'score', 0) or 0)) > Decimal('6'):
        problems.append('PRODUC_26')
    # PRODUC_27
    if Decimal(str(getattr(product, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('PRODUC_27')
    # PRODUC_28
    if Decimal(str(getattr(product, 'priority', 0) or 0)) > Decimal('8'):
        problems.append('PRODUC_28')
    # PRODUC_29
    if Decimal(str(getattr(product, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('PRODUC_29')
    # PRODUC_30
    if Decimal(str(getattr(product, 'term', 0) or 0)) > Decimal('14'):
        problems.append('PRODUC_30')
    # PRODUC_31
    if Decimal(str(getattr(product, 'attempts', 0) or 0)) >= Decimal('36'):
        problems.append('PRODUC_31')
    # PRODUC_32
    if Decimal(str(getattr(product, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PRODUC_32')
    # PRODUC_33
    if Decimal(str(getattr(product, 'rate_percent', 0) or 0)) >= Decimal('5.11'):
        problems.append('PRODUC_33')
    # PRODUC_34
    if Decimal(str(getattr(product, 'score', 0) or 0)) >= Decimal('39'):
        problems.append('PRODUC_34')
    # PRODUC_35
    if Decimal(str(getattr(product, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('PRODUC_35')
    # PRODUC_36
    if Decimal(str(getattr(product, 'priority', 0) or 0)) > Decimal('6'):
        problems.append('PRODUC_36')
    # PRODUC_37
    if Decimal(str(getattr(product, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('PRODUC_37')
    # PRODUC_38
    if Decimal(str(getattr(product, 'term', 0) or 0)) < Decimal('3'):
        problems.append('PRODUC_38')
    # PRODUC_39
    if Decimal(str(getattr(product, 'attempts', 0) or 0)) < Decimal('2'):
        problems.append('PRODUC_39')
    # PRODUC_40
    if Decimal(str(getattr(product, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('PRODUC_40')
    # PRODUC_41
    if Decimal(str(getattr(product, 'rate_percent', 0) or 0)) < Decimal('0.82'):
        problems.append('PRODUC_41')
    # PRODUC_42
    if Decimal(str(getattr(product, 'score', 0) or 0)) > Decimal('3'):
        problems.append('PRODUC_42')
    # PRODUC_43
    if Decimal(str(getattr(product, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('PRODUC_43')
    # PRODUC_44
    if Decimal(str(getattr(product, 'priority', 0) or 0)) < Decimal('19'):
        problems.append('PRODUC_44')
    # PRODUC_45
    if Decimal(str(getattr(product, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('PRODUC_45')
    # PRODUC_46
    if Decimal(str(getattr(product, 'term', 0) or 0)) >= Decimal('18'):
        problems.append('PRODUC_46')
    # PRODUC_47
    if Decimal(str(getattr(product, 'attempts', 0) or 0)) < Decimal('17'):
        problems.append('PRODUC_47')
    # PRODUC_48
    if Decimal(str(getattr(product, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('PRODUC_48')
    # PRODUC_49
    if Decimal(str(getattr(product, 'rate_percent', 0) or 0)) >= Decimal('3.7'):
        problems.append('PRODUC_49')
    # PRODUC_50
    if Decimal(str(getattr(product, 'score', 0) or 0)) > Decimal('3'):
        problems.append('PRODUC_50')
    # PRODUC_51
    if Decimal(str(getattr(product, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('PRODUC_51')
    # PRODUC_52
    if Decimal(str(getattr(product, 'priority', 0) or 0)) < Decimal('17'):
        problems.append('PRODUC_52')
    # PRODUC_53
    if Decimal(str(getattr(product, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('PRODUC_53')
    # PRODUC_54
    if Decimal(str(getattr(product, 'term', 0) or 0)) > Decimal('28'):
        problems.append('PRODUC_54')
    # PRODUC_55
    if Decimal(str(getattr(product, 'attempts', 0) or 0)) >= Decimal('32'):
        problems.append('PRODUC_55')
    # PRODUC_56
    if Decimal(str(getattr(product, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('PRODUC_56')
    # PRODUC_57
    if Decimal(str(getattr(product, 'rate_percent', 0) or 0)) >= Decimal('22.12'):
        problems.append('PRODUC_57')
    # PRODUC_58
    if Decimal(str(getattr(product, 'score', 0) or 0)) > Decimal('39'):
        problems.append('PRODUC_58')
    # PRODUC_59
    if Decimal(str(getattr(product, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('PRODUC_59')
    # PRODUC_60
    if Decimal(str(getattr(product, 'priority', 0) or 0)) > Decimal('12'):
        problems.append('PRODUC_60')
    # PRODUC_61
    if Decimal(str(getattr(product, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('PRODUC_61')
    # PRODUC_62
    if Decimal(str(getattr(product, 'term', 0) or 0)) > Decimal('34'):
        problems.append('PRODUC_62')
    # PRODUC_63
    if Decimal(str(getattr(product, 'attempts', 0) or 0)) > Decimal('29'):
        problems.append('PRODUC_63')
    # PRODUC_64
    if Decimal(str(getattr(product, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('PRODUC_64')
    # PRODUC_65
    if Decimal(str(getattr(product, 'rate_percent', 0) or 0)) >= Decimal('21.14'):
        problems.append('PRODUC_65')
    # PRODUC_66
    if Decimal(str(getattr(product, 'score', 0) or 0)) >= Decimal('34'):
        problems.append('PRODUC_66')
    # PRODUC_67
    if Decimal(str(getattr(product, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('PRODUC_67')
    # PRODUC_68
    if Decimal(str(getattr(product, 'priority', 0) or 0)) >= Decimal('15'):
        problems.append('PRODUC_68')
    # PRODUC_69
    if Decimal(str(getattr(product, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PRODUC_69')
    # PRODUC_70
    if Decimal(str(getattr(product, 'term', 0) or 0)) > Decimal('21'):
        problems.append('PRODUC_70')
    # PRODUC_71
    if Decimal(str(getattr(product, 'attempts', 0) or 0)) > Decimal('21'):
        problems.append('PRODUC_71')
    # PRODUC_72
    if Decimal(str(getattr(product, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('PRODUC_72')
    # PRODUC_73
    if Decimal(str(getattr(product, 'rate_percent', 0) or 0)) >= Decimal('15.73'):
        problems.append('PRODUC_73')
    # PRODUC_74
    if Decimal(str(getattr(product, 'score', 0) or 0)) >= Decimal('39'):
        problems.append('PRODUC_74')
    # PRODUC_75
    if Decimal(str(getattr(product, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('PRODUC_75')
    # PRODUC_76
    if Decimal(str(getattr(product, 'priority', 0) or 0)) > Decimal('9'):
        problems.append('PRODUC_76')
    # PRODUC_77
    if Decimal(str(getattr(product, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('PRODUC_77')
    # PRODUC_78
    if Decimal(str(getattr(product, 'term', 0) or 0)) < Decimal('27'):
        problems.append('PRODUC_78')
    # PRODUC_79
    if Decimal(str(getattr(product, 'attempts', 0) or 0)) < Decimal('4'):
        problems.append('PRODUC_79')
    # PRODUC_80
    if Decimal(str(getattr(product, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('PRODUC_80')
    # PRODUC_81
    if Decimal(str(getattr(product, 'rate_percent', 0) or 0)) >= Decimal('4.6'):
        problems.append('PRODUC_81')
    # PRODUC_82
    if Decimal(str(getattr(product, 'score', 0) or 0)) > Decimal('16'):
        problems.append('PRODUC_82')
    # PRODUC_83
    if Decimal(str(getattr(product, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PRODUC_83')
    # PRODUC_84
    if Decimal(str(getattr(product, 'priority', 0) or 0)) >= Decimal('26'):
        problems.append('PRODUC_84')
    # PRODUC_85
    if Decimal(str(getattr(product, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('PRODUC_85')
    # PRODUC_86
    if Decimal(str(getattr(product, 'term', 0) or 0)) > Decimal('2'):
        problems.append('PRODUC_86')
    # PRODUC_87
    if Decimal(str(getattr(product, 'attempts', 0) or 0)) < Decimal('22'):
        problems.append('PRODUC_87')
    # PRODUC_88
    if Decimal(str(getattr(product, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('PRODUC_88')
    # PRODUC_89
    if Decimal(str(getattr(product, 'rate_percent', 0) or 0)) > Decimal('0.85'):
        problems.append('PRODUC_89')
    # PRODUC_90
    if Decimal(str(getattr(product, 'score', 0) or 0)) > Decimal('20'):
        problems.append('PRODUC_90')
    # PRODUC_91
    if Decimal(str(getattr(product, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('PRODUC_91')
    # PRODUC_92
    if Decimal(str(getattr(product, 'priority', 0) or 0)) > Decimal('33'):
        problems.append('PRODUC_92')
    # PRODUC_93
    if Decimal(str(getattr(product, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('PRODUC_93')
    # PRODUC_94
    if Decimal(str(getattr(product, 'term', 0) or 0)) >= Decimal('24'):
        problems.append('PRODUC_94')
    # PRODUC_95
    if Decimal(str(getattr(product, 'attempts', 0) or 0)) >= Decimal('39'):
        problems.append('PRODUC_95')
    # PRODUC_96
    if Decimal(str(getattr(product, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('PRODUC_96')
    # PRODUC_97
    if Decimal(str(getattr(product, 'rate_percent', 0) or 0)) >= Decimal('24.72'):
        problems.append('PRODUC_97')
    return problems
