       IDENTIFICATION DIVISION.
       PROGRAM-ID.    PODIS2E.
      *================================================================
      * PODIS2E - DISCOUNT VALIDATION (PRICING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY DISCOURC.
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
           DISPLAY 'PODIS2E READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * DISCOU_01
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_02
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_03
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_04
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_05
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_06
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_07
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_08
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_09
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_10
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_11
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_12
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_13
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_14
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_15
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_16
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_17
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_18
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_19
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_20
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_21
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_22
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_23
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_24
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_25
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_26
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_27
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_28
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_29
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_30
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_31
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_32
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_33
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_34
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_35
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_36
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_37
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_38
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_39
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_40
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_41
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_42
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_43
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_44
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_45
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_46
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_47
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_48
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_49
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_50
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_51
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_52
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_53
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_54
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_55
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_56
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_57
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_58
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_59
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_60
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_61
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_62
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_63
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_64
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_65
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_66
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_67
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_68
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_69
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_70
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_71
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_72
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_73
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_74
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_75
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_76
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_77
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_78
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_79
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_80
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_81
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_82
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_83
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_84
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_85
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_86
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_87
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_88
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_89
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_90
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_91
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_92
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_93
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_94
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_95
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_96
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_97
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DISCOU_98
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
