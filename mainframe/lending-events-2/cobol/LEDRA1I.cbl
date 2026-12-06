       IDENTIFICATION DIVISION.
       PROGRAM-ID.    LEDRA1I.
      *================================================================
      * LEDRA1I - DRAWDOWN VALIDATION (LENDING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY DRAWDORC.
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
           DISPLAY 'LEDRA1I READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * DRAWDO_01
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_02
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_03
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_04
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_05
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_06
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_07
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_08
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_09
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_10
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_11
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_12
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_13
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_14
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_15
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_16
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_17
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_18
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_19
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_20
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_21
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_22
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_23
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_24
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_25
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_26
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_27
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_28
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_29
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_30
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_31
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_32
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_33
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_34
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_35
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_36
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_37
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_38
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_39
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_40
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_41
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_42
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_43
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_44
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_45
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_46
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_47
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_48
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_49
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_50
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_51
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_52
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_53
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_54
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_55
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_56
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_57
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_58
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_59
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_60
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_61
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_62
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_63
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_64
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_65
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_66
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_67
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_68
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_69
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_70
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_71
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_72
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_73
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_74
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_75
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_76
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_77
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_78
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_79
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_80
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_81
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_82
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_83
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_84
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_85
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_86
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_87
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_88
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_89
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_90
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_91
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_92
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_93
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_94
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_95
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_96
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * DRAWDO_97
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
