       IDENTIFICATION DIVISION.
       PROGRAM-ID.    TOPLAOL.
      *================================================================
      * TOPLAOL - PLACEMENT VALIDATION (TREASURY)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY PLACEMRC.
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
           DISPLAY 'TOPLAOL READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * PLACEM_01
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_02
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_03
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_04
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_05
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_06
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_07
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_08
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_09
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_10
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_11
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_12
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_13
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_14
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_15
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_16
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_17
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_18
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_19
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_20
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_21
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_22
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_23
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_24
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_25
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_26
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_27
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_28
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_29
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_30
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_31
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_32
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_33
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_34
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_35
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_36
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_37
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_38
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_39
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_40
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_41
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_42
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_43
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_44
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_45
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_46
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_47
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_48
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_49
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_50
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_51
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_52
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_53
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_54
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_55
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_56
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_57
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_58
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_59
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_60
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_61
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_62
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_63
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_64
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_65
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_66
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_67
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_68
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_69
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_70
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_71
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_72
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_73
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_74
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_75
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_76
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_77
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_78
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_79
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_80
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_81
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_82
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_83
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_84
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_85
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_86
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_87
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_88
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_89
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_90
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_91
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_92
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_93
           IF WS-READ < 1
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_94
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_95
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_96
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_97
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_98
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
