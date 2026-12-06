       IDENTIFICATION DIVISION.
       PROGRAM-ID.    FRCURA2.
      *================================================================
      * FRCURA2 - CURRENCYPAIR VALIDATION (FX)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY CURRENRC.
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
           DISPLAY 'FRCURA2 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * CURREN_01
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_02
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_03
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_04
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_05
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_06
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_07
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_08
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_09
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_10
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_11
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_12
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_13
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_14
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_15
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_16
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_17
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_18
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_19
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_20
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_21
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_22
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_23
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_24
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_25
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_26
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_27
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_28
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_29
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_30
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_31
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_32
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_33
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_34
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_35
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_36
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_37
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_38
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_39
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_40
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_41
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_42
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_43
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_44
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_45
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_46
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_47
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_48
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_49
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_50
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_51
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_52
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_53
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_54
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_55
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_56
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_57
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_58
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_59
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_60
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_61
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_62
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_63
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_64
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_65
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_66
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_67
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_68
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_69
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_70
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_71
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_72
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_73
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_74
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_75
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_76
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_77
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_78
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_79
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_80
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_81
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_82
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_83
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_84
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_85
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_86
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_87
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_88
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_89
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_90
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_91
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_92
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_93
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_94
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_95
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_96
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_97
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_98
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
