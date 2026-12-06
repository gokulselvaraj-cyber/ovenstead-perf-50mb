       IDENTIFICATION DIVISION.
       PROGRAM-ID.    FOFXT62.
      *================================================================
      * FOFXT62 - FXTRADE VALIDATION (FX)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY FXTRADRC.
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
           DISPLAY 'FOFXT62 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * FX_TRA_01
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_02
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_03
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_04
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_05
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_06
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_07
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_08
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_09
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_10
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_11
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_12
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_13
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_14
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_15
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_16
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_17
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_18
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_19
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_20
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_21
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_22
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_23
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_24
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_25
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_26
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_27
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_28
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_29
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_30
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_31
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_32
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_33
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_34
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_35
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_36
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_37
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_38
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_39
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_40
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_41
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_42
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_43
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_44
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_45
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_46
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_47
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_48
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_49
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_50
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_51
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_52
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_53
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_54
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_55
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_56
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_57
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_58
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_59
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_60
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_61
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_62
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_63
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_64
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_65
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_66
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_67
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_68
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_69
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_70
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_71
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_72
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_73
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_74
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_75
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_76
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_77
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_78
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_79
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_80
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_81
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_82
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_83
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_84
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_85
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_86
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_87
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_88
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_89
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_90
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_91
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_92
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_93
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_94
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_95
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_96
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_97
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_98
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
