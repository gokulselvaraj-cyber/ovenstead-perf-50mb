       IDENTIFICATION DIVISION.
       PROGRAM-ID.    IAPRECD.
      *================================================================
      * IAPRECD - PREMIUM VALIDATION (INSURANCE)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY PREMIURC.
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
           DISPLAY 'IAPRECD READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * PREMIU_01
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_02
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_03
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_04
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_05
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_06
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_07
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_08
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_09
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_10
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_11
           IF WS-READ >= 34
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_12
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_13
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_14
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_15
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_16
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_17
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_18
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_19
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_20
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_21
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_22
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_23
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_24
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_25
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_26
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_27
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_28
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_29
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_30
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_31
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_32
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_33
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_34
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_35
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_36
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_37
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_38
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_39
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_40
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_41
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_42
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_43
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_44
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_45
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_46
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_47
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_48
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_49
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_50
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_51
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_52
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_53
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_54
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_55
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_56
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_57
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_58
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_59
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_60
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_61
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_62
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_63
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_64
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_65
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_66
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_67
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_68
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_69
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_70
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_71
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_72
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_73
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_74
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_75
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_76
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_77
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_78
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_79
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_80
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_81
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_82
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_83
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_84
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_85
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_86
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_87
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_88
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_89
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_90
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_91
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_92
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_93
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_94
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_95
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_96
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_97
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
