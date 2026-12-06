       IDENTIFICATION DIVISION.
       PROGRAM-ID.    FCFXQAR.
      *================================================================
      * FCFXQAR - FXQUOTE VALIDATION (FX)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY FXQUOTRC.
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
           DISPLAY 'FCFXQAR READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * FX_QUO_01
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_02
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_03
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_04
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_05
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_06
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_07
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_08
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_09
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_10
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_11
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_12
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_13
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_14
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_15
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_16
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_17
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_18
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_19
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_20
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_21
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_22
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_23
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_24
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_25
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_26
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_27
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_28
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_29
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_30
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_31
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_32
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_33
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_34
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_35
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_36
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_37
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_38
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_39
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_40
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_41
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_42
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_43
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_44
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_45
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_46
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_47
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_48
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_49
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_50
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_51
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_52
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_53
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_54
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_55
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_56
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_57
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_58
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_59
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_60
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_61
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_62
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_63
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_64
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_65
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_66
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_67
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_68
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_69
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_70
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_71
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_72
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_73
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_74
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_75
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_76
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_77
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_78
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_79
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_80
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_81
           IF WS-READ >= 34
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_82
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_83
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_84
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_85
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_86
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_87
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_88
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_89
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_90
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_91
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_92
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_93
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_94
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_95
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_96
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_97
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_98
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
