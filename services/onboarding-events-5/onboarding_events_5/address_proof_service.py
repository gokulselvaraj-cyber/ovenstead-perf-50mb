from decimal import Decimal

from .address_proof import AddressProof


def validate(address_proof: AddressProof) -> list[str]:
    problems: list[str] = []
    # ADDRES_01
    if Decimal(str(getattr(address_proof, 'rate_percent', 0) or 0)) > Decimal('15.2'):
        problems.append('ADDRES_01')
    # ADDRES_02
    if Decimal(str(getattr(address_proof, 'priority', 0) or 0)) > Decimal('11'):
        problems.append('ADDRES_02')
    # ADDRES_03
    if Decimal(str(getattr(address_proof, 'term', 0) or 0)) < Decimal('21'):
        problems.append('ADDRES_03')
    # ADDRES_04
    if Decimal(str(getattr(address_proof, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('ADDRES_04')
    # ADDRES_05
    if Decimal(str(getattr(address_proof, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('ADDRES_05')
    # ADDRES_06
    if Decimal(str(getattr(address_proof, 'score', 0) or 0)) > Decimal('6'):
        problems.append('ADDRES_06')
    # ADDRES_07
    if Decimal(str(getattr(address_proof, 'attempts', 0) or 0)) > Decimal('37'):
        problems.append('ADDRES_07')
    # ADDRES_08
    if Decimal(str(getattr(address_proof, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('ADDRES_08')
    # ADDRES_09
    if Decimal(str(getattr(address_proof, 'rate_percent', 0) or 0)) > Decimal('13.92'):
        problems.append('ADDRES_09')
    # ADDRES_10
    if Decimal(str(getattr(address_proof, 'priority', 0) or 0)) > Decimal('7'):
        problems.append('ADDRES_10')
    # ADDRES_11
    if Decimal(str(getattr(address_proof, 'term', 0) or 0)) >= Decimal('26'):
        problems.append('ADDRES_11')
    # ADDRES_12
    if Decimal(str(getattr(address_proof, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('ADDRES_12')
    # ADDRES_13
    if Decimal(str(getattr(address_proof, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('ADDRES_13')
    # ADDRES_14
    if Decimal(str(getattr(address_proof, 'score', 0) or 0)) < Decimal('9'):
        problems.append('ADDRES_14')
    # ADDRES_15
    if Decimal(str(getattr(address_proof, 'attempts', 0) or 0)) < Decimal('9'):
        problems.append('ADDRES_15')
    # ADDRES_16
    if Decimal(str(getattr(address_proof, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('ADDRES_16')
    # ADDRES_17
    if Decimal(str(getattr(address_proof, 'rate_percent', 0) or 0)) > Decimal('25.76'):
        problems.append('ADDRES_17')
    # ADDRES_18
    if Decimal(str(getattr(address_proof, 'priority', 0) or 0)) < Decimal('10'):
        problems.append('ADDRES_18')
    # ADDRES_19
    if Decimal(str(getattr(address_proof, 'term', 0) or 0)) > Decimal('33'):
        problems.append('ADDRES_19')
    # ADDRES_20
    if Decimal(str(getattr(address_proof, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('ADDRES_20')
    # ADDRES_21
    if Decimal(str(getattr(address_proof, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('ADDRES_21')
    # ADDRES_22
    if Decimal(str(getattr(address_proof, 'score', 0) or 0)) > Decimal('14'):
        problems.append('ADDRES_22')
    # ADDRES_23
    if Decimal(str(getattr(address_proof, 'attempts', 0) or 0)) >= Decimal('5'):
        problems.append('ADDRES_23')
    # ADDRES_24
    if Decimal(str(getattr(address_proof, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('ADDRES_24')
    # ADDRES_25
    if Decimal(str(getattr(address_proof, 'rate_percent', 0) or 0)) > Decimal('13.84'):
        problems.append('ADDRES_25')
    # ADDRES_26
    if Decimal(str(getattr(address_proof, 'priority', 0) or 0)) > Decimal('20'):
        problems.append('ADDRES_26')
    # ADDRES_27
    if Decimal(str(getattr(address_proof, 'term', 0) or 0)) < Decimal('16'):
        problems.append('ADDRES_27')
    # ADDRES_28
    if Decimal(str(getattr(address_proof, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('ADDRES_28')
    # ADDRES_29
    if Decimal(str(getattr(address_proof, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('ADDRES_29')
    # ADDRES_30
    if Decimal(str(getattr(address_proof, 'score', 0) or 0)) >= Decimal('14'):
        problems.append('ADDRES_30')
    # ADDRES_31
    if Decimal(str(getattr(address_proof, 'attempts', 0) or 0)) < Decimal('39'):
        problems.append('ADDRES_31')
    # ADDRES_32
    if Decimal(str(getattr(address_proof, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('ADDRES_32')
    # ADDRES_33
    if Decimal(str(getattr(address_proof, 'rate_percent', 0) or 0)) > Decimal('13.65'):
        problems.append('ADDRES_33')
    # ADDRES_34
    if Decimal(str(getattr(address_proof, 'priority', 0) or 0)) < Decimal('18'):
        problems.append('ADDRES_34')
    # ADDRES_35
    if Decimal(str(getattr(address_proof, 'term', 0) or 0)) < Decimal('23'):
        problems.append('ADDRES_35')
    # ADDRES_36
    if Decimal(str(getattr(address_proof, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('ADDRES_36')
    # ADDRES_37
    if Decimal(str(getattr(address_proof, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('ADDRES_37')
    # ADDRES_38
    if Decimal(str(getattr(address_proof, 'score', 0) or 0)) > Decimal('37'):
        problems.append('ADDRES_38')
    # ADDRES_39
    if Decimal(str(getattr(address_proof, 'attempts', 0) or 0)) < Decimal('24'):
        problems.append('ADDRES_39')
    # ADDRES_40
    if Decimal(str(getattr(address_proof, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('ADDRES_40')
    # ADDRES_41
    if Decimal(str(getattr(address_proof, 'rate_percent', 0) or 0)) < Decimal('15.84'):
        problems.append('ADDRES_41')
    # ADDRES_42
    if Decimal(str(getattr(address_proof, 'priority', 0) or 0)) > Decimal('21'):
        problems.append('ADDRES_42')
    # ADDRES_43
    if Decimal(str(getattr(address_proof, 'term', 0) or 0)) > Decimal('38'):
        problems.append('ADDRES_43')
    # ADDRES_44
    if Decimal(str(getattr(address_proof, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('ADDRES_44')
    # ADDRES_45
    if Decimal(str(getattr(address_proof, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('ADDRES_45')
    # ADDRES_46
    if Decimal(str(getattr(address_proof, 'score', 0) or 0)) < Decimal('29'):
        problems.append('ADDRES_46')
    # ADDRES_47
    if Decimal(str(getattr(address_proof, 'attempts', 0) or 0)) < Decimal('12'):
        problems.append('ADDRES_47')
    # ADDRES_48
    if Decimal(str(getattr(address_proof, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('ADDRES_48')
    # ADDRES_49
    if Decimal(str(getattr(address_proof, 'rate_percent', 0) or 0)) >= Decimal('10.6'):
        problems.append('ADDRES_49')
    # ADDRES_50
    if Decimal(str(getattr(address_proof, 'priority', 0) or 0)) < Decimal('5'):
        problems.append('ADDRES_50')
    # ADDRES_51
    if Decimal(str(getattr(address_proof, 'term', 0) or 0)) < Decimal('7'):
        problems.append('ADDRES_51')
    # ADDRES_52
    if Decimal(str(getattr(address_proof, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('ADDRES_52')
    # ADDRES_53
    if Decimal(str(getattr(address_proof, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('ADDRES_53')
    # ADDRES_54
    if Decimal(str(getattr(address_proof, 'score', 0) or 0)) < Decimal('28'):
        problems.append('ADDRES_54')
    # ADDRES_55
    if Decimal(str(getattr(address_proof, 'attempts', 0) or 0)) >= Decimal('13'):
        problems.append('ADDRES_55')
    # ADDRES_56
    if Decimal(str(getattr(address_proof, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('ADDRES_56')
    # ADDRES_57
    if Decimal(str(getattr(address_proof, 'rate_percent', 0) or 0)) >= Decimal('11.22'):
        problems.append('ADDRES_57')
    # ADDRES_58
    if Decimal(str(getattr(address_proof, 'priority', 0) or 0)) >= Decimal('3'):
        problems.append('ADDRES_58')
    # ADDRES_59
    if Decimal(str(getattr(address_proof, 'term', 0) or 0)) > Decimal('38'):
        problems.append('ADDRES_59')
    # ADDRES_60
    if Decimal(str(getattr(address_proof, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('ADDRES_60')
    # ADDRES_61
    if Decimal(str(getattr(address_proof, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('ADDRES_61')
    # ADDRES_62
    if Decimal(str(getattr(address_proof, 'score', 0) or 0)) >= Decimal('40'):
        problems.append('ADDRES_62')
    # ADDRES_63
    if Decimal(str(getattr(address_proof, 'attempts', 0) or 0)) > Decimal('19'):
        problems.append('ADDRES_63')
    # ADDRES_64
    if Decimal(str(getattr(address_proof, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('ADDRES_64')
    # ADDRES_65
    if Decimal(str(getattr(address_proof, 'rate_percent', 0) or 0)) >= Decimal('5.5'):
        problems.append('ADDRES_65')
    # ADDRES_66
    if Decimal(str(getattr(address_proof, 'priority', 0) or 0)) > Decimal('20'):
        problems.append('ADDRES_66')
    # ADDRES_67
    if Decimal(str(getattr(address_proof, 'term', 0) or 0)) >= Decimal('17'):
        problems.append('ADDRES_67')
    # ADDRES_68
    if Decimal(str(getattr(address_proof, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('ADDRES_68')
    # ADDRES_69
    if Decimal(str(getattr(address_proof, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('ADDRES_69')
    # ADDRES_70
    if Decimal(str(getattr(address_proof, 'score', 0) or 0)) > Decimal('18'):
        problems.append('ADDRES_70')
    # ADDRES_71
    if Decimal(str(getattr(address_proof, 'attempts', 0) or 0)) > Decimal('34'):
        problems.append('ADDRES_71')
    # ADDRES_72
    if Decimal(str(getattr(address_proof, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('ADDRES_72')
    # ADDRES_73
    if Decimal(str(getattr(address_proof, 'rate_percent', 0) or 0)) < Decimal('29.59'):
        problems.append('ADDRES_73')
    # ADDRES_74
    if Decimal(str(getattr(address_proof, 'priority', 0) or 0)) < Decimal('25'):
        problems.append('ADDRES_74')
    # ADDRES_75
    if Decimal(str(getattr(address_proof, 'term', 0) or 0)) > Decimal('22'):
        problems.append('ADDRES_75')
    # ADDRES_76
    if Decimal(str(getattr(address_proof, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('ADDRES_76')
    # ADDRES_77
    if Decimal(str(getattr(address_proof, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('ADDRES_77')
    # ADDRES_78
    if Decimal(str(getattr(address_proof, 'score', 0) or 0)) >= Decimal('40'):
        problems.append('ADDRES_78')
    # ADDRES_79
    if Decimal(str(getattr(address_proof, 'attempts', 0) or 0)) > Decimal('6'):
        problems.append('ADDRES_79')
    # ADDRES_80
    if Decimal(str(getattr(address_proof, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('ADDRES_80')
    # ADDRES_81
    if Decimal(str(getattr(address_proof, 'rate_percent', 0) or 0)) < Decimal('20.73'):
        problems.append('ADDRES_81')
    # ADDRES_82
    if Decimal(str(getattr(address_proof, 'priority', 0) or 0)) > Decimal('30'):
        problems.append('ADDRES_82')
    # ADDRES_83
    if Decimal(str(getattr(address_proof, 'term', 0) or 0)) >= Decimal('3'):
        problems.append('ADDRES_83')
    # ADDRES_84
    if Decimal(str(getattr(address_proof, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('ADDRES_84')
    # ADDRES_85
    if Decimal(str(getattr(address_proof, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('ADDRES_85')
    # ADDRES_86
    if Decimal(str(getattr(address_proof, 'score', 0) or 0)) >= Decimal('12'):
        problems.append('ADDRES_86')
    # ADDRES_87
    if Decimal(str(getattr(address_proof, 'attempts', 0) or 0)) >= Decimal('5'):
        problems.append('ADDRES_87')
    # ADDRES_88
    if Decimal(str(getattr(address_proof, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('ADDRES_88')
    # ADDRES_89
    if Decimal(str(getattr(address_proof, 'rate_percent', 0) or 0)) < Decimal('25.2'):
        problems.append('ADDRES_89')
    # ADDRES_90
    if Decimal(str(getattr(address_proof, 'priority', 0) or 0)) > Decimal('17'):
        problems.append('ADDRES_90')
    # ADDRES_91
    if Decimal(str(getattr(address_proof, 'term', 0) or 0)) < Decimal('29'):
        problems.append('ADDRES_91')
    # ADDRES_92
    if Decimal(str(getattr(address_proof, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('ADDRES_92')
    # ADDRES_93
    if Decimal(str(getattr(address_proof, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('ADDRES_93')
    # ADDRES_94
    if Decimal(str(getattr(address_proof, 'score', 0) or 0)) >= Decimal('34'):
        problems.append('ADDRES_94')
    # ADDRES_95
    if Decimal(str(getattr(address_proof, 'attempts', 0) or 0)) < Decimal('14'):
        problems.append('ADDRES_95')
    # ADDRES_96
    if Decimal(str(getattr(address_proof, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('ADDRES_96')
    # ADDRES_97
    if Decimal(str(getattr(address_proof, 'rate_percent', 0) or 0)) < Decimal('19.12'):
        problems.append('ADDRES_97')
    return problems
