       IDENTIFICATION DIVISION.
       PROGRAM-ID.    DERETEZ.
      *================================================================
      * DERETEZ - RETENTIONRULE VALIDATION (DOCUMENTS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY RETENTRC.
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
           DISPLAY 'DERETEZ READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * RETENT_01
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_02
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_03
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_04
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_05
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_06
           IF WS-READ >= 34
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_07
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_08
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_09
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_10
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_11
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_12
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_13
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_14
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_15
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_16
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_17
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_18
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_19
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_20
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_21
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_22
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_23
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_24
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_25
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_26
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_27
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_28
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_29
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_30
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_31
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_32
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_33
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_34
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_35
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_36
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_37
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_38
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_39
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_40
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_41
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_42
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_43
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_44
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_45
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_46
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_47
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_48
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_49
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_50
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_51
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_52
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_53
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_54
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_55
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_56
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_57
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_58
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_59
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_60
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_61
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_62
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_63
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_64
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_65
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_66
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_67
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_68
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_69
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_70
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_71
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_72
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_73
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_74
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_75
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_76
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_77
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_78
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_79
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_80
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_81
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_82
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_83
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_84
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_85
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_86
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_87
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_88
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_89
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_90
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_91
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_92
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_93
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_94
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_95
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_96
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RETENT_97
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
