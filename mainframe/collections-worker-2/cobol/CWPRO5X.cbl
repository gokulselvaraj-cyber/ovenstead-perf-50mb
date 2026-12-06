       IDENTIFICATION DIVISION.
       PROGRAM-ID.    CWPRO5X.
      *================================================================
      * CWPRO5X - PROMISETOPAY VALIDATION (COLLECTIONS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY PROMISRC.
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
           DISPLAY 'CWPRO5X READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * PROMIS_01
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_02
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_03
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_04
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_05
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_06
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_07
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_08
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_09
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_10
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_11
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_12
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_13
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_14
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_15
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_16
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_17
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_18
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_19
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_20
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_21
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_22
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_23
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_24
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_25
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_26
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_27
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_28
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_29
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_30
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_31
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_32
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_33
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_34
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_35
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_36
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_37
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_38
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_39
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_40
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_41
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_42
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_43
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_44
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_45
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_46
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_47
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_48
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_49
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_50
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_51
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_52
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_53
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_54
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_55
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_56
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_57
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_58
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_59
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_60
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_61
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_62
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_63
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_64
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_65
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_66
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_67
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_68
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_69
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_70
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_71
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_72
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_73
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_74
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_75
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_76
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_77
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_78
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_79
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_80
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_81
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_82
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_83
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_84
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_85
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_86
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_87
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_88
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_89
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_90
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_91
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_92
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_93
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_94
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_95
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_96
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_97
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * PROMIS_98
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
