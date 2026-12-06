      * CASEFIRC - CASEFILE RECORD
       01  CASEFI-RECORD.
           05  CASEFI-ID              PIC X(12).
           05  CASEFI-EXPIRY-DATE          PIC X(08).
           05  CASEFI-REASON-CODE          PIC X(20).
           05  CASEFI-REGION               PIC X(10).
           05  CASEFI-BRANCH-CODE          PIC X(20).
           05  CASEFI-PRIORITY             PIC 9(05).
           05  CASEFI-APPROVED-BY          PIC X(20).
           05  CASEFI-ACTIVE               PIC X(01).
           05  CASEFI-REFERENCE            PIC X(20).
           05  CASEFI-TERM                 PIC 9(05).
           05  CASEFI-CREATED-AT           PIC X(26).
           05  CASEFI-STATUS               PIC X(10).
           05  CASEFI-RISK-BAND            PIC X(10).
           05  CASEFI-NOTE                 PIC X(20).
           05  CASEFI-CUSTOMER-ID          PIC X(20).
           05  CASEFI-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  CASEFI-SCORE                PIC 9(05).
           05  CASEFI-ATTEMPTS             PIC 9(05).
           05  CASEFI-EFFECTIVE-DATE       PIC X(08).
           05  CASEFI-AMOUNT               PIC S9(11)V99 COMP-3.
           05  CASEFI-CURRENCY             PIC X(20).
           05  CASEFI-CHANNEL              PIC X(10).
           05  CASEFI-ACCOUNT-ID           PIC X(20).
           05  CASEFI-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  CASEFI-RATE-PERCENT         PIC 9(02)V9(03).
           05  CASEFI-EXTERNAL-ID          PIC X(20).
           05  CASEFI-PRODUCT-CODE         PIC X(20).
           05  CASEFI-UPDATED-AT           PIC X(26).
           05  CASEFI-DUE-DATE             PIC X(08).
