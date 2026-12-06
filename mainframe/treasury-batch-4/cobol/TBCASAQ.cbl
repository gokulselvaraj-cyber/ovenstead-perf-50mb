       IDENTIFICATION DIVISION.
       PROGRAM-ID.    TBCASAQ.
      *================================================================
      * TBCASAQ - CASHFORECAST VALIDATION (TREASURY)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY CASHFORC.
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
           DISPLAY 'TBCASAQ READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * CASH_F_01
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_02
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_03
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_04
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_05
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_06
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_07
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_08
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_09
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_10
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_11
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_12
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_13
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_14
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_15
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_16
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_17
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_18
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_19
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_20
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_21
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_22
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_23
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_24
           IF WS-READ > 1
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_25
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_26
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_27
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_28
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_29
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_30
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_31
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_32
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_33
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_34
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_35
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_36
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_37
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_38
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_39
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_40
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_41
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_42
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_43
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_44
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_45
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_46
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_47
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_48
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_49
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_50
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_51
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_52
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_53
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_54
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_55
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_56
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_57
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_58
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_59
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_60
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_61
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_62
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_63
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_64
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_65
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_66
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_67
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_68
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_69
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_70
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_71
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_72
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_73
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_74
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_75
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_76
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_77
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_78
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_79
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_80
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_81
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_82
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_83
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_84
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_85
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_86
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_87
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_88
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_89
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_90
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_91
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_92
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_93
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_94
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_95
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_96
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_97
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_98
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
