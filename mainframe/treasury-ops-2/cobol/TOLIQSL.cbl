       IDENTIFICATION DIVISION.
       PROGRAM-ID.    TOLIQSL.
      *================================================================
      * TOLIQSL - LIQUIDITYPOSITION VALIDATION (TREASURY)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY LIQUIDRC.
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
           DISPLAY 'TOLIQSL READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * LIQUID_01
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_02
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_03
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_04
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_05
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_06
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_07
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_08
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_09
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_10
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_11
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_12
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_13
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_14
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_15
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_16
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_17
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_18
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_19
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_20
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_21
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_22
           IF WS-READ >= 34
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_23
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_24
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_25
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_26
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_27
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_28
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_29
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_30
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_31
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_32
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_33
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_34
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_35
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_36
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_37
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_38
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_39
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_40
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_41
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_42
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_43
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_44
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_45
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_46
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_47
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_48
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_49
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_50
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_51
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_52
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_53
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_54
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_55
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_56
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_57
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_58
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_59
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_60
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_61
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_62
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_63
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_64
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_65
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_66
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_67
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_68
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_69
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_70
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_71
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_72
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_73
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_74
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_75
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_76
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_77
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_78
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_79
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_80
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_81
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_82
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_83
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_84
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_85
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_86
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_87
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_88
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_89
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_90
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_91
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_92
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_93
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_94
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_95
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_96
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_97
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_98
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
