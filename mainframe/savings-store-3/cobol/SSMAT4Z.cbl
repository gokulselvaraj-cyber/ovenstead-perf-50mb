       IDENTIFICATION DIVISION.
       PROGRAM-ID.    SSMAT4Z.
      *================================================================
      * SSMAT4Z - MATURITY VALIDATION (SAVINGS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY MATURIRC.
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
           DISPLAY 'SSMAT4Z READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * MATURI_01
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_02
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_03
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_04
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_05
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_06
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_07
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_08
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_09
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_10
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_11
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_12
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_13
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_14
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_15
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_16
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_17
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_18
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_19
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_20
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_21
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_22
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_23
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_24
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_25
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_26
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_27
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_28
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_29
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_30
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_31
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_32
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_33
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_34
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_35
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_36
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_37
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_38
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_39
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_40
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_41
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_42
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_43
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_44
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_45
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_46
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_47
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_48
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_49
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_50
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_51
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_52
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_53
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_54
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_55
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_56
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_57
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_58
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_59
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_60
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_61
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_62
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_63
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_64
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_65
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_66
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_67
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_68
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_69
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_70
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_71
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_72
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_73
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_74
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_75
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_76
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_77
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_78
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_79
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_80
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_81
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_82
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_83
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_84
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_85
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_86
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_87
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_88
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_89
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_90
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_91
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_92
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_93
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_94
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_95
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_96
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * MATURI_97
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
