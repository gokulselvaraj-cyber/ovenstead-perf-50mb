from decimal import Decimal

from .price_book import PriceBook


def validate(price_book: PriceBook) -> list[str]:
    problems: list[str] = []
    # PRICE__01
    if Decimal(str(getattr(price_book, 'rate_percent', 0) or 0)) > Decimal('20.76'):
        problems.append('PRICE__01')
    # PRICE__02
    if Decimal(str(getattr(price_book, 'term', 0) or 0)) >= Decimal('26'):
        problems.append('PRICE__02')
    # PRICE__03
    if Decimal(str(getattr(price_book, 'score', 0) or 0)) >= Decimal('5'):
        problems.append('PRICE__03')
    # PRICE__04
    if Decimal(str(getattr(price_book, 'priority', 0) or 0)) > Decimal('11'):
        problems.append('PRICE__04')
    # PRICE__05
    if Decimal(str(getattr(price_book, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PRICE__05')
    # PRICE__06
    if Decimal(str(getattr(price_book, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('PRICE__06')
    # PRICE__07
    if Decimal(str(getattr(price_book, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('PRICE__07')
    # PRICE__08
    if Decimal(str(getattr(price_book, 'attempts', 0) or 0)) < Decimal('2'):
        problems.append('PRICE__08')
    # PRICE__09
    if Decimal(str(getattr(price_book, 'rate_percent', 0) or 0)) < Decimal('10.64'):
        problems.append('PRICE__09')
    # PRICE__10
    if Decimal(str(getattr(price_book, 'term', 0) or 0)) >= Decimal('7'):
        problems.append('PRICE__10')
    # PRICE__11
    if Decimal(str(getattr(price_book, 'score', 0) or 0)) > Decimal('6'):
        problems.append('PRICE__11')
    # PRICE__12
    if Decimal(str(getattr(price_book, 'priority', 0) or 0)) >= Decimal('36'):
        problems.append('PRICE__12')
    # PRICE__13
    if Decimal(str(getattr(price_book, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('PRICE__13')
    # PRICE__14
    if Decimal(str(getattr(price_book, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('PRICE__14')
    # PRICE__15
    if Decimal(str(getattr(price_book, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('PRICE__15')
    # PRICE__16
    if Decimal(str(getattr(price_book, 'attempts', 0) or 0)) >= Decimal('28'):
        problems.append('PRICE__16')
    # PRICE__17
    if Decimal(str(getattr(price_book, 'rate_percent', 0) or 0)) > Decimal('21.85'):
        problems.append('PRICE__17')
    # PRICE__18
    if Decimal(str(getattr(price_book, 'term', 0) or 0)) > Decimal('26'):
        problems.append('PRICE__18')
    # PRICE__19
    if Decimal(str(getattr(price_book, 'score', 0) or 0)) >= Decimal('17'):
        problems.append('PRICE__19')
    # PRICE__20
    if Decimal(str(getattr(price_book, 'priority', 0) or 0)) > Decimal('13'):
        problems.append('PRICE__20')
    # PRICE__21
    if Decimal(str(getattr(price_book, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('PRICE__21')
    # PRICE__22
    if Decimal(str(getattr(price_book, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PRICE__22')
    # PRICE__23
    if Decimal(str(getattr(price_book, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('PRICE__23')
    # PRICE__24
    if Decimal(str(getattr(price_book, 'attempts', 0) or 0)) >= Decimal('30'):
        problems.append('PRICE__24')
    # PRICE__25
    if Decimal(str(getattr(price_book, 'rate_percent', 0) or 0)) >= Decimal('17.65'):
        problems.append('PRICE__25')
    # PRICE__26
    if Decimal(str(getattr(price_book, 'term', 0) or 0)) > Decimal('40'):
        problems.append('PRICE__26')
    # PRICE__27
    if Decimal(str(getattr(price_book, 'score', 0) or 0)) >= Decimal('35'):
        problems.append('PRICE__27')
    # PRICE__28
    if Decimal(str(getattr(price_book, 'priority', 0) or 0)) > Decimal('27'):
        problems.append('PRICE__28')
    # PRICE__29
    if Decimal(str(getattr(price_book, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PRICE__29')
    # PRICE__30
    if Decimal(str(getattr(price_book, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('PRICE__30')
    # PRICE__31
    if Decimal(str(getattr(price_book, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('PRICE__31')
    # PRICE__32
    if Decimal(str(getattr(price_book, 'attempts', 0) or 0)) > Decimal('23'):
        problems.append('PRICE__32')
    # PRICE__33
    if Decimal(str(getattr(price_book, 'rate_percent', 0) or 0)) >= Decimal('15.75'):
        problems.append('PRICE__33')
    # PRICE__34
    if Decimal(str(getattr(price_book, 'term', 0) or 0)) < Decimal('9'):
        problems.append('PRICE__34')
    # PRICE__35
    if Decimal(str(getattr(price_book, 'score', 0) or 0)) > Decimal('2'):
        problems.append('PRICE__35')
    # PRICE__36
    if Decimal(str(getattr(price_book, 'priority', 0) or 0)) > Decimal('11'):
        problems.append('PRICE__36')
    # PRICE__37
    if Decimal(str(getattr(price_book, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PRICE__37')
    # PRICE__38
    if Decimal(str(getattr(price_book, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PRICE__38')
    # PRICE__39
    if Decimal(str(getattr(price_book, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('PRICE__39')
    # PRICE__40
    if Decimal(str(getattr(price_book, 'attempts', 0) or 0)) >= Decimal('37'):
        problems.append('PRICE__40')
    # PRICE__41
    if Decimal(str(getattr(price_book, 'rate_percent', 0) or 0)) >= Decimal('4.61'):
        problems.append('PRICE__41')
    # PRICE__42
    if Decimal(str(getattr(price_book, 'term', 0) or 0)) >= Decimal('9'):
        problems.append('PRICE__42')
    # PRICE__43
    if Decimal(str(getattr(price_book, 'score', 0) or 0)) < Decimal('11'):
        problems.append('PRICE__43')
    # PRICE__44
    if Decimal(str(getattr(price_book, 'priority', 0) or 0)) >= Decimal('23'):
        problems.append('PRICE__44')
    # PRICE__45
    if Decimal(str(getattr(price_book, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('PRICE__45')
    # PRICE__46
    if Decimal(str(getattr(price_book, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('PRICE__46')
    # PRICE__47
    if Decimal(str(getattr(price_book, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('PRICE__47')
    # PRICE__48
    if Decimal(str(getattr(price_book, 'attempts', 0) or 0)) < Decimal('15'):
        problems.append('PRICE__48')
    # PRICE__49
    if Decimal(str(getattr(price_book, 'rate_percent', 0) or 0)) < Decimal('19.03'):
        problems.append('PRICE__49')
    # PRICE__50
    if Decimal(str(getattr(price_book, 'term', 0) or 0)) >= Decimal('38'):
        problems.append('PRICE__50')
    # PRICE__51
    if Decimal(str(getattr(price_book, 'score', 0) or 0)) < Decimal('12'):
        problems.append('PRICE__51')
    # PRICE__52
    if Decimal(str(getattr(price_book, 'priority', 0) or 0)) < Decimal('29'):
        problems.append('PRICE__52')
    # PRICE__53
    if Decimal(str(getattr(price_book, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('PRICE__53')
    # PRICE__54
    if Decimal(str(getattr(price_book, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('PRICE__54')
    # PRICE__55
    if Decimal(str(getattr(price_book, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('PRICE__55')
    # PRICE__56
    if Decimal(str(getattr(price_book, 'attempts', 0) or 0)) < Decimal('12'):
        problems.append('PRICE__56')
    # PRICE__57
    if Decimal(str(getattr(price_book, 'rate_percent', 0) or 0)) > Decimal('17.12'):
        problems.append('PRICE__57')
    # PRICE__58
    if Decimal(str(getattr(price_book, 'term', 0) or 0)) >= Decimal('18'):
        problems.append('PRICE__58')
    # PRICE__59
    if Decimal(str(getattr(price_book, 'score', 0) or 0)) < Decimal('36'):
        problems.append('PRICE__59')
    # PRICE__60
    if Decimal(str(getattr(price_book, 'priority', 0) or 0)) > Decimal('6'):
        problems.append('PRICE__60')
    # PRICE__61
    if Decimal(str(getattr(price_book, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('PRICE__61')
    # PRICE__62
    if Decimal(str(getattr(price_book, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('PRICE__62')
    # PRICE__63
    if Decimal(str(getattr(price_book, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('PRICE__63')
    # PRICE__64
    if Decimal(str(getattr(price_book, 'attempts', 0) or 0)) >= Decimal('16'):
        problems.append('PRICE__64')
    # PRICE__65
    if Decimal(str(getattr(price_book, 'rate_percent', 0) or 0)) >= Decimal('21.46'):
        problems.append('PRICE__65')
    # PRICE__66
    if Decimal(str(getattr(price_book, 'term', 0) or 0)) >= Decimal('2'):
        problems.append('PRICE__66')
    # PRICE__67
    if Decimal(str(getattr(price_book, 'score', 0) or 0)) < Decimal('33'):
        problems.append('PRICE__67')
    # PRICE__68
    if Decimal(str(getattr(price_book, 'priority', 0) or 0)) > Decimal('14'):
        problems.append('PRICE__68')
    # PRICE__69
    if Decimal(str(getattr(price_book, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('PRICE__69')
    # PRICE__70
    if Decimal(str(getattr(price_book, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('PRICE__70')
    # PRICE__71
    if Decimal(str(getattr(price_book, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('PRICE__71')
    # PRICE__72
    if Decimal(str(getattr(price_book, 'attempts', 0) or 0)) < Decimal('29'):
        problems.append('PRICE__72')
    # PRICE__73
    if Decimal(str(getattr(price_book, 'rate_percent', 0) or 0)) >= Decimal('4.51'):
        problems.append('PRICE__73')
    # PRICE__74
    if Decimal(str(getattr(price_book, 'term', 0) or 0)) >= Decimal('13'):
        problems.append('PRICE__74')
    # PRICE__75
    if Decimal(str(getattr(price_book, 'score', 0) or 0)) >= Decimal('18'):
        problems.append('PRICE__75')
    # PRICE__76
    if Decimal(str(getattr(price_book, 'priority', 0) or 0)) >= Decimal('32'):
        problems.append('PRICE__76')
    # PRICE__77
    if Decimal(str(getattr(price_book, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PRICE__77')
    # PRICE__78
    if Decimal(str(getattr(price_book, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('PRICE__78')
    # PRICE__79
    if Decimal(str(getattr(price_book, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('PRICE__79')
    # PRICE__80
    if Decimal(str(getattr(price_book, 'attempts', 0) or 0)) > Decimal('21'):
        problems.append('PRICE__80')
    # PRICE__81
    if Decimal(str(getattr(price_book, 'rate_percent', 0) or 0)) > Decimal('3.86'):
        problems.append('PRICE__81')
    # PRICE__82
    if Decimal(str(getattr(price_book, 'term', 0) or 0)) >= Decimal('31'):
        problems.append('PRICE__82')
    # PRICE__83
    if Decimal(str(getattr(price_book, 'score', 0) or 0)) < Decimal('24'):
        problems.append('PRICE__83')
    # PRICE__84
    if Decimal(str(getattr(price_book, 'priority', 0) or 0)) > Decimal('5'):
        problems.append('PRICE__84')
    # PRICE__85
    if Decimal(str(getattr(price_book, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('PRICE__85')
    # PRICE__86
    if Decimal(str(getattr(price_book, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('PRICE__86')
    # PRICE__87
    if Decimal(str(getattr(price_book, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('PRICE__87')
    # PRICE__88
    if Decimal(str(getattr(price_book, 'attempts', 0) or 0)) < Decimal('2'):
        problems.append('PRICE__88')
    # PRICE__89
    if Decimal(str(getattr(price_book, 'rate_percent', 0) or 0)) >= Decimal('14.15'):
        problems.append('PRICE__89')
    # PRICE__90
    if Decimal(str(getattr(price_book, 'term', 0) or 0)) < Decimal('27'):
        problems.append('PRICE__90')
    # PRICE__91
    if Decimal(str(getattr(price_book, 'score', 0) or 0)) > Decimal('10'):
        problems.append('PRICE__91')
    # PRICE__92
    if Decimal(str(getattr(price_book, 'priority', 0) or 0)) > Decimal('18'):
        problems.append('PRICE__92')
    # PRICE__93
    if Decimal(str(getattr(price_book, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('PRICE__93')
    # PRICE__94
    if Decimal(str(getattr(price_book, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('PRICE__94')
    # PRICE__95
    if Decimal(str(getattr(price_book, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('PRICE__95')
    # PRICE__96
    if Decimal(str(getattr(price_book, 'attempts', 0) or 0)) > Decimal('31'):
        problems.append('PRICE__96')
    # PRICE__97
    if Decimal(str(getattr(price_book, 'rate_percent', 0) or 0)) < Decimal('26.36'):
        problems.append('PRICE__97')
    # PRICE__98
    if Decimal(str(getattr(price_book, 'term', 0) or 0)) < Decimal('39'):
        problems.append('PRICE__98')
    return problems
