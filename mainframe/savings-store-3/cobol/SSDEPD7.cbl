       IDENTIFICATION DIVISION.
       PROGRAM-ID.    SSDEPD7.
      *================================================================
      * SSDEPD7 - DEPOSIT VALIDATION (SAVINGS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY DEPOSIRC.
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
           DISPLAY 'SSDEPD7 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * DEPOSI_01
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_02
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_03
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_04
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_05
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_06
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_07
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_08
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_09
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_10
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_11
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_12
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_13
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_14
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_15
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_16
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_17
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_18
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_19
           IF WS-READ >= 34
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_20
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_21
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_22
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_23
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_24
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_25
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_26
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_27
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_28
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_29
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_30
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_31
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_32
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_33
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_34
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_35
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_36
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_37
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_38
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_39
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_40
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_41
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_42
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_43
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_44
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_45
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_46
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_47
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_48
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_49
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_50
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_51
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_52
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_53
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_54
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_55
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_56
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_57
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_58
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_59
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_60
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_61
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_62
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_63
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_64
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_65
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_66
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_67
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_68
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_69
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_70
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_71
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_72
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_73
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_74
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_75
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_76
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_77
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_78
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_79
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_80
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_81
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_82
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_83
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_84
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_85
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_86
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_87
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_88
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_89
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_90
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_91
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_92
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_93
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_94
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_95
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_96
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_97
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * DEPOSI_98
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
