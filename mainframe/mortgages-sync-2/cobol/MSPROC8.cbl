       IDENTIFICATION DIVISION.
       PROGRAM-ID.    MSPROC8.
      *================================================================
      * MSPROC8 - PRODUCT VALIDATION (MORTGAGES)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY PRODUCRC.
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
           DISPLAY 'MSPROC8 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * PRODUC_01
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_02
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_03
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_04
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_05
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_06
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_07
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_08
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_09
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_10
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_11
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_12
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_13
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_14
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_15
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_16
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_17
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_18
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_19
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_20
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_21
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_22
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_23
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_24
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_25
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_26
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_27
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_28
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_29
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_30
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_31
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_32
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_33
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_34
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_35
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_36
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_37
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_38
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_39
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_40
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_41
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_42
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_43
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_44
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_45
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_46
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_47
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_48
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_49
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_50
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_51
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_52
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_53
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_54
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_55
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_56
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_57
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_58
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_59
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_60
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_61
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_62
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_63
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_64
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_65
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_66
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_67
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_68
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_69
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_70
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_71
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_72
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_73
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_74
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_75
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_76
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_77
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_78
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_79
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_80
           IF WS-READ > 0
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_81
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_82
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_83
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_84
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_85
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_86
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_87
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_88
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_89
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_90
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_91
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_92
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_93
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_94
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_95
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_96
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_97
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_98
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
