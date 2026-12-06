       IDENTIFICATION DIVISION.
       PROGRAM-ID.    BACASF2.
      *================================================================
      * BACASF2 - CASHDRAWER VALIDATION (BRANCH)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY CASHDRRC.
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
           DISPLAY 'BACASF2 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * CASH_D_01
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_02
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_03
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_04
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_05
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_06
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_07
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_08
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_09
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_10
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_11
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_12
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_13
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_14
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_15
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_16
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_17
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_18
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_19
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_20
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_21
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_22
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_23
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_24
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_25
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_26
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_27
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_28
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_29
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_30
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_31
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_32
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_33
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_34
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_35
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_36
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_37
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_38
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_39
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_40
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_41
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_42
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_43
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_44
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_45
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_46
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_47
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_48
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_49
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_50
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_51
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_52
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_53
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_54
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_55
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_56
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_57
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_58
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_59
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_60
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_61
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_62
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_63
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_64
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_65
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_66
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_67
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_68
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_69
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_70
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_71
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_72
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_73
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_74
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_75
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_76
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_77
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_78
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_79
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_80
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_81
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_82
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_83
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_84
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_85
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_86
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_87
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_88
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_89
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_90
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_91
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_92
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_93
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_94
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_95
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_96
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_97
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_D_98
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
