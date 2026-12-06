       IDENTIFICATION DIVISION.
       PROGRAM-ID.    POBUNOG.
      *================================================================
      * POBUNOG - BUNDLE VALIDATION (PRICING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY BUNDLERC.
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
           DISPLAY 'POBUNOG READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * BUNDLE_01
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_02
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_03
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_04
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_05
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_06
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_07
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_08
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_09
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_10
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_11
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_12
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_13
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_14
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_15
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_16
           IF WS-READ < 0
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_17
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_18
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_19
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_20
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_21
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_22
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_23
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_24
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_25
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_26
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_27
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_28
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_29
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_30
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_31
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_32
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_33
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_34
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_35
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_36
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_37
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_38
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_39
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_40
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_41
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_42
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_43
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_44
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_45
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_46
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_47
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_48
           IF WS-READ < 0
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_49
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_50
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_51
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_52
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_53
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_54
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_55
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_56
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_57
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_58
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_59
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_60
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_61
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_62
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_63
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_64
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_65
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_66
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_67
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_68
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_69
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_70
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_71
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_72
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_73
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_74
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_75
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_76
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_77
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_78
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_79
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_80
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_81
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_82
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_83
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_84
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_85
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_86
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_87
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_88
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_89
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_90
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_91
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_92
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_93
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_94
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_95
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_96
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * BUNDLE_97
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
