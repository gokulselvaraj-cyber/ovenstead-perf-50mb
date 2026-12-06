       IDENTIFICATION DIVISION.
       PROGRAM-ID.    LECOLH2.
      *================================================================
      * LECOLH2 - COLLATERAL VALIDATION (LENDING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY COLLATRC.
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
           DISPLAY 'LECOLH2 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * COLLAT_01
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_02
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_03
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_04
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_05
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_06
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_07
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_08
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_09
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_10
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_11
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_12
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_13
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_14
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_15
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_16
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_17
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_18
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_19
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_20
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_21
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_22
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_23
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_24
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_25
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_26
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_27
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_28
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_29
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_30
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_31
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_32
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_33
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_34
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_35
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_36
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_37
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_38
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_39
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_40
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_41
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_42
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_43
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_44
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_45
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_46
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_47
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_48
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_49
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_50
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_51
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_52
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_53
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_54
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_55
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_56
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_57
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_58
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_59
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_60
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_61
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_62
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_63
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_64
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_65
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_66
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_67
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_68
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_69
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_70
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_71
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_72
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_73
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_74
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_75
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_76
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_77
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_78
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_79
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_80
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_81
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_82
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_83
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_84
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_85
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_86
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_87
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_88
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_89
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_90
           IF WS-READ >= 0
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_91
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_92
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_93
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_94
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_95
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_96
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_97
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * COLLAT_98
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
