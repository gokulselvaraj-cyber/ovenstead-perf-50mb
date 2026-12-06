       IDENTIFICATION DIVISION.
       PROGRAM-ID.    RWEXTBG.
      *================================================================
      * RWEXTBG - EXTRACT VALIDATION (REPORTING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY EXTRACRC.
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
           DISPLAY 'RWEXTBG READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * EXTRAC_01
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_02
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_03
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_04
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_05
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_06
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_07
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_08
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_09
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_10
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_11
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_12
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_13
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_14
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_15
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_16
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_17
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_18
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_19
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_20
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_21
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_22
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_23
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_24
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_25
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_26
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_27
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_28
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_29
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_30
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_31
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_32
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_33
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_34
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_35
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_36
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_37
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_38
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_39
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_40
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_41
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_42
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_43
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_44
           IF WS-READ < 1
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_45
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_46
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_47
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_48
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_49
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_50
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_51
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_52
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_53
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_54
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_55
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_56
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_57
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_58
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_59
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_60
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_61
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_62
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_63
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_64
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_65
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_66
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_67
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_68
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_69
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_70
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_71
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_72
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_73
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_74
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_75
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_76
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_77
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_78
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_79
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_80
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_81
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_82
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_83
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_84
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_85
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_86
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_87
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_88
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_89
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_90
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_91
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_92
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_93
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_94
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_95
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_96
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_97
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_98
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
