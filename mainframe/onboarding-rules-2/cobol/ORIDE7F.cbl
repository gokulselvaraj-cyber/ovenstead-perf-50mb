       IDENTIFICATION DIVISION.
       PROGRAM-ID.    ORIDE7F.
      *================================================================
      * ORIDE7F - IDENTITYCHECK VALIDATION (ONBOARDING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY IDENTIRC.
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
           DISPLAY 'ORIDE7F READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * IDENTI_01
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_02
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_03
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_04
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_05
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_06
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_07
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_08
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_09
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_10
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_11
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_12
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_13
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_14
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_15
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_16
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_17
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_18
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_19
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_20
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_21
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_22
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_23
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_24
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_25
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_26
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_27
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_28
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_29
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_30
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_31
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_32
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_33
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_34
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_35
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_36
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_37
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_38
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_39
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_40
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_41
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_42
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_43
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_44
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_45
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_46
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_47
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_48
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_49
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_50
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_51
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_52
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_53
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_54
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_55
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_56
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_57
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_58
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_59
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_60
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_61
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_62
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_63
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_64
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_65
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_66
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_67
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_68
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_69
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_70
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_71
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_72
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_73
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_74
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_75
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_76
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_77
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_78
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_79
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_80
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_81
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_82
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_83
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_84
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_85
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_86
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_87
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_88
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_89
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_90
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_91
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_92
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_93
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_94
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_95
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_96
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_97
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_98
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
