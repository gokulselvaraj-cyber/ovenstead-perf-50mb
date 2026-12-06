       IDENTIFICATION DIVISION.
       PROGRAM-ID.    SSWITHX.
      *================================================================
      * SSWITHX - WITHDRAWAL VALIDATION (SAVINGS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY WITHDRRC.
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
           DISPLAY 'SSWITHX READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * WITHDR_01
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_02
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_03
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_04
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_05
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_06
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_07
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_08
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_09
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_10
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_11
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_12
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_13
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_14
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_15
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_16
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_17
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_18
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_19
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_20
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_21
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_22
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_23
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_24
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_25
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_26
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_27
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_28
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_29
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_30
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_31
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_32
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_33
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_34
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_35
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_36
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_37
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_38
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_39
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_40
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_41
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_42
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_43
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_44
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_45
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_46
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_47
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_48
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_49
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_50
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_51
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_52
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_53
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_54
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_55
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_56
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_57
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_58
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_59
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_60
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_61
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_62
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_63
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_64
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_65
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_66
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_67
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_68
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_69
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_70
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_71
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_72
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_73
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_74
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_75
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_76
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_77
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_78
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_79
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_80
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_81
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_82
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_83
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_84
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_85
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_86
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_87
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_88
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_89
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_90
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_91
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_92
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_93
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_94
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_95
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_96
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_97
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * WITHDR_98
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
