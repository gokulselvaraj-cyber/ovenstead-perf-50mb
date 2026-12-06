       IDENTIFICATION DIVISION.
       PROGRAM-ID.    POPRIIC.
      *================================================================
      * POPRIIC - PRICEBOOK VALIDATION (PRICING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY PRICEBRC.
       WORKING-STORAGE SECTION.
       01  WS-EOF                        PIC X VALUE 'N'.
       01  WS-READ                       PIC 9(09) VALUE ZERO.
       01  WS-FAILED                     PIC 9(09) VALUE ZERO.
       PROCEDURE DIVISION.
       0000-MAIN.
           OPEN INPUT IN-FILE
           PERFORM UNTIL WS-EOF = 'Y'
              READ IN-FILE
                 AT END MOVE 'Y' TO WS-EOF
                 NOT AT END
                    ADD 1 TO WS-READ
                    PERFORM 1000-CHECK
              END-READ
           END-PERFORM
           CLOSE IN-FILE
           DISPLAY 'POPRIIC READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * PRICE__01
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__02
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__03
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__04
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__05
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__06
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__07
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__08
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__09
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__10
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__11
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__12
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__13
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__14
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__15
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__16
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__17
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__18
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__19
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__20
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__21
           IF WS-READ >= 34
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__22
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__23
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__24
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__25
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__26
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__27
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__28
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__29
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__30
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__31
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__32
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__33
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__34
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__35
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__36
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__37
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__38
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__39
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__40
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__41
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__42
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__43
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__44
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__45
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__46
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__47
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__48
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__49
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__50
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__51
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__52
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__53
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__54
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__55
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__56
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__57
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__58
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__59
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__60
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__61
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__62
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__63
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__64
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__65
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__66
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__67
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__68
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__69
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__70
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__71
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__72
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__73
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__74
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__75
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__76
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__77
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__78
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__79
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__80
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__81
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__82
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__83
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__84
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__85
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__86
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__87
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__88
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__89
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__90
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__91
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__92
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__93
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__94
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__95
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__96
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__97
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * PRICE__98
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
